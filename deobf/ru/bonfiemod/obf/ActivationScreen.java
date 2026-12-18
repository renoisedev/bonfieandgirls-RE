package ru.bonfiemod.obf;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_3262;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_407;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_4185.class_4241;

public final class ActivationScreen extends class_437 {
   private String entered;
   private final ActivationCodeClipboard activationCode = new ActivationCodeClipboard();
   private class_342 license;
   private int statusColor;
   private final class_437 parent;
   private PendingDlcReload pending;
   private class_2561 status;
   private final Runnable onActivated;

   private int panelY() {
      return (this.field_22790 - this.panelH()) / 2;
   }

   private int panelH() {
      return Math.min(230, this.field_22790 - 12);
   }

   private void openBot() {
      this.activationCode.stopChecking();
      String var1 = "https://t.me/Bonfie_and_Girls_bot";
      pc.holdForExternalLink();
      this.field_22787.method_1507(new class_407(ok -> {
         if (ok) {
            class_156.method_668().method_670(var1);
         }

         this.field_22787.method_1507(this);
      }, var1, true));
   }

   private void keyError(CQ result) {
      this.statusColor = -25934;

      this.status = switch (result) {
         case OTHER_MACHINE -> class_2561.method_43471("bonfie.license.err_machine");
         case OTHER_VERSION -> class_2561.method_43469("bonfie.license.err_version", new Object[]{LicenseManager.getModVersion()});
         case NEEDS_KEY -> class_2561.method_43469("bonfie.license.err_key", new Object[]{LicenseManager.getModVersion()});
         case MISSING -> class_2561.method_43471("bonfie.dlc.key_empty");
         default -> class_2561.method_43471("bonfie.license.err_damaged");
      };
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      int var5 = this.panelX();
      int var6 = this.panelY();
      int var7 = this.panelW();
      int var8 = this.panelH();
      kN.panel(ctx, var5, var6, var7, var8, iX.BONFIE_PALETTE);
      ctx.method_27534(this.field_22793, this.field_22785, var5 + var7 / 2, var6 + 11, -820819);
      ActivationLayout var9 = this.layout();
      int var10 = var9.hintTop();
      List var11 = this.field_22793.method_1728(class_2561.method_43471("bonfie.dlc.key_hint"), var7 - 24);

      for (int var12 = 0; var12 < var9.hintLines() && var12 < var11.size(); var12++) {
         ctx.method_51430(this.field_22793, (class_5481)var11.get(var12), var5 + 12, var10, -4543816, false);
         var10 += 10;
      }

      ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.dlc.computer_code"), var5 + 12, var9.codeLabel(), -660750, false);
      ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.dlc.key_label"), var5 + 12, var9.keyLabel(), -660750, false);
      List var16 = this.field_22793.method_1728(this.status, var7 - 24);
      int var13 = var9.status();
      ctx.method_44379(var5 + 12, var13, var5 + var7 - 12, var9.statusBottom());

      for (class_5481 var15 : var16) {
         ctx.method_51430(this.field_22793, var15, var5 + 12, var13, this.statusColor, false);
         var13 += 10;
      }

      ctx.method_44380();
      super.method_25394(ctx, mouseX, mouseY, delta);
      if (!this.status.getString().isEmpty() && mouseX >= var5 + 12 && mouseX < var5 + var7 - 12 && mouseY >= var9.status() && mouseY < var9.statusBottom()) {
         ctx.method_51447(this.field_22793, this.field_22793.method_1728(this.status, Math.max(120, this.panelW() - 24)), mouseX, mouseY);
      } else if (var9.hintLines() < var9.hintTotal() && mouseX >= var5 + 12 && mouseX < var5 + var7 - 12 && mouseY >= var6 + 4 && mouseY < var9.codeLabel()) {
         ctx.method_51447(
            this.field_22793, this.field_22793.method_1728(class_2561.method_43471("bonfie.dlc.key_hint"), Math.max(120, var7 / 2)), mouseX, mouseY
         );
      }
   }

