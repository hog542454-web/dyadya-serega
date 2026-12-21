package ru.example.sergei;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SergeiMod implements ModInitializer {
    public static final String MOD_ID = "sergei";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEntities.register();
        FabricDefaultAttributeRegistry.register(ModEntities.SERGEI, SergeiEntity.createAttributes());
        ServerTickEvents.END_WORLD_TICK.register(VillageSpawnManager::onWorldTick);
        LOGGER.info("Дядя Серёжа загружен!");
    }
}
