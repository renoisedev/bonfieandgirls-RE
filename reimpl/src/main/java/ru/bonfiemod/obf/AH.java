package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_1297;
import ru.bonfiemod.obf.GirlEntity;

public final class AH {
   int lastMissingTick = Integer.MIN_VALUE;
   static final double OWNER_REACH = 16.0;
   static final int MIN_GAP_TICKS = 600;
   boolean pauseTold;
   final String task;

   String key(String string) {
        return ("bonfie.work." + ((String)string) + "." + (this.task));
    }

   public AH(String task) {
      this.task = task;
   }

   public void pause(GirlEntity girl, int ticksLeft) {
      if (!this.pauseTold && ticksLeft > 0) {
         if (ownerNear(girl)) {
            this.pauseTold = true;
            girl.speakToOwner(class_2561.method_43469(this.key("pause"), new Object[]{Math.max(1, ticksLeft / 20)}), 600);
         }
      }
   }

   static boolean ownerNear(GirlEntity girl) {
      return girl.method_35057() != null && girl.method_35057().method_37908() == girl.method_37908() && girl.method_35057().method_5858(girl) <= 256.0;
   }

   public void newPause() {
      this.pauseTold = false;
   }

   public void missing(GirlEntity girl, String roomKey) {
      if (this.lastMissingTick == Integer.MIN_VALUE || girl.field_6012 - this.lastMissingTick >= 600) {
         if (ownerNear(girl)) {
            this.lastMissingTick = girl.field_6012;
            class_5250 var3 = roomKey == null
               ? class_2561.method_43471(this.key("missing"))
               : class_2561.method_43469(this.key("missing_room"), new Object[]{class_2561.method_43471(roomKey)});
            girl.speakToOwner(var3, 600);
         }
      }
   }
}