   public void method_25419() {
      if (this.pending == null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public ActivationScreen(class_437 parent, Runnable onActivated) {
      super(class_2561.method_43471("bonfie.dlc.confirm_purchase"));
      this.entered = "";
      this.status = class_2561.method_43473();
      this.statusColor = -4543816;
      this.parent = parentx;
      this.onActivated = onActivatedx;
   }

   private class_4185 button(int x, int y, int w, class_2561 label, class_4241 action) {
      return lc.button(x, y, w, 20, label, action);
   }

   private int panelW() {
      return Math.min(420, this.field_22789 - 20);
   }

   protected void method_25426() {
      int var1 = this.panelX() + 12;
      int var2 = this.panelY();
      int var3 = this.panelW() - 24;
      ActivationLayout var4 = this.layout();
      int var5 = Math.min(100, var3 / 3);
      int var6 = var3 - var5 - 5;
      class_342 var7 = new class_342(this.field_22793, var1, var4.codeField(), var6, 20, class_2561.method_43471("bonfie.dlc.computer_code"));
      var7.method_1880(256);
      var7.method_1852(this.activationCode.text());
      var7.method_1888(false);
      this.method_37063(var7);
      this.method_37063(this.button(var1 + var6 + 5, var4.codeField(), var5, class_2561.method_43471("bonfie.license.copy"), b -> {
         boolean var2x = this.activationCode.copy(this.field_22787.field_1774);
         this.status = class_2561.method_43471(var2x ? "bonfie.license.copied" : "bonfie.license.err_clipboard");
         this.statusColor = var2x ? -7216466 : -25934;
      }));
      this.license = new class_342(this.field_22793, var1, var4.keyField(), var6, 20, class_2561.method_43471("bonfie.dlc.key_label"));
      this.license.method_1880(16384);
      this.license.method_47404(class_2561.method_43471("bonfie.dlc.key_placeholder"));
      this.license.method_1852(this.entered);
      this.license.method_1863(value -> this.entered = value);
      this.method_37063(this.license);
      this.method_37063(this.button(var1 + var6 + 5, var4.keyField(), var5, class_2561.method_43471("bonfie.license.paste"), b -> {
         this.activationCode.stopChecking();
         this.license.method_1852(this.field_22787.field_1774.method_1460());
         this.method_25395(this.license);
      }));
      class_4185 var8 = (class_4185)this.method_37063(
         this.button(var1, var4.activate(), var3, class_2561.method_43471("bonfie.dlc.activate_key"), b -> this.activate())
      );
      var8.field_22763 = this.pending == null;
      int var9 = (var3 - 5) / 2;
      this.method_37063(this.button(var1, var2 + this.panelH() - 30, var9, class_2561.method_43471("bonfie.license.bot"), b -> this.openBot()));
      this.method_37063(this.button(var1 + var9 + 5, var2 + this.panelH() - 30, var3 - var9 - 5, class_2561.method_43471("gui.back"), b -> this.method_25419()));
      this.method_48265(this.license);
   }

   private void finishActivation(Set<String> dlc, boolean reloadFailed) {
      this.onActivated.run();
      Set var3 = this.field_22787.method_1478().method_29213().map(class_3262::method_14409).collect(Collectors.toSet());
      Set var4 = DlcManager.enabledPacks().stream().filter(pack -> var3.contains(pack.packProfileName())).map(sE::getId).collect(Collectors.toSet());
      class_5250 var5 = class_2561.method_43473();
      class_5250 var6 = class_2561.method_43473();
      int var7 = 0;

      for (String var9 : dlc.stream().sorted().toList()) {
         if (var4.contains(var9)) {
            if (var7++ > 0) {
               var5.method_27693(", ");
            }

            var5.method_10852(this.dlcName(var9));
         } else {
            sA var10 = DlcManager.state(var9);
            var6.method_27693("\n")
               .method_10852(this.dlcName(var9))
               .method_27693(" — ")
               .method_10852((class_2561)(var10 == sA.ACTIVE ? class_2561.method_43471("bonfie.dlc.key_pack_not_loaded") : lc.statusText(var9, var10)));
         }
      }

      boolean var11 = !reloadFailed && var7 == dlc.size();
      this.statusColor = var11 ? -7216466 : -25934;
      if (reloadFailed) {
         this.status = class_2561.method_43471("bonfie.dlc.key_reload_failed").method_10852(var6);
      } else if (var11) {
         this.status = class_2561.method_43469("bonfie.dlc.key_ok", new Object[]{var5});
      } else {
         this.status = class_2561.method_43469("bonfie.dlc.key_partial", new Object[]{var7, dlc.size()}).method_10852(var6);
      }

      this.method_41843();
   }

   public void method_25393() {
      this.license.method_1865();
      if (this.pending == null) {
         if (this.activationCode.changed(this.field_22787.field_1774)) {
            this.status = class_2561.method_43471("bonfie.license.err_clipboard");
            this.statusColor = -25934;
         }
      } else {
         if (this.field_22787.method_18506() == null) {
            PendingDlcReload var1 = this.pending;
            this.pending = null;
            this.finishActivation(var1.dlc(), !var1.reload().isDone() || var1.reload().isCompletedExceptionally());
         }
      }
   }

   private void activate() {
      this.activationCode.stopChecking();
      if (this.pending == null) {
         CQ var1 = LicenseManager.getStatusForText(this.entered);
         if (var1 != CQ.VALID) {
            this.keyError(var1);
         } else {
            Set var2 = Db.ryeehdqfjbwsnomn(this.entered).license().dlc();
            if (!var2.isEmpty() && var2.containsAll(LicenseManager.getLicensedDlcIds())) {
               Map var3 = DlcManager.activeSources();
               var1 = LicenseManager.activateLicense(this.entered);
               if (var1 != CQ.VALID) {
                  this.keyError(var1);
               } else {
                  DlcManager.rescan();
                  if (var3.equals(DlcManager.activeSources())) {
                     this.finishActivation(var2, false);
                  } else {
                     this.pending = new PendingDlcReload(var2, this.field_22787.method_1521());
                     this.status = class_2561.method_43471("bonfie.dlc.key_loading");
                     this.statusColor = -7216466;
                     this.method_41843();
                  }
               }
            } else {
               this.status = class_2561.method_43471(var2.isEmpty() ? "bonfie.dlc.key_no_dlc" : "bonfie.dlc.key_missing_owned");
               this.statusColor = -25934;
            }
         }
      }
   }

   private int panelX() {
      return (this.field_22789 - this.panelW()) / 2;
   }

   private class_2561 dlcName(String id) {
      return switch (id) {
         case "scp" -> class_2561.method_43471("bonfie.dlc.catalog.scp.name");
         case "furry" -> class_2561.method_43471("bonfie.dlc.catalog.furry.name");
         case "security_breach" -> class_2561.method_43471("bonfie.dlc.catalog.security_breach.name");
         case "lucia" -> class_2561.method_43471("bonfie.dlc.catalog.lira.name");
         case "genshin" -> class_2561.method_43471("bonfie.dlc.catalog.genshin.name");
         case "in_heat" -> class_2561.method_43471("bonfie.dlc.catalog.in_heat.name");
         case "mobs" -> class_2561.method_43471("bonfie.dlc.catalog.mobs.name");
         case "sister_location" -> class_2561.method_43471("bonfie.dlc.catalog.sister_location.name");
         case "mythic" -> class_2561.method_43471("bonfie.dlc.catalog.mythic.name");
         default -> class_2561.method_43470(id);
      };
   }

   private ActivationLayout layout() {
      int var1 = this.panelY();
      int var2 = this.panelH();
      boolean var3 = var2 < 230;
      int var4 = var1 + (var3 ? 24 : 30);
      int var5 = var3 ? 10 : 11;
      int var6 = var3 ? 23 : 26;
      int var7 = var3 ? 24 : 28;
      int var8 = var5 + var6 + var5 + var7 + var7;
      int var9 = var1 + var2 - 35;
      int var10 = Math.max(var4, Math.min(var1 + 62, var9 - 10 - var8));
      int var11 = this.field_22793.method_1728(class_2561.method_43471("bonfie.dlc.key_hint"), this.panelW() - 24).size();
      int var12 = Math.max(0, Math.min(var11, (var10 - 2 - var4) / 10));
      int var13 = var10 + var5;
      int var14 = var13 + var6;
      int var15 = var14 + var5;
      int var16 = var15 + var7;
      int var17 = var16 + var7;
      return new ActivationLayout(var4, var12, var11, var10, var13, var14, var15, var16, var17, Math.max(var17 + 10, var9));
   }
}
