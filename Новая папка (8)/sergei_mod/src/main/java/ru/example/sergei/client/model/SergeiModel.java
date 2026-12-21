package ru.example.sergei.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import ru.example.sergei.SergeiEntity;

public final class SergeiModel extends SinglePartEntityModel<SergeiEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public SergeiModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // Голова в стиле стандартного блочного персонажа.
        root.addChild("head", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .uv(40, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 2.0F, 8.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        // Короткая синяя футболка и большой открытый живот.
        root.addChild("body", ModelPartBuilder.create()
                        .uv(0, 32).cuboid(-10.0F, 0.0F, -7.0F, 20.0F, 8.0F, 14.0F)
                        .uv(0, 84).cuboid(-18.0F, 6.0F, -16.0F, 36.0F, 10.0F, 32.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        // Широкие руки задают общую визуальную ширину около 3,5 блока.
        root.addChild("left_arm", ModelPartBuilder.create()
                        .uv(0, 56).cuboid(-16.0F, -1.0F, -6.0F, 16.0F, 18.0F, 12.0F),
                ModelTransform.pivot(-12.0F, 2.0F, 0.0F));
        root.addChild("right_arm", ModelPartBuilder.create()
                        .uv(0, 56).cuboid(0.0F, -1.0F, -6.0F, 16.0F, 18.0F, 12.0F),
                ModelTransform.pivot(12.0F, 2.0F, 0.0F));

        root.addChild("left_leg", ModelPartBuilder.create()
                        .uv(72, 32).cuboid(-4.0F, 0.0F, -6.0F, 8.0F, 16.0F, 12.0F),
                ModelTransform.pivot(-7.0F, 16.0F, 0.0F));
        root.addChild("right_leg", ModelPartBuilder.create()
                        .uv(72, 32).cuboid(-4.0F, 0.0F, -6.0F, 8.0F, 16.0F, 12.0F),
                ModelTransform.pivot(7.0F, 16.0F, 0.0F));

        return TexturedModelData.of(data, 256, 128);
    }

    @Override
    public void setAngles(SergeiEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        head.yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        rightArm.pitch = MathHelper.cos(limbAngle * 0.6662F + MathHelper.PI) * 1.8F * limbDistance;
        leftArm.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.8F * limbDistance;
        rightLeg.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.3F * limbDistance;
        leftLeg.pitch = MathHelper.cos(limbAngle * 0.6662F + MathHelper.PI) * 1.3F * limbDistance;
        body.pivotY = MathHelper.sin(animationProgress * 0.08F) * 0.3F;
    }

    @Override
    public ModelPart getPart() {
        return root;
    }
}
