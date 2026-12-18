package ru.bonfiemod.client.render;

import java.util.Set;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.zV;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class GirlPupilLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   static final String PREFIX = "pupil_dilation_";
   static final Set<String> FIXED_IRIS = Set.of("miko", "nile", "celestia", "siera");

   public GirlPupilLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public static String spriteName(int frame, int side) {
      return "pupil_dilation_" + frame + "_" + side;
   }

   public static void hideSpriteBones(BakedGeoModel model) {
      for (int var1 = 0; var1 < 8; var1++) {
         for (int var2 = 1; var2 <= 2; var2++) {
            model.getBone(spriteName(var1, var2)).ifPresent(bone -> bone.setHidden(true));
         }
      }
   }

   public static void applyCanonical(BakedGeoModel model) {
      hideSpriteBones(model);

      for (String var4 : new String[]{"pupil1", "pupil2"}) {
         model.getBone(var4).ifPresent(bone -> {
            bone.setHidden(false);
            bone.setPosX(0.0F);
            bone.setPosY(0.0F);
            bone.setPosZ(0.0F);
            bone.setRotX(0.0F);
            bone.setRotY(0.0F);
            bone.setRotZ(0.0F);
            bone.setScaleX(1.0F);
            bone.setScaleY(1.0F);
            bone.setScaleZ(1.0F);
         });
      }
   }

   public static boolean hasSprites(BakedGeoModel model) {
      for (int var1 = 0; var1 < 8; var1++) {
         for (int var2 = 1; var2 <= 2; var2++) {
            if (model.getBone(spriteName(var1, var2)).isEmpty()) {
               return false;
            }
         }
      }

      return true;
   }

   static boolean hiddenByHeartMode(GirlEntity girl) {
      return !GirlHearts.starsShowing(girl) && girl.hasGlowingHearts() && !"marie".equals(girl.girlAssetId());
   }

   public void preRender(
      class_4587 poses, T girl, BakedGeoModel model, class_1921 layer, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      hideSpriteBones(model);
   }

   public static void apply(GirlEntity girl, BakedGeoModel model) {
      hideSpriteBones(model);
      if (!FIXED_IRIS.contains(girl.girlAssetId()) && hasSprites(model)) {
         for (String var5 : new String[]{"pupil1", "pupil2"}) {
            model.getBone(var5).ifPresent(bone -> bone.setHidden(true));
         }

         FaceAnimator var6 = FaceAnimator.of(girl);
         if (!hiddenByHeartMode(girl)) {
            int var7 = Math.max(0, Math.min(7, var6.pupilFrame()));
            GirlPupilLayer.PupilPose var8 = pose(girl, var6);

            for (int var9 = 1; var9 <= 2; var9++) {
               model.getBone(spriteName(var7, var9)).ifPresent(bone -> {
                  bone.setHidden(false);
                  bone.setChildrenHidden(false);
                  bone.setPosX(var8.x());
                  bone.setPosY(var8.y());
                  bone.setPosZ(0.0F);
                  bone.setRotX(0.0F);
                  bone.setRotY(0.0F);
                  bone.setRotZ(0.0F);
                  bone.setScaleX(var8.scaleX());
                  bone.setScaleY(var8.scaleY());
                  bone.setScaleZ(1.0F);
               });
            }
         }
      }
   }

   public static GirlPupilLayer.PupilPose pose(GirlEntity girl, FaceAnimator face) {
      if (FIXED_IRIS.contains(girl.girlAssetId())) {
         return new GirlPupilLayer.PupilPose(0.0F, 0.0F, 1.0F, 1.0F);
      } else {
         boolean var2 = "rubie".equals(girl.girlAssetId());
         float var3 = zV.visualScale(Math.round(face.pupilDilation() * 100.0F), var2 ? 0.25F : 0.4F);
         return new GirlPupilLayer.PupilPose(face.pupilX(), var2 ? 0.0F : face.pupilY(), var3, var2 ? Math.min(1.0F, var3) : var3);
      }
   }

   public static class PupilPose {
      public final float x;
      public final float y;
      public final float scaleX;
      public final float scaleY;
      public PupilPose(float x, float y, float scaleX, float scaleY) { this.x = x; this.y = y; this.scaleX = scaleX; this.scaleY = scaleY; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float scaleX() { return this.scaleX; }
      public float scaleY() { return this.scaleY; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof PupilPose)) return false; PupilPose o = (PupilPose) other; return x == o.x && y == o.y && scaleX == o.scaleX && scaleY == o.scaleY; }
      @Override public int hashCode() { return java.util.Objects.hash(x, y, scaleX, scaleY); }
      @Override public String toString() { return "PupilPose[" + "x=" + x + ", " + "y=" + y + ", " + "scaleX=" + scaleX + ", " + "scaleY=" + scaleY + "]"; }

   }
}
