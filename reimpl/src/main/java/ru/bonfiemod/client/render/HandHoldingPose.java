package ru.bonfiemod.client.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.eC;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.en;
import ru.bonfiemod.obf.om;
import ru.bonfiemod.obf.on;
import ru.bonfiemod.obf.tP;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class HandHoldingPose {
   static final JsonObject DATA = load();
   static final Map<GirlEntity, HandHoldingPose.Blend> BLENDS = new WeakHashMap<>();
   static final Map<GirlEntity, class_243> PALMS = new WeakHashMap<>();
   static final Map<GirlEntity, float[]> SWINGS = new WeakHashMap<>();
   static final float[] SWING_FALLBACK = new float[]{-0.1423F, -0.0188F, 0.1352F, 0.0475F, 12.0F};
   final Map<GeoBone, HandHoldingPose.Pose> saved = new IdentityHashMap<>();
   static final JsonObject STROKE = loadStroke();
   static final String[] STROKE_BONES = new String[]{"RightArm", "bone4", "bone5"};
   static final float STROKE_TICKS = 140.0F;
   static final float REACH = 26.0F;
   static final JsonObject MOMENTS = loadMoments();
   static final float MOMENT_REACH = 18.0F;

   public static class_243 palm(GirlEntity girl) {
      return PALMS.get(girl);
   }

   public static float[] swingOffset(GirlEntity girl, float degrees) {
      float[] var2 = SWINGS.getOrDefault(girl, SWING_FALLBACK);
      float var3 = degrees / var2[4];
      return var3 >= 0.0F ? new float[]{var2[2] * var3, var2[3] * var3} : new float[]{-var2[0] * var3, -var2[1] * var3};
   }

   static JsonObject load() {
      try {
         JsonObject var1;
         try (InputStreamReader var0 = new InputStreamReader(
               ((class_3298)class_310.method_1551()
                     .method_1478()
                     .method_14486(new class_2960("bonfie", "hand_holding_poses.json"))
                     .orElseThrow(() -> new IllegalStateException("Отсутствуют рассчитанные позы прогулки за руку")))
                  .method_14482(),
               StandardCharsets.UTF_8
            )) {
            var1 = JsonParser.parseReader(var0).getAsJsonObject();
         }

         return var1;
      } catch (IOException var5) {
         throw new IllegalStateException("Не удалось прочитать позы прогулки", var5);
      }
   }

   public void restore() {
      this.saved.forEach((bone, pose) -> pose.restore(bone));
      this.saved.clear();
   }

   static JsonObject loadStroke() {
      try {
         JsonObject var1;
         try (InputStreamReader var0 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "lap_stroke.json")).orElseThrow()).method_14482(),
               StandardCharsets.UTF_8
            )) {
            var1 = JsonParser.parseReader(var0).getAsJsonObject();
         }

         return var1;
      } catch (Exception var5) {
         return new JsonObject();
      }
   }

   void applyStroke(GirlEntity girl, BakedGeoModel model, float delta) {
      if (girl.getLapPhase() == 4 && girl.getLapStroke() >= 0 && girl.getLapKind() == 0) {
         float var4 = (int)girl.method_37908().method_8510() - girl.getLapStroke() + delta;
         if (!(var4 < 0.0F) && !(var4 > 140.0F)) {
            JsonObject var5 = STROKE.has(girl.rigId()) ? STROKE.getAsJsonObject(girl.rigId()) : STROKE.getAsJsonObject("bonfie");
            if (var5 != null) {
               JsonArray var6 = var5.getAsJsonArray("A");
               JsonArray var7 = var5.getAsJsonArray("M");
               JsonArray var8 = var5.getAsJsonArray("B");
               float var9 = var4 < 26.0F ? smooth(var4 / 26.0F) : (var4 > 114.0F ? smooth((140.0F - var4) / 26.0F) : 1.0F);
               float var10 = !(var4 <= 26.0F) && !(var4 >= 114.0F)
                  ? 0.5F - 0.5F * class_3532.method_15362((float)((Math.PI * 2) * (var4 - 26.0F) / 44.0))
                  : 0.0F;
               float var11 = (1.0F - var10) * (1.0F - var10);
               float var12 = var10 * var10;
               float var13 = 2.0F * var10 * (1.0F - var10);

               for (int var14 = 0; var14 < STROKE_BONES.length; var14++) {
                  float[] var15 = new float[3];

                  for (int var16 = 0; var16 < 3; var16++) {
                     float var17 = var6.get(var14 * 3 + var16).getAsFloat();
                     float var18 = var7.get(var14 * 3 + var16).getAsFloat();
                     float var19 = var8.get(var14 * 3 + var16).getAsFloat();
                     var15[var16] = var11 * var17 + var13 * (2.0F * var18 - (var17 + var19) / 2.0F) + var12 * var19;
                  }

                  this.rotate(model, STROKE_BONES[var14], var15[0], var15[1], var15[2], var9);
               }
            }
         }
      }
   }

   static JsonObject loadMoments() {
      try {
         JsonObject var1;
         try (InputStreamReader var0 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "lap_moments.json")).orElseThrow()).method_14482(),
               StandardCharsets.UTF_8
            )) {
            var1 = JsonParser.parseReader(var0).getAsJsonObject();
         }

         return var1;
      } catch (Exception var5) {
         return new JsonObject();
      }
   }

   void applyMoment(GirlEntity girl, BakedGeoModel model, float delta) {
      byte var4 = tP.moment(girl, delta);
      if (var4 != 0 && girl.getLapKind() == 0) {
         JsonObject var5 = MOMENTS.has(girl.rigId()) ? MOMENTS.getAsJsonObject(girl.rigId()) : MOMENTS.getAsJsonObject("bonfie");
         if (var5 != null) {
            JsonObject var6 = var5.getAsJsonObject(var4 == 1 ? "hug" : "nuzzle");
            if (var6 != null) {
               float var7 = tP.momentTicks(var4);
               float var8 = (int)girl.method_37908().method_8510() - girl.getLapMomentStart() + delta;
               float var9 = var8 < 18.0F ? smooth(var8 / 18.0F) : (var8 > var7 - 18.0F ? smooth((var7 - var8) / 18.0F) : 1.0F);
               float var10 = (float)((Math.PI * 2) * var8 / 32.0);
               float var11 = var6.has("rub") ? var6.get("rub").getAsFloat() : 0.0F;

               for (Entry<java.lang.String, com.google.gson.JsonElement> var13 : var6.entrySet()) {
                  if (((JsonElement)var13.getValue()).isJsonArray()) {
                     JsonArray var14 = ((JsonElement)var13.getValue()).getAsJsonArray();
                     boolean var15 = "Head".equals(var13.getKey());
                     float var16 = var14.get(0).getAsFloat() + (var15 ? 0.4F * var11 * class_3532.method_15374(var10 + 1.2F) : 0.0F);
                     float var17 = var14.get(2).getAsFloat() + (var15 ? var11 * class_3532.method_15374(var10) : 0.0F);
                     this.rotate(model, (String)var13.getKey(), var16, var14.get(1).getAsFloat(), var17, var9);
                  }
               }
            }
         }
      }
   }

   void applyPattyCake(GirlEntity girl, BakedGeoModel model, float delta) {
      om var4 = on.compute(girl, delta);
      if (var4 != null) {
         for (Entry<java.lang.String, float[]> var6 : var4.bones().entrySet()) {
            float[] var7 = (float[])var6.getValue();
            this.rotate(model, (String)var6.getKey(), var7[0], var7[1], var7[2], var4.weight());
         }
      }
   }

   void applyDance(GirlEntity girl, BakedGeoModel model, float delta) {
      en var4 = dX.girlPose(girl);
      if (var4 == null) {
         var4 = ei.girlPose(girl, delta);
      }

      if (var4 == null) {
         var4 = eC.compute(girl, delta);
      }

      if (var4 != null) {
         float var5 = var4.weight();

         for (Entry<java.lang.String, float[][]> var7 : var4.bones().entrySet()) {
            float[][] var8 = (float[][])var7.getValue();
            model.getBone((String)var7.getKey()).ifPresent(bone -> {
               this.saved.putIfAbsent(bone, HandHoldingPose.Pose.of(bone));
               BoneSnapshot var4x = bone.getInitialSnapshot();
               if (var8[0] != null) {
                  bone.setRotX(class_3532.method_16439(var5, bone.getRotX(), var4x.getRotX() - (float)Math.toRadians(var8[0][0])));
                  bone.setRotY(class_3532.method_16439(var5, bone.getRotY(), var4x.getRotY() - (float)Math.toRadians(var8[0][1])));
                  bone.setRotZ(class_3532.method_16439(var5, bone.getRotZ(), var4x.getRotZ() + (float)Math.toRadians(var8[0][2])));
               }

               if (var8[1] != null) {
                  bone.setPosX(class_3532.method_16439(var5, bone.getPosX(), var4x.getOffsetX() + var8[1][0]));
                  bone.setPosY(class_3532.method_16439(var5, bone.getPosY(), var4x.getOffsetY() + var8[1][1]));
                  bone.setPosZ(class_3532.method_16439(var5, bone.getPosZ(), var4x.getOffsetZ() + var8[1][2]));
               }

               if (var8[2] != null) {
                  bone.setScaleX(class_3532.method_16439(var5, bone.getScaleX(), var8[2][0]));
                  bone.setScaleY(class_3532.method_16439(var5, bone.getScaleY(), var8[2][1]));
                  bone.setScaleZ(class_3532.method_16439(var5, bone.getScaleZ(), var8[2][2]));
               }
            });
         }
      }
   }

   static float smooth(float u) {
      u = class_3532.method_15363(u, 0.0F, 1.0F);
      return u * u * (3.0F - 2.0F * u);
   }

   public void apply(GirlEntity girl, BakedGeoModel model, class_2960 resource, float delta) {
      this.applyStroke(girl, model, delta);
      this.applyMoment(girl, model, delta);
      this.applyPattyCake(girl, model, delta);
      this.applyDance(girl, model, delta);
      HandHoldingPose.Blend var5 = BLENDS.computeIfAbsent(girl, unused -> new HandHoldingPose.Blend());
      float var6 = girl.field_6012 + delta;
      float var7 = Float.isNaN(var5.time) ? 1.0F : class_3532.method_15363(var6 - var5.time, 0.0F, 4.0F);
      var5.time = var6;
      if (!girl.isHandInHand() && girl.getHandIntroTicks() > 0) {
         var5.value = HandHoldingPlayerArm.reach(girl, delta);
      } else {
         var5.value = class_3532.method_15348(var5.value, girl.isHandInHand() ? 1.0F : 0.0F, var7 / 6.0F);
      }

      if (girl.getHandHolderId() >= 0) {
         var5.playerId = girl.getHandHolderId();
      }

      if (!(var5.value <= 0.0F) && girl.method_37908().method_8469(var5.playerId) instanceof class_1657 var8) {
         String var17 = resource.method_12832().replace("geo/", "").replace(".geo.json", "");
         JsonObject var10 = DATA.has(var17) ? DATA.getAsJsonObject(var17) : DATA.getAsJsonObject(girl.girlAssetId());
         if (var10 != null) {
            JsonArray var11 = var10.getAsJsonArray("palm");
            PALMS.put(girl, new class_243(var11.get(0).getAsDouble(), var11.get(1).getAsDouble(), -var11.get(2).getAsDouble()));
            if (var10.has("swing")) {
               JsonObject var12 = var10.getAsJsonObject("swing");
               JsonArray var13 = var12.getAsJsonArray("back");
               JsonArray var14 = var12.getAsJsonArray("forward");
               SWINGS.put(
                  girl,
                  new float[]{
                     var13.get(0).getAsFloat(),
                     var13.get(1).getAsFloat(),
                     var14.get(0).getAsFloat(),
                     var14.get(1).getAsFloat(),
                     var12.get("degrees").getAsFloat()
                  }
               );
            }

            float var18 = var5.value;
            JsonArray var19 = var10.getAsJsonArray("angles");
            String[] var20 = new String[]{"LeftArm", "bone18", "bone19"};
            float var15 = HandHoldingVisual.swing(girl, delta);

            for (int var16 = 0; var16 < var20.length; var16++) {
               this.rotate(
                  model,
                  var20[var16],
                  var19.get(var16 * 3).getAsFloat(),
                  var19.get(var16 * 3 + 1).getAsFloat() + (var16 == 0 ? var15 : 0.0F),
                  var19.get(var16 * 3 + 2).getAsFloat(),
                  var18
               );
            }
         }
      }
   }

   void rotate(BakedGeoModel model, String name, float x, float y, float z, float blend) {
      model.getBone(name).ifPresent(bone -> {
         this.saved.putIfAbsent(bone, HandHoldingPose.Pose.of(bone));
         BoneSnapshot var6 = bone.getInitialSnapshot();
         bone.setRotX(class_3532.method_16439(blend, bone.getRotX(), var6.getRotX() - (float)Math.toRadians(x)));
         bone.setRotY(class_3532.method_16439(blend, bone.getRotY(), var6.getRotY() - (float)Math.toRadians(y)));
         bone.setRotZ(class_3532.method_16439(blend, bone.getRotZ(), var6.getRotZ() + (float)Math.toRadians(z)));
         bone.setPosX(class_3532.method_16439(blend, bone.getPosX(), var6.getOffsetX()));
         bone.setPosY(class_3532.method_16439(blend, bone.getPosY(), var6.getOffsetY()));
         bone.setPosZ(class_3532.method_16439(blend, bone.getPosZ(), var6.getOffsetZ()));
      });
   }

   static final class Blend {
      float time = Float.NaN;
      float value;
      int playerId = -1;
   }

   static class Pose {
      public final float x;
      public final float y;
      public final float z;
      public final float px;
      public final float py;
      public final float pz;
      public final float sx;
      public final float sy;
      public final float sz;
      public Pose(float x, float y, float z, float px, float py, float pz, float sx, float sy, float sz) { this.x = x; this.y = y; this.z = z; this.px = px; this.py = py; this.pz = pz; this.sx = sx; this.sy = sy; this.sz = sz; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float z() { return this.z; }
      public float px() { return this.px; }
      public float py() { return this.py; }
      public float pz() { return this.pz; }
      public float sx() { return this.sx; }
      public float sy() { return this.sy; }
      public float sz() { return this.sz; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Pose)) return false; Pose o = (Pose) other; return x == o.x && y == o.y && z == o.z && px == o.px && py == o.py && pz == o.pz && sx == o.sx && sy == o.sy && sz == o.sz; }
      @Override public int hashCode() { return java.util.Objects.hash(x, y, z, px, py, pz, sx, sy, sz); }
      @Override public String toString() { return "Pose[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + ", " + "px=" + px + ", " + "py=" + py + ", " + "pz=" + pz + ", " + "sx=" + sx + ", " + "sy=" + sy + ", " + "sz=" + sz + "]"; }

      static HandHoldingPose.Pose of(GeoBone b) {
         return new HandHoldingPose.Pose(
            b.getRotX(), b.getRotY(), b.getRotZ(), b.getPosX(), b.getPosY(), b.getPosZ(), b.getScaleX(), b.getScaleY(), b.getScaleZ()
         );
      }

      void restore(GeoBone b) {
         b.setRotX(this.x);
         b.setRotY(this.y);
         b.setRotZ(this.z);
         b.setPosX(this.px);
         b.setPosY(this.py);
         b.setPosZ(this.pz);
         b.setScaleX(this.sx);
         b.setScaleY(this.sy);
         b.setScaleZ(this.sz);
      }
   }
}
