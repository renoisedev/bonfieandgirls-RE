package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

final class kj extends class_4185 implements kk {
   private int order;
   private final class_2960 icon;

   @Override
   public void setIntroOrder(int order) {
      this.order = orderx;
   }

   kj(int x, int y, class_2960 icon, class_2561 tooltip, class_4241 action) {
      super(x, y, 24, 24, tooltip, action, field_40754);
      this.icon = iconx;
      this.method_47400(class_7919.method_47407(tooltip));
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      boolean var5 = this.method_49606();
      float var6 = kp.introProgress(this.order);
      if (!(var6 <= 0.0F)) {
         context.method_51448().method_22903();
         context.method_51448().method_46416(0.0F, (1.0F - var6) * 22.0F, 0.0F);
         context.method_25294(
            this.method_46426(),
            this.method_46427(),
            this.method_46426() + this.field_22758,
            this.method_46427() + this.field_22759,
            kp.fade(var5 ? -595975351 : -1206514918, var6)
         );
         int var7 = kp.fade(-387425388, var6);
         context.method_25294(this.method_46426(), this.method_46427(), this.method_46426() + this.field_22758, this.method_46427() + 1, var7);
         context.method_25294(
            this.method_46426(),
            this.method_46427() + this.field_22759 - 1,
            this.method_46426() + this.field_22758,
            this.method_46427() + this.field_22759,
            var7
         );
         context.method_25294(this.method_46426(), this.method_46427(), this.method_46426() + 1, this.method_46427() + this.field_22759, var7);
         context.method_25294(
            this.method_46426() + this.field_22758 - 1,
            this.method_46427(),
            this.method_46426() + this.field_22758,
            this.method_46427() + this.field_22759,
            var7
         );
         byte var8 = 4;
         class_2960 var9 = !this.icon.equals(kp.MUSIC_ON) && !this.icon.equals(kp.MUSIC_OFF) ? this.icon : (cI.isMenuMusic() ? kp.MUSIC_ON : kp.MUSIC_OFF);
         RenderSystem.enableBlend();
         context.method_51422(1.0F, 1.0F, 1.0F, var6);
         context.method_25293(var9, this.method_46426() + var8, this.method_46427() + var8, 16, 16, 0.0F, 0.0F, 16, 16, 16, 16);
         context.method_51422(1.0F, 1.0F, 1.0F, 1.0F);
         context.method_51448().method_22909();
      }
   }
}
