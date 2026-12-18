package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import ru.bonfiemod.memory.MemoryKind;

public final class Dm {
   public static final int NOTE_VARIANTS = 2;
   private static final long SAME_TIME_DAYS = 1L;
   public static final int CAPACITY = 200;
   private final ArrayDeque<Dl> recent;
   private final List<Dk> episodes = new ArrayList<>();
   private final GirlEntity girl;
   private static final double SAME_PLACE = 48.0;
   private static final int RECENT_CAPACITY = 8;

   public void writeNbt(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Dk var4 : this.episodes) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Kind", var4.kind().getId());
         var5.method_10544("Day", var4.day());
         var5.method_10582("Dim", var4.dimension());
         var5.method_10569("X", var4.pos().method_10263());
         var5.method_10569("Y", var4.pos().method_10264());
         var5.method_10569("Z", var4.pos().method_10260());
         if (var4.hasPhoto()) {
            var5.method_10544("Photo", var4.photo());
         }

         var2.add(var5);
      }

      nbt.method_10566("BonfieMemory", var2);
   }

   public int distinctKinds() {
      EnumSet var1 = EnumSet.noneOf(MemoryKind.class);

      for (Dk var3 : this.episodes) {
         var1.add(var3.kind());
      }

      return var1.size();
   }

   public long firstDayOf(MemoryKind kind) {
      long var2 = -1L;

      for (Dk var5 : this.episodes) {
         if (var5.kind() == kind && (var2 < 0L || var5.day() < var2)) {
            var2 = var5.day();
         }
      }

      return var2;
   }

   public Dm(GirlEntity girl) {
      this.recent = new ArrayDeque<>();
      this.girl = girlx;
   }

   private String dimensionId() {
      return this.girl.method_37908().method_27983().method_29177().toString();
   }

   public boolean isEmpty() {
      return this.episodes.isEmpty();
   }

   public static String noteKey(Dk episode, String girlId, int variants) {
      int var3 = episode.kind().ordinal() * 31 + (int)(episode.day() * 7L) + episode.pos().hashCode();
      int var4 = Math.min(Math.max(1, variants), MemoryKind.lineVariants(girlId));
      int var5 = Math.floorMod(var3, var4) + 1;
      return episode.kind().lineKey(girlId, var5);
   }

   public boolean attachPhoto(MemoryKind kind, long day, long photo) {
      for (int var6 = 0; var6 < this.episodes.size(); var6++) {
         Dk var7 = this.episodes.get(var6);
         if (var7.kind() == kind && var7.day() == day && !var7.hasPhoto()) {
            this.episodes.set(var6, new Dk(var7.kind(), var7.day(), var7.dimension(), var7.pos(), photo));
            return true;
         }
      }

      return false;
   }

   public boolean remember(MemoryKind kind) {
      if (kind != null && !this.girl.method_37908().field_9236) {
         this.noteRecent(kind);
         long var2 = this.today();
         String var4 = this.dimensionId();
         class_2338 var5 = this.girl.method_24515();

         for (Dk var7 : this.episodes) {
            if (var7.kind() == kind && var2 - var7.day() <= 1L && var7.dimension().equals(var4) && var7.pos().method_10262(var5) <= 2304.0) {
               return false;
            }
         }

         this.episodes.add(new Dk(kind, var2, var4, var5.method_10062()));
         this.trim();
         return true;
      } else {
         return false;
      }
   }

   public List<Dk> all() {
      return this.episodes;
   }

   public long today() {
      return this.girl.method_37908().method_8510() / 24000L;
   }

   public long daysSince(Dk episode) {
      return Math.max(0L, this.today() - episode.day());
   }

   public void readNbt(class_2487 nbt) {
      this.episodes.clear();
      if (nbt.method_10573("BonfieMemory", 9)) {
         class_2499 var2 = nbt.method_10554("BonfieMemory", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            class_2487 var4 = var2.method_10602(var3);
            MemoryKind var5 = MemoryKind.byId(var4.method_10558("Kind"));
            if (var5 != null) {
               this.episodes
                  .add(
                     new Dk(
                        var5,
                        var4.method_10537("Day"),
                        var4.method_10558("Dim"),
                        new class_2338(var4.method_10550("X"), var4.method_10550("Y"), var4.method_10550("Z")),
                        var4.method_10537("Photo")
                     )
                  );
            }
         }

         this.trim();
      }
   }

   private void trim() {
      while (this.episodes.size() > 200) {
         int var1 = -1;

         for (int var2 = 0; var2 < this.episodes.size(); var2++) {
            Dk var3 = this.episodes.get(var2);
            if (!isMilestoneLock(var3.kind())) {
               if (var1 < 0) {
                  var1 = var2;
               } else {
                  Dk var4 = this.episodes.get(var1);
                  if (var3.weight() < var4.weight() || var3.weight() == var4.weight() && var3.day() < var4.day()) {
                     var1 = var2;
                  }
               }
            }
         }

         if (var1 < 0) {
            break;
         }

         this.episodes.remove(var1);
      }
   }

   public Dk recall() {
      long var1 = this.today();
      int var3 = 0;

      for (Dk var5 : this.episodes) {
         if (var1 - var5.day() >= 1L) {
            var3 += var5.weight();
         }
      }

      if (var3 <= 0) {
         return null;
      } else {
         int var7 = this.girl.method_6051().method_43048(var3);

         for (Dk var6 : this.episodes) {
            if (var1 - var6.day() >= 1L) {
               var7 -= var6.weight();
               if (var7 < 0) {
                  return var6;
               }
            }
         }

         return null;
      }
   }

   private void noteRecent(MemoryKind kind) {
      long var2 = this.girl.method_37908().method_8510();
      this.recent.removeIf(r -> r.kind() == kind);
      this.recent.addLast(new Dl(kind, var2));

      while (this.recent.size() > 8) {
         this.recent.removeFirst();
      }
   }

   private static boolean isMilestoneLock(MemoryKind kind) {
      return kind == MemoryKind.FIRST_MEETING
         || kind == MemoryKind.TOGETHER_WEEK
         || kind == MemoryKind.TOGETHER_FORTNIGHT
         || kind == MemoryKind.TOGETHER_MONTH
         || kind == MemoryKind.TOGETHER_HUNDRED;
   }

   public Dk recallHere(double radius) {
      long var3 = this.today();
      String var5 = this.dimensionId();
      class_2338 var6 = this.girl.method_24515();
      Dk var7 = null;

      for (Dk var9 : this.episodes) {
         if (var9.dimension().equals(var5)
            && var3 - var9.day() >= 1L
            && !(var9.pos().method_10262(var6) > radius * radius)
            && (var7 == null || var9.weight() > var7.weight())) {
            var7 = var9;
         }
      }

      return var7;
   }

   public List<Dl> recentWithin(long ticks) {
      long var3 = this.girl.method_37908().method_8510();
      ArrayList var5 = new ArrayList();
      Iterator var6 = this.recent.descendingIterator();

      while (var6.hasNext()) {
         Dl var7 = (Dl)var6.next();
         if (var3 - var7.worldTime() <= ticks) {
            var5.add(var7);
         }
      }

      return var5;
   }

   public boolean remembers(MemoryKind kind) {
      for (Dk var3 : this.episodes) {
         if (var3.kind() == kind) {
            return true;
         }
      }

      return false;
   }

   public int count(MemoryKind kind) {
      int var2 = 0;

      for (Dk var4 : this.episodes) {
         if (var4.kind() == kind) {
            var2++;
         }
      }

      return var2;
   }

   public void trimForTesting() {
      this.trim();
   }
}
