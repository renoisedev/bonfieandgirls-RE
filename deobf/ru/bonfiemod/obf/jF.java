package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.minigame.GameDifficulty;

public final class jF extends iX {
   private static GameDifficulty pattyDifficulty = GameDifficulty.NORMAL;
   private static GameDifficulty runnerDifficulty = GameDifficulty.NORMAL;
   private static GameDifficulty rpsDifficulty = GameDifficulty.NORMAL;

   protected void method_25426() {
      boolean var1 = this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var2
         && Fb.available(var2);
      this.beginPanel(2 + (var1 ? 2 : 0), 224);

      for (jD var5 : jD.values()) {
         if (var5 == jD.RUNNER || var1) {
            this.row(class_2561.method_43471(var5.nameKey), new class_1799(var5.icon), b -> this.field_22787.method_1507(new jE(this.entityId, var5)));
         }
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   static GameDifficulty runnerDifficulty() {
      return runnerDifficulty;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jI(this.entityId));
      }
   }

   public jF(int entityId) {
      super("bonfie.special_games.title", speakerName(entityId), "bonfie.special_games.subtitle", entityId);
   }
}
