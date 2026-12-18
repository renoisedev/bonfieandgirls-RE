package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import ru.bonfiemod.scene.ContactGesture;

public class iZ extends iX {
   static final Object[][] ACTIONS = new Object[][]{
      {"hug", "bonfie.physical_screen.1", class_1802.field_19050},
      {"pet", "bonfie.physical_screen.2", class_1802.field_8153},
      {"handshake", "bonfie.physical_screen.3", class_1802.field_8745},
      {"kiss", "bonfie.physical_screen.4", class_1802.field_17502},
      {"scratch_ear", "bonfie.physical_screen.5", class_1802.field_8073},
      {"scratch_tail", "bonfie.physical_screen.13", class_1802.field_42716},
      {"touch_chest", "bonfie.physical_screen.6", class_1802.field_8279},
      {"rub_belly", "bonfie.physical_screen.7", class_1802.field_20414},
      {"spank", "bonfie.physical_screen.8", class_1802.field_8777}
   };

   protected void method_25426() {
      class_310 var1 = class_310.method_1551();
      GirlEntity var2 = var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var3 ? var3 : null;
      ArrayList var9 = new ArrayList();

      for (Object[] var7 : ACTIONS) {
         ContactGesture var8 = ContactGesture.byId((String)var7[0]);
         if (var2 == null || var8 == null || var8.availableFor(var2)) {
            var9.add(var7);
         }
      }

      boolean var11 = Gn.available(var2, Ge.BACK_HUG);
      this.beginPanel(var9.size() + 3 + (var11 ? 1 : 0), 224);
      this.row(
         class_2561.method_43471("bonfie.romantic.entry").method_27692(class_124.field_1061),
         class_1799.field_8037,
         b -> this.field_22787.method_1507(new lQ(this.entityId, this))
      );
      if (var11) {
         this.row("bonfie.authored_rest.start.back_hug", new class_1799(class_1802.field_19044), b -> {
            this.sendByte(Gn.START, Ge.BACK_HUG.code);
            this.method_25419();
         });
      }

      for (Object[] var13 : (Iterable<Object[]>)(var9)) {
         String var14 = (String)var13[0];
         this.row((String)var13[1], new class_1799((class_1792)var13[2]), b -> {
            this.sendString(Ev.PHYSICAL_CONTACT, var14);
            this.method_25419();
         });
      }

      this.row("bonfie.menu_screen.13", new class_1799(class_1802.field_8789), b -> {
         this.sendEmpty(Ev.SLEEP_TOGETHER);
         this.method_25419();
      });
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ih(this.entityId)));
   }

   public iZ(int entityId) {
      super("bonfie.physical_screen.9", "bonfie.physical_screen.10", "bonfie.physical_screen.11", entityId);
   }
}
