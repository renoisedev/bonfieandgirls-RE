package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_3222;
import net.minecraft.class_3414;

public final class Jb {
   public static final int COOLDOWN_TICKS = 20;
   public static final int HOLD_TICKS = 30;

   public static boolean wants(class_1657 player, class_1268 hand) {
      return hand == class_1268.field_5808 && player.method_5715() && !player.method_7325() && player.method_6047().method_7960();
   }

   public static void pet(class_1308 mob, class_1657 player, class_3414 sound, float pitch) {
      mob.method_5942().method_6340();
      mob.method_5988().method_6226(player, 30.0F, 30.0F);
      mob.method_37908().method_8421(mob, (byte)7);
      if (sound != null) {
         mob.method_5783(sound, 0.45F, pitch);
      }

      if (mob.method_6032() < mob.method_6063()) {
         mob.method_6025(1.0F);
      }

      if (player instanceof class_3222 var4) {
         Ix.faunaPetted(var4, mob);
      }
   }

   private Jb() {
   }
}
