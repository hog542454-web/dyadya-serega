package ru.example.sergei.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import ru.example.sergei.ModEntities;
import ru.example.sergei.SergeiMod;
import ru.example.sergei.client.model.SergeiModel;
import ru.example.sergei.client.render.SergeiRenderer;

public final class SergeiClient implements ClientModInitializer {
    public static final EntityModelLayer SERGEI_LAYER = new EntityModelLayer(
            new Identifier(SergeiMod.MOD_ID, "sergei"), "main"
    );

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(SERGEI_LAYER, SergeiModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.SERGEI, SergeiRenderer::new);
    }
}
