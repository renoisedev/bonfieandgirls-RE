package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_357;

final class km extends class_357 {
   protected void method_25346() {
      this.method_25355(class_2561.method_43469("bonfie.title.music_volume", new Object[]{Math.round(this.field_22753 * 100.0)}));
   }

   km(int x, int y, int w, int h, double value) {
      super(x, y, w, h, class_2561.method_43473(), value);
      this.method_25346();
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      int var7 = this.method_25368();
      int var8 = this.method_25364();
      boolean var9 = this.method_49606() || this.method_25370();
      context.method_25294(var5, var6, var5 + var7, var6 + var8, var9 ? -595975351 : -1206514918);
      ko.frame(context, var5, var6, var7, var8, var9 ? 1.0F : 0.0F);
      int var10 = var5 + 8;
      int var11 = var7 - 16;
      int var12 = var6 + var8 - 6;
      int var13 = var10 + (int)Math.round(var11 * this.field_22753);
      context.method_25294(var10, var12, var10 + var11, var12 + 2, -14215902);
      context.method_25294(var10, var12, var13, var12 + 2, -31052);
      context.method_25294(var13 - 2, var12 - 2, var13 + 3, var12 + 4, -10779);
      context.method_27534(class_310.method_1551().field_1772, this.method_25369(), var5 + var7 / 2, var6 + 5, -1);
   }

   protected void method_25344() {
      int var1 = (int)Math.round(this.field_22753 * 100.0);
      cI.setMenuMusicVolume(var1);
      cI.setMenuMusic(var1 > 0);
      if (var1 == 0) {
         pc.stop();
      }
   }
}
