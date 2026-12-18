package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class cT {
   private static final float KEY_TURN_STANDING = 3.5F;
   private static final float LOOK_TO = 140.0F;
   private static int keyTurnTicks;
   private static final float TURN_MAX = 7.0F;
   public static final float NECK = 110.0F;
   private static cS wrapper;
   private static final int KEY_RAMP = 5;
   private static float pair;
   private static final float LOOK_FROM = 55.0F;
   private static final float DEAD_ZONE = 25.0F;
   private static int girlId = -1;
   private static float prevPair;
   private static final float TURN = 3.0F;
   private static final float KEY_TURN = 5.0F;

   private cT() {
   }

   public static float pairYaw(GirlEntity girl, float delta) {
      return girl.method_5628() != girlId ? Float.NaN : class_3532.method_17821(delta, prevPair, pair);
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(cT::tick);
   }

   private static void tick(class_310 client) {
      class_746 var1 = client.field_1724;
      GirlEntity var2 = var1 == null ? null : tL.partner(var1);
      if (var2 == null) {
         release(var1);
      } else {
         if (var2.method_5628() != girlId) {
            girlId = var2.method_5628();
            pair = prevPair = var1.method_43078();
         }

         if (!(var1.field_3913 instanceof cS)) {
            wrapper = new cS(var1.field_3913);
            var1.field_3913 = wrapper;
         }

         prevPair = pair;
         boolean var3 = var2.getHandIntroTicks() > 0;
         wrapper.frozen = var3;
         int var4 = var3 ? 0 : wrapper.turn;
         if (var4 == 0) {
            keyTurnTicks = 0;
         } else {
            keyTurnTicks = Integer.signum(keyTurnTicks) == var4 ? keyTurnTicks + var4 : var4;
            float var5 = Math.min(1.0F, Math.abs(keyTurnTicks) / 5.0F);
            float var6 = (wrapper.walking ? 5.0F : 3.5F) * var5 * var4;
            pair = class_3532.method_15393(pair + var6);
            var1.method_36456(var1.method_36454() + var6);
         }

         if (!var3 && wrapper.moving && var4 == 0) {
            float var9 = class_3532.method_15393(var1.method_36454() - pair);
            boolean var11 = var9 >= 55.0F && var9 <= 140.0F;
            if (!var11 && Math.abs(var9) > 25.0F) {
               float var7 = var9 - Math.copySign(25.0F, var9);
               float var8 = class_3532.method_15363(3.0F + (Math.abs(var7) - 10.0F) * 0.1F, 3.0F, 7.0F);
               pair = class_3532.method_15393(pair + class_3532.method_15363(var7, -var8, var8));
            }
         }

         var1.field_6283 = pair;
         class_2540 var10 = new class_2540(Unpooled.buffer());
         var10.writeFloat(pair);
         ClientPlayNetworking.send(Ev.HAND_PAIR_YAW, var10);
      }
   }

   public static void skipIntro() {
      ClientPlayNetworking.send(Ev.HAND_INTRO_SKIP, new class_2540(Unpooled.buffer()));
   }

   public static boolean introActive() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1687 != null && girlId >= 0 && var0.field_1687.method_8469(girlId) instanceof GirlEntity var1 && var1.getHandIntroTicks() > 0;
   }

   public static void prepareSwitch() {
      release(class_310.method_1551().field_1724);
   }

   private static void release(class_746 player) {
      girlId = -1;
      if (player != null && player.field_3913 instanceof cS var1) {
         player.field_3913 = var1.inner;
      }

      wrapper = null;
   }
}
