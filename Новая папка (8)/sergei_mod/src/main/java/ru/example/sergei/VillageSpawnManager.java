package ru.example.sergei;

import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;

import java.util.List;

final class VillageSpawnManager {
    private VillageSpawnManager() {}

    static void onWorldTick(ServerWorld world) {
        // Проверка раз в 5 секунд, а не каждый тик.
        if (world.getTime() % 100 != 0 || world.getPlayers().isEmpty()) {
            return;
        }

        VillageSpawnState state = world.getPersistentStateManager().getOrCreate(
                VillageSpawnState::fromNbt,
                VillageSpawnState::new,
                SergeiMod.MOD_ID + "_village_spawns"
        );

        for (var player : world.getPlayers()) {
            List<VillagerEntity> villagers = world.getEntitiesByClass(
                    VillagerEntity.class,
                    player.getBoundingBox().expand(64.0D, 32.0D, 64.0D),
                    VillagerEntity::isAlive
            );

            for (VillagerEntity villager : villagers) {
                BlockPos villageAnchor = villager.getBlockPos();
                if (state.hasAnchorNear(villageAnchor)) {
                    continue;
                }

                BlockPos spawnPos = findOpenGround(world, villageAnchor, world.random);
                if (spawnPos == null) {
                    continue;
                }

                SergeiEntity sergei = ModEntities.SERGEI.create(world, SpawnReason.EVENT);
                if (sergei == null) {
                    continue;
                }

                sergei.refreshPositionAndAngles(
                        spawnPos.getX() + 0.5D,
                        spawnPos.getY(),
                        spawnPos.getZ() + 0.5D,
                        world.random.nextFloat() * 360.0F,
                        0.0F
                );
                if (world.spawnEntity(sergei)) {
                    state.addAnchor(villageAnchor);
                    SergeiMod.LOGGER.info("Дядя Серёжа появился в деревне около {}", villageAnchor);
                    return; // Не больше одного нового моба за одну проверку мира.
                }
            }
        }
    }

    private static BlockPos findOpenGround(ServerWorld world, BlockPos center, Random random) {
        for (int attempt = 0; attempt < 36; attempt++) {
            int dx = random.nextInt(13) - 6;
            int dz = random.nextInt(13) - 6;
            BlockPos surface = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                    center.add(dx, 0, dz));
            if (world.getBlockState(surface).isAir()
                    && world.getBlockState(surface.up()).isAir()
                    && world.getBlockState(surface.up(2)).isAir()
                    && world.getBlockState(surface.down()).isSolidBlock(world, surface.down())) {
                return surface;
            }
        }
        return null;
    }
}
