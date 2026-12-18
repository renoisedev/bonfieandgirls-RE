package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.mood.MoodReason;

public final class rA {
   private static final int FINALE_TICKS = 90;
   private int faceAt = -1;
   private boolean placed;
   private final float facing;
   private final int lengthTicks;
   private static final double LEAVE = 40.0;
   private boolean over;
   private final class_243[] spots;
   public static final int LEAD_TICKS = 30;
   private final class_3222 owner;
   private final long startTick;
   private final GirlEntity[] girls;

   public class_243 spot(int role) {
      return this.spots[role];
   }

   public GirlEntity girl(int role) {
      return this.girls[role];
   }

   private void place() {
      this.placed = true;

      for (int var1 = 0; var1 < this.girls.length; var1++) {
         GirlEntity var2 = this.girls[var1];
         var2.cancelAllTasks(false);
         var2.clearPendingInteraction();
         var2.setFrozen(true);
         var2.method_5942().method_6340();
         var2.method_5808(this.spots[var1].field_1352, this.spots[var1].field_1351, this.spots[var1].field_1350, this.facing, 0.0F);
         var2.method_18799(class_243.field_1353);
      }
   }

   public class_3222 owner() {
      return this.owner;
   }

   public void finish(boolean aborted) {
      if (!this.over) {
         this.over = true;

         for (GirlEntity var5 : this.girls) {
            if (!var5.method_31481()) {
               var5.setFrozen(false);
            }
         }

         cj.release(this.owner);
         Ev.sendConcertEnd(this.owner, aborted);
         GirlEntity var7 = this.girls[0];
         if (aborted) {
            if (!var7.method_31481()) {
               var7.sayTo(this.owner, rC.say(var7, "quit"));
            }
         } else {
            for (GirlEntity var6 : this.girls) {
               if (!var6.method_31481()) {
                  Ed.onPositiveInteraction(var6, 14.0F);
                  var6.setMoodReason(MoodReason.TOGETHER);
                  var6.testFaceEmotion(FaceEmotion.LAUGH, 80);
                  var6.triggerBlushFace(80);
               }
            }

            rC.sayLater(this.owner, this.girls, "finish");
         }
      }
   }

   public boolean has(GirlEntity girl) {
      for (GirlEntity var5 : this.girls) {
         if (var5 == girl) {
            return true;
         }
      }

      return false;
   }

   private void hold() {
      for (int var1 = 0; var1 < this.girls.length; var1++) {
         GirlEntity var2 = this.girls[var1];
         if (!var2.isHeldStill()) {
            var2.setFrozen(true);
         }

         if (var2.method_19538().method_1025(this.spots[var1]) > 0.09) {
            var2.method_5808(this.spots[var1].field_1352, this.spots[var1].field_1351, this.spots[var1].field_1350, this.facing, 0.0F);
            var2.method_18799(class_243.field_1353);
         }

         var2.method_36456(this.facing);
         var2.method_5636(this.facing);
         var2.method_5847(this.facing);
      }
   }

   rA(class_3222 owner, GirlEntity[] girls, class_243[] spots, float facing, long startTick) {
      this.owner = ownerx;
      this.girls = girlsx;
      this.spots = spotsx;
      this.facing = facingx;
      this.startTick = startTickx;
      this.lengthTicks = 3280;
   }

   public boolean isOver() {
      return this.over;
   }

   public float facing() {
      return this.facing;
   }

   void tick(class_3218 world) {
      if (!this.over) {
         int var2 = (int)(world.method_8510() - this.startTick);

         for (GirlEntity var6 : this.girls) {
            if (var6.method_31481() || !var6.method_5805() || var6.method_37908() != world) {
               this.finish(true);
               return;
            }
         }

         if (!this.owner.method_31481() && this.owner.method_37908() == world && !(this.owner.method_19538().method_1022(this.spots[0]) > 40.0)) {
            cj.hold(this.owner, 40);
            if (var2 >= 15 && !this.placed) {
               this.place();
            }

            if (this.placed) {
               this.hold();
            }

            int var8 = (var2 - 30) * 50;
            if (var8 >= 0 && var8 / 2000 != this.faceAt) {
               this.faceAt = var8 / 2000;

               for (GirlEntity var7 : this.girls) {
                  var7.testFaceEmotion(this.faceAt % 3 == 2 ? FaceEmotion.LAUGH : FaceEmotion.HAPPY, 60);
               }
            }

            if (var2 >= this.lengthTicks) {
               this.finish(false);
            }
         } else {
            this.finish(true);
         }
      }
   }
}
