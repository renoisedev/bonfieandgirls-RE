package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2477;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4011;
import net.minecraft.class_4071;
import net.minecraft.class_5250;

public final class pV {
   private static final CopyOnWriteArrayList<Consumer<pU>> OBSERVERS = new CopyOnWriteArrayList<>();
   private static pT active;
   private static boolean initialClaimed;
   private static boolean registered;

   private static void background(class_332 context, int width, int height, float time, float alpha) {
      if (!(alpha <= 0.0F)) {
         context.method_25296(0, 0, width, height, color(1051676, alpha), color(328972, alpha));

         for (int var5 = 18; var5 >= 1; var5--) {
            float var6 = var5 / 18.0F;
            int var7 = Math.round(Math.min(width * 0.46F, height * 0.85F) * var6);
            int var8 = Math.round(height * 0.4F);
            int var9 = Math.round(height * 0.26F * var6);
            context.method_25294(width / 2 - var7, var8 - var9, width / 2 + var7, var8 + var9, color(7814794, alpha * 0.012F * (1.0F - var6 * 0.4F)));
         }

         for (int var11 = 0; var11 < 16; var11++) {
            double var12 = (var11 * 0.618034 + time * (0.003 + var11 % 3 * 0.001)) % 1.0 * width;
            double var13 = ((var11 * 0.381966 - time * (0.009 + var11 % 4 * 0.001)) % 1.0 + 1.0) % 1.0 * height;
            float var10 = 0.15F + 0.1F * (float)Math.sin(time * 0.7 + var11 * 1.9);
            context.method_25294((int)var12, (int)var13, (int)var12 + 1, (int)var13 + 1, color(15443416, alpha * var10));
         }
      }
   }

   private static int color(int rgb, float alpha) {
      return Math.round(class_3532.method_15363(alpha, 0.0F, 1.0F) * 255.0F) << 24 | rgb;
   }

   public static void render(class_4071 owner, class_332 context, long reloadCompleteTime) {
      int var4 = context.method_51421();
      int var5 = context.method_51443();
      pT var6 = active;
      context.method_51452();
      context.method_51448().method_22903();
      context.method_51448().method_46416(0.0F, 0.0F, 500.0F);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();

      try {
         if (var6 == null || var6.owner != owner) {
            background(context, var4, var5, 0.0F, 1.0F);
            return;
         }

         var6.render(context, var4, var5, reloadCompleteTime);
      } finally {
         context.method_51448().method_22909();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         context.method_51452();
         if (var6 != null && var6.owner == owner) {
            for (Consumer var11 : OBSERVERS) {
               var11.accept(snapshot());
            }
         }

         if (var6 != null && var6.owner == owner && var6.client.method_18506() != owner) {
            finish(var6);
         }
      }
   }

   public static void attach(class_4071 owner, class_310 client, class_4011 reload, boolean reloading) {
      if (active != null) {
         finish(active);
      }

      boolean var4 = !initialClaimed && !reloading && client.field_1687 == null;
      if (var4) {
         initialClaimed = true;
      }

      active = new pT(owner, client, reload, var4);
   }

   public static pU snapshot() {
      pT var0 = active;
      if (var0 == null) {
         return new pU(false, false, pE.DONE, 0.0F, 0.0F, 1.0F, false, false, 0, 0, 0, -1L, -1L);
      } else {
         pD var1 = var0.flow.frame();
         return new pU(
            true,
            var0.scene,
            var1.phase(),
            var1.elapsedSeconds(),
            var1.alpha(),
            var0.reload.method_18229(),
            var0.audio != null && var0.audio.isReady(),
            var0.audioStarted,
            var0.headFrames,
            var0.presentsFrames,
            var0.creditFrames,
            var0.flow.readyAt(),
            var0.flow.startedAt()
         );
      }
   }

