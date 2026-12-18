package ru.bonfiemod.client.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.class_1664;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class RomanticPoseRenderer {
   static final Map<class_2960, JsonObject> FILES = new HashMap<>();
   static final Map<class_2960, RomanticPoseRenderer.ModelCopy> MODELS = new HashMap<>();
   static final RomanticPoseRenderer.Model MODEL = new RomanticPoseRenderer.Model();
   static final GeoObjectRenderer<RomanticPoseRenderer.Actor> RENDERER = new GeoObjectRenderer(MODEL);

   RomanticPoseRenderer() {
   }

   public static void clear() {
      FILES.clear();
      MODELS.clear();
   }

   public static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   public static JsonObject file(class_2960 resource) {
      return FILES.computeIfAbsent(
         resource,
         key -> {
            try {
               JsonObject var2;
               try (InputStreamReader var1 = new InputStreamReader(
                     ((class_3298)class_310.method_1551().method_1478().method_14486(key).orElseThrow()).method_14482(), StandardCharsets.UTF_8
                  )) {
                  var2 = JsonParser.parseReader(var1).getAsJsonObject();
               }

               return var2;
            } catch (Exception var6) {
               throw new IllegalStateException("Не удалось прочитать позу " + key, var6);
            }
         }
      );
   }

   public static JsonObject clip(RomanticPoseRenderer.Actor actor) {
      if (actor.clip != null && !actor.clip.isEmpty()) {
         JsonObject var1 = file(id("romantic_preview_poses.json"));
         JsonObject var2 = var1.getAsJsonObject(actor.animation.method_12832() + "#" + actor.clip + "@" + Math.round(actor.seconds * 1000.0));
         if (var2 != null) {
            return var2;
         } else {
            JsonObject var3 = file(actor.animation).getAsJsonObject("animations");
            JsonObject var4 = var3.getAsJsonObject(actor.clip);
            if (var4 == null) {
               throw new IllegalArgumentException("Нет клипа превью " + actor.clip);
            } else {
               return var4.getAsJsonObject("bones");
            }
         }
      } else {
         return new JsonObject();
      }
   }

   static BakedGeoModel independent(RomanticPoseRenderer.Actor actor) {
      BakedGeoModel var1 = (BakedGeoModel)GeckoLibCache.getBakedModels().get(actor.geo);
      if (var1 == null) {
         throw new IllegalStateException("Нет модели изображения сцены " + actor.geo);
      } else {
         RomanticPoseRenderer.ModelCopy var2 = MODELS.get(actor.geo);
         if (var2 != null && var2.source == var1) {
            return var2.copy;
         } else {
            List<software.bernie.geckolib.cache.object.GeoBone> var3 = var1.topLevelBones().stream().map(b -> copyBone(b, null)).toList();
            BakedGeoModel var4 = new BakedGeoModel(var3, var1.properties());
            MODELS.put(actor.geo, new RomanticPoseRenderer.ModelCopy(var1, var4));
            return var4;
         }
      }
   }

   static GeoBone copyBone(GeoBone source, GeoBone parent) {
      GeoBone var2 = new GeoBone(parent, source.getName(), source.getMirror(), source.getInflate(), source.shouldNeverRender(), source.getReset());
      BoneSnapshot var3 = source.getInitialSnapshot();
      var2.setPivotX(source.getPivotX());
      var2.setPivotY(source.getPivotY());
      var2.setPivotZ(source.getPivotZ());
      var2.setRotX(var3 == null ? source.getRotX() : var3.getRotX());
      var2.setRotY(var3 == null ? source.getRotY() : var3.getRotY());
      var2.setRotZ(var3 == null ? source.getRotZ() : var3.getRotZ());
      var2.setPosX(var3 == null ? 0.0F : var3.getOffsetX());
      var2.setPosY(var3 == null ? 0.0F : var3.getOffsetY());
      var2.setPosZ(var3 == null ? 0.0F : var3.getOffsetZ());
      var2.setScaleX(var3 == null ? 1.0F : var3.getScaleX());
      var2.setScaleY(var3 == null ? 1.0F : var3.getScaleY());
      var2.setScaleZ(var3 == null ? 1.0F : var3.getScaleZ());
      var2.saveInitialSnapshot();
      var2.resetStateChanges();
      var2.getCubes().addAll(source.getCubes());

      for (GeoBone var5 : source.getChildBones()) {
         var2.getChildBones().add(copyBone(var5, var2));
      }

      return var2;
   }

   static List<GeoBone> bones(BakedGeoModel model) {
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var1 = new ArrayList();

      for (GeoBone var3 : model.topLevelBones()) {
         collect(var3, var1);
      }

      return var1;
   }

   static void collect(GeoBone bone, List<GeoBone> result) {
      result.add(bone);

      for (GeoBone var3 : bone.getChildBones()) {
         collect(var3, result);
      }
   }

   static void apply(RomanticPoseRenderer.Actor actor, BakedGeoModel model) {
      StaticPose.toRest(model);

      for (GeoBone var3 : bones(model)) {
         boolean var4 = var3.shouldNeverRender() == Boolean.TRUE;
         var3.setHidden(var4);
         var3.setChildrenHidden(var4);
      }

      if (actor.girl) {
         BonfieMouth.neutral(model);
         GirlFaceOverlayLayer.hideOverlayBones(model);
         GirlPupilLayer.applyCanonical(model);
         GirlHearts.apply(model, false);
         GirlFlashDrive.apply(model, false);
         GoldieEyes.applyCanonical(model);
         MaloEyes.applyCanonical(model);
         RenamonEyes.applyCanonical(model);
         NileEyes.applyCanonical(model);
         BalloraEyes.applyCanonical(model);
         StyleEyes.applyCanonical(model);
         GirlTranslucentLayer.hide(model);

         for (GeoBone var9 : bones(model)) {
            if (var9.getName().matches("(?i)^(tea|cup|broom|cloth|duster|watering|carrot|rod_|tool_|wine|bottle|snack|cake|flash|berr|birthday_hat).*$")) {
               var9.setHidden(true);
               var9.setChildrenHidden(true);
            }
         }
      }

      applyChannels(model, clip(actor), actor.seconds);
      if (actor.extra != null) {
         applyChannels(model, actor.extra, actor.seconds);
      }

      if (!actor.girl && actor.player != null) {
         for (class_1664 var5 : class_1664.values()) {
            String var6 = switch (var5) {
               case field_7563 -> "head2_overlay";
               case field_7564 -> "torso_overlay";
               case field_7570 -> "right_arm_overlay";
               case field_7568 -> "left_arm_overlay";
               case field_7565 -> "right_leg_overlay";
               case field_7566 -> "left_leg_overlay";
               default -> null;
            };
            if (var6 != null) {
               model.getBone(var6).ifPresent(b -> b.setHidden(!actor.player.method_7348(var5)));
            }
         }

         model.getBone("group3_overlay").ifPresent(b -> b.setHidden(!actor.player.method_7348(class_1664.field_7570)));
         model.getBone("group4_overlay").ifPresent(b -> b.setHidden(!actor.player.method_7348(class_1664.field_7568)));
         model.getBone("group2_overlay").ifPresent(b -> b.setHidden(!actor.player.method_7348(class_1664.field_7565)));
         model.getBone("group_overlay").ifPresent(b -> b.setHidden(!actor.player.method_7348(class_1664.field_7566)));
      }
   }

   static void applyChannels(BakedGeoModel model, JsonObject tracks, double seconds) {
      for (Entry<java.lang.String, com.google.gson.JsonElement> var5 : tracks.entrySet()) {
         GeoBone var6 = (GeoBone)model.getBone((String)var5.getKey()).orElse(null);
         if (var6 != null) {
            JsonObject var7 = ((JsonElement)var5.getValue()).getAsJsonObject();
            BoneSnapshot var8 = var6.getInitialSnapshot();
            if (var7.has("rotation")) {
               float[] var9 = sample(var7.get("rotation"), seconds, 0.0F);
               var6.setRotX(var8.getRotX() - (float)Math.toRadians(var9[0]));
               var6.setRotY(var8.getRotY() - (float)Math.toRadians(var9[1]));
               var6.setRotZ(var8.getRotZ() + (float)Math.toRadians(var9[2]));
            }

            if (var7.has("position")) {
               float[] var10 = sample(var7.get("position"), seconds, 0.0F);
               var6.setPosX(var10[0]);
               var6.setPosY(var10[1]);
               var6.setPosZ(var10[2]);
            }

            if (var7.has("scale")) {
               float[] var11 = sample(var7.get("scale"), seconds, 1.0F);
               var6.setScaleX(var11[0]);
               var6.setScaleY(var11[1]);
               var6.setScaleZ(var11[2]);
            }
         }
      }
   }

   public static float[] sample(JsonElement value, double seconds, float fallback) {
      if (value == null || value.isJsonNull()) {
         return new float[]{fallback, fallback, fallback};
      } else if (value.isJsonPrimitive()) {
         float var18 = value.getAsJsonPrimitive().isNumber() ? value.getAsFloat() : fallback;
         return new float[]{var18, var18, var18};
      } else if (value.isJsonArray()) {
         JsonArray var17 = value.getAsJsonArray();
         float[] var19 = new float[3];

         for (int var6 = 0; var6 < var19.length; var6++) {
            var19[var6] = var17.size() > var6 && var17.get(var6).isJsonPrimitive() && var17.get(var6).getAsJsonPrimitive().isNumber()
               ? var17.get(var6).getAsFloat()
               : fallback;
         }

         return var19;
      } else {
         JsonObject var4 = value.getAsJsonObject();
         if (var4.has("vector")) {
            return sample(var4.get("vector"), seconds, fallback);
         } else if (!var4.has("post") && !var4.has("pre")) {
            double var5 = -Double.MAX_VALUE;
            double var7 = Double.MAX_VALUE;
            JsonElement var9 = null;
            JsonElement var10 = null;

            for (Entry var12 : var4.entrySet()) {
               double var13;
               try {
                  var13 = Double.parseDouble((String)var12.getKey());
               } catch (NumberFormatException var16) {
                  continue;
               }

               if (var13 <= seconds && var13 > var5) {
                  var5 = var13;
                  var9 = (JsonElement)var12.getValue();
               }

               if (var13 >= seconds && var13 < var7) {
                  var7 = var13;
                  var10 = (JsonElement)var12.getValue();
               }
            }

            if (var9 == null) {
               return sample(var10, seconds, fallback);
            } else if (var10 != null && var7 != var5) {
               if (var10.isJsonObject() && var10.getAsJsonObject().has("pre")) {
                  var10 = var10.getAsJsonObject().get("pre");
               }

               float[] var20 = sample(var9, seconds, fallback);
               float[] var21 = sample(var10, seconds, fallback);
               double var22 = (seconds - var5) / (var7 - var5);

               for (int var15 = 0; var15 < 3; var15++) {
                  var20[var15] = (float)(var20[var15] + (var21[var15] - var20[var15]) * var22);
               }

               return var20;
            } else {
               return sample(var9, seconds, fallback);
            }
         } else {
            return sample(var4.get(var4.has("post") ? "post" : "pre"), seconds, fallback);
         }
      }
   }

   public static float[] bounds(List<RomanticPoseRenderer.Actor> actors, class_4587 view) {
      float[] var2 = new float[]{Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY};

      for (RomanticPoseRenderer.Actor var4 : actors) {
         withPose(var4, model -> {
            view.method_22903();
            place(view, var4);

            try {
               for (GeoBone var5 : model.topLevelBones()) {
                  bounds(var5, view, var2);
               }
            } finally {
               view.method_22909();
            }
         });
      }

      return var2;
   }

   static void bounds(GeoBone bone, class_4587 matrices, float[] out) {
      if (!bone.isHidden() || !bone.isHidingChildren()) {
         matrices.method_22903();

         try {
            RenderUtils.prepMatrixForBone(matrices, bone);
            if (!bone.isHidden()) {
               for (GeoCube var4 : bone.getCubes()) {
                  matrices.method_22903();

                  try {
                     RenderUtils.translateToPivotPoint(matrices, var4);
                     RenderUtils.rotateMatrixAroundCube(matrices, var4);
                     RenderUtils.translateAwayFromPivotPoint(matrices, var4);

                     for (GeoQuad var8 : var4.quads()) {
                        if (var8 != null) {
                           for (GeoVertex var12 : var8.vertices()) {
                              Vector3f var13 = matrices.method_23760().method_23761().transformPosition(new Vector3f(var12.position()));
                              out[0] = Math.min(out[0], var13.x);
                              out[1] = Math.min(out[1], var13.y);
                              out[2] = Math.max(out[2], var13.x);
                              out[3] = Math.max(out[3], var13.y);
                           }
                        }
                     }
                  } finally {
                     matrices.method_22909();
                  }
               }
            }

            if (!bone.isHidingChildren()) {
               for (GeoBone var23 : bone.getChildBones()) {
                  bounds(var23, matrices, out);
               }
            }
         } finally {
            matrices.method_22909();
         }
      }
   }

   static void withPose(RomanticPoseRenderer.Actor actor, Consumer<BakedGeoModel> use) {
      BakedGeoModel var2 = independent(actor);
      apply(actor, var2);
      use.accept(var2);
   }

   static void place(class_4587 matrices, RomanticPoseRenderer.Actor actor) {
      matrices.method_22904(actor.x, actor.y, actor.z);
      matrices.method_22905(actor.scale, actor.scale, actor.scale);
   }

   public static void draw(List<RomanticPoseRenderer.Actor> actors, class_4587 matrices, class_4597 consumers, int light) {
      for (RomanticPoseRenderer.Actor var5 : actors) {
         withPose(
            var5,
            model -> {
               matrices.method_22903();
               place(matrices, var5);

               try {
                  class_1921 var5x = class_1921.method_23578(var5.texture);
                  class_4588 var6 = consumers.getBuffer(var5x);

                  for (GeoBone var8 : model.topLevelBones()) {
                     RENDERER.renderRecursively(matrices, var5, var8, var5x, consumers, var6, true, 0.0F, light, class_4608.field_21444, 1.0F, 1.0F, 1.0F, 1.0F);
                  }

                  String[] var15 = var5.girl ? GirlTranslucentLayer.surfaces(model) : new String[0];
                  if (var15.length > 0) {
                     for (GeoBone var9 : bones(model)) {
                        var9.setHidden(true);
                        var9.setChildrenHidden(false);
                     }

                     for (String var11 : var15) {
                        model.getBone(var11).ifPresent(RomanticPoseRenderer::showSubtree);
                     }

                     class_1921 var18 = class_1921.method_23580(var5.texture);
                     class_4588 var20 = consumers.getBuffer(var18);

                     for (GeoBone var22 : model.topLevelBones()) {
                        RENDERER.renderRecursively(
                           matrices, var5, var22, var18, consumers, var20, true, 0.0F, light, class_4608.field_21444, 1.0F, 1.0F, 1.0F, 1.0F
                        );
                     }
                  }
               } finally {
                  matrices.method_22909();
               }
            }
         );
      }
   }

   static void showSubtree(GeoBone bone) {
      bone.setHidden(false);
      bone.setChildrenHidden(false);

      for (GeoBone var2 : bone.getChildBones()) {
         showSubtree(var2);
      }
   }

   public static final class Actor implements GeoAnimatable {
      public final class_2960 geo;
      public final class_2960 texture;
      public final class_2960 animation;
      public final String clip;
      public final double seconds;
      public final boolean girl;
      public final class_742 player;
      public final JsonObject extra;
      public final float scale;
      public final double x;
      public final double y;
      public final double z;
      final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

      public Actor(
         class_2960 geo,
         class_2960 texture,
         class_2960 animation,
         String clip,
         double seconds,
         boolean girl,
         class_742 player,
         JsonObject extra,
         float scale,
         double x,
         double y,
         double z
      ) {
         this.geo = geo;
         this.texture = texture;
         this.animation = animation;
         this.clip = clip;
         this.seconds = seconds;
         this.girl = girl;
         this.player = player;
         this.extra = extra;
         this.scale = scale;
         this.x = x;
         this.y = y;
         this.z = z;
      }

      public void registerControllers(ControllerRegistrar controllers) {
      }

      public AnimatableInstanceCache getAnimatableInstanceCache() {
         return this.cache;
      }

      public double getTick(Object object) {
         return this.seconds * 20.0;
      }
   }

   static final class Model extends GeoModel<RomanticPoseRenderer.Actor> {
      public class_2960 getModelResource(RomanticPoseRenderer.Actor actor) {
         return actor.geo;
      }

      public class_2960 getTextureResource(RomanticPoseRenderer.Actor actor) {
         return actor.texture;
      }

      public class_2960 getAnimationResource(RomanticPoseRenderer.Actor actor) {
         return actor.animation;
      }
   }

   static class ModelCopy {
      public final BakedGeoModel source;
      public final BakedGeoModel copy;
      public ModelCopy(BakedGeoModel source, BakedGeoModel copy) { this.source = source; this.copy = copy; }
      public BakedGeoModel source() { return this.source; }
      public BakedGeoModel copy() { return this.copy; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ModelCopy)) return false; ModelCopy o = (ModelCopy) other; return java.util.Objects.equals(source, o.source) && java.util.Objects.equals(copy, o.copy); }
      @Override public int hashCode() { return java.util.Objects.hash(source, copy); }
      @Override public String toString() { return "ModelCopy[" + "source=" + source + ", " + "copy=" + copy + "]"; }

   }
}
