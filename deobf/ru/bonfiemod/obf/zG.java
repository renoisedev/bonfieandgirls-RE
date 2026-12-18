package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1297;
import net.minecraft.class_1352;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class zG extends class_1352 {
   private final xY springy;
   private int rageCalmUntil;
   private class_3222 player;
   private zF kind;
   private int repath;
   private int struckAt = -1;
   private int ticks;
   private GirlEntity victim;
   private int scanIn;

   public void method_6270() {
      zE.boost(this.springy, false);
      this.springy.method_5942().method_6340();
      if (this.kind == zF.RAGE) {
         this.rageCalmUntil = this.springy.field_6012 + 300;
      }

      this.kind = null;
      this.victim = null;
      this.player = null;
      this.struckAt = -1;
   }

   public zG(xY springy) {
      this.springy = springyx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.springy.method_37908() instanceof class_3218 var1) {
         this.ticks++;
         Object var8 = this.kind == zF.RAGE ? this.player : this.victim;
         if (var8 != null) {
            this.springy.method_5988().method_6226((class_1297)var8, 40.0F, 40.0F);
            if (this.struckAt >= 0) {
               this.springy.method_5942().method_6340();
            } else {
               double var3 = this.kind == zF.RAGE ? 2.4 : 2.6;
               if (this.springy.method_5858((class_1297)var8) <= var3 * var3) {
                  this.struckAt = this.ticks;
                  this.springy.method_5942().method_6340();
                  this.springy.method_5951((class_1297)var8, 90.0F, 90.0F);
                  long var5 = zr.now(var1);
                  if (this.kind == zF.RAGE) {
                     zE.interrupt(this.victim, this.player);
                     this.springy.requestActionForced("vilma_face_punch");
                     class_3222 var7 = this.player;
                     zQ.later(var5, 13, () -> zE.punch(this.springy, var7));
                  } else {
                     zQ.holdAxe(this.springy, var5);
                     this.springy.requestActionForced("vilma_axe_swing");
                     GirlEntity var9 = this.victim;
                     zQ.later(var5, 16, () -> zE.hitGirl(this.springy, var9));
                  }
               } else {
                  if (--this.repath <= 0) {
                     this.repath = 5;
                     this.springy.method_5942().method_6335((class_1297)var8, this.kind == zF.RAGE ? 1.8 : 1.6);
                  }
               }
            }
         }
      }
   }

   public boolean method_38846() {
      return true;
   }

   private boolean ableNow() {
      return zz.isScary(this.springy)
         && this.springy.method_5968() == null
         && !this.springy.isHeldStill()
         && !zr.busy(this.springy)
         && !zD.isKiller(this.springy);
   }

   public void method_6269() {
      this.ticks = 0;
      this.repath = 0;
      this.struckAt = -1;
      this.springy.method_24346(false);
      this.springy.method_6179(false);
      zE.boost(this.springy, true);
      if (this.kind == zF.HUNT && this.springy.method_37908() instanceof class_3218 var1) {
         zQ.holdAxe(this.springy, zr.now(var1));
      }
   }

   public boolean method_6264() {
      if (this.springy.method_37908() instanceof class_3218 var1) {
         if (this.springy.getVariant() == CompanionVariant.VILMA && --this.scanIn <= 0) {
            this.scanIn = 10;
            if (this.ableNow()
               && this.springy.method_35057() instanceof class_3222 var8
               && var8.method_37908() == var1
               && var8.method_5805()
               && !var8.method_7325()) {
               double var9 = var8.method_5858(this.springy);
               if (this.springy.field_6012 >= this.rageCalmUntil && var9 <= 400.0 && this.springy.method_6057(var8) && !zD.active(var8) && !zy.active(var8)) {
                  GirlEntity var5 = zE.contactPartner(var8, this.springy);
                  if (var5 != null) {
                     this.kind = zF.RAGE;
                     this.player = var8;
                     this.victim = var5;
                     return true;
                  }
               }

               long var10 = zr.now(var1);
               if (!(var9 > 1024.0) && !Gu.watching(var8) && zE.huntDue(this.springy, var10)) {
                  GirlEntity var7 = zE.pickVictim(this.springy);
                  if (var7 == null) {
                     zE.scheduleNextHunt(this.springy, var10, 400, 1);
                     return false;
                  } else {
                     zE.scheduleNextHunt(this.springy, var10, 3600, 3600);
                     this.kind = zF.HUNT;
                     this.victim = var7;
                     this.player = var8;
                     return true;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean method_6266() {
      if (this.kind == null || !zz.isScary(this.springy)) {
         return false;
      } else if (this.struckAt >= 0) {
         int var1 = this.kind == zF.RAGE ? 28 : 28;
         return this.ticks - this.struckAt < var1;
      } else if (!this.ableNow()) {
         return false;
      } else {
         return this.kind == zF.RAGE
            ? this.ticks < 200
               && this.player != null
               && this.player.method_5805()
               && this.player.method_37908() == this.springy.method_37908()
               && zE.inContactWith(this.victim, this.player)
            : this.ticks < 240
               && this.victim != null
               && this.victim.method_37908() == this.springy.method_37908()
               && zE.canBeVictim(this.victim, this.springy)
               && this.victim.method_5858(this.springy) < 576.0;
      }
   }
}
