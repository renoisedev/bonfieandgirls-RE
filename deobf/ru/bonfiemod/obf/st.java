package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopping;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_5218;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class st {
   private static boolean indexDirty;
   public static final class_2960 S2C_PAGE = id("director_lib_page");
   private static final SecureRandom RANDOM = new SecureRandom();
   private static List<ss> index;
   public static final class_2960 GET = id("director_lib_get");
   public static final class_2960 PUBLISH = id("director_lib_publish");
   private static Path folder;
   public static final class_2960 LIST = id("director_lib_list");
   private static final Logger LOG = LoggerFactory.getLogger("bonfie-director");
   public static final int MAX_TOTAL = 400;
   public static final class_2960 UNPUBLISH = id("director_lib_unpublish");
   public static final int MAX_PER_PLAYER = 30;
   private static final int FLUSH_TICKS = 600;
   public static final int PUBLISH_COOLDOWN = 100;
   private static final Set<String> COUNTED = new HashSet<>();
   public static final class_2960 S2C_FILE = id("director_lib_file");
   public static final class_2960 S2C_RESULT = id("director_lib_result");
   public static final int MAX_QUERY = 48;
   public static final int PAGE = 20;
   private static final Map<UUID, Long> LAST_PUBLISH = new HashMap<>();
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

   static void registerServer() {
      ServerPlayNetworking.registerGlobalReceiver(LIST, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(48);
         int var7 = buf.method_10816();
         boolean var8 = buf.readBoolean();
         server.execute(() -> sendPage(server, player, var5, var6, var7, var8));
      });
      ServerPlayNetworking.registerGlobalReceiver(GET, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(16);
         server.execute(() -> sendFile(server, player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(PUBLISH, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.readInt();
         String var7 = buf.method_10800(16);
         server.execute(() -> publish(server, player, var5, var6, var7));
      });
      ServerPlayNetworking.registerGlobalReceiver(UNPUBLISH, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         String var6 = buf.method_10800(16);
         server.execute(() -> unpublish(server, player, var5, var6));
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (indexDirty && server.method_3780() % 600 == 0) {
            flushIndex();
         }
      });
      ServerLifecycleEvents.SERVER_STOPPING.register((ServerStopping)server -> flushIndex());
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         index = null;
         folder = null;
         indexDirty = false;
         COUNTED.clear();
         LAST_PUBLISH.clear();
      });
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> LAST_PUBLISH.remove(handler.field_14140.method_5667()));
   }

   private static boolean isModerator(class_3222 player) {
      return player.method_5687(2);
   }

   private static void publish(MinecraftServer server, class_3222 player, int request, int uploadId, String replace) {
      sl var5 = sx.uploaded(player.method_5667(), uploadId);
      if (var5 == null) {
         result(player, request, false, "", "bonfie.director.lib.err.upload");
      } else {
         long var6 = server.method_30002().method_8510();
         Long var8 = LAST_PUBLISH.get(player.method_5667());
         if (var8 != null && var6 - var8 < 100L && var6 >= var8) {
            result(player, request, false, "", "bonfie.director.lib.err.cooldown");
         } else {
            List var9 = index(server);
            String var10 = player.method_5845();
            ss var11 = find(server, sl.safeLibraryId(replace));
            if (var11 != null && !var11.authorUuid.equals(var10)) {
               var11 = null;
            }

            if (var11 == null) {
               long var12 = var9.stream().filter(m -> m.authorUuid.equals(var10)).count();
               if (var12 >= 30L) {
                  result(player, request, false, "", "bonfie.director.lib.err.limit_player");
                  return;
               }

               if (var9.size() >= 400) {
                  result(player, request, false, "", "bonfie.director.lib.err.limit_total");
                  return;
               }
            }

            var5.author = player.method_7334().getName();
            var5.shared = null;
            ss var17 = var11 != null ? var11 : new ss();
            if (var11 == null) {
               var17.id = newId(server);
               var17.created = System.currentTimeMillis();
               var17.authorUuid = var10;
            }

            var5.origin = var17.id;
            var5.sanitize();
            byte[] var13 = var5.toWire();
            if (var13.length > 262144) {
               result(player, request, false, "", "bonfie.director.lib.err.too_big");
            } else {
               var17.name = var5.name.isEmpty() ? "?" : var5.name;
               var17.author = var5.author;
               var17.length = var5.length;
               var17.loop = var5.loop;
               var17.camera = var5.hasCamera();
               var17.cast = new ArrayList<>();

               for (se var15 : var5.actors) {
                  var17.cast.add(var15.isPlayer() ? "player" : var15.type);
               }

               var17.updated = System.currentTimeMillis();
               var17.format = var5.format;
               var17.modVersion = FabricLoader.getInstance().getModContainer("bonfie").map(c -> c.getMetadata().getVersion().getFriendlyString()).orElse("");
               var17.bytes = var13.length;

               try {
                  Files.createDirectories(folder);
                  Path var18 = folder.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".bin.tmp">(var17.id));
                  Files.write(var18, var13);
                  Files.move(
                     var18,
                     folder.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".bin">(var17.id)),
                     StandardCopyOption.REPLACE_EXISTING,
                     StandardCopyOption.ATOMIC_MOVE
                  );
                  if (var11 == null) {
                     var9.add(var17);
                  }

                  saveIndex();
               } catch (IOException var16) {
                  LOG.warn("[Bonfie] Публикация анимации не записалась: {}", var16.getMessage());
                  result(player, request, false, "", "bonfie.director.lib.err.io");
                  return;
               }

               LAST_PUBLISH.put(player.method_5667(), var6);
               result(player, request, true, var17.id, var11 != null ? "bonfie.director.lib.ok.updated" : "bonfie.director.lib.ok.published");
            }
         }
      }
   }

   private static String newId(MinecraftServer server) {
      String var1;
      do {
         var1 = Long.toString(RANDOM.nextLong() & Long.MAX_VALUE, 36);
         if (var1.length() > 10) {
            var1 = var1.substring(0, 10);
         }
      } while (find(server, var1) != null);

      return var1;
   }

   private static void flushIndex() {
      if (indexDirty && index != null && folder != null) {
         try {
            saveIndex();
         } catch (IOException var1) {
            indexDirty = false;
            LOG.warn("[Bonfie] Оглавление библиотеки не записалось: {}", var1.getMessage());
         }
      }
   }

   private static Path folder(MinecraftServer server) {
      return server.method_27050(class_5218.field_24188).resolve("bonfie_director_library").normalize();
   }

   private static void writeMeta(class_2540 out, ss m, boolean own) {
      out.method_10788(m.id, 16);
      out.method_10788(m.name, 64);
      out.method_10788(m.author, 32);
      out.writeBoolean(own);
      out.writeFloat(m.length);
      out.writeBoolean(m.loop);
      out.writeBoolean(m.camera);
      out.method_10804(Math.min(m.cast.size(), 6));

      for (int var3 = 0; var3 < m.cast.size() && var3 < 6; var3++) {
         out.method_10788(m.cast.get(var3), 64);
      }

      out.writeLong(m.updated);
      out.method_10804(m.downloads);
      out.method_10788(m.modVersion, 32);
   }

   private static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   private static void result(class_3222 player, int request, boolean ok, String id, String key) {
      class_2540 var5 = PacketByteBufs.create();
      var5.writeInt(request);
      var5.writeBoolean(ok);
      var5.method_10788(id == null ? "" : id, 16);
      var5.method_10788(key, 96);
      ServerPlayNetworking.send(player, S2C_RESULT, var5);
   }

   private static ss find(MinecraftServer server, String id) {
      for (ss var3 : index(server)) {
         if (var3.id.equals(id)) {
            return var3;
         }
      }

      return null;
   }

   private static void saveIndex() throws IOException {
      Files.createDirectories(folder);
      Path var0 = folder.resolve("index.json.tmp");

      try (BufferedWriter var1 = Files.newBufferedWriter(var0, StandardCharsets.UTF_8)) {
         GSON.toJson(index, var1);
      }

      Files.move(var0, folder.resolve("index.json"), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      indexDirty = false;
   }

   private static void sendFile(MinecraftServer server, class_3222 player, int request, String id) {
      ss var4 = find(server, sl.safeLibraryId(id));
      if (var4 == null) {
         result(player, request, false, id, "bonfie.director.lib.err.gone");
      } else {
         byte[] var5;
         try {
            var5 = Files.readAllBytes(folder.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".bin">(var4.id)));
         } catch (IOException var7) {
            result(player, request, false, id, "bonfie.director.lib.err.io");
            return;
         }

         if (!var4.authorUuid.equals(player.method_5845()) && COUNTED.add(player.method_5845() + var4.id)) {
            var4.downloads++;
            indexDirty = true;
         }

         class_2540 var6 = PacketByteBufs.create();
         var6.writeInt(request);
         var6.method_10788(var4.id, 16);
         var6.method_10813(var5);
         ServerPlayNetworking.send(player, S2C_FILE, var6);
      }
   }

   private static void unpublish(MinecraftServer server, class_3222 player, int request, String id) {
      ss var4 = find(server, sl.safeLibraryId(id));
      if (var4 == null) {
         result(player, request, true, id, "bonfie.director.lib.ok.unpublished");
      } else if (!var4.authorUuid.equals(player.method_5845()) && !isModerator(player)) {
         result(player, request, false, id, "bonfie.director.lib.err.not_yours");
      } else {
         index.remove(var4);

         try {
            Files.deleteIfExists(folder.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".bin">(var4.id)));
            saveIndex();
         } catch (IOException var6) {
            LOG.warn("[Bonfie] Снятие анимации не записалось: {}", var6.getMessage());
         }

         result(player, request, true, var4.id, "bonfie.director.lib.ok.unpublished");
      }
   }

   private static void sendPage(MinecraftServer server, class_3222 player, int request, String query, int page, boolean mine) {
      String var6 = query == null ? "" : query.strip().toLowerCase(Locale.ROOT);
      String var7 = player.method_5845();
      ArrayList var8 = new ArrayList();

      for (ss var10 : index(server)) {
         if ((!mine || var10.authorUuid.equals(var7))
            && (var6.isEmpty() || var10.name.toLowerCase(Locale.ROOT).contains(var6) || var10.author.toLowerCase(Locale.ROOT).contains(var6))) {
            var8.add(var10);
         }
      }

      var8.sort(Comparator.<ss>comparingLong(m -> m.updated).reversed());
      int var15 = Math.max(1, (var8.size() + 20 - 1) / 20);
      int var16 = class_3532.method_15340(page, 0, var15 - 1);
      List var11 = var8.subList(var16 * 20, Math.min(var8.size(), (var16 + 1) * 20));
      class_2540 var12 = PacketByteBufs.create();
      var12.writeInt(request);
      var12.method_10804(var8.size());
      var12.method_10804(var16);
      var12.method_10804(var15);
      var12.writeBoolean(isModerator(player));
      var12.method_10804(var11.size());

      for (ss var14 : var11) {
         writeMeta(var12, var14, var14.authorUuid.equals(var7));
      }

      ServerPlayNetworking.send(player, S2C_PAGE, var12);
   }

   private st() {
   }

   private static List<ss> index(MinecraftServer server) {
      Path var1 = folder(server);
      if (index != null && var1.equals(folder)) {
         return index;
      } else {
         folder = var1;
         index = new ArrayList<>();
         Path var2 = var1.resolve("index.json");
         if (Files.isRegularFile(var2)) {
            try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               List var4 = (List)GSON.fromJson(var3, new sr().getType());
               if (var4 != null) {
                  for (ss var6 : var4) {
                     if (var6 != null
                        && !sl.safeLibraryId(var6.id).isEmpty()
                        && Files.isRegularFile(
                           var1.resolve(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".bin">(var6.id))
                        )) {
                        index.add(var6);
                     }
                  }
               }
            } catch (RuntimeException | IOException var9) {
               LOG.warn("[Bonfie] Оглавление библиотеки анимаций не читается: {}", var9.getMessage());
            }
         }

         return index;
      }
   }
}
