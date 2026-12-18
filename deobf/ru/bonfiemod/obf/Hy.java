package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class Hy {
   public static final int RING_HASTE_LEVEL = 2;
   private static final int FAME_ABSORPTION_TICKS = 6000;
   private static final Map<UUID, Integer> SENT = new HashMap<>();
   private static int ticks;
   private static final int FAME_ABSORPTION_AMPLIFIER = 3;
   private static final int INTERVAL = 20;

   private static void syncToClient(class_3222 player, HL gear) {
      if (player.field_13987 != null) {
         int var2 = (gear.hasAmulet() ? 1 : 0) | (gear.hasRing() ? 2 : 0);
         Integer var3 = SENT.get(player.method_5667());
         if (var3 == null || var3 != var2) {
            SENT.put(player.method_5667(), var2);
            Ev.sendSurvivalGear(player, gear.hasAmulet(), gear.hasRing());
         }
      }
   }

   public static boolean equip(class_3222 player, BU slot, class_1799 stack) {
      Hv var3 = Hv.of(player);
      int var4 = slot == BU.AMULET ? 0 : 1;
      class_1799 var5 = var3 != null
         ? var3.method_5438(var4)
         : (
            slot == BU.AMULET
               ? HN.get(player.method_5682()).gearOf(player.method_5667()).getAmulet()
               : HN.get(player.method_5682()).gearOf(player.method_5667()).getRing()
         );
      class_1799 var6 = stack.method_7972();
      var6.method_7939(1);
      stack.method_7934(1);
      if (!var5.method_7960()) {
         HK.give(player, var5.method_7972());
      }

      if (var3 != null) {
         var3.method_5447(var4, var6);
      } else if (slot == BU.AMULET) {
         HN.get(player.method_5682()).setAmulet(player.method_5667(), var6);
         onGearChanged(player);
      } else {
         HN.get(player.method_5682()).setRing(player.method_5667(), var6);
         onGearChanged(player);
      }

      player.method_7353(class_2561.method_43469("bonfie.survival.gear.worn", new Object[]{var6.method_7964()}), true);
      return true;
   }

   private static void refreshWorldFame(class_3222 player) {
      class_1293 var1 = player.method_6112(sS.WORLD_FAME);
      if (var1 == null || var1.method_5584() <= 600) {
         player.method_6092(new class_1293(sS.WORLD_FAME, 1200, 0, true, false, true));
      }
   }

   private static void refreshFameAbsorption(class_3222 player) {
      class_1293 var1 = player.method_6112(class_1294.field_5898);
      if (var1 == null || var1.method_5578() < 3 || var1.method_5584() <= 20) {
         player.method_6092(new class_1293(class_1294.field_5898, 6000, 3, true, false, false));
      }
   }

   public static void onGearChanged(class_3222 player) {
      HL var1 = HN.get(player.method_5682()).gearOf(player.method_5667());
      syncWornEffects(player, var1);
      syncToClient(player, var1);
      f.noteRelics(player, var1.hasRing(), var1.hasAmulet());
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Hy::tick);
   }

   private static void syncWornEffects(class_3222 player, HL gear) {
      keepEffect(player, sS.AMULET_POWER, gear.hasAmulet());
      keepEffect(player, sS.RING_KNOWLEDGE, gear.hasRing());
   }

   public static void openScreen(class_3222 player) {
      player.method_17355(new Hx(player));
   }

   private static void tick(MinecraftServer server) {
      if (++ticks >= 20) {
         ticks = 0;
         HN var1 = HN.get(server);
         HashSet var2 = new HashSet();

         for (class_3222 var4 : server.method_3760().method_14571()) {
            var2.add(var4.method_5667());
            HL var5 = var1.gearOf(var4.method_5667());
            syncWornEffects(var4, var5);
            if (var5.hasWorldFame()) {
               refreshWorldFame(var4);
               refreshFameAbsorption(var4);
            }

            syncToClient(var4, var5);
            f.noteRelics(var4, var5.hasRing(), var5.hasAmulet());
         }

         SENT.keySet().retainAll(var2);
      }
   }

   public static boolean hasRing(class_3222 player) {
      return player.method_5682() != null && HN.get(player.method_5682()).gearOf(player.method_5667()).hasRing();
   }

   public static boolean hasAmulet(class_3222 player) {
      return player.method_5682() != null && HN.get(player.method_5682()).gearOf(player.method_5667()).hasAmulet();
   }

   private static void keepEffect(class_3222 player, class_1291 type, boolean wear) {
      class_1293 var3 = player.method_6112(type);
      if (wear) {
         if (var3 != null && var3.method_5584() > 600) {
            return;
         }

         player.method_6092(new class_1293(type, 1200, 0, true, false, true));
      } else if (var3 != null) {
         player.method_6016(type);
      }
   }

   private Hy() {
   }
}
