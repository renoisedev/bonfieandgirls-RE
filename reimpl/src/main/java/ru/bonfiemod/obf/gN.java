package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public class gN extends class_437 {
   final int entityId;
   final String initial;
   final class_437 parent;
   final boolean serverAnswers;
   class_342 field;
   final boolean secret;
   static final int PANEL_H = 112;
   static final int PANEL_W = 280;
   final String hintKey;
   final Consumer<String> sink;

   void send(String value) {
      this.sink.accept(value);
      if (this.serverAnswers) {
         this.method_25419();
      } else {
         this.field_22787.method_1507(this.parent);
         if (this.parent instanceof iX var2) {
            var2.rebuild();
         }
      }
   }

   public gN(int entityId, class_437 parent, String titleKey, String hintKey, String initial, Consumer<String> sink) {
      this(entityId, parent, titleKey, hintKey, initial, false, false, sink);
   }

   public boolean method_25421() {
      return false;
   }

   public gN(int entityId, class_437 parent, byte settingKey, String titleKey, String hintKey, String initial, boolean secret) {
      this(entityId, parent, titleKey, hintKey, initial, secret, true, value -> gI.send(entityId, settingKey, value));
   }

   gN(int entityId, class_437 parent, String titleKey, String hintKey, String initial, boolean secret, boolean serverAnswers, Consumer<String> sink) {
      super(class_2561.method_43471(titleKey));
      this.entityId = entityId;
      this.parent = parent;
      this.sink = sink;
      this.hintKey = hintKey;
      this.initial = initial == null ? "" : initial;
      this.secret = secret;
      this.serverAnswers = serverAnswers;
   }

   protected void method_25426() {
      int var1 = this.field_22789 / 2 - 140;
      int var2 = this.field_22790 / 2 - 56;
      this.field = new class_342(this.field_22793, var1 + 12, var2 + 44, 256, 18, this.field_22785);
      this.field.method_1880(200);
      if (!this.secret) {
         this.field.method_1852(this.initial);
      }

      if (this.secret) {
         this.field.method_1854((shown, offset) -> class_5481.method_30747("•".repeat(shown.length()), class_2583.field_24360));
      }

      this.method_25429(this.field);
      this.method_48265(this.field);
      int var3 = var2 + 112 - 28;
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_save"), b -> this.send(this.field.method_1882()))
            .dimensions(var1 + 12, var3, 84, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_clear"), b -> this.send(""))
            .dimensions(var1 + 102, var3, 84, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_back"), b -> this.field_22787.method_1507(this.parent))
            .dimensions(var1 + 192, var3, 76, 20)
            .build()
      );
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - 140;
      int var6 = this.field_22790 / 2 - 56;
      iX.drawPanel(context, var5, var6, 280, 112, iX.paletteFor(iX.companionVariant(this.entityId)));
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var6 + 10, -1);
      context.method_27535(this.field_22793, class_2561.method_43471(this.hintKey), var5 + 12, var6 + 28, -6645094);
      this.field.method_25394(context, mouseX, mouseY, delta);
      super.method_25394(context, mouseX, mouseY, delta);
   }
}
