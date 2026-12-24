package io.github.ialexvoss.sjwfixes.mixin;

import com.shioh.sengoku.entity.ai.WeaponBlockGoal;
import io.github.ialexvoss.sjwfixes.SjwFixes;
import io.github.ialexvoss.sjwfixes.combat.GuardBreakCrit;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.shioh.sengoku.system.StealthCritCooldownManager", remap = false)
public abstract class StealthCritCooldownManagerMixin {
   @Unique
   private static boolean sjw$announced;
   @Unique
   private static boolean sjw$announcedCombat;

   @Inject(method = "tryConsume(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/LivingEntity;J)Z", at = @At("HEAD"), cancellable = true)
   private void sjw$onlyFromBehind(Player player, LivingEntity target, long cooldownTicks, CallbackInfoReturnable<Boolean> cir) {
      if (player != null && target != null) {
         // A backstab is a stealth hit, so the target must not be fighting at all, not merely not fighting this
         // player: getTarget() is who it is chasing (a co-op partner counts), getLastHurtByMob() is its last attacker,
         // and getKillCredit() also covers the last player that hurt it (1.21.1 has no public getLastHurtByPlayer();
         // the field is protected and getKillCredit() returns it when set). A guard-broken mob is still excluded.
         if (player.level().isClientSide() || target instanceof Mob mob && (WeaponBlockGoal.isPoiseBroken(mob) || sjw$inCombat(mob))) {
            if (target instanceof Mob mob && !player.level().isClientSide() && sjw$inCombat(mob) && !sjw$announcedCombat) {
               sjw$announcedCombat = true;
               SjwFixes.LOG
                  .info("[sjw_fixes] stealth: a target that is already in combat (a target, a recent attacker or a recent player attacker) no longer counts as a backstab; first: {}", mob.getType());
            }

            cir.setReturnValue(false);
         } else if (!sjw$isBehind(player, target)) {
            if (!sjw$announced) {
               sjw$announced = true;
               SjwFixes.LOG.info("[sjw_fixes] stealth: a hit from the front no longer counts as a stealth hit (SJ never checked which way the target faces)");
            }

            cir.setReturnValue(false);
         }
      }
   }

   @Inject(method = "tryConsume(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/LivingEntity;J)Z", at = @At("RETURN"))
   private void sjw$markStealth(Player player, LivingEntity target, long cooldownTicks, CallbackInfoReturnable<Boolean> cir) {
      if (cir.getReturnValueZ() && player != null && target instanceof Mob mob && !player.level().isClientSide()) {
         GuardBreakCrit.markStealth(player, mob);
      }
   }

   @Unique
   private static boolean sjw$inCombat(Mob mob) {
      return mob.getTarget() != null || mob.getLastHurtByMob() != null || mob.getKillCredit() != null;
   }

   @Unique
   private static boolean sjw$isBehind(Player player, LivingEntity target) {
      double dx = player.getX() - target.getX();
      double dz = player.getZ() - target.getZ();
      // Which way the target's body faces, not where its head happens to look: a mob can swivel its head towards the
      // player while its body and hitbox still face away (a grazing cow turns its head, not its body). yBodyRot is
      // the body rotation the model and the hitbox are rendered with; getYRot() is the fallback for non-mobs.
      float yaw = sjw$facingYaw(target) * (float)(Math.PI / 180.0);
      double forwardX = -Mth.sin(yaw);
      double forwardZ = Mth.cos(yaw);
      return dx * forwardX + dz * forwardZ < 0.0;
   }

   @Unique
   private static float sjw$facingYaw(LivingEntity target) {
      return target instanceof Mob ? target.yBodyRot : target.getYRot();
   }
}
