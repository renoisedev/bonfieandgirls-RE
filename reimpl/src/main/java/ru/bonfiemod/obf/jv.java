package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class jv extends iX {
   static boolean pinMode;
   static final Object[][] ACTS = new Object[][]{
      {"peek", "bonfie.sister_face.act.peek", "bonfie.sister_face.hint.peek", class_1802.field_8449},
      {"cheeks", "bonfie.sister_face.act.cheeks", "bonfie.sister_face.hint.cheeks", class_1802.field_8241},
      {"brow", "bonfie.sister_face.act.brow", "bonfie.sister_face.hint.brow", class_1802.field_8076},
      {"rattle", "bonfie.sister_face.act.rattle", "bonfie.sister_face.hint.rattle", class_1802.field_8530},
      {"cascade", "bonfie.sister_face.act.cascade", "bonfie.sister_face.hint.cascade", class_1802.field_8249},
      {"full", "bonfie.sister_face.act.full", "bonfie.sister_face.hint.full", class_1802.field_8537}
   };
   final CompanionVariant variant;

   String pinned() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof xY var2 ? var2.pinnedFaceAct() : "";
   }

   protected void method_25426() {
      String var1 = this.pinned();
      this.beginPanel(ACTS.length + 2 + (var1.isEmpty() ? 0 : 1), 252);
      this.hintRow(
         pinMode ? "bonfie.sister_face.pin_on" : "bonfie.sister_face.pin_off",
         "bonfie.sister_face.hint.pin",
         new class_1799(pinMode ? class_1802.field_8366 : class_1802.field_8865),
         b -> {
            pinMode = !pinMode;
            this.method_41843();
         }
      );
      if (!var1.isEmpty()) {
         this.row(
            class_2561.method_43469(
               "bonfie.sister_face.unpin",
               new Object[]{
                  class_2561.method_43471("bonfie.sister_face.act." + (var1))
               }
            ),
            new class_1799(class_1802.field_8868),
            b -> this.sendString(
               Ev.REQUEST_ACTION, (this.girl()) + "_face_unpin"
            )
         );
      }

      for (Object[] var5 : ACTS) {
         String var6 = this.girl() + "_face_" + var5[0];
         this.hintRow(
            (String)var5[1],
            (String)var5[2],
            new class_1799((class_1792)var5[3]),
            b -> this.sendString(
               Ev.REQUEST_ACTION, pinMode ? (var6) + "_pin" : var6
            )
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new jx(this.entityId, this.variant)));
   }

   String girl() {
      return this.variant.getId();
   }

   public jv(int entityId, CompanionVariant variant) {
      super("bonfie.sister_face.title", speakerName(entityId), "bonfie.sister_face.sub", entityId);
      this.variant = variant;
   }

   @Override
   protected int trackedSignature() {
      return this.pinned().hashCode();
   }
}
