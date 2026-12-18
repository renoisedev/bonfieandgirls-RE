package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.StakeItem;

public class jK extends iX {
   public static void refresh() {
      ClientPlayNetworking.send(Ev.REQUEST_STAKE, PacketByteBufs.create());
   }

   public jK(int entityId) {
      super("bonfie.game.stake_title", speakerName(entityId), "bonfie.game.stake_subtitle", entityId);
   }

   private void choose(StakeItem item) {
      class_2540 var2 = PacketByteBufs.create();
      var2.method_10788(item == null ? "" : item.getId(), 32);
      ClientPlayNetworking.send(Ev.SET_STAKE, var2);
   }

   private class_2561 label(StakeItem item, int amount, StakeItem current) {
      class_5250 var4 = class_2561.method_43469("bonfie.game.stake_row_item", new Object[]{item.displayName(), amount});
      if (item == current) {
         return class_2561.method_43469("bonfie.game.stake_chosen", new Object[]{var4}).method_27692(class_124.field_1060);
      } else {
         return this.owned(item) < amount
            ? var4.method_27661().method_27693(" ").method_10852(class_2561.method_43471("bonfie.game.stake_short")).method_27692(class_124.field_1063)
            : var4;
      }
   }

   protected void method_25426() {
      StakeItem var1 = de.stake();
      GameDifficulty var2 = iu.difficulty();
      int var3 = var2.stakeAmount();
      StakeItem[] var4 = StakeItem.values();
      this.beginPanel(var4.length + (var1 == null ? 3 : 4), 260);
      this.infoRow(
         var1 == null
            ? class_2561.method_43471("bonfie.game.stake_off").method_27692(class_124.field_1080)
            : class_2561.method_43469("bonfie.game.stake_current", new Object[]{var3, var1.displayName()}).method_27692(class_124.field_1060),
         new class_1799(var1 == null ? class_1802.field_8077 : var1.getItem())
      );
      this.infoRow(class_2561.method_43471("bonfie.game.stake_rules").method_27692(class_124.field_1080), new class_1799(class_1802.field_8407));

      for (StakeItem var8 : var4) {
         this.row(this.label(var8, var3, var1), var8.icon(), b -> this.choose(var8));
      }

      if (var1 != null) {
         this.row(
            class_2561.method_43471("bonfie.game.stake_cancel").method_27692(class_124.field_1061),
            new class_1799(class_1802.field_8077),
            b -> this.choose(null)
         );
      }

      this.row("bonfie.game.close", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iu(this.entityId)));
   }

   private int owned(StakeItem item) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 == null) {
         return 0;
      } else {
         int var3 = 0;

         for (int var4 = 0; var4 < var2.field_1724.method_31548().method_5439(); var4++) {
            class_1799 var5 = var2.field_1724.method_31548().method_5438(var4);
            if (var5.method_31574(item.getItem())) {
               var3 += var5.method_7947();
            }
         }

         return var3;
      }
   }
}
