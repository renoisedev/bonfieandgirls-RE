package ru.bonfiemod.obf;

import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;
import ru.bonfiemod.home.HomeFocus;

public class ic extends iX {
   public ic(int entityId) {
      super("bonfie.home.setup.title", speakerName(entityId), "bonfie.home.setup.sub", entityId);
   }

   private void explainSelector() {
      if (this.field_22787 != null && this.field_22787.field_1724 != null) {
         boolean var1 = this.field_22787.field_1724.method_6047().method_7909() instanceof BX
            || this.field_22787.field_1724.method_6079().method_7909() instanceof BX;
         boolean var2 = var1;
         if (!var1) {
            for (int var3 = 0; var3 < this.field_22787.field_1724.method_31548().method_5439(); var3++) {
               if (this.field_22787.field_1724.method_31548().method_5438(var3).method_31574(CH.AREA_SELECTOR)) {
                  var2 = true;
                  break;
               }
            }
         }

         if (!var2) {
            this.field_22787.field_1724.method_7353(class_2561.method_43471("bonfie.home.setup.no_selector").method_27692(class_124.field_1061), false);
         } else {
            if (!var1) {
               this.field_22787.field_1724.method_7353(class_2561.method_43471("bonfie.home.setup.take_selector").method_27692(class_124.field_1054), false);
            }

            this.field_22787.field_1724.method_7353(class_2561.method_43471("bonfie.home.setup.how"), false);
         }
      }
   }

   @Override
   protected int trackedSignature() {
      return (dd.isHomeConfigured() ? 1 : 0) + 2 * dd.getHomeFocus().ordinal();
   }

   protected void method_25426() {
      boolean var1 = dd.isHomeConfigured();
      this.beginPanel(7, 250);
      this.row("bonfie.home.setup.mark", new class_1799(CH.AREA_SELECTOR), b -> {
         this.explainSelector();
         if (!Tutorials.offer(Tutorial.HOME, null, this.entityId, null)) {
            this.method_25419();
         }
      });
      this.row("bonfie.home.setup.point", new class_1799(class_1802.field_23256), b -> {
         this.sendEmpty(Ev.SET_HOME);
         Tutorials.offer(Tutorial.HOME, this, this.entityId, null);
      });
      this.row("bonfie.home.setup.rooms", new class_1799(class_1802.field_8895), b -> this.sendEmpty(Ev.REQUEST_HOME_MAP));
      HomeFocus var2 = dd.getHomeFocus();
      this.row(
         class_2561.method_43469("bonfie.home.setup.focus", new Object[]{var2.displayName(), var2.next().displayName()}),
         new class_1799(class_1802.field_8251),
         b -> this.sendEmpty(Ev.SET_HOME_FOCUS)
      );
      this.row(
         class_2561.method_43471("bonfie.home.setup.reset").method_27692(class_124.field_1061),
         new class_1799(class_1802.field_8077),
         b -> this.sendEmpty(Ev.RESET_HOME)
      );
      this.infoRow(
         class_2561.method_43469(
            "bonfie.home.setup.status", new Object[]{class_2561.method_43471(var1 ? "bonfie.home.setup.status_ok" : "bonfie.home.setup.status_none")}
         ),
         new class_1799(var1 ? class_1802.field_8131 : class_1802.field_8298)
      );
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ja(this.entityId)));
   }
}
