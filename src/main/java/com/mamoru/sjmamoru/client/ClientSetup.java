package com.mamoru.sjmamoru.client;

import com.mamoru.sjmamoru.client.combat.TantoTooltip;
import com.mamoru.sjmamoru.client.posture.MobPostureRenderer;
import com.mamoru.sjmamoru.client.posture.PostureBridge;
import com.mamoru.sjmamoru.client.posture.PostureHud;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Client half that used to live in sjw_client 0.8.1: Sekiro-style posture bars, mob posture
 * bars, the poise-meter hiding mixin and the posture/tanto tooltips.  Moved into
 * sj_mamoru_addon (runtime modid sj_mamoru_addon until the R8-5 rename) in Round 12.
 */
public final class ClientSetup {
   private ClientSetup() {
   }

   public static void register(ModContainer container) {
      container.registerConfig(Type.CLIENT, SjwClientConfig.SPEC);
      PostureBridge.install();
      if (ModList.get().isLoaded("sengoku")) {
         TantoTooltip.install();
      }
      if (container.getEventBus() != null) {
         container.getEventBus().addListener(PostureHud::onRegisterLayers);
      }
      NeoForge.EVENT_BUS.addListener(MobPostureRenderer::onClientTick);
      NeoForge.EVENT_BUS.addListener(MobPostureRenderer::onRenderLiving);
   }
}
