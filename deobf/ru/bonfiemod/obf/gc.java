package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_490;
import ru.bonfiemod.client.render.CompanionGirlRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public final class gc {
   private static int faceEntityId = -1;
   private static final int FACE_DURATION = 80;
   private static int faceTicks;
   private static boolean hackedActive;
   private static int applySoundCooldown;
   private static boolean winkStarted;

   private static void tick(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null) {
         if (faceTicks > 0) {
            faceTicks--;
         }

         if (applySoundCooldown > 0) {
            applySoundCooldown--;
         }

         boolean var1 = client.field_1724.method_6059(sS.HACKED);
         if (var1 && !hackedActive && applySoundCooldown == 0) {
            client.field_1724.method_5783(Hn.HACKED_APPLY, 1.25F, 0.96F);
         } else if (!var1 && hackedActive) {
            client.field_1724.method_5783(Hn.HACKED_END, 1.1F, 0.92F);
         }

         hackedActive = var1;
         if (client.field_1724.method_6059(sS.ENCHANTED) && client.field_1724.field_6012 % 18 == 0) {
            double var2 = client.field_1724.method_6051().method_43058() * Math.PI * 2.0;
            double var4 = 2.5 + client.field_1724.method_6051().method_43058() * 10.5;
            double var6 = client.field_1724.method_23317() + Math.cos(var2) * var4;
            double var8 = client.field_1724.method_23321() + Math.sin(var2) * var4;
            double var10 = client.field_1724.method_23318() + 0.4 + client.field_1724.method_6051().method_43058() * 2.2;
            client.field_1687.method_8406(EW.CONTACT_HEART, var6, var10, var8, 0.0, 0.015, 0.0);
         }
      } else {
         hackedActive = false;
         applySoundCooldown = 0;
      }
   }

   private static void render(class_332 context, float tickDelta) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && !var2.field_1690.field_1842) {
         int var3 = context.method_51421();
         int var4 = context.method_51443();
         if (var2.field_1724.method_6059(sS.ENCHANTED)) {
            context.method_25294(0, 0, var3, var4, 620077510);
         }

         if (var2.field_1724.method_6059(sS.HACKED)) {
            context.method_25294(0, 0, var3, var4, 1544037401);
         }

         if (faceTicks > 0) {
            renderFace(context, var3, var4, tickDelta);
         }
      }
   }

   private static void renderHead(class_332 context, GirlEntity girl, int x, int y, int scale, float opacity) {
      class_310 var6 = class_310.method_1551();
      if (var6.method_1561().method_3953(girl) instanceof GeoEntityRenderer var7) {
         GeoModel var18 = var7.getGeoModel();
         if (CompanionGirlRenderer.hasModel(var18, girl)) {
            BakedGeoModel var9 = var18.getBakedModel(var18.getModelResource(girl));
            ArrayList var10 = new ArrayList();

            for (GeoBone var12 : var9.topLevelBones()) {
               keepOnlyHead(var12, false, var10);
            }

            try {
               RenderSystem.enableBlend();
               RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, opacity);
               class_490.method_2486(context, x, y, scale, 0.0F, 0.0F, girl);
            } finally {
               for (gb var15 : var10) {
                  var15.bone.setHidden(var15.hidden);
                  var15.bone.setChildrenHidden(var15.childrenHidden);
               }

               RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }
   }

   private gc() {
   }

   private static void keepOnlyHead(GeoBone bone, boolean withinHead, List<gb> visibility) {
      boolean var3 = withinHead || "Head".equalsIgnoreCase(bone.getName());
      visibility.add(new gb(bone, bone.isHidden(), bone.isHidingChildren()));
      bone.setHidden(!var3);
      bone.setChildrenHidden(false);

      for (GeoBone var5 : bone.getChildBones()) {
         keepOnlyHead(var5, var3, visibility);
      }
   }

   public static void showHackedFace(int girlEntityId) {
      faceEntityId = girlEntityId;
      winkStarted = false;
      faceTicks = 80;
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null) {
         var1.field_1724.method_5783(Hn.HACKED_APPLY, 1.25F, 0.96F);
      }

      applySoundCooldown = 8;
   }

   public static void register() {
      HudRenderCallback.EVENT.register(gc::render);
      ClientTickEvents.END_CLIENT_TICK.register(gc::tick);
   }

   private static void renderFace(class_332 context, int width, int height, float tickDelta) {
      class_310 var4 = class_310.method_1551();
      if (var4.field_1687 != null) {
         if (var4.field_1687.method_8469(faceEntityId) instanceof GirlEntity var6) {
            if (!winkStarted) {
               var6.triggerWinkFace(80);
               winkStarted = true;
            }

            float var7 = 1.0F - Math.max(0.0F, faceTicks - tickDelta) / 80.0F;
            float var8 = var7 * var7 * (3.0F - 2.0F * var7);
            int var9 = Math.max(95, Math.min((int)(width * 0.2F), (int)(height * 0.34F)));
            int var10 = var9 * 2;
            int var11 = Math.round(-var10 + (height + var10) * var8);
            float var12 = 0.58F + 0.14F * (float)Math.sin(var7 * Math.PI);
            renderHead(context, var6, width / 2, var11 + var9 * 2, var9, var12);
         }
      }
   }
}