   public static void register() {
      if (!registered) {
         registered = true;
         pR.registerShaders();
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
            if (active != null && client.method_18506() != active.owner) {
               finish(active);
            }
         });
         ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)client -> {
            if (active != null) {
               finish(active);
            }
         });
      }
   }

   public static pS fontSnapshot() {
      pT var0 = active;
      return var0 == null
         ? new pS(false, 0.0F, false, 0, 0, -1L)
         : new pS(
            var0.font.ready(),
            var0.font.alpha(class_156.method_658()),
            var0.loadingTextDrawn,
            var0.loadingTextFrames,
            var0.withheldFontFrames,
            var0.font.readyAt()
         );
   }

   private static boolean progress(class_332 context, class_310 client, int width, int height, float progress, float alpha, float fontAlpha) {
      if (alpha <= 0.01F) {
         return false;
      } else {
         float var7 = Float.isFinite(progress) ? class_3532.method_15363(progress, 0.0F, 1.0F) : 0.0F;
         int var8 = Math.max(80, Math.min(420, Math.round(width * 0.46F)));
         int var9 = (width - var8) / 2;
         int var10 = Math.round(height * 0.9F);
         context.method_25294(var9 - 1, var10 - 1, var9 + var8 + 1, var10 + 5, color(7817845, alpha * 0.7F));
         context.method_25294(var9, var10, var9 + var8, var10 + 4, color(1576739, alpha));
         int var11 = Math.round(var8 * var7);
         context.method_25296(var9, var10, var9 + var11, var10 + 4, color(11955424, alpha), color(16753362, alpha));
         if (alpha * fontAlpha > 0.02F && client.field_1772 != null && class_2477.method_10517().method_4678("bonfie.startup.loading")) {
            class_5250 var12 = class_2561.method_43471("bonfie.startup.loading");
            context.method_27534(client.field_1772, var12, width / 2, var10 + 10, color(13482967, alpha * fontAlpha));
            return true;
         } else {
            return false;
         }
      }
   }

   public static boolean isActive() {
      return active != null;
   }

   private pV() {
   }

   private static float smooth(float value) {
      float var1 = class_3532.method_15363(value, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static void reloadFailed(class_4071 owner) {
      if (active != null && active.owner == owner) {
         active.failed = true;
      }
   }

   private static void finish(pT session) {
      session.close();
      if (active == session) {
         active = null;
      }
   }

   private static boolean title(class_332 context, class_310 client, int width, int height, String key, String fallback, float alpha) {
      if (!(alpha <= 0.02F) && client.field_1772 != null) {
         class_5250 var7 = (class_2477.method_10517().method_4678(key) ? class_2561.method_43471(key) : class_2561.method_43470(fallback))
            .method_27661()
            .method_27692(class_124.field_1067);
         float var8 = Math.min(1.8F, width * 0.86F / Math.max(1, client.field_1772.method_27525(var7)));
         context.method_51448().method_22903();
         context.method_51448().method_46416(width / 2.0F, height * 0.76F + (1.0F - alpha) * 10.0F, 0.0F);
         context.method_51448().method_22905(var8, var8, 1.0F);

         for (int[] var12 : new int[][]{{-2, 0}, {2, 0}, {0, -2}, {0, 2}}) {
            context.method_27534(client.field_1772, var7, var12[0], var12[1], color(11951810, alpha * 0.18F));
         }

         context.method_27534(client.field_1772, var7, 0, 0, color(16769524, alpha));
         context.method_51448().method_22909();
         return true;
      } else {
         return false;
      }
   }

   public static boolean renderUnderlyingScreen(class_4071 owner) {
      pT var1 = active;
      return var1 == null
         || var1.owner != owner
         || var1.flow.frame().phase() == pE.OUTRO
         || var1.flow.frame().phase() == pE.DONE
         || var1.failed
         || var1.reload.method_18364().isCompletedExceptionally();
   }

   public static boolean allowNativeRemoval(class_4071 owner) {
      pT var1 = active;
      if (var1 == null) {
         return true;
      } else if (var1.owner == owner && var1.client.method_18506() == owner) {
         var1.nativeRemoval = true;
         return var1.flow.frame().phase() == pE.DONE;
      } else {
         return false;
      }
   }

   public static void observe(Consumer<pU> observer) {
      OBSERVERS.add(observer);
   }

   public static pP mouthSnapshot() {
      pT var0 = active;
      return var0 != null && var0.head != null ? var0.head.mouthSnapshot() : new pP(false, 0.0F, 0.0F, 0);
   }
}
