package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1686;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_1847;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.memory.MemoryKind;

public class vj extends class_1352 {
   private static final double RADIUS_SQ = 1024.0;
   private final GirlEntity bonfie;
   private int throwDelayTicks;
   private static final float HP_TRIGGER = 6.0F;
   private static final int THROW_COOLDOWN_TICKS = 400;
   private int cooldown;
   private class_1309 owner;

   private void throwHealingPotion() {
      if (!this.bonfie.method_37908().field_9236) {
         class_1799 var1 = class_1844.method_8061(new class_1799(class_1802.field_8436), class_1847.field_8980);
         class_1686 var2 = new class_1686(this.bonfie.method_37908(), this.bonfie);
         var2.method_16940(var1);
         class_243 var3 = new class_243(this.bonfie.method_23317(), this.bonfie.method_23320() - 0.1, this.bonfie.method_23321());
         class_243 var4 = this.owner.method_19538().method_1031(0.0, 0.5, 0.0);
         class_243 var5 = var4.method_1020(var3).method_1029();
         double var6 = var3.method_1022(var4);
         double var8 = Math.min(0.35, var6 * 0.05);
         var2.method_23327(var3.field_1352, var3.field_1351, var3.field_1350);
         var2.method_7485(var5.field_1352 * 0.5, var5.field_1351 * 0.5 + var8, var5.field_1350 * 0.5, 0.5F, 1.0F);
         this.bonfie.method_37908().method_8649(var2);
      }
   }

   public void method_6269() {
      if (this.owner instanceof class_3222 var1) {
         ca.speakHealConcern(var1, this.bonfie);
      }

      this.bonfie.remember(MemoryKind.RESCUE);
   }

   public void method_6268() {
      if (this.owner != null) {
         double var1 = this.bonfie.method_5858(this.owner);
         if (var1 > 20.25) {
            this.bonfie.method_5942().method_6335(this.owner, 1.2);
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.method_5988().method_35111(this.owner);
            if (--this.throwDelayTicks <= 0) {
               this.bonfie.requestAction("throw_potion");
               this.throwHealingPotion();
               this.owner.method_6025(10.0F);
               this.cooldown = 400;
               this.owner = null;
            }
         }
      }
   }

   public boolean method_6266() {
      if (this.owner != null && this.owner.method_5805()) {
         if (this.owner.method_6032() > 12.0F) {
            return false;
         } else {
            return this.bonfie.method_5858(this.owner) > 1536.0 ? false : this.throwDelayTicks > 0;
         }
      } else {
         return false;
      }
   }

   public vj(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6270() {
      this.owner = null;
      this.throwDelayTicks = 0;
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed()) {
         return false;
      } else if (!this.bonfie.method_6181()) {
         return false;
      } else if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 != null && var1.method_5805()) {
            if (var1.method_6032() > 6.0F) {
               return false;
            } else if (zQ.refusesToHeal(this.bonfie, var1)) {
               return false;
            } else if (this.bonfie.method_5858(var1) > 1024.0) {
               return false;
            } else {
               this.owner = var1;
               this.throwDelayTicks = 6;
               return true;
            }
         } else {
            return false;
         }
      }
   }
}
