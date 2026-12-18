package ru.bonfiemod.client.gui;

import net.minecraft.class_310;
import net.minecraft.class_437;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.cI;

public final class Tutorials {
   private static final int INNER_SETTLE_TICKS = 40;
   private static boolean wasInner;
   private static int innerTicks;

   private Tutorials() {
   }

   public static boolean pending(Tutorial tutorial) {
      return cI.isTutorials() && !cI.isTutorialSeen(tutorial.id());
   }

   public static boolean offer(Tutorial tutorial, class_437 parent, int entityId, Runnable onFinish) {
      if (!pending(tutorial)) {
         return false;
      } else {
         cI.markTutorialSeen(tutorial.id());
         class_310.method_1551().method_1507(new TutorialScreen(tutorial, parent, entityId, onFinish));
         return true;
      }
   }

   public static void review(Tutorial tutorial, class_437 parent, int entityId) {
      cI.markTutorialSeen(tutorial.id());
      class_310.method_1551().method_1507(new TutorialScreen(tutorial, parent, entityId, null));
   }

   public static void offerLater(Tutorial tutorial, class_437 parent, int entityId) {
      if (pending(tutorial)) {
         class_310 var3 = class_310.method_1551();
         var3.method_18858(() -> {
            class_437 var4 = parent != null && var3.field_1755 != parent && var3.field_1755 != null ? var3.field_1755 : parent;
            offer(tutorial, var4, entityId, null);
         });
      }
   }

   public static void tick(class_310 client) {
      boolean var1 = client.field_1687 != null && client.field_1724 != null && LD.isInner(client.field_1687);
      if (!var1) {
         wasInner = false;
         innerTicks = 0;
      } else {
         if (!wasInner) {
            wasInner = true;
            innerTicks = 0;
         }

         innerTicks = Math.min(40, innerTicks + 1);
         if (innerTicks >= 40 && client.field_1755 == null && client.method_18506() == null) {
            offer(Tutorial.INNER, null, -1, null);
         }
      }
   }
}
