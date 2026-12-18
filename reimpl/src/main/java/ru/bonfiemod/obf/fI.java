package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.DoubleSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import ru.bonfiemod.client.render.PartialTick;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationProcessor;
import software.bernie.geckolib.core.state.BoneSnapshot;

@Environment(EnvType.CLIENT)
public final class fI {
   static final Map<Integer, fH> BOUND = new HashMap<>();
   static final float[] TMP = new float[3];

   public static fH of(GirlEntity girl) {
      return BOUND.get(girl.method_5628());
   }

   public static void init() {
   }

   public static void unbind(int entityId) {
      BOUND.remove(entityId);
   }

   static {
      sq.face = fI::faceOf;
   }

   fI() {
   }

   public static void bind(int entityId, fH b) {
      BOUND.put(entityId, b);
   }

   static void restRotation(CoreGeoBone bone, BoneSnapshot rest) {
      bone.setRotX(rest.getRotX());
      bone.setRotY(rest.getRotY());
      bone.setRotZ(rest.getRotZ());
   }

   public static fH of(int entityId) {
      return BOUND.get(entityId);
   }

   static void restScale(CoreGeoBone bone) {
      bone.setScaleX(1.0F);
      bone.setScaleY(1.0F);
      bone.setScaleZ(1.0F);
   }

   public static void apply(GirlEntity girl, AnimationProcessor<?> processor) {
      fH var2 = BOUND.get(girl.method_5628());
      if (var2 != null) {
         if (var2.actor() >= 0 && var2.actor() < var2.anim().actors.size()) {
            se var3 = var2.anim().actors.get(var2.actor());
            float var4 = sm.clipTime(var2.anim(), var2.seconds().getAsDouble());
            ArrayList<software.bernie.geckolib.core.animatable.model.CoreGeoBone> var5 = new ArrayList();

            for (Entry var7 : var3.bones.entrySet()) {
               CoreGeoBone var8 = processor.getBone((String)var7.getKey());
               if (var8 != null) {
                  sf var9 = (sf)var7.getValue();
                  BoneSnapshot var10 = var8.getInitialSnapshot();
                  boolean var11 = false;
                  if (sm.sample(var9.rotation, var4, TMP)) {
                     var8.setRotX(var10.getRotX() + (float)Math.toRadians(-TMP[0]));
                     var8.setRotY(var10.getRotY() + (float)Math.toRadians(-TMP[1]));
                     var8.setRotZ(var10.getRotZ() + (float)Math.toRadians(TMP[2]));
                     var11 = true;
                  } else if (var3.clean) {
                     restRotation(var8, var10);
                     var11 = true;
                  }

                  if (sm.sample(var9.position, var4, TMP)) {
                     var8.setPosX(TMP[0]);
                     var8.setPosY(TMP[1]);
                     var8.setPosZ(TMP[2]);
                     var11 = true;
                  } else if (var3.clean) {
                     restPosition(var8);
                  }

                  if (sm.sample(var9.scale, var4, TMP)) {
                     var8.setScaleX(TMP[0]);
                     var8.setScaleY(TMP[1]);
                     var8.setScaleZ(TMP[2]);
                     var11 = true;
                  } else if (var3.clean) {
                     restScale(var8);
                  }

                  if (var11) {
                     var5.add(var8);
                  }
               }
            }

            if (var3.clean) {
               for (String var14 : sl.CORE_BONES) {
                  if (!var3.bones.containsKey(var14)) {
                     CoreGeoBone var16 = processor.getBone(var14);
                     if (var16 != null) {
                        restRotation(var16, var16.getInitialSnapshot());
                        restPosition(var16);
                        restScale(var16);
                        var5.add(var16);
                     }
                  }
               }
            }

            for (CoreGeoBone var15 : var5) {
               var15.resetStateChanges();
            }
         }
      }
   }

   static void restPosition(CoreGeoBone bone) {
      bone.setPosX(0.0F);
      bone.setPosY(0.0F);
      bone.setPosZ(0.0F);
   }

   public static DoubleSupplier sinceWorldTick(long start) {
      return () -> {
         class_310 var2 = class_310.method_1551();
         return var2.field_1687 == null ? 0.0 : ((float)(var2.field_1687.method_8510() - start) + PartialTick.now()) / 20.0;
      };
   }

   static si faceOf(GirlEntity girl) {
      fH var1 = BOUND.get(girl.method_5628());
      if (var1 != null && var1.actor() >= 0 && var1.actor() < var1.anim().actors.size()) {
         se var2 = var1.anim().actors.get(var1.actor());
         return var2.face.isEmpty() ? null : sm.face(var2.face, sm.clipTime(var1.anim(), var1.seconds().getAsDouble()));
      } else {
         return null;
      }
   }

   public static void reassert(GirlEntity girl, BakedGeoModel model) {
      fH var2 = BOUND.get(girl.method_5628());
      if (var2 != null && model != null) {
         if (var2.actor() >= 0 && var2.actor() < var2.anim().actors.size()) {
            se var3 = var2.anim().actors.get(var2.actor());
            float var4 = sm.clipTime(var2.anim(), var2.seconds().getAsDouble());

            for (Entry<java.lang.String, sf> var6 : var3.bones.entrySet()) {
               GeoBone var7 = (GeoBone)model.getBone((String)var6.getKey()).orElse(null);
               if (var7 != null) {
                  sf var8 = (sf)var6.getValue();
                  BoneSnapshot var9 = var7.getInitialSnapshot();
                  if (sm.sample(var8.rotation, var4, TMP)) {
                     var7.setRotX(var9.getRotX() + (float)Math.toRadians(-TMP[0]));
                     var7.setRotY(var9.getRotY() + (float)Math.toRadians(-TMP[1]));
                     var7.setRotZ(var9.getRotZ() + (float)Math.toRadians(TMP[2]));
                  }

                  if (sm.sample(var8.position, var4, TMP)) {
                     var7.setPosX(TMP[0]);
                     var7.setPosY(TMP[1]);
                     var7.setPosZ(TMP[2]);
                  }

                  if (sm.sample(var8.scale, var4, TMP)) {
                     var7.setScaleX(TMP[0]);
                     var7.setScaleY(TMP[1]);
                     var7.setScaleZ(TMP[2]);
                  }
               }
            }
         }
      }
   }

   public static void unbindPlay(int playId) {
      BOUND.values().removeIf(b -> b.playId() == playId);
   }

   public static void clear() {
      BOUND.clear();
   }
}
