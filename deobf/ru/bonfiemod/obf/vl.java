package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1321;
import net.minecraft.class_1352;
import net.minecraft.class_1451;
import net.minecraft.class_1493;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class vl extends class_1352 {
   private static final double FEED_DISTANCE_SQ = 4.0;
   private final GirlEntity bonfie;
   private int approachTicks;
   private class_1321 targetPet;
   private int cooldown;
   private static final int APPROACH_TIMEOUT = 300;
   private static final int FEED_COOLDOWN = 600;
   private static final double SEARCH_RADIUS = 16.0;
   private int repathTimer;
   private static final int REPATH_INTERVAL = 10;
   private static final double LOSE_DISTANCE_SQ = 576.0;

   public boolean method_6266() {
      return this.targetPet != null
         && this.targetPet.method_5805()
         && this.approachTicks < 300
         && this.bonfie.method_5858(this.targetPet) < 576.0
         && this.isModeAllowed();
   }

   private boolean isModeAllowed() {
      if (this.bonfie.isLyingInBed() || this.bonfie.method_24345()) {
         return false;
      } else if (this.bonfie.method_5968() != null) {
         return false;
      } else {
         BonfieMode var1 = this.bonfie.getMode();
         return var1 == BonfieMode.WANDER || var1 == BonfieMode.CARETAKER;
      }
   }

   public vl(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isModeAllowed()) {
         return false;
      } else if (this.bonfie.method_35057() == null) {
         return false;
      } else {
         List var1 = this.bonfie
            .method_37908()
            .method_8390(
               class_1321.class,
               this.bonfie.method_5829().method_1014(16.0),
               e -> (e instanceof class_1493 || e instanceof class_1451)
                  && e.method_5805()
                  && e.method_6181()
                  && this.bonfie.method_35057().equals(e.method_35057())
            );
         if (var1.isEmpty()) {
            return false;
         } else {
            this.targetPet = (class_1321)var1.get(this.bonfie.method_6051().method_43048(var1.size()));
            return true;
         }
      }
   }

   public void method_6270() {
      this.targetPet = null;
      this.bonfie.method_5942().method_6340();
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   private void feed() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.requestAction("feed_pet");
      float var1 = this.targetPet instanceof class_1493 ? 4.0F : 2.0F;
      if (this.targetPet.method_6032() < this.targetPet.method_6063()) {
         this.targetPet.method_6025(var1);
      }

      if (this.bonfie.method_37908() instanceof class_3218 var2) {
         var2.method_14199(
            EW.CONTACT_HEART, this.targetPet.method_23317(), this.targetPet.method_23323(0.8), this.targetPet.method_23321(), 3, 0.25, 0.25, 0.25, 0.02
         );
      }

      this.targetPet.method_5783(this.targetPet instanceof class_1493 ? class_3417.field_14922 : class_3417.field_14741, 0.6F, 1.0F);
   }

   public void method_6268() {
      if (this.targetPet != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_35111(this.targetPet);
         if (this.bonfie.method_5858(this.targetPet) > 4.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6335(this.targetPet, 0.9);
            }
         } else {
            this.feed();
            this.cooldown = 600;
            this.targetPet = null;
         }
      }
   }
}
