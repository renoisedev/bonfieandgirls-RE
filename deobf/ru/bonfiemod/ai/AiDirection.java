package ru.bonfiemod.ai;

import java.util.Locale;
import net.minecraft.class_2350;

public enum AiDirection {
   FORWARD(0, 0),
   LEFT(-1, 0),
   RIGHT(1, 0),
   BACK(2, 0),
   UP(0, 1),
   DOWN(0, -1);

   private final int quarters;
   private final int pitch;

   private AiDirection(int var3, int var4) {
      this.quarters = var3;
      this.pitch = var4;
   }

   public int pitch() {
      return this.pitch;
   }

   public class_2350 turnFrom(class_2350 current) {
      if (this.quarters != 0 && current != null && !current.method_10166().method_10178()) {
         class_2350 var2 = current;

         for (int var3 = 0; var3 < Math.floorMod(this.quarters, 4); var3++) {
            var2 = var2.method_10170();
         }

         return var2;
      } else {
         return null;
      }
   }

   public static AiDirection byId(String raw) {
      if (raw == null) {
         return null;
      } else {
         String var1 = raw.trim().toUpperCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
         if (var1.startsWith("TURN_")) {
            var1 = var1.substring("TURN_".length());
         }
         return switch (var1) {
            case "LEFT", "WEST_RELATIVE" -> LEFT;
            case "RIGHT" -> RIGHT;
            case "BACK", "BACKWARD", "BEHIND", "REVERSE" -> BACK;
            case "UP", "UPWARD", "ABOVE" -> UP;
            case "DOWN", "DOWNWARD", "BELOW" -> DOWN;
            case "FORWARD", "AHEAD", "STRAIGHT" -> FORWARD;
            default -> null;
         };
      }
   }
}
