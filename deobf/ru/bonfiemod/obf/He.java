package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2540;
import net.minecraft.class_3222;

public final class He extends class_1703 {
   private final class_1263 modules;
   private final int entityId;
   private final EnumSet<Ct> installedAtOpen;
   private static final int MODULE_SLOTS = 6;
   private final GirlEntity girl;

   public void method_7595(class_1657 player) {
      super.method_7595(player);
      this.modules.method_5432(player);
      if (this.girl != null && !player.method_37908().field_9236) {
         this.girl.syncModuleState();
         if (player instanceof class_3222 var2) {
            for (Ct var6 : Ct.values()) {
               if (!this.installedAtOpen.contains(var6) && this.girl.getModuleInventory().has(var6)) {
                  this.girl.onModuleInstalled(var2, var6);
               }
            }
         }

         if (!this.girl.hasSniperModule()) {
            this.girl.setSniperMode(false);
         }
      }
   }

   public int getEntityId() {
      return this.entityId;
   }

   public boolean method_7597(class_1657 player) {
      return this.girl == null || this.girl.method_5805() && this.girl.method_6171(player) && !this.girl.isInNovelScene();
   }

   public He(int syncId, class_1661 playerInventory, GirlEntity girl) {
      this(syncId, playerInventory, girlx.getModuleInventory(), girlx.method_5628(), girlx);
   }

   private He(int syncId, class_1661 playerInventory, class_1263 modules, int entityId, GirlEntity girl) {
      super(Hf.GIRL_MODULES, syncId);
      this.modules = modulesx;
      this.girl = girlx;
      this.entityId = entityIdx;
      this.installedAtOpen = modulesx instanceof Ab var6 ? var6.installedKinds() : EnumSet.noneOf(Ct.class);
      method_17359(modulesx, 6);
      modulesx.method_5435(playerInventory.field_7546);
      this.method_7621(new Hd(modulesx, 0, 18, 38));
      this.method_7621(new Hd(modulesx, 1, 18, 62));
      this.method_7621(new Hd(modulesx, 2, 18, 86));
      this.method_7621(new Hd(modulesx, 3, 140, 38));
      this.method_7621(new Hd(modulesx, 4, 140, 62));
      this.method_7621(new Hd(modulesx, 5, 140, 86));

      for (int var8 = 0; var8 < 3; var8++) {
         for (int var7 = 0; var7 < 9; var7++) {
            this.method_7621(new class_1735(playerInventory, var7 + var8 * 9 + 9, 8 + var7 * 18, 210 + var8 * 18));
         }
      }

      for (int var9 = 0; var9 < 9; var9++) {
         this.method_7621(new class_1735(playerInventory, var9, 8 + var9 * 18, 268));
      }
   }

   public class_1799 method_7601(class_1657 player, int index) {
      class_1799 var3 = class_1799.field_8037;
      class_1735 var4 = (class_1735)this.field_7761.get(index);
      if (var4 != null && var4.method_7681()) {
         class_1799 var5 = var4.method_7677();
         var3 = var5.method_7972();
         if (index < 6) {
            if (!this.method_7616(var5, 6, this.field_7761.size(), true)) {
               return class_1799.field_8037;
            }
         } else if (!this.method_7616(var5, 0, 6, false)) {
            return class_1799.field_8037;
         }

         if (var5.method_7960()) {
            var4.method_48931(class_1799.field_8037);
         } else {
            var4.method_7668();
         }

         return var3;
      } else {
         return var3;
      }
   }

   public He(int syncId, class_1661 playerInventory, class_2540 buf) {
      this(syncId, playerInventory, new class_1277(6), buf.readInt(), null);
   }
}
