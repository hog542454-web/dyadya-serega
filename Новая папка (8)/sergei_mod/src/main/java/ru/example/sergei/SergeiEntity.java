package ru.example.sergei;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.PotionUtil;
import net.minecraft.text.Text;
import net.minecraft.world.World;

import java.util.List;

public class SergeiEntity extends HostileEntity {
    public SergeiEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setCustomName(Text.literal("Дядя Серёжа"));
        this.setCustomNameVisible(true);
        this.setPersistent();
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 50.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 20.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.35D);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new ThrowBottleGoal(this, 40));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 0.65D));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 20.0F));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void onDeath(DamageSource source) {
        if (!this.getWorld().isClient) {
            ItemStack potion = new ItemStack(Items.POTION);
            potion = PotionUtil.setCustomPotionEffects(potion, List.of(
                    new StatusEffectInstance(StatusEffects.NAUSEA, 30 * 20, 0),
                    new StatusEffectInstance(StatusEffects.STRENGTH, 20 * 20, 2),
                    new StatusEffectInstance(StatusEffects.SPEED, 20 * 20, 3),
                    new StatusEffectInstance(StatusEffects.RESISTANCE, 20 * 20, 1)
            ));
            potion.setCustomName(Text.literal("Зелье Дяди Серёжи"));
            this.dropStack(potion);
        }
        super.onDeath(source);
    }

    @Override
    public boolean isPersistent() {
        return true;
    }
}
