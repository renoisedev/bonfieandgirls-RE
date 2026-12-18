package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public class gD extends class_437 {
   private class_342 field;
   private final int entityId;
   private static final int PANEL_W = 260;
   private final String hintKey;
   private final class_437 parent;
   private final Byte setting;
   private static final int PANEL_H = 116;
   private final String titleKey;

   public gD(int entityId, class_437 parent) {
      this(entityIdx, parentx, null, "bonfie.ui.ai_key_title", "bonfie.ui.ai_key_hint");
   }

   private class_2561 stateLine() {
      return switch (cH.getAiState()) {
         case 1 -> class_2561.method_43471("bonfie.ui.ai_state_none").method_27692(class_124.field_1061);
         case 2 -> class_2561.method_43471("bonfie.ui.ai_state_shared").method_27692(class_124.field_1054);
         case 3 -> class_2561.method_43471("bonfie.ui.ai_state_personal").method_27692(class_124.field_1060);
         default -> class_2561.method_43471("bonfie.ui.ai_state_off").method_27692(class_124.field_1080);
      };
   }

   protected void method_25426() {
      int var1 = this.field_22789 / 2 - 130;
      int var2 = this.field_22790 / 2 - 58;
      this.field = new class_342(this.field_22793, var1 + 12, var2 + 46, 236, 18, class_2561.method_43471("bonfie.ui.ai_key_field"));
      this.field.method_1880(200);
      this.field.method_1854((shown, offset) -> class_5481.method_30747("•".repeat(shown.length()), class_2583.field_24360));
      this.method_25429(this.field);
      this.method_48265(this.field);
      int var3 = var2 + 116 - 30;
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_save"), b -> this.send(this.field.method_1882()))
            .dimensions(var1 + 12, var3, 76, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_clear"), b -> this.send(""))
            .dimensions(var1 + 94, var3, 76, 20)
            .build()
      );
      this.method_37063(
         kN.button(this.field_22793, this.entityId, class_2561.method_43471("bonfie.ui.ai_key_back"), b -> this.field_22787.method_1507(this.parent))
            .dimensions(var1 + 176, var3, 72, 20)
            .build()
      );
   }

   private void send(String key) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(this.entityId);
      if (this.setting != null) {
         var2.writeByte(this.setting);
      }

      var2.method_10788(key, 200);
      ClientPlayNetworking.send(this.setting == null ? Ev.SET_AI_KEY : Ev.SET_AI_SETTING, var2);
      this.method_25419();
   }

   public gD(int entityId, class_437 parent, Byte setting, String titleKey, String hintKey) {
      super(class_2561.method_43471(titleKeyx));
      this.entityId = entityIdx;
      this.parent = parentx;
      this.setting = settingx;
      this.titleKey = titleKeyx;
      this.hintKey = hintKeyx;
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - 130;
      int var6 = this.field_22790 / 2 - 58;
      iX.drawPanel(context, var5, var6, 260, 116, iX.paletteFor(iX.companionVariant(this.entityId)));
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var6 + 8, -1);
      context.method_27534(this.field_22793, this.stateLine(), this.field_22789 / 2, var6 + 22, -4210753);
      context.method_27535(this.field_22793, class_2561.method_43471(this.hintKey), var5 + 12, var6 + 33, -6645094);
      context.method_27535(this.field_22793, class_2561.method_43471("bonfie.ui.ai_key_hint2"), var5 + 12, var6 + 68, -8750470);
      this.field.method_25394(context, mouseX, mouseY, delta);
      super.method_25394(context, mouseX, mouseY, delta);
   }
}
