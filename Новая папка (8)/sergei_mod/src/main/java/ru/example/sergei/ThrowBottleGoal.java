package ru.example.sergei;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.PotionUtil;
import net.minecraft.potion.Potions;

import java.util.EnumSet;

/** Дядя Серёжа бросает в сторону замеченного игрока взрывные зелья вреда. */
public final class ThrowBottleGoal extends Goal {
    private final SergeiEntity mob;
    private final int attackInterval;
    private int cooldown;

    public ThrowBottleGoal(SergeiEntity mob, int attackInterval) {
        this.mob = mob;
        this.attackInterval = attackInterval;
        this.cooldown = 20;
        this.setControls(EnumSet.of(Control.LOOK));
    }

    @Override
    public boolean canStart() {
        return isValidTarget();
    }

    @Override
    public boolean shouldContinue() {
        return isValidTarget();
    }

    private boolean isValidTarget() {
        if (!(mob.getTarget() instanceof PlayerEntity player) || !player.isAlive()) {
            return false;
        }
        return mob.squaredDistanceTo(player) <= 20.0D * 20.0D;
    }

    @Override
    public void start() {
        cooldown = 20;
    }

    @Override
    public void tick() {
        PlayerEntity target = (PlayerEntity) mob.getTarget();
        mob.getLookControl().lookAt(target, 30.0F, 30.0F);

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (!mob.getWorld().isClient && mob.canSee(target)) {
            PotionEntity bottle = new PotionEntity(mob.getWorld(), mob);
            ItemStack splashPotion = PotionUtil.setPotion(
                    new ItemStack(Items.SPLASH_POTION), Potions.HARMING
            );
            bottle.setItem(splashPotion);

            double dx = target.getX() - mob.getX();
            double dz = target.getZ() - mob.getZ();
            double dy = target.getBodyY(0.35D) - bottle.getY();
            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
            bottle.setVelocity(dx, dy + horizontalDistance * 0.20D, dz, 0.9F, 4.0F);
            mob.getWorld().spawnEntity(bottle);
            mob.getLookControl().lookAt(target, 30.0F, 30.0F);
        }

        cooldown = attackInterval;
    }

    @Override
    public void stop() {
        mob.getNavigation().stop();
    }
}
