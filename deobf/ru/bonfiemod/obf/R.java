package ru.bonfiemod.obf;

import java.util.Locale;

public enum R {
   ATTACK_TARGET,
   PLAY_GAME,
   SET_TASK,
   CHANGE_TASK_DIRECTION,
   CONTROL_MUSIC,
   TRIGGER_INTERACTION;
   // $VF: synthetic field
   private static final R[] $VALUES = $values();

   public static R byName(String raw) {
      if (raw == null) {
         return null;
      } else {
         String var1 = raw.trim().toUpperCase(Locale.ROOT).replace('-', '_');
         if (var1.equals("START_TASK")) {
            return SET_TASK;
         } else if (!var1.equals("PLAY_MUSIC")
            && !var1.equals("MUSIC")
            && !var1.equals("TOGGLE_MUSIC")
            && !var1.equals("SET_MUSIC")
            && !var1.equals("MUSIC_CONTROL")) {
            if (!var1.equals("ATTACK")
               && !var1.equals("KILL")
               && !var1.equals("FIGHT")
               && !var1.equals("ATTACK_MOB")
               && !var1.equals("KILL_MOB")
               && !var1.equals("ATTACK_ENTITY")) {
               for (R var5 : values()) {
                  if (var5.name().equals(var1)) {
                     return var5;
                  }
               }

               return null;
            } else {
               return ATTACK_TARGET;
            }
         } else {
            return CONTROL_MUSIC;
         }
      }
   }
}
