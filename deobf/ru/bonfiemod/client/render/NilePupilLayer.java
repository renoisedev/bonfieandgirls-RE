package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_1921;
import net.minecraft.class_2350;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class NilePupilLayer<T extends GeoAnimatable> extends GeoRenderLayer<T> {
   private static final class_2960 TEXTURE = new class_2960("bonfie", "dynamic/eyes_in_heat");
   private static class_1043 texture;
   private final Map<GeoBone, GeoCube[]> frames = new WeakHashMap<>();
   private final Map<GeoBone, GeoCube[]> whites = new WeakHashMap<>();
   private boolean active;

   public NilePupilLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void preRender(
      class_4587 poses, T girl, BakedGeoModel model, class_1921 renderType, class_4597 buffers, class_4588 buffer, float partialTick, int light, int overlay
   ) {
      this.active = supports(model);
      if (this.active) {
         texture();
         hideOriginal(model);
      }
   }

   static boolean supports(BakedGeoModel model) {
      return model.getBone("nile_Hair").isPresent()
         && model.getBone("pupil1").filter(b -> sourceCube(b) != null).isPresent()
         && model.getBone("pupil2").filter(b -> sourceCube(b) != null).isPresent();
   }

   static void hideOriginal(BakedGeoModel model) {
      for (String var4 : new String[]{"pupil1", "pupil2"}) {
         model.getBone(var4).ifPresent(bone -> bone.setHidden(true));
      }
   }

   public void renderForBone(
      class_4587 poses, T girl, GeoBone bone, class_1921 renderType, class_4597 buffers, class_4588 originalBuffer, float partialTick, int light, int overlay
   ) {
      boolean var10 = bone.getName().equals("Head");
      if (this.active && (var10 || bone.getName().equals("pupil1") || bone.getName().equals("pupil2"))) {
         float var11 = 0.56F;
         if (girl instanceof GirlEntity var12) {
            FaceAnimator var13 = FaceAnimator.of(var12);
            if (!var10 && GirlPupilLayer.hiddenByHeartMode(var12)
               || var12.method_5767()
               || var12.getFaceEmotion() == FaceEmotion.SLEEP
               || var12.isLyingInBed()
               || var13.blink() >= 0.985F) {
               return;
            }

            var11 = var13.pupilDilation();
         }

         GeoCube[] var22 = var10
            ? this.whites.computeIfAbsent(bone, NilePupilLayer::buildWhites)
            : this.frames.computeIfAbsent(bone, NilePupilLayer::buildFrames);
         if (var22 != null) {
            class_1921 var23 = this.getRenderer().getRenderType(girl, texture(), buffers, partialTick);
            if (var23 != null) {
               Color var14 = this.getRenderer().getRenderColor(girl, partialTick, light);
               poses.method_22903();

               try {
                  if (var10) {
                     poses.method_22904(0.0, 0.0, -3.75E-4);

                     for (GeoCube var18 : var22) {
                        this.draw(poses, var18, buffers.getBuffer(var23), light, overlay, var14, (T)girl, buffers, partialTick, false);
                     }
                  } else {
                     this.draw(
                        poses, var22[NileEyeAppearance.frame(var11)], buffers.getBuffer(var23), light, overlay, var14, (T)girl, buffers, partialTick, true
                     );
                  }
               } finally {
                  poses.method_22909();
                  buffers.getBuffer(renderType);
               }
            }
         }
      }
   }

   private void draw(
      class_4587 poses, GeoCube cube, class_4588 buffer, int light, int overlay, Color color, T girl, class_4597 buffers, float partialTick, boolean emissive
   ) {
      if (emissive && girl instanceof GirlEntity var11) {
         float var12 = EyeGlowRender.strength(var11, partialTick);
         if (var12 > 0.0F) {
            buffer = buffers.getBuffer(EyeSurface.layer(texture()));
            light = EyeSurface.light(light, var12);
         }
      }

      poses.method_22903();

      try {
         this.getRenderer()
            .renderCube(poses, cube, buffer, light, overlay, color.getRedFloat(), color.getGreenFloat(), color.getBlueFloat(), color.getAlphaFloat());
      } finally {
         poses.method_22909();
      }
   }

   private static GeoCube sourceCube(GeoBone bone) {
      for (GeoCube var2 : bone.getCubes()) {
         GeoQuad var3 = front(var2);
         if (var3 != null) {
            float var4 = Float.POSITIVE_INFINITY;
            float var5 = var4;
            float var6 = -var4;
            float var7 = -var4;

            for (GeoVertex var11 : var3.vertices()) {
               var4 = Math.min(var4, var11.position().x());
               var6 = Math.max(var6, var11.position().x());
               var5 = Math.min(var5, var11.position().y());
               var7 = Math.max(var7, var11.position().y());
            }

            float var12 = (var6 - var4) * 16.0F;
            float var13 = (var7 - var5) * 16.0F;
            if (var12 > 0.3F && var12 < 2.4F && var13 > 0.3F && var13 < 2.4F) {
               return var2;
            }
         }
      }

      return null;
   }

   private static GeoQuad front(GeoCube cube) {
      for (GeoQuad var4 : cube.quads()) {
         if (var4 != null && var4.direction() == class_2350.field_11043) {
            return var4;
         }
      }

      return null;
   }

   private static GeoCube[] buildFrames(GeoBone bone) {
      GeoCube var1 = sourceCube(bone);
      if (var1 == null) {
         return null;
      } else {
         GeoCube[] var2 = new GeoCube[32];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = retexture(var1, var3, false);
         }

         return var2;
      }
   }

   private static GeoCube[] buildWhites(GeoBone bone) {
      return bone.getCubes()
         .stream()
         .filter(c -> front(c) != null && Math.abs(span(front(c), 0) - 2.7F) < 0.05F && Math.abs(span(front(c), 1) - 2.0F) < 0.05F)
         .map(c -> retexture(c, 0, true))
         .toArray(GeoCube[]::new);
   }

   private static float span(GeoQuad quad, int axis) {
      float var2 = Float.POSITIVE_INFINITY;
      float var3 = Float.NEGATIVE_INFINITY;

      for (GeoVertex var7 : quad.vertices()) {
         float var8 = var7.position().get(axis);
         var2 = Math.min(var2, var8);
         var3 = Math.max(var3, var8);
      }

      return (var3 - var2) * 16.0F;
   }

   private static GeoCube retexture(GeoCube source, int frame, boolean white) {
      GeoQuad var3 = front(source);
      float var4 = Float.POSITIVE_INFINITY;
      float var5 = var4;
      float var6 = -var4;
      float var7 = -var4;

      for (GeoVertex var11 : var3.vertices()) {
         var4 = Math.min(var4, var11.position().x());
         var6 = Math.max(var6, var11.position().x());
         var5 = Math.min(var5, var11.position().y());
         var7 = Math.max(var7, var11.position().y());
      }

      GeoVertex[] var13 = new GeoVertex[var3.vertices().length];

      for (int var14 = 0; var14 < var13.length; var14++) {
         GeoVertex var16 = var3.vertices()[var14];
         float var17 = (var16.position().x() - var4) / (var6 - var4);
         float var12 = (var7 - var16.position().y()) / (var7 - var5);
         var13[var14] = var16.withUVs((var17 + (white ? 1.0F : 0.0F)) * 0.5F, (frame + var12) / 32.0F);
      }

      GeoQuad var15 = new GeoQuad(var13, var3.normal(), var3.direction());
      return new GeoCube(new GeoQuad[]{var15}, source.pivot(), source.rotation(), source.size(), source.inflate(), source.mirror());
   }

   private static class_2960 texture() {
      class_1060 var0 = class_310.method_1551().method_1531();
      if (texture != null && var0.method_4619(TEXTURE) == texture) {
         return TEXTURE;
      } else {
         byte var1 = 24;
         class_1011 var2 = new class_1011(var1 * 2, var1 * 32, true);

         for (int var3 = 0; var3 < 32; var3++) {
            for (int var4 = 0; var4 < var1; var4++) {
               for (int var5 = 0; var5 < var1; var5++) {
                  int var6 = NileEyeAppearance.argb(var3, var5, var4);
                  int var7 = var6 & -16711936 | var6 >>> 16 & 0xFF | (var6 & 0xFF) << 16;
                  var2.method_4305(var5, var3 * var1 + var4, var7);
                  int var8 = NileEyeAppearance.scleraArgb(var5, var4);
                  var2.method_4305(var5 + var1, var3 * var1 + var4, var8 & -16711936 | var8 >>> 16 & 0xFF | (var8 & 0xFF) << 16);
               }
            }
         }

         texture = new class_1043(var2);
         var0.method_4616(TEXTURE, texture);
         return TEXTURE;
      }
   }
}
