package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_407;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_5481;

public class LicenseScreen extends class_437 {
   private static final String PRIVATE_DISCORD = "https://discord.gg/hCSPJH5mvZ";
   private int controlsY;
   private class_2561 status;
   private static final int W = 300;
   private final ActivationCodeClipboard code = new ActivationCodeClipboard();
   private int statusY;
   private boolean done;
   private LicenseRoute route;
   private float lineStep;
   private int contentTop;
   private float textScale;

   public LicenseScreen() {
      super(class_2561.method_43471("bonfie.license.title"));
      this.status = class_2561.method_43473();
      this.route = LicenseRoute.BOOSTY;
   }

   private void layoutContent() {
      this.textScale = this.field_22790 < 270 ? 0.9F : 1.0F;
      this.lineStep = 10.0F * this.textScale;
      int var1 = this.field_22793.method_1728(class_2561.method_43471(this.bodyKey()), this.textWidth()).size();
      float var2 = var1 * this.lineStep + (this.done ? 0.0F : this.requestLines().size() * this.lineStep + 4.0F);
      int var3 = (int)Math.ceil(18 + (this.done ? 0 : 24) + var2 + 8.0F + (this.done ? 42 : 92));
      this.contentTop = Math.max(8, (this.field_22790 - var3) / 2);
      this.controlsY = (int)Math.ceil(this.contentTop + 18 + (this.done ? 0 : 24) + var2 + 8.0F);
      this.statusY = Math.min(this.field_22790 - 20, this.controlsY + (this.done ? 26 : 74));
   }

   private int textWidth() {
      return Math.max(1, (int)(Math.min(360, this.field_22789 - 24) / this.textScale));
   }

