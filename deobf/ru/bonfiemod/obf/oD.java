package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_742;
import software.bernie.geckolib.model.GeoModel;

public class oD extends GeoModel<FT> {
   private static final class_2960 FALLBACK = new class_2960("bonfie", "textures/entity/steve.png");
   private static final class_2960 NYX_ANIMATIONS = new class_2960("bonfie", "animations/rider_nyx.animation.json");
   private static final class_2960 MODEL_CARRY_SLIM = new class_2960("bonfie", "geo/rider_carry_slim.geo.json");
   private static final class_2960 MODEL = new class_2960("bonfie", "geo/rider.geo.json");
   private static final class_2960 MODEL_CARRY = new class_2960("bonfie", "geo/rider_carry.geo.json");
   private static final class_2960 MODEL_SLIM = new class_2960("bonfie", "geo/rider_slim.geo.json");
   private static final class_2960 ANIMATIONS = new class_2960("bonfie", "animations/rider.animation.json");

   public class_2960 getTextureResource(FT animatable) {
      class_742 var2 = rider(animatable);
      return var2 != null ? var2.method_3117() : FALLBACK;
   }

   private static class_742 rider(FT animatable) {
      if (animatable.method_5854() != null) {
         for (class_1297 var2 : animatable.method_5854().method_5685()) {
            if (var2 instanceof class_742 var3) {
               return var3;
            }
         }
      }

      class_310 var4 = class_310.method_1551();
      if (var4.field_1687 != null && animatable.ownerId() >= 0) {
         return var4.field_1687.method_8469(animatable.ownerId()) instanceof class_742 var6 ? var6 : null;
      } else {
         return null;
      }
   }

   public class_2960 getModelResource(FT animatable) {
      class_742 var2 = rider(animatable);
      boolean var3 = var2 != null && "slim".equals(var2.method_3121());
      if (animatable.carrier() != null) {
         return var3 ? MODEL_CARRY_SLIM : MODEL_CARRY;
      } else {
         return var3 ? MODEL_SLIM : MODEL;
      }
   }

   public class_2960 getAnimationResource(FT animatable) {
      return animatable.method_5854() instanceof GirlEntity var2 && FD.isNyx(var2) && !var2.isCarryingInArms() ? NYX_ANIMATIONS : ANIMATIONS;
   }
}
