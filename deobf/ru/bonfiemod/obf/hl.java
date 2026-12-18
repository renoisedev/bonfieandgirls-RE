package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class hl extends iX {
   private final boolean sammy;

   public hl(int entityId) {
      super("bonfie.circus.mechanics.title", speakerName(entityId), "bonfie.circus.mechanics.sub", entityId);
      this.sammy = companionVariant(entityId) == CompanionVariant.SAMMY;
   }

   protected void method_25426() {
      this.beginPanel(7, 280);
      String[] var1 = this.sammy ? new String[]{"cups", "catch", "cloth", "rest", "mirror"} : new String[]{"spring", "fuse", "tag", "switch", "meter"};
      class_1792[] var2 = this.sammy
         ? new class_1792[]{class_1802.field_27063, class_1802.field_8107, class_1802.field_19045, class_1802.field_8557, class_1802.field_8694}
         : new class_1792[]{class_1802.field_8777, class_1802.field_8626, class_1802.field_8073, class_1802.field_8619, class_1802.field_8643};
      String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".mechanics.">(
         this.sammy ? "sammy" : "poppi"
      );

      for (int var4 = 0; var4 < var1.length; var4++) {
         String var5 = var1[var4];
         this.hintRow(var3 + var5, var3 + var5, new class_1799(var2[var4]), button -> {
            if (var5.equals("switch")) {
               cC.request(this.entityId, "remote");
            } else {
               if (!var5.equals("cups") && !var5.equals("meter")) {
                  cC.request(this.entityId, var5);
                  if (var5.equals("tag") || var5.equals("mirror") || var5.equals("rest")) {
                     this.field_22787.method_1507(null);
                  }
               } else {
                  this.field_22787.method_1507(new kI(this.entityId, var5));
                  cC.request(this.entityId, var5);
               }
            }
         });
      }

      this.row("bonfie.circus.cancel", new class_1799(class_1802.field_8077), button -> cC.request(this.entityId, "cancel"));
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), button -> this.field_22787.method_1507(new jI(this.entityId)));
   }
}
