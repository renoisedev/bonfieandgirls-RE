package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.minigame.GameDifficulty;

public final class jI extends iX {
   public static GameDifficulty runnerDifficulty() {
      return jF.runnerDifficulty();
   }

   protected void method_25426() {
      CompanionVariant var1 = companionVariant(this.entityId);
      boolean var2 = var1 == CompanionVariant.NILE;
      boolean var3 = var1 == CompanionVariant.CELESTIA;
      boolean var4 = var1 == CompanionVariant.SAMMY || var1 == CompanionVariant.POPPI;
      boolean var5 = var1 != null && var1.hasSisterKit();
      boolean var6 = var1 == CompanionVariant.TANGLE;
      boolean var7 = var1 != null && var1.isMobGirl();
      this.beginPanel(6 + (var2 ? 1 : 0) + (var4 ? 1 : 0) + (var3 ? 1 : 0) + (var5 ? 1 : 0) + (var6 ? 1 : 0) + (var7 ? 1 : 0), 224);
      if (var4) {
         this.row(
            var1 == CompanionVariant.SAMMY ? "bonfie.sammy.mechanics.tab" : "bonfie.poppi.mechanics.tab",
            new class_1799(var1 == CompanionVariant.SAMMY ? class_1802.field_8407 : class_1802.field_8865),
            button -> this.field_22787.method_1507(new hl(this.entityId))
         );
      }

      if (var2) {
         this.row("bonfie.nile.blessing.tab", new class_1799(class_1802.field_8862), b -> this.field_22787.method_1507(new iC(this.entityId)));
      }

      if (var3) {
         this.row("bonfie.celestia.powers.tab", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new hf(this.entityId)));
      }

      if (var7) {
         this.row(iy.tabKey(var1), iy.tabIcon(var1), button -> this.field_22787.method_1507(new iy(this.entityId, var1)));
      }

      if (var5) {
         this.row(jx.tabKey(var1), jx.tabIcon(var1), b -> this.field_22787.method_1507(new jx(this.entityId, var1)));
      }

      if (var6) {
         this.row("bonfie.tangle.powers.tab", new class_1799(class_1802.field_8276), b -> this.field_22787.method_1507(new ke(this.entityId)));
      }

      this.automaticAbilitiesRow();
      this.row("bonfie.special_modes.open", new class_1799(class_1802.field_8674), b -> this.field_22787.method_1507(new jH(this.entityId)));
      this.row("bonfie.special_games.open", new class_1799(class_1802.field_17534), b -> this.field_22787.method_1507(new jF(this.entityId)));
      this.row("bonfie.upgrades.open", new class_1799(CH.SNIPER_MODULE), b -> this.field_22787.method_1507(new kt(this.entityId)));
      this.hintRow(
         "bonfie.dimensions.open",
         "bonfie.dimensions.open_hint",
         new class_1799(class_1802.field_8827),
         b -> this.field_22787.method_1507(new hG(this.entityId))
      );
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
   }

   @Override
   protected int trackedSignature() {
      return cR.signature(this.entityId);
   }

   public jI(int entityId) {
      super("bonfie.ui.tab_special_mechanics", speakerName(entityId), "bonfie.ui.tab_special_sub", entityId);
      cR.query(entityId);
   }
}
