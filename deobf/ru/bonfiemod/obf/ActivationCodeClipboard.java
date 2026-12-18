package ru.bonfiemod.obf;

import net.minecraft.class_309;

final class ActivationCodeClipboard {
   private int checkTicks;
   private final String text = LicenseManager.buildActivationCode();

   boolean copy(class_309 keyboard) {
      keyboard.method_1455(this.text);
      this.checkTicks = 40;
      return !this.changed(keyboard);
   }

   boolean changed(class_309 keyboard) {
      if (this.checkTicks <= 0) {
         return false;
      } else {
         this.checkTicks--;
         if (this.text.equals(keyboard.method_1460())) {
            return false;
         } else {
            this.stopChecking();
            return true;
         }
      }
   }

   void stopChecking() {
      this.checkTicks = 0;
   }

   String text() {
      return this.text;
   }
}
