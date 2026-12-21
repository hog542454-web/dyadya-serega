package ru.example.sergei;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.PersistentState;

import java.util.ArrayList;
import java.util.List;

/** Saves village anchors so the mob is not generated again in the same village. */
public final class VillageSpawnState extends PersistentState {
    private final List<BlockPos> villageAnchors = new ArrayList<>();

    public static VillageSpawnState fromNbt(NbtCompound nbt) {
        VillageSpawnState state = new VillageSpawnState();
        NbtList list = nbt.getList("village_anchors", NbtElement.COMPOUND_TYPE);
        for (int i = 0; i < list.size(); i++) {
            NbtCompound entry = list.getCompound(i);
            state.villageAnchors.add(new BlockPos(
                    entry.getInt("x"), entry.getInt("y"), entry.getInt("z")
            ));
        }
        return state;
    }

    public boolean hasAnchorNear(BlockPos pos) {
        final long radiusSquared = 96L * 96L;
        for (BlockPos anchor : villageAnchors) {
            long dx = (long) anchor.getX() - pos.getX();
            long dz = (long) anchor.getZ() - pos.getZ();
            if (dx * dx + dz * dz <= radiusSquared) {
                return true;
            }
        }
        return false;
    }

    public void addAnchor(BlockPos pos) {
        villageAnchors.add(pos.toImmutable());
        markDirty();
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        NbtList list = new NbtList();
        for (BlockPos pos : villageAnchors) {
            NbtCompound entry = new NbtCompound();
            entry.putInt("x", pos.getX());
            entry.putInt("y", pos.getY());
            entry.putInt("z", pos.getZ());
            list.add(entry);
        }
        nbt.put("village_anchors", list);
        return nbt;
    }
}
