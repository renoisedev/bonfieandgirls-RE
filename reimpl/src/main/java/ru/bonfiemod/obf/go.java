package ru.bonfiemod.obf;

import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import ru.bonfiemod.world.BodyFactory;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_364;
import ru.bonfiemod.obf.Ep;
import ru.bonfiemod.obf.gm;
import ru.bonfiemod.obf.gn;
import ru.bonfiemod.obf.lC;

public final class go extends class_437 {
   gn tab = gn.PRODUCTION;
   gm snapshot;
   int panelW;
   int top;
   int panelH;
   int left;
   long snapshotAt;

   static void border(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + 1, color);
      ctx.method_25294(x, y + h - 1, x + w, y + h, color);
      ctx.method_25294(x, y, x + 1, y + h, color);
      ctx.method_25294(x + w - 1, y, x + w, y + h, color);
   }

   void drawGraph(class_332 ctx, int x, int y, int w, int h, int color) {
      ctx.method_25294(x, y, x + w, y + h, -1693773546);
      border(ctx, x, y, w, h, 1717532800);
      ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.body.factory.history"), x + 5, y + 4, -7362641);
      int[] var7 = this.snapshot.history();
      if (var7.length != 0) {
         int var8 = y + 16;
         int var9 = Math.max(4, h - 20);
         int var10 = Math.max(1, (w - 10) / var7.length);

         for (int var11 = 0; var11 < var7.length; var11++) {
            int var12 = Math.round(var9 * Math.min(130, var7[var11]) / 130.0F);
            int var13 = x + 5 + var11 * var10;
            ctx.method_25294(var13, var8 + var9 - var12, var13 + Math.max(1, var10 - 1), var8 + var9, var7[var11] <= 0 ? -9419189 : color);
         }
      }
   }

   void metric(class_332 ctx, int x, int y, int w, String key, String value, class_1799 icon, int color) {
      ctx.method_25294(x, y, x + w, y + 35, -1290330073);
      border(ctx, x, y, w, 35, color & -1996488705);
      int var9 = x + 9;
      if (!icon.method_7960()) {
         ctx.method_51427(icon, x + 7, y + 10);
         var9 += 20;
      }

      ctx.method_27535(this.field_22793, class_2561.method_43471(key), var9, y + 6, -7362641);
      ctx.method_25303(this.field_22793, value, var9, y + 19, color);
   }

   class_2561 statusText() {
      if (!this.snapshot.repaired()) {
         return class_2561.method_43471("bonfie.body.factory.status.broken");
      } else if (!this.snapshot.powered()) {
         return class_2561.method_43471("bonfie.body.factory.status.power_off");
      } else if (this.currentMultiplier() <= 0.0) {
         return class_2561.method_43471("bonfie.body.factory.status.mood_stop");
      } else {
         return this.boostRemainingNow() > 0L
            ? class_2561.method_43469("bonfie.body.factory.status.boost", new Object[]{Math.max(1L, (this.boostRemainingNow() + 59999L) / 60000L)})
            : class_2561.method_43471("bonfie.body.factory.status.running");
      }
   }

   void renderProduction(class_332 class_3322, int n, int n2, int n3) {
        int n4 = 8;
        int n5 = (this.panelW - 28 - n4) / 2;
        this.metric(class_3322, this.left + 10, n, n5, "bonfie.body.factory.metric.output", class_2561.method_43469((String)"bonfie.body.factory.rate_short", (Object[])new Object[]{String.format(Locale.ROOT, "%.1f", this.actualRate())}).getString(), new class_1799((class_1935)this.snapshot.factory().output()), n3);
        this.metric(class_3322, this.left + 18 + n5, n, n5, "bonfie.body.factory.metric.efficiency", (String)((Object)(((long)Math.round(this.currentMultiplier() * 100.0)) + "%")), class_1799.field_8037, this.statusColor());
        int n6 = n + 42;
        this.progress(class_3322, this.left + 12, n6, this.panelW - 24, (class_2561)class_2561.method_43469((String)"bonfie.body.factory.level", (Object[])new Object[]{this.snapshot.level(), 12}), (float)this.snapshot.level() / 12.0f, n3);
        this.progress(class_3322, this.left + 12, n6 + 19, this.panelW - 24, (class_2561)class_2561.method_43469((String)"bonfie.body.factory.condition.mood", (Object[])new Object[]{this.snapshot.mood()}), (float)this.snapshot.mood() / 100.0f, this.moodColor());
        int n7 = n6 + 45;
        int n8 = Math.max(24, n2 - n7 - 3);
        this.drawGraph(class_3322, this.left + 12, n7, this.panelW - 24, n8, n3);
    }

   static int factoryColor(BodyFactory factory) {
      return switch (factory) {
         case IRON -> -7416088;
         case GOLD -> -14257;
         case DIAMOND -> -10097187;
         case COAL -> -6577750;
         case CRYPTO -> -10099314;
      };
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0 && mouseY >= this.top + 39 && mouseY < this.top + 62 && mouseX >= this.left + 10 && mouseX < this.left + this.panelW - 10) {
         int var6 = (this.panelW - 20) / 3;
         int var7 = Math.min(2, (int)(mouseX - this.left - 10.0) / Math.max(1, var6));
         gn var8 = gn.values()[var7];
         if (var8 != this.tab) {
            this.tab = var8;
            this.method_41843();
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   public int copy() {
      return this.snapshot.copy();
   }

   long boostRemainingNow() {
      return Math.max(0L, this.snapshot.boostRemaining() - (System.currentTimeMillis() - this.snapshotAt));
   }

   int statusColor() {
      if (this.snapshot.repaired() && this.snapshot.powered() && !(this.currentMultiplier() <= 0.0)) {
         return this.boostRemainingNow() > 0L ? -10902 : -9444453;
      } else {
         return -1020558;
      }
   }

   public void update(gm value) {
      this.snapshot = value;
      this.snapshotAt = System.currentTimeMillis();
      this.method_41843();
   }

   protected void method_25426() {
      this.panelW = Math.min(448, Math.max(300, this.field_22789 - 18));
      this.panelH = Math.min(300, Math.max(206, this.field_22790 - 18));
      this.left = this.field_22789 / 2 - this.panelW / 2;
      this.top = this.field_22790 / 2 - this.panelH / 2;
      int var1 = this.top + this.panelH - 29;
      if (this.tab == gn.SERVICE) {
         String var2 = this.snapshot.repaired()
            ? "bonfie.body.factory.upgrade"
            : (
               this.field_22787 != null && this.field_22787.field_1724 != null && this.field_22787.field_1724.method_31549().field_7477
                  ? "bonfie.body.factory.repair_creative"
                  : "bonfie.body.factory.deposit"
            );
         class_4185 var3 = (class_4185)this.method_37063(
            lC.of(class_2561.method_43471(var2), b -> this.send((byte)(this.snapshot.repaired() ? 1 : 0)))
               .dimensions(this.left + 14, var1, Math.min(190, this.panelW - 124), 20)
               .build()
         );
         var3.field_22763 = !this.snapshot.repaired() || this.snapshot.level() < 12;
      } else if (this.tab == gn.STORAGE) {
         class_4185 var4 = (class_4185)this.method_37063(
            lC.of(class_2561.method_43471("bonfie.body.factory.collect"), b -> this.send((byte)2))
               .dimensions(this.left + 14, var1, Math.min(190, this.panelW - 124), 20)
               .build()
         );
         var4.field_22763 = this.snapshot.repaired() && this.snapshot.stored() > 0;
      }

      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.body.factory.close"), b -> this.method_25419()).dimensions(this.left + this.panelW - 102, var1, 88, 20).build()
      );
   }

   double currentMultiplier() {
      return this.snapshot.boostRemaining() > 0L && this.boostRemainingNow() <= 0L ? this.snapshot.multiplier() / 1.3 : this.snapshot.multiplier();
   }

   int moodColor() {
      if (this.snapshot.mood() < 50) {
         return -1810840;
      } else if (this.snapshot.mood() < 70) {
         return -23716;
      } else {
         return this.snapshot.mood() < 80 ? -10645 : -9379933;
      }
   }

   void renderStorage(class_332 class_3322, int n, int n2, int n3) {
        int n4 = this.left + this.panelW / 2;
        class_3322.method_51427(new class_1799((class_1935)this.snapshot.factory().output()), n4 - 8, n + 5);
        String callSite = (((int)this.snapshot.stored()) + " / 4096");
        class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)callSite)), n4, n + 29, -1);
        class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)this.snapshot.factory().output().method_7876()), n4, n + 42, n3);
        this.progress(class_3322, this.left + 28, n + 61, this.panelW - 56, (class_2561)class_2561.method_43471((String)"bonfie.body.factory.storage_fill"), (float)this.snapshot.stored() / 4096.0f, n3);
        if (this.snapshot.factory() == BodyFactory.CRYPTO) {
            this.centeredMessage(class_3322, (class_2561)class_2561.method_43471((String)"bonfie.body.factory.crypto_note"), n + 92, -9250406);
        }
        class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.body.factory.storage_hint"), n4, Math.min(n2 - 11, n + 119), -7230798);
    }

   public go(gm snapshot) {
      super(class_2561.method_43469("bonfie.body.factory.screen", new Object[]{class_2561.method_43471(snapshot.factory().nameKey()), snapshot.copy() + 1}));
      this.snapshot = snapshot;
      this.snapshotAt = System.currentTimeMillis();
   }

   void renderService(class_332 ctx, int y, int bottom, int accent) {
      ctx.method_27535(
         this.field_22793,
         class_2561.method_43471(this.snapshot.repaired() ? "bonfie.body.factory.service.upgrade_title" : "bonfie.body.factory.service.repair_title"),
         this.left + 14,
         y,
         -1574662
      );
      if (this.snapshot.repaired() && this.snapshot.level() >= 12) {
         this.centeredMessage(ctx, class_2561.method_43471("bonfie.body.factory.upgrade_max"), y + 46, accent);
      } else {
         List<BodyFactory.Cost> var5 = this.snapshot.repaired() ? this.snapshot.factory().upgradeCosts(this.snapshot.level() + 1) : this.snapshot.factory().repairCosts();
         int var6 = Math.max(16, bottom - y - 18);
         int var7 = Math.max(14, Math.min(22, var6 / Math.max(1, var5.size())));

         for (int var8 = 0; var8 < var5.size(); var8++) {
            BodyFactory.Cost var9 = (BodyFactory.Cost)var5.get(var8);
            int var10 = y + 20 + var8 * var7;
            ctx.method_25294(this.left + 10, var10 - 4, this.left + this.panelW - 10, var10 + 14, var8 % 2 == 0 ? 1427907883 : 857943347);
            ctx.method_51427(new class_1799(var9.item()), this.left + 15, var10 - 3);
            int var11 = this.snapshot.repaired() ? 0 : (var8 < this.snapshot.repairPaid().length ? this.snapshot.repairPaid()[var8] : 0);
            class_5250 var12 = this.snapshot.repaired()
               ? class_2561.method_43469(
                  "bonfie.body.factory.requirement_upgrade", new Object[]{class_2561.method_43471(var9.item().method_7876()), var9.count()}
               )
               : class_2561.method_43469(
                  "bonfie.body.factory.requirement", new Object[]{class_2561.method_43471(var9.item().method_7876()), var11, var9.count()}
               );
            ctx.method_27535(this.field_22793, var12, this.left + 38, var10 + 1, !this.snapshot.repaired() && var11 >= var9.count() ? -9313374 : -2826270);
         }
      }
   }

   void drawTabs(class_332 context, int mouseX, int mouseY, int accent) {
      String[] var5 = new String[]{"bonfie.body.factory.tab.production", "bonfie.body.factory.tab.service", "bonfie.body.factory.tab.storage"};
      int var6 = (this.panelW - 20) / 3;

      for (int var7 = 0; var7 < 3; var7++) {
         int var8 = this.left + 10 + var7 * var6;
         int var9 = var7 == 2 ? this.left + this.panelW - 10 - var8 : var6;
         boolean var10 = this.tab.ordinal() == var7;
         boolean var11 = mouseX >= var8 && mouseX < var8 + var9 && mouseY >= this.top + 39 && mouseY < this.top + 62;
         context.method_25294(var8, this.top + 39, var8 + var9 - 2, this.top + 62, var10 ? -718916547 : (var11 ? -1474287311 : 1880168478));
         if (var10) {
            context.method_25294(var8, this.top + 59, var8 + var9 - 2, this.top + 62, accent);
         }

         context.method_27534(this.field_22793, class_2561.method_43471(var5[var7]), var8 + (var9 - 2) / 2, this.top + 47, var10 ? -1 : -7100754);
      }
   }

   public BodyFactory factory() {
      return this.snapshot.factory();
   }

   void progress(class_332 ctx, int x, int y, int w, class_2561 label, float value, int color) {
      ctx.method_27535(this.field_22793, label, x, y, -4468522);
      int var8 = y + 11;
      ctx.method_25294(x, var8, x + w, var8 + 5, -14669264);
      ctx.method_25294(x, var8, x + Math.round(w * class_3532.method_15363(value, 0.0F, 1.0F)), var8 + 5, color);
   }

   void send(byte action) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeByte(this.snapshot.factory().ordinal());
      var2.writeByte(this.snapshot.copy());
      var2.writeByte(action);
      ClientPlayNetworking.send(Ep.FACTORY_ACTION, var2);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = factoryColor(this.snapshot.factory());
      context.method_25294(this.left + 5, this.top + 6, this.left + this.panelW + 5, this.top + this.panelH + 6, 1996488704);
      context.method_25296(this.left, this.top, this.left + this.panelW, this.top + this.panelH, -183429346, -184021742);
      border(context, this.left, this.top, this.panelW, this.panelH, var5);
      context.method_25296(this.left + 1, this.top + 1, this.left + this.panelW - 1, this.top + 35, -383504327, -971695069);
      context.method_51427(new class_1799(this.snapshot.factory().output()), this.left + 13, this.top + 10);
      context.method_27535(this.field_22793, this.field_22785, this.left + 36, this.top + 9, -1441793);
      context.method_27535(this.field_22793, this.statusText(), this.left + 36, this.top + 22, this.statusColor());
      this.drawTabs(context, mouseX, mouseY, var5);
      int var6 = this.top + 69;
      int var7 = this.top + this.panelH - 37;
      switch (this.tab) {
         case PRODUCTION:
            this.renderProduction(context, var6, var7, var5);
            break;
         case SERVICE:
            this.renderService(context, var6, var7, var5);
            break;
         case STORAGE:
            this.renderStorage(context, var6, var7, var5);
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   double actualRate() {
      return this.snapshot.repaired() ? BodyFactory.productionPerHour(this.snapshot.level()) * this.currentMultiplier() : 0.0;
   }

   void centeredMessage(class_332 ctx, class_2561 text, int y, int color) {
      ctx.method_27534(this.field_22793, text, this.left + this.panelW / 2, y, color);
   }
}
