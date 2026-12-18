package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class gZ extends class_437 {
   private final String girlId;
   private static final int GAP = 6;
   private static final int LINE = 10;
   private final int girlBirthdayDay;
   private final class_2561 girlName;
   private final boolean profileConfigured;
   private final boolean yearlyBirthday;
   private final int realBirthdayMonth;
   private int panelH;
   private static final int PAD = 10;
   private int panelLeft;
   private final int realBirthdayDay;
   private final int gameBirthdayDay;
   private static final int PANEL_W = 220;
   private int panelTop;

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.BONFIE_PALETTE;
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 220, this.panelH, var5);
      int var6 = this.panelTop + 10;
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.calendar.title"), this.field_22789 / 2, var6, var5.title());
      var6 += 16;
      if (this.profileConfigured) {
         ctx.method_27535(this.field_22793, this.playerBirthdayLine(), this.panelLeft + 10, var6, var5.label());
         var6 += 16;
      }

      if (this.girlName != null && this.girlBirthdayDay > 0) {
         ctx.method_27535(
            this.field_22793,
            class_2561.method_43469("bonfie.calendar.girl_birthday", new Object[]{this.girlName, this.girlBirthdayDay, this.daysUntil(this.girlBirthdayDay)}),
            this.panelLeft + 10,
            var6,
            var5.label()
         );
         var6 += 16;
      }

      this.drawClose(ctx, var6, var5);
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private int daysUntil(int day) {
      if (this.field_22787 != null && this.field_22787.field_1687 != null) {
         int var2 = (int)Math.floorMod(this.field_22787.field_1687.method_8532() / 24000L, 30L) + 1;
         return Math.floorMod(day - var2, 30);
      } else {
         return 0;
      }
   }

   public gZ(
      class_2561 girlName,
      String girlId,
      boolean profileConfigured,
      boolean yearlyBirthday,
      int gameBirthdayDay,
      int realBirthdayDay,
      int realBirthdayMonth,
      int girlBirthdayDay
   ) {
      super(class_2561.method_43471("bonfie.calendar.title"));
      this.girlName = girlNamex;
      this.girlId = girlIdx;
      this.profileConfigured = profileConfiguredx;
      this.yearlyBirthday = yearlyBirthdayx;
      this.gameBirthdayDay = gameBirthdayDayx;
      this.realBirthdayDay = realBirthdayDayx;
      this.realBirthdayMonth = realBirthdayMonthx;
      this.girlBirthdayDay = girlBirthdayDayx;
   }

   private void drawClose(class_332 ctx, int y, iV p) {
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.calendar.close"), this.field_22789 / 2, y, p.subtitle());
   }

   protected void method_25426() {
      this.panelH = 36;
      if (this.profileConfigured) {
         this.panelH += 16;
      }

      if (this.girlName != null && this.girlBirthdayDay > 0) {
         this.panelH += 16;
      }

      this.panelH += 20;
      this.panelLeft = this.field_22789 / 2 - 110;
      this.panelTop = Math.max(4, this.field_22790 / 2 - this.panelH / 2);
   }

   private class_2561 playerBirthdayLine() {
      return this.yearlyBirthday
         ? class_2561.method_43469(
            "bonfie.calendar.player_birthday_yearly", new Object[]{String.format(Locale.ROOT, "%02d.%02d", this.realBirthdayDay, this.realBirthdayMonth)}
         )
         : class_2561.method_43469("bonfie.calendar.player_birthday_monthly", new Object[]{this.gameBirthdayDay, this.daysUntil(this.gameBirthdayDay)});
   }

   public boolean method_25421() {
      return false;
   }
}
