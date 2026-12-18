package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_1113.class_1114;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class ElizaReactorLayer<T extends GeoAnimatable> extends GeoRenderLayer<T> {
   static final String ROTOR = "eliza_rotor";
   private static final float TURNS_PER_SECOND = 0.75F;
   static final double HUM_RANGE = 6.0;
   private static final float HUM_VOLUME = 0.12F;
   private static final double REACTOR_Y = 1.625;
   private static final double REACTOR_FORWARD = 0.12;
   private static final Map<Integer, ElizaReactorLayer.Hum> HUMS = new HashMap<>();
   private static final Map<Integer, Integer> SMOKED_AT = new HashMap<>();

   public ElizaReactorLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 poses,
      T animatable,
      BakedGeoModel model,
      class_1921 renderType,
      class_4597 buffers,
      class_4588 buffer,
      float partialTick,
      int light,
      int overlay
   ) {
      GeoBone var10 = (GeoBone)model.getBone("eliza_rotor").orElse(null);
      if (var10 != null) {
         if (animatable instanceof GirlEntity var11) {
            boolean var12 = !var11.isPoweredOff();
            float var13 = var12 ? (var11.field_6012 + PartialTick.now()) / 20.0F + var11.method_5628() * 0.37F : 0.0F;
            float var14 = var13 * 0.75F % 1.0F * (float) (Math.PI * 2);
            var10.setRotZ(var10.getInitialSnapshot().getRotZ() + var14);
            if (var12) {
               tickEffects(var11);
            }
         } else {
            var10.setRotZ(var10.getInitialSnapshot().getRotZ());
         }
      }
   }

   private static void tickEffects(GirlEntity girl) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var1.field_1687 != null) {
         int var2 = girl.method_5628();
         Integer var3 = SMOKED_AT.put(var2, girl.field_6012);
         if (var3 == null || var3 != girl.field_6012) {
            boolean var4 = var1.field_1724.method_5858(girl) < 54.0;
            ElizaReactorLayer.Hum var5 = HUMS.get(var2);
            if (var4 && (var5 == null || var5.method_4793())) {
               var5 = new ElizaReactorLayer.Hum(girl);
               HUMS.put(var2, var5);
               var1.method_1483().method_4873(var5);
            }

            if (girl.method_6051().method_43048(70) == 0) {
               double var6 = Math.toRadians(girl.field_6283);
               double var8 = -Math.sin(var6) * 0.12;
               double var10 = Math.cos(var6) * 0.12;
               double var12 = 1.625 * girl.method_17682() / 2.8;
               var1.field_1687
                  .method_8406(
                     EW.REACTOR_SMOKE, girl.method_23317() + var8, girl.method_23318() + var12, girl.method_23321() + var10, var8 * 0.05, 0.01, var10 * 0.05
                  );
            }

            if (HUMS.size() > 32) {
               HUMS.values().removeIf(class_1101::method_4793);
            }

            if (SMOKED_AT.size() > 64) {
               SMOKED_AT.clear();
            }
         }
      }
   }

   private static final class Hum extends class_1101 {
      private final GirlEntity girl;
      private int lastAge;
      private int stale;

      Hum(GirlEntity girl) {
         super(class_3417.field_15045, class_3419.field_15254, class_1113.method_43221());
         this.girl = girlx;
         this.field_5446 = true;
         this.field_5451 = 0;
         this.field_5441 = 1.5F;
         this.field_5440 = class_1114.field_5478;
         this.follow();
      }

      public void method_16896() {
         if (!this.girl.method_31481() && !this.girl.isPoweredOff()) {
            if (this.girl.field_6012 == this.lastAge && ++this.stale > 40) {
               this.method_24876();
            } else {
               if (this.girl.field_6012 != this.lastAge) {
                  this.stale = 0;
               }

               this.lastAge = this.girl.field_6012;
               this.follow();
            }
         } else {
            this.method_24876();
         }
      }

      private void follow() {
         this.field_5439 = this.girl.method_23317();
         this.field_5450 = this.girl.method_23318() + 1.6;
         this.field_5449 = this.girl.method_23321();
         class_310 var1 = class_310.method_1551();
         double var2 = var1.field_1724 == null ? 6.0 : Math.sqrt(var1.field_1724.method_5858(this.girl));
         float var4 = (float)class_3532.method_15350(1.0 - var2 / 6.0, 0.0, 1.0);
         this.field_5442 = 0.12F * var4 * var4;
         if (var2 > 9.0) {
            this.method_24876();
         }
      }
   }
}
