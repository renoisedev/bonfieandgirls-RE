package ru.bonfiemod.obf;

import java.util.Locale;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import ru.bonfiemod.world.BodyFactory;

public final class lo extends class_437 {
   private int top;
   private int left;
   private int panelH;
   private int panelW;
   private long snapshotAt;
   private ln snapshot;

   public boolean method_25421() {
      return false;
   }

   private static void border(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }

   private static int color(BodyFactory factory) {
      return switch (factory) {
         case IRON -> -7416088;
         case GOLD -> -14257;
         case DIAMOND -> -10097187;
         case COAL -> -6577750;
         case CRYPTO -> -10099314;
      };
   }

   public lo(ln snapshot) {
      super(class_2561.method_43471("bonfie.body.global.title"));
      this.snapshot = snapshotx;
      this.snapshotAt = System.currentTimeMillis();
   }

   protected void method_25426() {
      this.panelW = Math.min(486, Math.max(320, this.field_22789 - 18));
      this.panelH = Math.min(306, Math.max(214, this.field_22790 - 18));
      this.left = this.field_22789 / 2 - this.panelW / 2;
      this.top = this.field_22790 / 2 - this.panelH / 2;
      int var1 = this.top + this.panelH - 28;
      class_4185 var2 = (class_4185)this.method_37063(
         lC.of(class_2561.method_43471("bonfie.body.global.collect"), b -> ClientPlayNetworking.send(Ep.GLOBAL_ACTION, PacketByteBufs.create()))
            .dimensions(this.left + 14, var1, Math.min(190, this.panelW - 130), 20)
            .build()
      );
      var2.field_22763 = this.totalStored() > 0;
      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.body.factory.close"), b -> this.method_25419()).dimensions(this.left + this.panelW - 106, var1, 92, 20).build()
      );
   }

   private lm line(BodyFactory factory, int copy) {
      for (lm var6 : this.snapshot.lines()) {
         if (var6.factory() == factory && var6.copy() == copy) {
            return var6;
         }
      }

      return new lm(factory, copy, false, 1, 0);
   }

   private double totalRate() {
      double var1 = 0.0;

      for (lm var6 : this.snapshot.lines()) {
         if (var6.repaired()) {
            var1 += BodyFactory.productionPerHour(var6.level());
         }
      }

      return var1 * this.currentMultiplier();
   }

   private class_2561 status() {
      if (!this.snapshot.powered()) {
         return class_2561.method_43471("bonfie.body.factory.status.power_off");
      } else if (this.currentMultiplier() <= 0.0) {
         return class_2561.method_43471("bonfie.body.factory.status.mood_stop");
      } else {
         long var1 = Math.max(0L, this.snapshot.boostRemaining() - (System.currentTimeMillis() - this.snapshotAt));
         return var1 > 0L
            ? class_2561.method_43469("bonfie.body.factory.status.boost", new Object[]{Math.max(1L, (var1 + 59999L) / 60000L)})
            : class_2561.method_43469("bonfie.body.global.efficiency", new Object[]{Math.round(this.snapshot.multiplier() * 100.0), this.snapshot.mood()});
      }
   }

   private void drawLine(class_332 ctx, lm line, int x, int y, int w, int h) {
      int var7 = color(line.factory());
      ctx.method_25294(x, y, x + w, y + h, line.repaired() ? -1441390039 : -1440475365);
      ctx.method_25294(x, y, x + 3, y + h, line.repaired() ? var7 : -8631726);
      ctx.method_51427(new class_1799(line.factory().output()), x + 8, y + Math.max(1, (h - 16) / 2));
      ctx.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.body.global.card", new Object[]{class_2561.method_43471(line.factory().nameKey()), line.copy() + 1}),
         x + 30,
         y + 5,
         line.repaired() ? -1707790 : -5145982
      );
      class_5250 var8 = line.repaired()
         ? class_2561.method_43469("bonfie.body.global.card_detail", new Object[]{line.level(), line.stored()})
         : class_2561.method_43471("bonfie.body.factory.status.broken");
      ctx.method_27535(this.field_22793, var8, x + 30, y + h - 11, line.repaired() ? -7360328 : -1675912);
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      context.method_25294(this.left + 5, this.top + 6, this.left + this.panelW + 5, this.top + this.panelH + 6, 1996488704);
      context.method_25296(this.left, this.top, this.left + this.panelW, this.top + this.panelH, -183363296, -184087535);
      border(context, this.left, this.top, this.panelW, this.panelH, -11151160);
      context.method_25296(this.left + 1, this.top + 1, this.left + this.panelW - 1, this.top + 39, -450151872, -971627992);
      kN.text(context, this.field_22793, this.field_22785, this.left + 14, this.top + 8, this.panelW / 2 - 18, -1441793);
      kN.text(
         context,
         this.field_22793,
         class_2561.method_43469("bonfie.body.global.rate", new Object[]{String.format(Locale.ROOT, "%.1f", this.totalRate()), this.totalStored()}),
         this.left + this.panelW / 2,
         this.top + 8,
         this.panelW / 2 - 14,
         -7536670
      );
      kN.text(context, this.field_22793, this.status(), this.left + 14, this.top + 23, this.panelW - 28, this.statusColor());
      int var5 = this.top + 47;
      int var6 = Math.max(27, Math.min(38, (this.panelH - 83) / BodyFactory.values().length));
      int var7 = (this.panelW - 34) / 2;

      for (BodyFactory var11 : BodyFactory.values()) {
         int var12 = var11.ordinal();

         for (int var13 = 0; var13 < 2; var13++) {
            lm var14 = this.line(var11, var13);
            int var15 = this.left + 12 + var13 * (var7 + 10);
            int var16 = var5 + var12 * var6;
            this.drawLine(context, var14, var15, var16, var7, var6 - 4);
         }
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   public void update(ln value) {
      this.snapshot = value;
      this.snapshotAt = System.currentTimeMillis();
      this.method_41843();
   }

   private int statusColor() {
      long var1 = Math.max(0L, this.snapshot.boostRemaining() - (System.currentTimeMillis() - this.snapshotAt));
      return this.snapshot.powered() && !(this.currentMultiplier() <= 0.0) ? (var1 > 0L ? -10902 : -9379414) : -1020558;
   }

   private double currentMultiplier() {
      long var1 = Math.max(0L, this.snapshot.boostRemaining() - (System.currentTimeMillis() - this.snapshotAt));
      return this.snapshot.boostRemaining() > 0L && var1 <= 0L ? this.snapshot.multiplier() / 1.3 : this.snapshot.multiplier();
   }

   private int totalStored() {
      int var1 = 0;

      for (lm var5 : this.snapshot.lines()) {
         var1 += var5.stored();
      }

      return var1;
   }
}