   protected void method_25426() {
      this.layoutContent();
      int var1 = Math.min(300, this.field_22789 - 24);
      int var2 = (this.field_22789 - var1) / 2;
      int var3 = this.controlsY;
      if (this.done) {
         this.method_37063(
            lC.of(class_2561.method_43471("bonfie.license.continue"), b -> this.field_22787.method_1507(new class_442()))
               .dimensions(var2, var3, var1, 20)
               .build()
         );
      } else {
         int var4 = (var1 - 4) / 2;
         this.addRoute(var2, this.contentTop + 18, var4, "bonfie.license.route.boosty", LicenseRoute.BOOSTY);
         this.addRoute(var2 + var4 + 4, this.contentTop + 18, var4, "bonfie.license.route.patreon", LicenseRoute.PATREON);
         this.method_37063(
            lC.of(
                  class_2561.method_43471("bonfie.license.copy"),
                  b -> {
                     boolean var2x = this.code.copy(this.field_22787.field_1774);
                     this.status = class_2561.method_43471(var2x ? "bonfie.license.copied" : "bonfie.license.err_clipboard")
                        .method_27692(var2x ? class_124.field_1060 : class_124.field_1061);
                  }
               )
               .dimensions(var2, var3, var4, 20)
               .build()
         );
         this.method_37063(lC.of(class_2561.method_43471("bonfie.license.paste"), b -> this.paste()).dimensions(var2 + var4 + 4, var3, var4, 20).build());
         var3 += 24;
         if (this.route == LicenseRoute.PATREON) {
            this.method_37063(
               lC.of(class_2561.method_43471("bonfie.license.discord.open"), b -> this.open("https://discord.gg/hCSPJH5mvZ"))
                  .dimensions(var2, var3, var1, 20)
                  .build()
            );
         } else if (!"Bonfie_and_Girls_bot".isBlank()) {
            this.method_37063(
               lC.of(class_2561.method_43471("bonfie.license.bot"), b -> this.open("https://t.me/Bonfie_and_Girls_bot"))
                  .dimensions(var2, var3, var4, 20)
                  .build()
            );
            this.method_37063(
               lC.of(class_2561.method_43471("bonfie.license.buy"), b -> this.open("https://boosty.to/dragodast"))
                  .dimensions(var2 + var4 + 4, var3, var4, 20)
                  .build()
            );
         } else {
            this.method_37063(
               lC.of(class_2561.method_43471("bonfie.license.buy"), b -> this.open("https://boosty.to/dragodast")).dimensions(var2, var3, var1, 20).build()
            );
         }

         var3 += 24;
         this.method_37063(lC.of(class_2561.method_43471("bonfie.license.quit"), b -> this.field_22787.method_1592()).dimensions(var2, var3, var1, 20).build());
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      int var5 = this.field_22789 / 2;
      float var6 = this.contentTop;
      ctx.method_27534(
         this.field_22793,
         class_2561.method_43471(this.done ? "bonfie.license.title_done" : "bonfie.license.title")
            .method_27695(new class_124[]{this.done ? class_124.field_1060 : class_124.field_1065, class_124.field_1067}),
         var5,
         (int)var6,
         16777215
      );
      var6 += this.done ? 18.0F : 42.0F;

      for (class_5481 var9 : this.field_22793.method_1728(class_2561.method_43471(this.bodyKey()), this.textWidth())) {
         this.drawLine(ctx, var9, var5, var6, 14540253);
         var6 += this.lineStep;
      }

      if (!this.done) {
         var6 += 4.0F;

         for (class_5481 var15 : this.requestLines()) {
            this.drawLine(ctx, var15, var5, var6, 16777215);
            var6 += this.lineStep;
         }
      }

      int var14 = this.statusY;

      for (class_5481 var10 : this.field_22793.method_1728(this.status, this.textWidth())) {
         this.drawLine(ctx, var10, var5, var14, 16777215);
         var14 += Math.round(this.lineStep);
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   public void method_25393() {
      super.method_25393();
      if (this.code.changed(this.field_22787.field_1774)) {
         this.status = class_2561.method_43471("bonfie.license.err_clipboard").method_27692(class_124.field_1061);
      }
   }

   private void drawLine(class_332 ctx, class_5481 line, int centre, float y, int color) {
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(centre, y, 0.0F);
      ctx.method_51448().method_22905(this.textScale, this.textScale, 1.0F);
      ctx.method_35719(this.field_22793, line, 0, 0, color);
      ctx.method_51448().method_22909();
   }

   private void addRoute(int x, int y, int w, String key, LicenseRoute target) {
      lC var6 = lC.of(class_2561.method_43471(key), b -> {
         this.route = target;
         this.code.stopChecking();
         this.status = class_2561.method_43473();
         this.method_41843();
      }).dimensions(x, y, w, 18).build();
      var6.field_22763 = this.route != target;
      this.method_37063(var6);
   }

   public boolean method_25422() {
      return false;
   }

   private void open(String url) {
      this.code.stopChecking();
      this.field_22787.method_1507(new class_407(ok -> {
         if (ok) {
            class_156.method_668().method_670(url);
         }

         this.field_22787.method_1507(this);
      }, url, true));
   }

   private String bodyKey() {
      if (this.done) {
         return "bonfie.license.body_done";
      } else if (this.route == LicenseRoute.PATREON) {
         return LicenseManager.getStatus() == CQ.MISSING ? "bonfie.license.discord.body" : "bonfie.license.discord.body_bad";
      } else {
         return LicenseManager.getStatus() == CQ.MISSING ? "bonfie.license.body" : "bonfie.license.body_bad";
      }
   }

   private void paste() {
      this.code.stopChecking();
      String var1 = this.field_22787.field_1774.method_1460();
      CQ var2 = LicenseManager.activateLicense(var1);
      switch (var2) {
         case VALID:
         case DEV:
            this.done = true;
            this.status = class_2561.method_43471("bonfie.license.ok").method_27692(class_124.field_1060);
            this.method_41843();
            if (var2 == CQ.VALID && (LicenseManager.hasResourceCheck() || !DlcManager.enabledPacks().isEmpty())) {
               this.field_22787.method_1521();
            }
            break;
         case OTHER_MACHINE:
            this.status = class_2561.method_43471("bonfie.license.err_machine").method_27692(class_124.field_1061);
            break;
         case OTHER_VERSION:
            this.status = class_2561.method_43469("bonfie.license.err_version", new Object[]{LicenseManager.getModVersion()})
               .method_27692(class_124.field_1061);
            break;
         case NEEDS_KEY:
            this.status = class_2561.method_43469("bonfie.license.err_key", new Object[]{LicenseManager.getModVersion()}).method_27692(class_124.field_1061);
            break;
         case MISSING:
            this.status = class_2561.method_43471("bonfie.license.err_empty").method_27692(class_124.field_1061);
            break;
         default:
            this.status = class_2561.method_43471("bonfie.license.err_damaged").method_27692(class_124.field_1061);
      }

      if (!this.done) {
         this.method_41843();
      }
   }

   private List<class_5481> requestLines() {
      return this.field_22793
         .method_1728(
            class_2561.method_43469("bonfie.license.code", new Object[]{class_2561.method_43470(this.code.text()).method_27692(class_124.field_1075)}),
            this.textWidth()
         );
   }
}
