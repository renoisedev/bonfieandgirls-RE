package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;

public final class hk extends iX {
   private void chore(String key, class_1799 icon, byte chore) {
      this.row(key, icon, b -> {
         this.sendByte(Ev.SET_CHORE, chore);
         this.method_25419();
      });
   }

   protected void method_25426() {
      this.beginPanel(7, 224);
      GirlEntity var1 = this.girl();
      boolean var2 = var1 == null || var1.choresOnOwn();
      this.row(
         class_2561.method_43469("bonfie.ui.row_chores_own", new Object[]{class_2561.method_43471(var2 ? "bonfie.ui.on" : "bonfie.ui.off")}),
         new class_1799(class_1802.field_8557),
         b -> this.sendByte(Ev.SET_CHORE, 15)
      );
      this.chore("bonfie.chore.dust", new class_1799(class_1802.field_8153), (byte)5);
      this.chore("bonfie.chore.sweep", new class_1799(CH.CARE_BROOM), (byte)1);
      this.chore("bonfie.chore.wipe", new class_1799(CH.CARE_RAG), (byte)2);
      this.chore("bonfie.chore.water", new class_1799(CH.WATERING_CAN), (byte)3);
      this.chore("bonfie.chore.mop", new class_1799(class_1802.field_8705), (byte)4);
      this.row("bonfie.care_task_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }

   public hk(int entityId) {
      super("bonfie.chore_screen.title", speakerName(entityId), "bonfie.chore_screen.hint", entityId);
   }

   @Override
   protected int trackedSignature() {
      GirlEntity var1 = this.girl();
      return var1 == null ? -1 : (var1.choresOnOwn() ? 1 : 0);
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }
}
