package ru.bonfiemod.sound;

import net.minecraft.class_2561;
import net.minecraft.class_3414;
import ru.bonfiemod.obf.Hn;

public enum BonfieSong {
   SONG_1("song_1", Hn.SONG_1, 3229, "bonfie.song.1", "bonfie.song.2"),
   SONG_2("song_2", Hn.SONG_2, 2951, "bonfie.song.3", "bonfie.song.4"),
   SONG_3("song_3", Hn.SONG_3, 3823, "bonfie.song.5", "bonfie.song.6"),
   SONG_4("song_4", Hn.SONG_4, 3278, "bonfie.song.7", "bonfie.song.8"),
   SONG_5("song_5", Hn.SONG_5, 3361, "bonfie.song.9", "bonfie.song.10"),
   SONG_6("song_6", Hn.SONG_6, 3146, "bonfie.song.11", "bonfie.song.12"),
   SONG_7("song_7", Hn.SONG_7, 4486, "bonfie.song.13", "bonfie.song.14"),
   SONG_8("song_8", Hn.SONG_8, 4988, "bonfie.song.15", "bonfie.song.16"),
   SONG_9("song_9", Hn.SONG_9, 2478, "bonfie.song.17", "bonfie.song.18"),
   SONG_10("song_10", Hn.SONG_10, 3419, "bonfie.song.19", "bonfie.song.20"),
   SONG_11("song_11", Hn.SONG_11, 2190, "bonfie.song.21", "bonfie.song.22"),
   SONG_12("song_12", Hn.SONG_12, 2907, "bonfie.song.23", "bonfie.song.24"),
   SONG_13("song_13", Hn.SONG_13, 2180, "bonfie.song.25", "bonfie.song.26"),
   SONG_14("song_14", Hn.SONG_14, 4033, "bonfie.song.27", "bonfie.song.28"),
   SONG_15("song_15", Hn.SONG_15, 3502, "bonfie.song.29", "bonfie.song.30"),
   SONG_16("song_16", Hn.SONG_16, 4600, "bonfie.song.31", "bonfie.song.32"),
   SONG_17("song_17", Hn.SONG_17, 2977, "bonfie.song.33", "bonfie.song.34"),
   SONG_18("song_18", Hn.SONG_18, 2830, "bonfie.song.35", "bonfie.song.36"),
   SONG_19("song_19", Hn.SONG_19, 4601, "bonfie.song.37", "bonfie.song.38"),
   SONG_20("song_20", Hn.SONG_20, 4729, "bonfie.song.39", "bonfie.song.40"),
   SONG_21("song_21", Hn.SONG_21, 3839, "bonfie.song.41", "bonfie.song.42"),
   SONG_22("song_22", Hn.SONG_22, 4025, "bonfie.song.43", "bonfie.song.44"),
   SONG_23("song_23", Hn.SONG_23, 3370, "bonfie.song.45", "bonfie.song.46"),
   SONG_24("song_24", Hn.SONG_24, 2984, "bonfie.song.47", "bonfie.song.48");

   private final String id;
   private final class_3414 sound;
   private final int lengthTicks;
   private final String nameKey;
   private final String introLine;

   private BonfieSong(String var3, class_3414 var4, int var5, String var6, String var7) {
      this.id = var3;
      this.sound = var4;
      this.lengthTicks = var5;
      this.nameKey = var6;
      this.introLine = var7;
   }

   public String getId() {
      return this.id;
   }

   public class_3414 getSound() {
      return this.sound;
   }

   public int getLengthTicks() {
      return this.lengthTicks;
   }

   public String getNameKey() {
      return this.nameKey;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.nameKey);
   }

   public String getIntroLine() {
      return this.introLine;
   }

   public static BonfieSong byId(String id) {
      for (BonfieSong var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }
}
