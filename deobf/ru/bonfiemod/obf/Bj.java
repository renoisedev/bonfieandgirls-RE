package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.stream.IntStream;
import ru.bonfiemod.guitar.GuitarSong;

public final class Bj {
   private static final EnumMap<GuitarSong, int[]> HEADS = new EnumMap<>(GuitarSong.class);
   public static final double PREPARE_MS = 270.0;

   public static Bh combo(GuitarSong song, double songMs) {
      int[] var3 = song.comboTimes();
      int[] var4 = song.comboDurations();

      for (int var5 = var3.length - 1; var5 >= 0; var5--) {
         if (!(songMs < var3[var5])) {
            return songMs < var3[var5] + var4[var5] ? new Bh(song.comboKinds()[var5], var3[var5], var4[var5], songMs - var3[var5]) : null;
         }
      }

      return null;
   }

   static {
      for (GuitarSong var3 : GuitarSong.values()) {
         Bg var4 = var3.notes();
         HEADS.put(var3, IntStream.range(0, var4.size()).filter(i -> var4.isHead(i) && var4.girlNote(i)).toArray());
      }
   }

   public static Bi note(GuitarSong song, double songMs) {
      Bg var3 = song.notes();
      int[] var4 = HEADS.get(song);
      int var5 = 0;
      int var6 = var4.length;

      while (var5 < var6) {
         int var7 = var5 + var6 >>> 1;
         if (var3.timeMs[var4[var7]] <= songMs) {
            var5 = var7 + 1;
         } else {
            var6 = var7;
         }
      }

      Bi var8 = var5 > 0 ? note(var3, var4[var5 - 1]) : null;
      if (var8 != null && var8.holding(songMs)) {
         return var8;
      } else if (var5 >= var4.length || !(var3.timeMs[var4[var5]] - songMs <= 270.0) || var8 != null && !(songMs - var8.endMs >= 30.0)) {
         return var8 != null && songMs - var8.endMs < 550.0 ? var8 : null;
      } else {
         return note(var3, var4[var5]);
      }
   }

   private static Bi note(Bg notes, int index) {
      int var2 = 0;
      int var3 = notes.timeMs[index];
      int var4 = notes.holdEndMs(index);
      int var5 = index;

      while (var5 > 0 && notes.timeMs[var5 - 1] == var3) {
         var5--;
      }

      for (int var6 = var5; var6 < notes.size() && notes.timeMs[var6] == var3; var6++) {
         if (notes.isHead(var6) && notes.girlNote(var6)) {
            var2 |= 1 << (notes.lane[var6] & 3);
            var4 = Math.max(var4, notes.holdEndMs(var6));
         }
      }

      return new Bi(index, notes.lane[index] & 3, var2, var3, var4);
   }

   private Bj() {
   }
}
