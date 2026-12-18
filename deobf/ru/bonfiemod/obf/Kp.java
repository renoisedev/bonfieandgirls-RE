package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;

public final class Kp extends class_2302 {
   private final String kind;
   public static final class_2758 AGE = class_2741.field_12497;
   private static final class_265[] SHAPES = new class_265[]{
      class_2248.method_9541(4.0, 0.0, 4.0, 12.0, 4.0, 12.0),
      class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 7.0, 13.0),
      class_2248.method_9541(2.0, 0.0, 2.0, 14.0, 11.0, 14.0),
      class_2248.method_9541(1.0, 0.0, 1.0, 15.0, 14.0, 15.0)
   };

   public class_1792 seed() {
      String var1 = this.kind;

      return switch (var1) {
         case "mint" -> Ku.MINT_SPRIG;
         case "rosehip" -> Ku.ROSEHIP;
         default -> Ku.TEA_SEEDS;
      };
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!this.method_9825(state)) {
         return class_1269.field_5811;
      } else {
         if (!world.field_9236) {
            method_9577(world, pos, new class_1799(this.harvest(), 2 + world.field_9229.method_43048(2)));
            if (this.kind.equals("tea")) {
               method_9577(world, pos, new class_1799(this.seed()));
            }

            world.method_8652(pos, this.method_9828(1), 3);
            world.method_8396(null, pos, class_3417.field_17617, class_3419.field_15245, 0.8F, 1.1F);
            if (player instanceof class_3222 var7) {
               b.teaHarvested(var7);
            }
         }

         return class_1269.method_29236(world.field_9236);
      }
   }

   public boolean method_9558(class_2680 state, class_4538 world, class_2338 pos) {
      return this.method_9695(world.method_8320(pos.method_10074()), world, pos.method_10074());
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return SHAPES[this.method_9829(state)];
   }

   public class_1792 harvest() {
      return this.kind.equals("tea") ? Ku.FRESH_TEA_LEAVES : this.seed();
   }

   public Kp(String kind, class_2251 settings) {
      super(settings);
      this.kind = kindx;
   }

   protected boolean method_9695(class_2680 floor, class_1922 world, class_2338 pos) {
      return floor.method_27852(class_2246.field_10362) || floor.method_26164(class_3481.field_29822);
   }

   public int method_9827() {
      return 3;
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{AGE});
   }

   protected class_2758 method_9824() {
      return AGE;
   }

   protected class_1935 method_9832() {
      return this.seed();
   }
}
