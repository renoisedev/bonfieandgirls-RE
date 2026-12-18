package ru.bonfiemod.obf;

import net.minecraft.class_2244;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_3218;
import org.jetbrains.annotations.Nullable;

public class Hg {
   public final class_2338 leftHead;
   public final class_2338 rightHead;
   public final class_2350 facing;
   public Hg(class_2338 leftHead, class_2338 rightHead, class_2350 facing) { this.leftHead = leftHead; this.rightHead = rightHead; this.facing = facing; }
   public class_2338 leftHead() { return this.leftHead; }
   public class_2338 rightHead() { return this.rightHead; }
   public class_2350 facing() { return this.facing; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Hg)) return false; Hg o = (Hg) other; return java.util.Objects.equals(leftHead, o.leftHead) && java.util.Objects.equals(rightHead, o.rightHead) && java.util.Objects.equals(facing, o.facing); }
   @Override public int hashCode() { return java.util.Objects.hash(leftHead, rightHead, facing); }
   @Override public String toString() { return "Hg[" + "leftHead=" + leftHead + ", " + "rightHead=" + rightHead + ", " + "facing=" + facing + "]"; }

   public static final int SEARCH_RADIUS = 30;
   static final int SEARCH_HEIGHT = 3;
   static final double LIE_SIDE_OFFSET = -0.01815125255;
   static final float LIE_YAW_OFFSET = 180.0F;
   public static final double BED_TOP = 0.5625;
   static final double PLAYER_EDGE_OFFSET = 0.2;
   static final double SEAT_SINK = 0.05;
   static final double LIE_FOOT_OFFSET = 1.87271306784625;
   static final double EDGE_OFFSET = 0.45;

   public class_243 playerSitSpot(class_2338 head) {
      class_2338 var2 = this.footOf(head);
      class_243 var3 = class_243.method_24954(this.facing.method_10153().method_10163()).method_1021(0.2);
      return new class_243(var2.method_10263() + 0.5 + var3.field_1352, var2.method_10264() + 0.5625, var2.method_10260() + 0.5 + var3.field_1350);
   }

   public class_2338 girlSide() {
      return this.leftHead;
   }

   @Nullable
   public static Hg findNear(class_3218 world, class_2338 center) {
      Hg var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2338 var5 = center.method_10069(-30, -3, -30);
      class_2338 var6 = center.method_10069(30, 3, 30);

      for (class_2338 var8 : class_2338.method_10097(var5, var6)) {
         class_2680 var9 = world.method_8320(var8);
         if (var9.method_26204() instanceof class_2244 && var9.method_11654(class_2244.field_9967) == class_2742.field_12560) {
            class_2350 var10 = (class_2350)var9.method_11654(class_2244.field_11177);
            class_2338 var11 = var8.method_10093(var10.method_10170());
            if (isHeadFacing(world, var11, var10)) {
               double var12 = center.method_10262(var8);
               if (!(var12 >= var3)) {
                  var3 = var12;
                  var2 = new Hg(var8.method_10062(), var11.method_10062(), var10);
               }
            }
         }
      }

      return var2;
   }

   static boolean isHeadFacing(class_3218 world, class_2338 pos, class_2350 facing) {
      class_2680 var3 = world.method_8320(pos);
      return var3.method_26204() instanceof class_2244
         && var3.method_11654(class_2244.field_9967) == class_2742.field_12560
         && var3.method_11654(class_2244.field_11177) == facing;
   }

   public static class_243 authoredLieSpot(class_2338 head, class_2350 facing, double lyingLift) {
      class_243 var4 = class_243.method_24954(facing.method_10153().method_10163()).method_1021(1.87271306784625);
      class_243 var5 = class_243.method_24954(facing.method_10170().method_10163()).method_1021(-0.01815125255);
      return new class_243(
         head.method_10263() + 0.5 + var4.field_1352 + var5.field_1352,
         head.method_10264() + lyingLift,
         head.method_10260() + 0.5 + var4.field_1350 + var5.field_1350
      );
   }

   public float sittingYaw() {
      return this.facing.method_10153().method_10144();
   }

   public float lyingYaw() {
      return this.facing.method_10144() + 180.0F;
   }

   public class_2338 footOf(class_2338 head) {
      return head.method_10093(this.facing.method_10153());
   }

   public class_243 approachSpot(class_2338 head) {
      class_2338 var2 = this.footOf(head).method_10093(this.facing.method_10153());
      return new class_243(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5);
   }

   public class_243 lieSpot(class_2338 head, double lyingLift) {
      return authoredLieSpot(head, this.facing, lyingLift);
   }

   public static class_243 center(class_2338 head) {
      return new class_243(head.method_10263() + 0.5, head.method_10264(), head.method_10260() + 0.5);
   }

   public class_2338 playerSide() {
      return this.rightHead;
   }

   public class_243 sitSpot(class_2338 head, double seatedHipDrop) {
      class_2338 var4 = this.footOf(head);
      double var5 = var4.method_10264() + 0.5625 - seatedHipDrop - 0.05;
      class_243 var7 = class_243.method_24954(this.facing.method_10153().method_10163()).method_1021(0.45);
      return new class_243(var4.method_10263() + 0.5 + var7.field_1352, var5, var4.method_10260() + 0.5 + var7.field_1350);
   }

   public static boolean anyBedNear(class_3218 world, class_2338 center) {
      class_2338 var2 = center.method_10069(-30, -3, -30);
      class_2338 var3 = center.method_10069(30, 3, 30);

      for (class_2338 var5 : class_2338.method_10097(var2, var3)) {
         if (world.method_8320(var5).method_26204() instanceof class_2244) {
            return true;
         }
      }

      return false;
   }
}
