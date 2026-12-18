package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class jx extends iX {
   private final CompanionVariant variant;

   protected void method_25426() {
      Object[][] var1 = this.powers();
      boolean var2 = hasFacePanels(this.variant);
      this.beginPanel(var1.length + (var2 ? 4 : 3), 252);

      for (Object[] var6 : var1) {
         String var7 = (String)var6[0];
         boolean var8 = "ballora_dance".equals(var7) && this.balloraDancing();
         this.hintRow(
            var8 ? "bonfie.request.ballora_dance_stop" : (String)var6[1],
            (String)var6[2],
            new class_1799(var8 ? class_1802.field_16315 : (class_1792)var6[3]),
            b -> this.sendString(Ev.REQUEST_ACTION, var7)
         );
      }

      switch (this.variant) {
         case FFREDDY:
            this.hintRow("bonfie.ffreddy.powers.passive", "bonfie.ffreddy.powers.hint.passive", new class_1799(class_1802.field_8288), b -> {});
            this.hintRow("bonfie.ffreddy.powers.traits", "bonfie.ffreddy.powers.hint.traits", new class_1799(class_1802.field_39057), b -> {});
            break;
         case FFOXY:
            this.hintRow("bonfie.ffoxy.powers.passive", "bonfie.ffoxy.powers.hint.passive", new class_1799(class_1802.field_8449), b -> {});
            this.hintRow("bonfie.ffoxy.powers.traits", "bonfie.ffoxy.powers.hint.traits", new class_1799(class_1802.field_8810), b -> {});
            break;
         case LOLBIT:
            this.hintRow("bonfie.lolbit.powers.passive", "bonfie.lolbit.powers.hint.passive", new class_1799(class_1802.field_8153), b -> {});
            this.hintRow("bonfie.lolbit.powers.traits", "bonfie.lolbit.powers.hint.traits", new class_1799(class_1802.field_8857), b -> {});
            break;
         case ANKHA:
            this.hintRow("bonfie.ankha.powers.passive", "bonfie.ankha.powers.hint.passive", new class_1799(class_1802.field_8183), b -> {});
            this.hintRow("bonfie.ankha.powers.traits", "bonfie.ankha.powers.hint.traits", new class_1799(class_1802.field_16314), b -> {});
            break;
         case VILMA:
            this.hintRow("bonfie.vilma.powers.passive", "bonfie.vilma.powers.hint.passive", new class_1799(class_1802.field_8814), b -> {});
            this.hintRow("bonfie.vilma.powers.traits", "bonfie.vilma.powers.hint.traits", new class_1799(class_1802.field_8245), b -> {});
            break;
         case ELIZA:
            this.hintRow("bonfie.eliza.powers.passive", "bonfie.eliza.powers.hint.passive", new class_1799(class_1802.field_19058), b -> {});
            this.hintRow("bonfie.eliza.powers.traits", "bonfie.eliza.powers.hint.traits", new class_1799(class_1802.field_8264), b -> {});
            break;
         case ENNI:
            this.hintRow("bonfie.enni.powers.passive", "bonfie.enni.powers.hint.passive", new class_1799(class_1802.field_8725), b -> {});
            this.hintRow("bonfie.enni.powers.traits", "bonfie.enni.powers.hint.traits", new class_1799(class_1802.field_8330), b -> {});
            break;
         case FLUTTERSHY:
            this.hintRow("bonfie.fluttershy.powers.passive", "bonfie.fluttershy.powers.hint.passive", new class_1799(class_1802.field_8626), b -> {});
            this.hintRow("bonfie.fluttershy.powers.traits", "bonfie.fluttershy.powers.hint.traits", new class_1799(class_1802.field_8317), b -> {});
            break;
         case RORRE:
            this.hintRow("bonfie.rorre.powers.passive", "bonfie.rorre.powers.hint.passive", new class_1799(class_1802.field_8857), b -> {});
            this.hintRow("bonfie.rorre.powers.traits", "bonfie.rorre.powers.hint.traits", new class_1799(class_1802.field_8529), b -> {});
            break;
         case TSIRA:
            this.hintRow("bonfie.tsira.powers.passive", "bonfie.tsira.powers.hint.passive", new class_1799(class_1802.field_17524), b -> {});
            this.hintRow("bonfie.tsira.powers.traits", "bonfie.tsira.powers.hint.traits", new class_1799(class_1802.field_8471), b -> {});
            break;
         case MAKIMA:
            this.hintRow("bonfie.makima.powers.passive", "bonfie.makima.powers.hint.passive", new class_1799(class_1802.field_8255), b -> {});
            this.hintRow("bonfie.makima.powers.traits", "bonfie.makima.powers.hint.traits", new class_1799(class_1802.field_8529), b -> {});
            break;
         case FEMMI:
            this.hintRow("bonfie.femmi.powers.passive", "bonfie.femmi.powers.hint.passive", new class_1799(class_1802.field_8370), b -> {});
            this.hintRow("bonfie.femmi.powers.traits", "bonfie.femmi.powers.hint.traits", new class_1799(class_1802.field_39057), b -> {});
            break;
         default:
            this.hintRow("bonfie.ballora.powers.passive", "bonfie.ballora.powers.hint.passive", new class_1799(class_1802.field_28101), b -> {});
            this.hintRow("bonfie.ballora.powers.traits", "bonfie.ballora.powers.hint.traits", new class_1799(class_1802.field_8565), b -> {});
      }

      if (var2) {
         this.hintRow(
            "bonfie.sister_face.tab",
            "bonfie.sister_face.hint.tab",
            new class_1799(class_1802.field_8241),
            b -> this.field_22787.method_1507(new jv(this.entityId, this.variant))
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
   }

   private static String titleKey(CompanionVariant v) {
      return switch (v) {
         case FFREDDY -> "bonfie.ffreddy.powers.title";
         case FFOXY -> "bonfie.ffoxy.powers.title";
         case LOLBIT -> "bonfie.lolbit.powers.title";
         case ANKHA -> "bonfie.ankha.powers.title";
         case VILMA -> "bonfie.vilma.powers.title";
         case ELIZA -> "bonfie.eliza.powers.title";
         case ENNI -> "bonfie.enni.powers.title";
         case FLUTTERSHY -> "bonfie.fluttershy.powers.title";
         case RORRE -> "bonfie.rorre.powers.title";
         case TSIRA -> "bonfie.tsira.powers.title";
         case MAKIMA -> "bonfie.makima.powers.title";
         case FEMMI -> "bonfie.femmi.powers.title";
         default -> "bonfie.ballora.powers.title";
      };
   }

   private static String subKey(CompanionVariant v) {
      return switch (v) {
         case FFREDDY -> "bonfie.ffreddy.powers.sub";
         case FFOXY -> "bonfie.ffoxy.powers.sub";
         case LOLBIT -> "bonfie.lolbit.powers.sub";
         case ANKHA -> "bonfie.ankha.powers.sub";
         case VILMA -> "bonfie.vilma.powers.sub";
         case ELIZA -> "bonfie.eliza.powers.sub";
         case ENNI -> "bonfie.enni.powers.sub";
         case FLUTTERSHY -> "bonfie.fluttershy.powers.sub";
         case RORRE -> "bonfie.rorre.powers.sub";
         case TSIRA -> "bonfie.tsira.powers.sub";
         case MAKIMA -> "bonfie.makima.powers.sub";
         case FEMMI -> "bonfie.femmi.powers.sub";
         default -> "bonfie.ballora.powers.sub";
      };
   }

   public jx(int entityId, CompanionVariant variant) {
      super(titleKey(variantx), speakerName(entityId), subKey(variantx), entityId);
      this.variant = variantx;
   }

   private Object[][] powers() {
      return uo.rows(this.variant.getId());
   }

   public static class_1799 tabIcon(CompanionVariant v) {
      return new class_1799(switch (v) {
         case FFREDDY -> class_1802.field_17534;
         case FFOXY -> class_1802.field_16539;
         case LOLBIT -> class_1802.field_8687;
         case ANKHA -> class_1802.field_17525;
         case VILMA -> class_1802.field_8073;
         case ELIZA -> class_1802.field_17534;
         case ENNI -> class_1802.field_23983;
         case FLUTTERSHY -> class_1802.field_8491;
         case RORRE -> class_1802.field_27063;
         case TSIRA -> class_1802.field_17524;
         case MAKIMA -> class_1802.field_8529;
         case FEMMI -> class_1802.field_39057;
         default -> class_1802.field_8643;
      });
   }

   private static boolean hasFacePanels(CompanionVariant v) {
      for (String var4 : zt.GIRLS) {
         if (var4.equals(v.getId())) {
            return true;
         }
      }

      return false;
   }

   public static String tabKey(CompanionVariant v) {
      return switch (v) {
         case FFREDDY -> "bonfie.ffreddy.powers.tab";
         case FFOXY -> "bonfie.ffoxy.powers.tab";
         case LOLBIT -> "bonfie.lolbit.powers.tab";
         case ANKHA -> "bonfie.ankha.powers.tab";
         case VILMA -> "bonfie.vilma.powers.tab";
         case ELIZA -> "bonfie.eliza.powers.tab";
         case ENNI -> "bonfie.enni.powers.tab";
         case FLUTTERSHY -> "bonfie.fluttershy.powers.tab";
         case RORRE -> "bonfie.rorre.powers.tab";
         case TSIRA -> "bonfie.tsira.powers.tab";
         case MAKIMA -> "bonfie.makima.powers.tab";
         case FEMMI -> "bonfie.femmi.powers.tab";
         default -> "bonfie.ballora.powers.tab";
      };
   }

   private boolean balloraDancing() {
      return this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof xY var1
         && var1.isLoopDancing();
   }

   @Override
   protected int trackedSignature() {
      return this.balloraDancing() ? 1 : 0;
   }
}
