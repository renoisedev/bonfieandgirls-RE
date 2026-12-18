package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_6599;
import net.minecraft.class_7919;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class iy extends iX {
   private final CompanionVariant variant;

   private static class_1792 icon(String action) {
      return switch (action) {
         case "nyx_breath" -> class_1802.field_8613;
         case "nyx_stasis", "skelliga_vision" -> class_1802.field_8449;
         case "nyx_meteor" -> class_1802.field_8814;
         case "nyx_sunder" -> class_1802.field_8475;
         case "nyx_ward", "skelliga_aegis" -> class_1802.field_8255;
         case "nyx_analysis" -> class_1802.field_27070;
         case "nyx_gather" -> class_1802.field_8239;
         case "nyx_repair" -> class_1802.field_8782;
         case "skelliga_sonic" -> class_1802.field_38746;
         case "skelliga_throw" -> class_1802.field_8249;
         case "skelliga_roar" -> class_1802.field_39057;
         case "skelliga_slam" -> class_1802.field_37525;
         case "skelliga_challenge" -> class_1802.field_16315;
         case "skelliga_bodyguard" -> class_1802.field_8288;
         case "skelliga_tremor" -> class_1802.field_28101;
         case "skelliga_recovery" -> class_1802.field_8207;
         case "skelliga_mining" -> class_1802.field_8403;
         case "kaboom_charge" -> class_1802.field_8054;
         case "kaboom_burst" -> class_1802.field_8639;
         case "kaboom_rush" -> class_1802.field_8183;
         case "kaboom_emberproof" -> class_1802.field_8135;
         case "kaboom_momentum" -> class_1802.field_8153;
         case "kaboom_cook" -> class_1802.field_8732;
         case "kaboom_mine" -> class_1802.field_8626;
         case "kaboom_ash" -> class_1802.field_8324;
         default -> class_1802.field_8529;
      };
   }

   static String tabKey(CompanionVariant variant) {
      return switch (variantx) {
         case NYX -> "bonfie.nyx.powers.tab";
         case SKELLIGA -> "bonfie.skelliga.powers.tab";
         case KABOOM -> "bonfie.kaboom.powers.tab";
         default -> "bonfie.mob_powers.title";
      };
   }

   protected void method_25426() {
      List var1 = yQ.entries(this.variant.getId());
      this.beginPanel(var1.size() + (this.variant == CompanionVariant.NYX ? 2 : 1), 260);

      for (yN var3 : var1) {
         class_5250 var4 = class_2561.method_43471(var3.titleKey());
         class_5250 var5 = var3.passive() ? class_2561.method_43469("bonfie.mob_powers.passive", new Object[]{var4}) : var4;
         class_5250 var6 = var4.method_27661().method_27693("\n").method_10852(class_2561.method_43471(var3.descriptionKey()));
         int[] var7 = this.reserveRow();
         iU var8 = new iU(
            this.field_22793,
            var7[0],
            var7[1],
            var7[2],
            var7[3],
            var5,
            button -> this.sendString(Ev.REQUEST_ACTION, var3.action()),
            new class_1799(icon(var3.action())),
            this.pal(),
            var3.passive()
         );
         var8.field_22763 = !var3.passive();
         var8.method_47400(class_7919.method_47407(var6));
         this.method_37063(var8);
      }

      if (this.variant == CompanionVariant.NYX) {
         int[] var9 = this.reserveRow();
         iU var10 = new iU(
            this.field_22793,
            var9[0],
            var9[1],
            var9[2],
            var9[3],
            class_2561.method_43471("bonfie.nyx.flight.controls.title"),
            button -> this.field_22787.method_1507(new class_6599(this, this.field_22787.field_1690)),
            new class_1799(class_1802.field_8153),
            this.pal(),
            false
         );
         var10.method_47400(
            class_7919.method_47407(
               class_2561.method_43469(
                  "bonfie.nyx.flight.controls.description",
                  new Object[]{
                     this.field_22787.field_1690.field_1903.method_16007(),
                     oA.flightUpBoundKey(),
                     oA.flightDownBoundKey(),
                     oA.flightDescendBoundKey(),
                     this.field_22787.field_1690.field_1894.method_16007(),
                     dw.runBoundKey(),
                     dw.bulletBoundKey(),
                     dw.missileBoundKey(),
                     oA.dashBoundKey()
                  }
               )
            )
         );
         this.method_37063(var10);
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), button -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   public iy(int entityId, CompanionVariant variant) {
      super(tabKey(variantx), speakerName(entityId), "bonfie.mob_powers.sub", entityId);
      this.variant = variantx;
   }

   static class_1799 tabIcon(CompanionVariant variant) {
      return new class_1799(switch (variantx) {
         case NYX -> class_1802.field_8613;
         case SKELLIGA -> class_1802.field_28101;
         case KABOOM -> class_1802.field_8054;
         default -> class_1802.field_8529;
      });
   }
}
