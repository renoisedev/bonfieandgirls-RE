package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5250;
import net.minecraft.class_7923;

public final class lH extends iX {
   private static final class_1792[] FALLBACK = new class_1792[]{
      class_1802.field_8865, class_1802.field_8781, class_1802.field_8691, class_1802.field_8376, class_1802.field_8874
   };
   private List<lG> entries;
   private boolean teaching;

   private void press(int number, boolean forget) {
      cC.request(this.entityId, (forget ? "remote_f" : "remote_t") + number);
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      int var4 = keyCode == 48 ? 10 : (keyCode >= 49 && keyCode <= 57 ? keyCode - 48 : -1);
      if (var4 > 0 && var4 <= this.entries.size()) {
         this.press(var4, false);
         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   protected void method_25426() {
      this.beginPanel(Math.max(1, this.entries.size()) + 4, 300);
      if (this.entries.isEmpty()) {
         this.infoRow(class_2561.method_43471("bonfie.poppi.remote.empty"), new class_1799(class_1802.field_8725));
      }

      for (int var1 = 0; var1 < this.entries.size(); var1++) {
         lG var2 = this.entries.get(var1);
         int var3 = var1 + 1;
         zd var4 = var2.mech() >= 0 && var2.mech() < zd.values().length ? zd.values()[var2.mech()] : zd.LEVER;
         ze var5 = var2.status() >= 0 && var2.status() < ze.values().length ? ze.values()[var2.status()] : ze.MISSING;
         class_124 var6 = var5 == ze.ON ? class_124.field_1060 : (var5 == ze.OFF ? class_124.field_1080 : class_124.field_1061);
         class_5250 var7 = class_2561.method_43469(
            "bonfie.poppi.remote.row",
            new Object[]{
               var3,
               class_2561.method_43471(zg.kindKey(var4)),
               class_2561.method_43471(statusKey(var4, var5)).method_27692(var6),
               var2.pos().method_10263(),
               var2.pos().method_10264(),
               var2.pos().method_10260()
            }
         );
         this.row(var7, icon(var2), button -> this.press(var3, method_25442()));
      }

      this.row(this.teaching ? "bonfie.poppi.remote.teach_done" : "bonfie.poppi.remote.teach", new class_1799(class_1802.field_27070), button -> {
         if (this.teaching) {
            cC.request(this.entityId, "remote_done");
         } else {
            cC.request(this.entityId, "remote_teach");
            this.field_22787.method_1507(null);
         }
      });
      this.row("bonfie.poppi.remote.all_on", new class_1799(class_1802.field_8530), button -> cC.request(this.entityId, "remote_on"));
      this.row("bonfie.poppi.remote.all_off", new class_1799(class_1802.field_8600), button -> cC.request(this.entityId, "remote_off"));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), button -> this.method_25419());
   }

   @Override
   public boolean method_25421() {
      return false;
   }

   public lH(int entityId, List<lG> entries, boolean teaching) {
      super("bonfie.poppi.remote.title", speakerName(entityId), "bonfie.poppi.remote.sub", entityId);
      this.entries = entriesx;
      this.teaching = teachingx;
   }

   private static String statusKey(zd mech, ze status) {
      return switch (status) {
         case ON -> "bonfie.poppi.remote.status.on";
         case OFF -> mech == zd.BUTTON ? "bonfie.poppi.remote.status.ready" : "bonfie.poppi.remote.status.off";
         case MISSING -> "bonfie.poppi.remote.status.missing";
         case FAR -> "bonfie.poppi.remote.status.far";
         case UNLOADED -> "bonfie.poppi.remote.status.unloaded";
         case OTHER_WORLD -> "bonfie.poppi.remote.status.other_world";
      };
   }

   private static class_1799 icon(lG e) {
      class_2960 var1 = class_2960.method_12829(e.icon());
      if (var1 != null && class_7923.field_41175.method_10250(var1)) {
         class_1792 var2 = ((class_2248)class_7923.field_41175.method_10223(var1)).method_8389();
         if (var2 != class_1802.field_8162) {
            return new class_1799(var2);
         }
      }

      return new class_1799(FALLBACK[Math.max(0, Math.min(FALLBACK.length - 1, e.mech()))]);
   }

   public void update(List<lG> entries, boolean teaching) {
      this.entries = entriesx;
      this.teaching = teachingx;
      this.rebuild();
   }
}
