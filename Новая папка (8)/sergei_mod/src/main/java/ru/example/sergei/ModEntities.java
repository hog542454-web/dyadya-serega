package ru.example.sergei;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final EntityType<SergeiEntity> SERGEI = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(SergeiMod.MOD_ID, "sergei"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, SergeiEntity::new)
                    // Vanilla EntityDimensions has one horizontal width, so the hitbox is square.
                    .dimensions(EntityDimensions.fixed(3.5F, 2.5F))
                    .trackRangeBlocks(10)
                    .trackedUpdateRate(3)
                    .build()
    );

    private ModEntities() {}

    public static void register() {
        // Static field registration is intentionally triggered by this method.
    }
}
