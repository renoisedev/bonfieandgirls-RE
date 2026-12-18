package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.class_2540;
import net.minecraft.class_2960;

public class Ei {
   public final class_2960 soundId;
   public final String displayName;
   public class_2960 soundId() { return this.soundId; }
   public String displayName() { return this.displayName; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ei)) return false; Ei o = (Ei) other; return java.util.Objects.equals(soundId, o.soundId) && java.util.Objects.equals(displayName, o.displayName); }
   @Override public int hashCode() { return java.util.Objects.hash(soundId, displayName); }
   @Override public String toString() { return "Ei[" + "soundId=" + soundId + ", " + "displayName=" + displayName + "]"; }

   static final Pattern LOCAL_SOUND = Pattern.compile("local_music/[0-9a-f]{24}");
   public static final int MAX_TRACKS = 128;
   public static final int MAX_NAME_CHARS = 80;
   static final int MAX_ID_CHARS = 64;

   public static boolean isLocalSound(class_2960 id) {
      return id != null && "bonfie".equals(id.method_12836()) && LOCAL_SOUND.matcher(id.method_12832()).matches();
   }

   public Ei(class_2960 soundId, String displayName) {
      displayName = normalizeName(displayName);
      this.soundId = soundId;
      this.displayName = displayName;
   }

   public static List<Ei> sanitize(List<Ei> tracks) {
      if (tracks != null && !tracks.isEmpty()) {
         LinkedHashMap<net.minecraft.class_2960, Ei> var1 = new LinkedHashMap();

         for (Ei var3 : tracks) {
            if (var3 != null && isLocalSound(var3.soundId())) {
               var1.putIfAbsent(var3.soundId(), new Ei(var3.soundId(), var3.displayName()));
               if (var1.size() >= 128) {
                  break;
               }
            }
         }

         return List.copyOf(new ArrayList<>(var1.values()));
      } else {
         return List.of();
      }
   }

   public static List<Ei> read(class_2540 buf) {
      int var1 = buf.method_10816();
      if (var1 >= 0 && var1 <= 128) {
         LinkedHashMap<net.minecraft.class_2960, Ei> var2 = new LinkedHashMap();

         for (int var3 = 0; var3 < var1; var3++) {
            String var4 = buf.method_10800(64);
            String var5 = buf.method_10800(80);

            try {
               class_2960 var6 = new class_2960(var4);
               if (isLocalSound(var6)) {
                  var2.putIfAbsent(var6, new Ei(var6, var5));
               }
            } catch (IllegalArgumentException var7) {
            }
         }

         return List.copyOf(var2.values());
      } else {
         return List.of();
      }
   }

   static String normalizeName(String value) {
      String var1 = value == null ? "" : value.replace('\n', ' ').replace('\r', ' ').trim();
      if (var1.length() > 80) {
         var1 = var1.substring(0, 80);
      }

      return var1.isBlank() ? "Без названия" : var1;
   }

   public static void write(class_2540 buf, List<Ei> tracks) {
      List<Ei> var2 = sanitize(tracks);
      buf.method_10804(var2.size());

      for (Ei var4 : var2) {
         buf.method_10788(var4.soundId().toString(), 64);
         buf.method_10788(var4.displayName(), 80);
      }
   }
}
