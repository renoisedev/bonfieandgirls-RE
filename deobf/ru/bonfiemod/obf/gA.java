package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_7529;

public final class gA extends class_437 {
   private final String initial;
   private static final int BOX_TOP = 50;
   private final int entityId;
   private class_7529 box;
   private final class_437 parent;
   private static final int PANEL_H = 212;
   private static final int PANEL_W = 340;
   private static final int BOX_H = 84;

   public void method_25393() {
      super.method_25393();
      if (this.box != null) {
         this.box.method_44406();
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - 170;
      int var6 = this.field_22790 / 2 - 106;
      iX.drawPanel(context, var5, var6, 340, 212, iX.paletteFor(iX.companionVariant(this.entityId)));
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var6 + 10, -1);
      context.method_51440(this.field_22793, class_2561.method_43471("bonfie.ui.ai_character_hint"), var5 + 12, var6 + 26, 316, -4605511);
      super.method_25394(context, mouseX, mouseY, delta);
      context.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.ui.ai_character_count", new Object[]{this.box.method_44405().length(), 1000}),
         var5 + 12,
         var6 + 50 + 84 + 6,
         -4605511
      );
      context.method_51440(this.field_22793, class_2561.method_43471("bonfie.ui.ai_character_warning"), var5 + 12, var6 + 50 + 84 + 20, 316, -1987979);
   }

   public gA(int entityId, class_437 parent, String initial) {
      super(class_2561.method_43471("bonfie.ui.ai_character_title"));
      this.entityId = entityIdx;
      this.parent = parentx;
      this.initial = initialx == null ? "" : initialx;
   }

   private void save(String instruction) {
      gI.send(this.entityId, (byte)11, instruction);
      this.method_25419();
   }

   protected void method_25426() {
      int var1 = this.field_22789 / 2 - 170;
      int var2 = this.field_22790 / 2 - 106;
      this.box = new class_7529(
         this.field_22793, var1 + 12, var2 + 50, 316, 84, class_2561.method_43471("bonfie.ui.ai_character_placeholder"), this.field_22785
      );
      this.box.method_44402(1000);
      this.box.method_44400(this.initial);
      this.method_37063(this.box);
      this.method_48265(this.box);
      int var3 = var2 + 212 - 30;
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_character_save"), b -> this.save(this.box.method_44405()))
            .dimensions(var1 + 12, var3, 92, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_character_reset"), b -> this.save(""))
            .dimensions(var1 + 110, var3, 132, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_back"), b -> this.field_22787.method_1507(this.parent))
            .dimensions(var1 + 248, var3, 80, 20)
            .build()
      );
   }
}
