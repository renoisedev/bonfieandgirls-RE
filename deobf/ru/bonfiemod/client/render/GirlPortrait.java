package ru.bonfiemod.client.render;

import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_490;
import net.minecraft.class_897;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.model.GeoModel;

public final class GirlPortrait {
   private static int depth;
   private static HeadPortraitFrame headFrame;

   private GirlPortrait() {
   }

   public static boolean active() {
      return depth > 0;
   }

   public static boolean canFrameHead(GirlEntity girl) {
      class_897 var1 = class_310.method_1551().method_1561().method_3953(girl);
      if (!(var1 instanceof GirlEntityRenderer)) {
         return false;
      } else {
         GeoModel var2 = ((GirlEntityRenderer)var1).getGeoModel();
         BakedGeoModel var3 = (BakedGeoModel)GeckoLibCache.getBakedModels().get(var2.getModelResource(girl));
         return var3 != null && var3.getBone("Head").isPresent();
      }
   }

   public static void drawHead(class_332 context, int x, int y, int size, int scale, GirlEntity girl, GirlPortrait.Camera camera) {
      HeadPortraitFrame var7 = headFrame;
      HeadPortraitFrame var8 = new HeadPortraitFrame(context, x, y, size, girl, camera);
      headFrame = var8;

      try {
         draw(context, x + size / 2, y + size + Math.round(scale * 2.09F), scale, girl);
      } finally {
         var8.restore();
         headFrame = var7;
      }
   }

   public static void drawBust(class_332 context, int x, int y, int size, int scale, GirlEntity girl, GirlPortrait.Camera camera) {
      HeadPortraitFrame var7 = headFrame;
      int var8 = Math.max(3, Math.round(size / 10.0F));
      HeadPortraitFrame var9 = new HeadPortraitFrame(context, x, y, size, girl, camera, var8);
      headFrame = var9;

      try {
         draw(context, x + size / 2, y + size + Math.round(scale * 2.09F), scale, girl);
      } finally {
         var9.restore();
         headFrame = var7;
      }
   }

   static Matrix4f fitHead(class_4587 poses, BakedGeoModel model, GirlEntity girl) {
      return headFrame == null ? null : headFrame.apply(poses, model, girl);
   }

   public static void draw(class_332 context, int x, int y, int scale, class_1309 girl) {
      if (dl.enabled(dk.PREVIEWS)) {
         depth++;

         try {
            int var5 = girl instanceof GirlEntity var6 ? Math.round(scale / var6.modelScale()) : scale;
            class_490.method_2486(context, x, y, var5, 0.0F, 0.0F, girl);
         } finally {
            depth--;
         }
      }
   }

   public static void drawRotating(class_332 context, int x, int y, int scale, class_1309 girl, float yawRad) {
      if (dl.enabled(dk.PREVIEWS)) {
         depth++;

         try {
            int var6 = girl instanceof GirlEntity var7 ? Math.round(scale / var7.modelScale()) : scale;
            girl.field_6283 = 180.0F;
            girl.field_6220 = 180.0F;
            girl.method_36456(180.0F);
            girl.field_5982 = 180.0F;
            girl.method_36457(0.0F);
            girl.field_6004 = 0.0F;
            girl.field_6241 = 180.0F;
            girl.field_6259 = 180.0F;
            Quaternionf var11 = new Quaternionf().rotateZ((float) Math.PI).mul(new Quaternionf().rotateX(-0.12F)).mul(new Quaternionf().rotateY(yawRad));
            class_490.method_48472(context, x, y, var6, var11, null, girl);
         } finally {
            depth--;
         }
      }
   }

   public static final class Camera {
      private float zoom = Float.NaN;
      private long lastFrame;
      private long growSince;
      private Object model;

      float fit(float desired, Object currentModel) {
         long var3 = System.nanoTime();
         float var5 = this.lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1.0E9F);
         this.lastFrame = var3;
         if (this.model != currentModel || !Float.isFinite(this.zoom)) {
            this.model = currentModel;
            this.zoom = desired;
         }

         if (desired < this.zoom) {
            this.zoom = desired;
            this.growSince = 0L;
         } else if (desired > this.zoom * 1.08F) {
            if (this.growSince == 0L) {
               this.growSince = var3;
            }

            if (var3 - this.growSince >= 1000000000L) {
               this.zoom = this.zoom + (desired - this.zoom) * (1.0F - (float)Math.exp(-var5 * 5.0F));
            }
         } else {
            this.growSince = 0L;
         }

         return this.zoom;
      }
   }
}
