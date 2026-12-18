package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.companion.CompanionVariant;

final class uj {
   private List<class_1308> threats;
   private final class_3222 owner;
   private final xY girl;
   private final class_3218 world;

   private boolean specific(String action) {
      return switch (action) {
         case "tangle_mend" -> this.ingredient(class_1802.field_8620, 1) && this.ingredient(class_1802.field_8276, 1);
         case "tangle_resew" -> this.ingredient(class_1802.field_8276, 2);
         case "tangle_stitch" -> this.ingredient(class_1802.field_8276, 1);
         case "nyx_repair" -> this.ingredient(class_1802.field_27063, 1);
         case "ari_cover" -> this.ingredient(class_1802.field_8107, 1);
         case "enni_borrow" -> this.helpfulSister();
         case "makima_contract", "skelliga_aegis", "siera_shield", "femmi_trail_guard" -> !this.owner.method_6059(class_1294.field_5907);
         case "ffoxy_curtain", "enni_mask" -> !this.owner.method_6059(class_1294.field_5905);
         case "enni_wires" -> !this.owner.method_5869()
            && !this.owner.method_5771()
            && this.threats().stream().anyMatch(m -> m.method_5858(this.girl) > 6.25 && m.method_5858(this.girl) <= 256.0);
         case "ankha_ra" -> this.world.method_8530()
            && this.world.method_8311(this.owner.method_24515().method_10084())
            && !this.owner.method_6059(class_1294.field_5910);
         case "makima_formation" -> !this.owner.method_6059(class_1294.field_5910);
         case "ffreddy_party" -> !this.owner.method_6059(class_1294.field_5904);
         case "kaboom_rush" -> !this.girl.method_6059(class_1294.field_5904);
         case "siera_titan" -> this.threats().size() >= 3 && !this.girl.method_6059(class_1294.field_5910);
         case "makima_bang" -> this.aimedThreat() || this.girl.method_5968() != null && this.threats().contains(this.girl.method_5968());
         case "makima_verdict" -> {
            if (!this.aimedThreat(true)
               && !(this.girl.method_5968() instanceof class_1308 var4 && this.threats().contains(var4) && var4.method_6032() <= var4.method_6063() * 0.35F)) {
               yield false;
            }

            yield true;
         }
         case "nyx_sunder" -> this.girl.method_5968() != null && this.threats().contains(this.girl.method_5968());
         case "tsira_herbs" -> this.owner.method_6032() <= this.owner.method_6063() - 4.0F
            || this.owner.method_6059(class_1294.field_5899)
            || this.owner.method_6059(class_1294.field_5920);
         default -> true;
      };
   }

   private boolean aimedThreat(boolean weak) {
      class_243 var2 = this.owner.method_5828(1.0F);
      return this.threats()
         .stream()
         .anyMatch(
            m -> m.method_5858(this.owner) <= 1024.0
               && this.owner.method_6057(m)
               && (!weak || m.method_6032() <= m.method_6063() * 0.35F)
               && m.method_33571().method_1020(this.owner.method_33571()).method_1029().method_1026(var2) >= 0.98
         );
   }

   uj(class_3218 world, xY girl, class_3222 owner) {
      this.world = worldx;
      this.girl = girlx;
      this.owner = ownerx;
   }

   private boolean threat(double range) {
      return this.threats().stream().anyMatch(m -> m.method_5858(this.girl) <= range * range);
   }

   private boolean ingredient(class_1792 item, int amount) {
      int var3 = 0;

      for (int var4 = 0; var4 < this.owner.method_31548().method_5439(); var4++) {
         class_1799 var5 = this.owner.method_31548().method_5438(var4);
         if (var5.method_31574(item)) {
            var3 += var5.method_7947();
         }
      }

      if (this.girl.getVariant() == CompanionVariant.NYX) {
         for (int var6 = 0; var6 < this.girl.getBonfieInventory().method_5439(); var6++) {
            class_1799 var7 = this.girl.getBonfieInventory().method_5438(var6);
            if (var7.method_31574(item)) {
               var3 += var7.method_7947();
            }
         }
      }

      return var3 >= amount;
   }

   private boolean aimedThreat() {
      return this.aimedThreat(false);
   }

   private boolean helpfulSister() {
      List var1 = this.world
         .method_8390(
            xY.class,
            this.girl.method_5829().method_1014(16.0),
            other -> other != this.girl
               && other.method_5805()
               && !other.isPoweredOff()
               && !other.isDlcDormant()
               && other.getVariant().isSisterLocation()
               && other.getVariant() != CompanionVariant.ENNI
         );
      xY var2 = null;

      for (xY var4 : var1) {
         if (var2 == null || var4.method_5858(this.girl) < var2.method_5858(this.girl)) {
            var2 = var4;
         }
      }

      return var2 == null
         ? false
         : var2.getVariant() == CompanionVariant.BALLORA && !this.owner.method_6059(class_1294.field_5924)
            || var2.getVariant() == CompanionVariant.FFREDDY && !this.owner.method_6059(class_1294.field_5898);
   }

   boolean wanted(um entry) {
      String var2 = entry.action();

      boolean var3 = switch (entry.trigger()) {
         case COMBAT -> this.threat(uk.range(var2));
         case AIMED_COMBAT -> this.aimedThreat();
         case FINISHER -> this.threats().stream().anyMatch(m -> m.method_6032() <= m.method_6063() * 0.35F);
         case DEFENCE -> this.threat(uk.range(var2));
         case RECOVERY -> this.owner.method_6032() <= this.owner.method_6063() - 4.0F || uk.harmful(this.owner);
         case FALL -> this.owner.field_6017 > 2.5F
            && this.owner.method_18798().field_1351 < -0.15
            && !this.owner.method_24828()
            && !this.owner.method_6059(class_1294.field_5906)
            && !this.owner.method_6128();
         case DARKNESS -> this.world.method_22339(this.owner.method_24515()) < 7 && !this.owner.method_6059(class_1294.field_5925);
         case REPAIR -> uk.damaged(this.owner.method_6047(), 0.25F);
         case SELF_REPAIR -> this.girl.getDurability() < 60;
         case ANIMAL_CARE -> !this.world
            .method_8390(
               class_1429.class,
               this.girl.method_5829().method_1014(12.0),
               animal -> animal.method_5805() && animal.method_6032() < animal.method_6063() - 2.0F
            )
            .isEmpty();
         case NEVER, NATIVE -> false;
      };
      return var3 && this.specific(var2);
   }

   private List<class_1308> threats() {
      if (this.threats == null) {
         this.threats = this.world
            .method_8390(
               class_1308.class,
               this.girl.method_5829().method_1014(24.0),
               m -> m instanceof class_1569
                  && m.method_5805()
                  && !m.method_5722(this.owner)
                  && !m.method_5722(this.girl)
                  && (m.method_5968() == this.owner || m.method_5968() == this.girl || m == this.girl.method_5968() || m == this.owner.method_6065())
                  && this.girl.method_6057(m)
            )
            .stream()
            .limit(16L)
            .toList();
      }

      return this.threats;
   }
}
