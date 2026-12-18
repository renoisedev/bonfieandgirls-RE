package ru.bonfiemod.obf;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_156;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

final class qL {
   BakedGeoModel fittedModel;
   final qx headTouch = new qx();
   float floor;
   final qR touchPose;
   final Map<GeoBone, Float> eyeAlphas;
   List<GeoBone> bones;
   final long beganAt;
   boolean eyeMaterial;
   List<GeoBone> props;
   final qt girl;
   Object appliedModels;
   float scale;
   final int index;
   final float[] place;
   final qr facePlates = new qr();
   float soulAlpha;
   final qn face;
   String applied = "";
   final GeoObjectRenderer<qt> renderer;

   qL(int index, String girlId) {
      this.bones = List.of();
      this.props = List.of();
      this.eyeAlphas = new IdentityHashMap<>();
      this.scale = 1.0F;
      this.beganAt = class_156.method_658();
      this.soulAlpha = 1.0F;
      this.index = indexx;
      this.place = qO.PLACES[indexx];
      this.girl = new qt(girlId);
      this.face = new qn(girlId, 7919L * (indexx + 1) + System.nanoTime() / 1000L);
      this.touchPose = new qR(girlId);
      this.renderer = new qK(this, this.girl.model);
   }
}
