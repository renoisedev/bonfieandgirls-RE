package ru.bonfiemod.ai;

import java.util.Locale;

public enum AiMusicCommand {
   PLAY,
   STOP,
   NEXT,
   PREVIOUS;

   private static final String[][] ALIASES = new String[][]{
      {"STOP", "stop", "off", "pause", "silence", "выключ", "выруб", "отключ", "хватит", "тишин", "прекрат", "останов", "надоел", "убери музык"},
      {"PREVIOUS", "previous", "prev", "back", "назад", "предыдущ", "прошл", "верни"},
      {"NEXT", "next", "skip", "forward", "далее", "дальше", "следующ", "переключ", "другую", "другой трек", "смени"},
      {"PLAY", "play", "start", "on", "resume", "включ", "поставь", "спой", "музык", "песн", "трек"}
   };

   public static AiMusicCommand byId(String raw) {
      if (raw == null) {
         return PLAY;
      } else {
         String var1 = raw.trim().toLowerCase(Locale.ROOT).replace('ё', 'е');
         if (var1.isEmpty()) {
            return PLAY;
         } else {
            for (String[] var5 : ALIASES) {
               for (int var6 = 1; var6 < var5.length; var6++) {
                  if (var1.equals(var5[var6])) {
                     return valueOf(var5[0]);
                  }
               }
            }

            for (String[] var10 : ALIASES) {
               for (int var11 = 1; var11 < var10.length; var11++) {
                  if (var1.contains(var10[var11])) {
                     return valueOf(var10[0]);
                  }
               }
            }

            return PLAY;
         }
      }
   }
}
