package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;

public final class ii extends iX {
   private final class_437 parent;

   public ii(int entityId, class_437 parent) {
      super("bonfie.learning.title", "bonfie.learning.title", "bonfie.learning.subtitle", entityId);
      this.parent = parentx;
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   protected void method_25426() {
      this.beginPanel(Tutorial.values().length + 5, 300);
      boolean var1 = cI.isTutorials();
      this.row(
         class_2561.method_43469(
            "bonfie.learning.automatic", new Object[]{class_2561.method_43471(var1 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
         ),
         new class_1799(class_1802.field_8865),
         b -> {
            cI.setTutorials(!var1);
            this.rebuild();
         }
      );
      this.infoRow(class_2561.method_43471("bonfie.learning.manual_hint"), new class_1799(class_1802.field_8529));

      for (Tutorial var5 : Tutorial.values()) {
         this.row(
            class_2561.method_43469(
               "bonfie.learning.topic",
               new Object[]{
                  class_2561.method_43471(var5.titleKey()),
                  class_2561.method_43471(cI.isTutorialSeen(var5.id()) ? "bonfie.learning.seen" : "bonfie.learning.new")
               }
            ),
            new class_1799(var5.icon()),
            b -> Tutorials.review(var5, this, this.entityId)
         );
      }

      this.row("bonfie.learning.reset", new class_1799(class_1802.field_8251), b -> {
         cI.resetTutorials();
         this.rebuild();
      });
      this.row("bonfie.release.reopen", new class_1799(class_1802.field_8137), b -> this.field_22787.method_1507(new jj(this)));
      this.row("bonfie.tutorial.back", new class_1799(class_1802.field_8449), b -> this.method_25419());
   }
}
