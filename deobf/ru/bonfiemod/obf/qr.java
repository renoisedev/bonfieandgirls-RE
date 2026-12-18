package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_2960;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.keyframe.BoneAnimation;
import software.bernie.geckolib.core.keyframe.Keyframe;
import software.bernie.geckolib.core.keyframe.KeyframeStack;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.loading.object.BakedAnimations;

final class qr {
   private final Map<String, qp> motions = new HashMap<>();
   private static final Set<String> GIRLS = Set.of(zt.GIRLS);
   private static BakedAnimations lastAnimations;
   private static final int TRAVEL_MS = 220;
   private static final class_2960 ANIMATIONS = new class_2960("bonfie", "animations/bonfie.animation.json");
   private static final Map<String, Map<String, qq>> RIGS = new HashMap<>();

   private static Map<String, qq> rig(String girl) {
      if (!GIRLS.contains(girl)) {
         return Map.of();
      } else {
         BakedAnimations var1 = (BakedAnimations)GeckoLibCache.getBakedAnimations().get(ANIMATIONS);
         if (var1 != lastAnimations) {
            RIGS.clear();
            lastAnimations = var1;
         }

         return var1 == null ? Map.of() : RIGS.computeIfAbsent(girl, id -> {
            String var2 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","animation.sister_face.","_">(id);
            Map var3 = rotations(var1, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","hold">(var2));
            Map var4 = rotations(var1, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","cheeks_pin">(var2));
            HashMap var5 = new HashMap();
            var3.forEach((name, open) -> var5.put(name, new qq(open, var4.containsKey(name))));
            return Map.copyOf(var5);
         });
      }
   }

   Set<String> movedPlates() {
      return Set.copyOf(this.motions.keySet());
   }

   void toggle(String name, long now) {
      qp var4 = this.motions.get(name);
      this.motions.put(name, var4 == null ? new qp(0.0F, 1.0F, now) : new qp(var4.at(now), 1.0F - var4.to(), now));
   }

   boolean apply(String girl, BakedGeoModel model, long now) {
      if (this.motions.isEmpty()) {
         return false;
      } else {
         Map var5 = rig(girl);
         boolean var6 = false;
         Iterator var7 = this.motions.entrySet().iterator();

         while (var7.hasNext()) {
            Entry var8 = (Entry)var7.next();
            qq var9 = (qq)var5.get(var8.getKey());
            GeoBone var10 = (GeoBone)model.getBone((String)var8.getKey()).orElse(null);
            float var11 = ((qp)var8.getValue()).at(now);
            if (var9 != null && var10 != null && (var11 != 0.0F || ((qp)var8.getValue()).to() != 0.0F)) {
               BoneSnapshot var12 = var10.getInitialSnapshot();
               if (var12 != null) {
                  var10.setRotX(var12.getRotX() + var9.open().x() * var11);
                  var10.setRotY(var12.getRotY() + var9.open().y() * var11);
                  var10.setRotZ(var12.getRotZ() + var9.open().z() * var11);
                  var6 |= var9.revealsMouth() && var11 > 0.02F;
               }
            } else {
               var7.remove();
            }
         }

         return var6;
      }
   }

   static String plateOf(String girl, GeoBone bone) {
      Map var2 = rig(girl);
      if (var2.isEmpty()) {
         return null;
      } else {
         for (GeoBone var3 = bone; var3 != null; var3 = var3.getParent()) {
            if (var2.containsKey(var3.getName())) {
               return var3.getName();
            }
         }

         return null;
      }
   }

   private static Map<String, qo> rotations(BakedAnimations animations, String clipName) {
      Animation var2 = animations.getAnimation(clipName);
      if (var2 == null) {
         return Map.of();
      } else {
         HashMap var3 = new HashMap();

         for (BoneAnimation var7 : var2.boneAnimations()) {
            KeyframeStack var8 = var7.rotationKeyFrames();
            qo var9 = new qo(first(var8.xKeyframes()), first(var8.yKeyframes()), first(var8.zKeyframes()));
            if (var9.moves()) {
               var3.put(var7.boneName(), var9);
            }
         }

         return var3;
      }
   }

   private static float first(List<? extends Keyframe<?>> frames) {
      return frames.isEmpty() ? 0.0F : (float)((Keyframe)frames.get(0)).endValue().get();
   }
}
