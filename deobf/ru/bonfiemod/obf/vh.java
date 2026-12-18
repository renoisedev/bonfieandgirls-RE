package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3481;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public class vh extends class_1352 {
   private final vx anim = new vx();
   private int cooldown;
   private static final float FIND_CHANCE = 0.85F;
   private static final int BETWEEN_DIGS = 140;
   private int digTicks;
   private static final int WANDER_RADIUS = 6;
   private final GirlEntity bonfie;
   private static final int DIG_TICKS = 120;
   private static final String[] FIND_LINES = new String[]{"bonfie.dig_treasure_goal.1", "bonfie.dig_treasure_goal.2", "bonfie.dig_treasure_goal.3"};
   private static final vg[] FINDS = new vg[]{
      new vg(new class_1799(class_1802.field_8675, 3), 24),
      new vg(new class_1799(class_1802.field_8397, 2), 18),
      new vg(new class_1799(class_1802.field_8606, 2), 14),
      new vg(new class_1799(class_1802.field_8620), 12),
      new vg(new class_1799(class_1802.field_8145, 2), 10),
      new vg(new class_1799(class_1802.field_8695), 7),
      new vg(new class_1799(class_1802.field_8759, 2), 6),
      new vg(new class_1799(class_1802.field_8687), 6),
      new vg(new class_1799(class_1802.field_27063), 4),
      new vg(new class_1799(class_1802.field_8477), 4),
      new vg(new class_1799(class_1802.field_22021), 1)
   };
   private static final String[] MISS_LINES = new String[]{"bonfie.dig_treasure_goal.4", "bonfie.dig_treasure_goal.5", "bonfie.dig_treasure_goal.6"};

   private boolean isActive() {
      return !(this.bonfie instanceof xY)
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.DIG_TREASURE;
   }

   private boolean isDiggableBelow() {
      class_2680 var1 = this.bonfie.method_37908().method_8320(this.bonfie.method_24515().method_10074());
      return var1.method_26164(class_3481.field_29822) || var1.method_26164(class_3481.field_15466) || var1.method_27852(class_2246.field_10255);
   }

   public void method_6268() {
      this.bonfie.method_5942().method_6340();
      this.anim.play(this.bonfie, 10);
      if (--this.digTicks > 0) {
         if (this.anim.beat(this.bonfie, 8) && this.bonfie.method_37908() instanceof class_3218 var10) {
            class_2338 var13 = this.bonfie.method_24515().method_10074();
            double var15 = Math.toRadians(this.bonfie.method_43078());
            double var20 = this.bonfie.method_23317() - Math.sin(var15) * 0.6;
            double var22 = this.bonfie.method_23321() + Math.cos(var15) * 0.6;
            var10.method_14199(
               new class_2388(class_2398.field_11217, var10.method_8320(var13)), var20, this.bonfie.method_23318() + 0.15, var22, 8, 0.2, 0.08, 0.2, 0.1
            );
            var10.method_14199(class_2398.field_11203, var20, this.bonfie.method_23318() + 0.1, var22, 1, 0.12, 0.04, 0.12, 0.01);
            this.bonfie.method_5783(class_3417.field_28603, 0.6F, 0.8F + this.bonfie.method_6051().method_43057() * 0.3F);
         }
      } else {
         this.anim.stop(this.bonfie);
         this.bonfie.clearWorkState();
         if (this.bonfie.method_6051().method_43057() < 0.85F) {
            int var1 = 0;

            for (vg var5 : FINDS) {
               var1 += var5.weight();
            }

            int var11 = this.bonfie.method_6051().method_43048(var1);
            class_1799 var14 = FINDS[0].stack();

            for (vg var7 : FINDS) {
               var11 -= var7.weight();
               if (var11 < 0) {
                  var14 = var7.stack();
                  break;
               }
            }

            class_1799 var17 = var14.method_7972();
            if (var17.method_31574(class_1802.field_8477) || var17.method_31574(class_1802.field_8687) || var17.method_31574(class_1802.field_22021)) {
               this.bonfie.triggerSurpriseFace(50);
            }

            this.bonfie.addToInventoryOrDrop(var17);
            this.bonfie.requestAction("pickup_item");
            this.bonfie.method_5783(class_3417.field_15197, 0.8F, 1.0F);
            if (this.bonfie.method_37908() instanceof class_3218 var19) {
               var19.method_14199(
                  EW.CONTACT_HEART, this.bonfie.method_23317(), this.bonfie.method_23318() + 0.6, this.bonfie.method_23321(), 6, 0.3, 0.3, 0.3, 0.02
               );
            }

            this.bonfie
               .speakToOwner(
                  class_2561.method_43469(FIND_LINES[this.bonfie.method_6051().method_43048(FIND_LINES.length)], new Object[]{var17.method_7964()}), 300
               );
         } else {
            this.bonfie.speakToOwner(MISS_LINES[this.bonfie.method_6051().method_43048(MISS_LINES.length)], 600);
         }

         class_2338 var9 = this.bonfie
            .method_24515()
            .method_10069(this.bonfie.method_6051().method_43048(13) - 6, 0, this.bonfie.method_6051().method_43048(13) - 6);
         this.bonfie.method_5942().method_6337(var9.method_10263() + 0.5, var9.method_10264(), var9.method_10260() + 0.5, 0.7);
      }
   }

   public void method_6270() {
      this.digTicks = 0;
      this.cooldown = 140;
      this.anim.stop(this.bonfie);
      this.bonfie.clearWorkState();
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else {
         return this.bonfie.method_24828() && this.isDiggableBelow();
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.digTicks > 0;
   }

   public boolean method_38846() {
      return true;
   }

   public vh(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6269() {
      this.digTicks = 120;
      this.bonfie.method_5942().method_6340();
      this.anim.play(this.bonfie, 10);
      if (vz.code(this.bonfie, 10) != 0) {
         this.digTicks = Ar.TICKS[10];
      }

      this.bonfie.method_5783(class_3417.field_14616, 0.7F, 1.1F);
   }
}
