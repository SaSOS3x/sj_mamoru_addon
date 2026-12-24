package io.github.ialexvoss.sjwfixes.client.posture;

import com.shioh.sengoku.entity.SengokuBlockingPoseEntity;
import net.minecraft.world.entity.Entity;
import net.neoforged.fml.ModList;

public final class SengokuPose {
   private static final boolean LOADED = ModList.get().isLoaded("sengoku");

   private SengokuPose() {
   }

   public static boolean blocking(Entity entity) {
      return LOADED && SengokuPose.Holder.blocking(entity);
   }

   private static final class Holder {
      static boolean blocking(Entity entity) {
         return entity instanceof SengokuBlockingPoseEntity pose && pose.sengoku$isBlockingPose();
      }
   }
}
