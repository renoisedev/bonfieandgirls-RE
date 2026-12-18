package ru.bonfiemod.obf;

import java.util.Random;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;

public interface nb {
   class_2561 title();

   float progress();

   void render(class_332 var1, class_327 var2, int var3, int var4, float var5, iV var6);

   default boolean mouseReleased(double mouseX, double mouseY, int button) {
      return false;
   }

   default boolean mouseDragged(double mouseX, double mouseY, int button) {
      return false;
   }

   void layout(int var1, int var2, int var3, int var4, Random var5);

   default boolean keyPressed(int keyCode) {
      return false;
   }

   default boolean failed() {
      return false;
   }

   default boolean mouseClicked(double mouseX, double mouseY, int button) {
      return false;
   }

   boolean solved();

   void tick();
}
