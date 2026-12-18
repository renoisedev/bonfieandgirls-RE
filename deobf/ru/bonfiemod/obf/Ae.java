package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import ru.bonfiemod.entity.tech.TechFault;

public final class Ae {
   private int nextRepairAge;
   public static final int REPAIR_GAIN = 4;
   private static final int REPAIR_COOLDOWN = 20;
   private final GirlEntity girl;

   public Ae(GirlEntity girl) {
      this.girl = girlx;
   }

   public int faultMask() {
      return this.girl.getTechFaults();
   }

   public static int wanted(int durability) {
      if (durability >= 80) {
         return 0;
      } else if (durability < 30) {
         return 12;
      } else {
         int var1 = 80 - durability;
         return Math.max(0, Math.min(12, (var1 + 4 - 1) / 4));
      }
   }

   public String refusalKey() {
      return this.girl.getDurability() >= 80 ? "bonfie.tech.refuse_healthy" : "bonfie.tech.refuse_inside";
   }

   public boolean available() {
      int var1 = this.girl.getDurability();
      return var1 >= 30 && var1 < 80;
   }

   public boolean repair(class_3222 player, TechFault fault) {
      if (fault == null || !this.girl.method_6171(player)) {
         return false;
      } else if (this.girl.refuseRepair(player)) {
         return false;
      } else if (this.girl.method_5858(player) > 64.0) {
         return false;
      } else if (!this.girl.isMenuFocused()) {
         return false;
      } else if (!this.available() || !this.isBroken(fault)) {
         return false;
      } else if (this.girl.field_6012 < this.nextRepairAge) {
         return false;
      } else {
         this.nextRepairAge = this.girl.field_6012 + 20;
         this.girl.setTechFaults(this.faultMask() & ~fault.bit());
         this.girl.getDurabilityComponent().repair(4);
         this.girl.requestAction("nod_smile");
         this.girl.sayTo(player, class_2561.method_43471(fault.doneKey()));
         this.girl.method_5783(class_3417.field_26980, 0.7F, 1.4F);
         this.refresh();
         return true;
      }
   }

   public boolean isBroken(TechFault fault) {
      return fault != null && (this.faultMask() & fault.bit()) != 0;
   }

   private int pick(int allowed) {
      int var2 = 0;

      for (int var3 = 0; var3 < 12; var3++) {
         if ((allowed & 1 << var3) != 0) {
            var2++;
         }
      }

      if (var2 == 0) {
         return -1;
      } else {
         int var5 = this.girl.method_6051().method_43048(var2);

         for (int var4 = 0; var4 < 12; var4++) {
            if ((allowed & 1 << var4) != 0 && var5-- == 0) {
               return var4;
            }
         }

         return -1;
      }
   }

   public void refresh() {
      if (!this.girl.method_37908().field_9236) {
         int var1 = wanted(this.girl.getDurability());
         int var2 = this.faultMask();

         int var3;
         for (var3 = Integer.bitCount(var2); var3 < var1; var3++) {
            int var4 = this.pick(~var2);
            if (var4 < 0) {
               break;
            }

            var2 |= 1 << var4;
         }

         while (var3 > var1) {
            int var5 = this.pick(var2);
            if (var5 < 0) {
               break;
            }

            var2 &= ~(1 << var5);
            var3--;
         }

         if (var2 != this.faultMask()) {
            this.girl.setTechFaults(var2);
         }
      }
   }

   public int brokenCount() {
      return Integer.bitCount(this.faultMask());
   }
}
