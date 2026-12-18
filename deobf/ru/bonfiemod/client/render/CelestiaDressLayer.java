package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class CelestiaDressLayer<T extends GeoAnimatable> extends GeoRenderLayer<T> {
   private static final String[] TOP = new String[]{"celestia_Front_dress", "celestia_Back_dress"};
   private static final String[] LOW = new String[]{"celestia_lower_kneeleveldress", "celestia_Longlowerpart"};
   private static final float CAP_DEG = 80.0F;
   private static final float CAP = (float)Math.toRadians(80.0);
   private static final float SHIN_FREE = 8.0F;
   private static final float SHIN_GAIN = 11.714286F;
   private static final float BACK_FOLD = 0.5F;
   private static final float RIGHT_ANGLE = (float)Math.toRadians(90.0);
   private static final float CRAWL_ALL0 = 30.0F;
   private static final float CRAWL_ALL_SPAN = 40.0F;
   private static final float CRAWL_KNEE0 = 40.0F;
   private static final float CRAWL_KNEE_SPAN = 50.0F;
   private static final float CRAWL_THIGH0 = 20.0F;
   private static final float CRAWL_THIGH_SPAN = 20.0F;
   private static final float CRAWL_TOP = (float)Math.toRadians(40.0);
   private static final float CRAWL_LOW = (float)Math.toRadians(75.0);

   public CelestiaDressLayer(GeoRenderer<T> renderer) {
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
      if (!model.getBone(TOP[0]).isEmpty()) {
         float var10 = (offset(model, "LeftLeg") + offset(model, "RightLeg")) / 2.0F;
         float var11 = (offset(model, "r_lowerleg2") + offset(model, "r_lowerleg3")) / 2.0F;
         float var12 = Math.max(0.0F, var10 - offset(model, "Body"));
         float var13 = Math.min(0.0F, var11);
         float var14 = offset(model, "ALL") + offset(model, "Body");
         if (var14 + var12 > CAP) {
            var12 = CAP - var14;
            float var15 = offset(model, "ALL") + var10 + var11;
            var13 = lowerWorld(var15) - CAP;
         }

         float var23 = var12;
         float var16 = var13 - 0.5F * Math.max(0.0F, -var13 - RIGHT_ANGLE);
         float var17 = -((float)Math.toDegrees(offset(model, "ALL")));
         float var18 = -((float)Math.toDegrees(var11));
         float var19 = Math.abs((float)Math.toDegrees(offset(model, "ALL") + var10));
         float var20 = smooth((var17 - 30.0F) / 40.0F) * smooth((var18 - 40.0F) / 50.0F) * smooth(1.0F - (var19 - 20.0F) / 20.0F);
         float var21 = var12 + (-CRAWL_TOP - var14 - var12) * var20;
         float var22 = var13 + (-CRAWL_LOW - var13) * var20;
         model.getBone(TOP[0]).ifPresent(b -> b.setRotX(b.getInitialSnapshot().getRotX() + var21));
         model.getBone(TOP[1]).ifPresent(b -> b.setRotX(b.getInitialSnapshot().getRotX() + var23));
         model.getBone(LOW[0]).ifPresent(b -> b.setRotX(b.getInitialSnapshot().getRotX() + var22));
         model.getBone(LOW[1]).ifPresent(b -> b.setRotX(b.getInitialSnapshot().getRotX() + var16));
      }
   }

   private static float lowerWorld(float shin) {
      float var1 = (float)Math.toDegrees(shin);
      float var2 = Math.abs(var1);
      float var3 = var2 <= 8.0F ? var2 : Math.min(90.0F, 8.0F + 11.714286F * (var2 - 8.0F));
      return (float)Math.toRadians(var3);
   }

   private static float smooth(float u) {
      u = Math.max(0.0F, Math.min(1.0F, u));
      return u * u * (3.0F - 2.0F * u);
   }

   private static float offset(BakedGeoModel model, String name) {
      GeoBone var2 = (GeoBone)model.getBone(name).orElse(null);
      return var2 == null ? 0.0F : var2.getRotX() - var2.getInitialSnapshot().getRotX();
   }
}
