package ru.example.sergei.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import ru.example.sergei.SergeiEntity;
import ru.example.sergei.SergeiMod;
import ru.example.sergei.client.SergeiClient;
import ru.example.sergei.client.model.SergeiModel;

public final class SergeiRenderer extends MobEntityRenderer<SergeiEntity, SergeiModel> {
    private static final Identifier TEXTURE = new Identifier(
            SergeiMod.MOD_ID, "textures/entity/sergei.png"
    );

    public SergeiRenderer(EntityRendererFactory.Context context) {
        super(context, new SergeiModel(context.getPart(SergeiClient.SERGEI_LAYER)), 0.9F);
    }

    @Override
    public Identifier getTexture(SergeiEntity entity) {
        return TEXTURE;
    }

    @Override
    protected boolean hasLabel(SergeiEntity entity) {
        return true;
    }
}
