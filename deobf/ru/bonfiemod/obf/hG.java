package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;

public final class hG extends iX {
   protected void method_25426() {
      this.beginPanel(4, 224);
      float var1 = dd.getAffection();
      String var2 = this.girlId();
      if (beyondRepair(this.entityId)) {
         this.infoRow(class_2561.method_43471("bonfie.dimensions.inner_sealed"), new class_1799(class_1802.field_27063));
         this.infoRow(class_2561.method_43471("bonfie.dimensions.body_sealed"), new class_1799(class_1802.field_8523));
         this.infoRow(class_2561.method_43471("bonfie.dimensions.virtual_sealed"), new class_1799(class_1802.field_28651));
         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
      } else {
         if (var1 >= 100.0F) {
            this.hintRow("bonfie.dimensions.inner", "bonfie.dimensions.inner_hint", new class_1799(class_1802.field_27063), b -> {
               if (var2 != null) {
                  qW.sendAction(var2, this.entityId, (byte)6);
               }

               this.field_22787.method_1507(null);
            });
         } else {
            this.infoRow(
               class_2561.method_43469("bonfie.dimensions.inner_menu_locked", new Object[]{Math.round(100.0F)}), new class_1799(class_1802.field_27063)
            );
         }

         if (var1 >= 70.0F) {
            this.row("bonfie.body.menu", new class_1799(class_1802.field_8523), b -> {
               Runnable var2x = () -> {
                  this.sendEmpty(Ep.ENTER);
                  this.field_22787.method_1507(null);
               };
               if (!Tutorials.offer(Tutorial.BODY, this, this.entityId, var2x)) {
                  var2x.run();
               }
            });
         } else {
            this.infoRow(class_2561.method_43469("bonfie.body.menu_locked", new Object[]{Math.round(70.0F)}), new class_1799(class_1802.field_8523));
         }

         if (var1 >= 100.0F) {
            this.hintRow("bonfie.dimensions.virtual", "bonfie.dimensions.virtual_hint", new class_1799(class_1802.field_28651), b -> {
               if (var2 != null) {
                  this.field_22787.method_1507(new kz(this.entityId, var2));
               }
            });
         } else {
            this.infoRow(
               class_2561.method_43469("bonfie.dimensions.virtual_menu_locked", new Object[]{Math.round(100.0F)}), new class_1799(class_1802.field_28651)
            );
         }

         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jI(this.entityId)));
      }
   }

   private String girlId() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? ci.girlId(var1)
         : null;
   }

   @Override
   protected int trackedSignature() {
      float var1 = dd.getAffection();
      return (var1 >= 100.0F ? 1 : 0) | (var1 >= 70.0F ? 2 : 0) | (var1 >= 100.0F ? 4 : 0) | (beyondRepair(this.entityId) ? 8 : 0);
   }

   public hG(int entityId) {
      super("bonfie.dimensions.title", speakerName(entityId), "bonfie.dimensions.sub", entityId);
   }
}
