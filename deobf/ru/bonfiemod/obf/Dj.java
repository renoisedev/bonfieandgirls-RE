package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_3222;
import ru.bonfiemod.memory.MemoryKind;

public final class Dj {
   private static final int WORTHY_WEIGHT = 7;
   private static final double RANGE = 32.0;
   private static final int SHARED_WINDOW = 100;
   private static final Map<UUID, Di> LAST = new HashMap<>();
   private static final int GAP_TICKS = 1200;
   private static final Map<UUID, Integer> NEXT = new HashMap<>();

   public static void onEpisode(GirlEntity girl, MemoryKind kind) {
      if (!girl.method_37908().field_9236) {
         if (kind.getWeight() >= 7) {
            if (girl.method_35057() instanceof class_3222 var2) {
               if (var2.method_5682() != null) {
                  if (var2.method_37908() == girl.method_37908()) {
                     if (!(girl.method_5858(var2) > 1024.0)) {
                        int var10 = var2.method_5682().method_3780();
                        long var4 = girl.getMemory().today();
                        Di var6 = LAST.get(var2.method_5667());
                        if (var6 != null && var6.kind() == kind && var6.day() == var4 && var10 - var6.tick() <= 100) {
                           girl.getMemory().attachPhoto(kind, var4, var6.photo());
                        } else {
                           Integer var7 = NEXT.get(var2.method_5667());
                           if (var7 == null || var10 >= var7) {
                              long var8 = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;
                              if (var8 == 0L) {
                                 var8 = 1L;
                              }

                              if (girl.getMemory().attachPhoto(kind, var4, var8)) {
                                 NEXT.put(var2.method_5667(), var10 + 1200);
                                 LAST.put(var2.method_5667(), new Di(var8, kind, var4, var10));
                                 Ev.sendDiaryPhotoRequest(var2, var8);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Dj() {
   }

   public static void forgetPlayer(UUID playerId) {
      NEXT.remove(playerId);
      LAST.remove(playerId);
   }
}
