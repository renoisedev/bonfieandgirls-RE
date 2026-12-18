package ru.bonfiemod.obf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_124;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.server.MinecraftServer;

public final class sx {
   private static final Map<UUID, sw> UPLOADS = new HashMap<>();
   public static final int HOLD_TICKS = 60;
   public static final class_2960 RELEASE = id("director_release");
   private static final int UPLOAD_GAP_TICKS = 20;
   public static final class_2960 S2C_START = id("director_start");
   private static final double PLAIN_REACH_XZ = 8.0;
   private static int nextPlayId = 1;
   public static final class_2960 HOLD = id("director_hold");
   private static final Map<UUID, Integer> EDITING = new HashMap<>();
   public static final int PLAYER_ROLE = -1;
   private static final Map<Integer, su> PLAYBACKS = new HashMap<>();
   public static final class_2960 UPLOAD = id("director_upload");
   public static final class_2960 S2C_STOP = id("director_stop_s2c");
   public static final class_2960 KEEP = id("director_keep");
   public static final class_2960 STOP = id("director_stop");
   private static final Map<UUID, Long> LAST_PLAY = new HashMap<>();
   private static final Map<UUID, Integer> LAST_UPLOAD = new HashMap<>();
   public static final class_2960 PLAY = id("director_play");
   private static final double PLAIN_REACH_Y = 2.0;
   private static final double REACH = 32.0;
   public static final int CHUNK = 30000;
   private static final Map<UUID, sv> READY = new HashMap<>();

   private static void tick(MinecraftServer server) {
      if (!PLAYBACKS.isEmpty()) {
         long var1 = server.method_30002().method_8510();

         for (su var4 : new ArrayList<>(PLAYBACKS.values())) {
            class_3222 var5 = server.method_3760().method_14602(var4.owner);
            if (var1 >= var4.deadline || var5 == null) {
               stop(server, var4);
            }
         }
      }
   }

   private static void acceptPart(class_3222 player, int uploadId, int part, int total, byte[] data) {
      byte var5 = 9;
      if (total >= 1 && total <= var5 && part >= 0 && part < total) {
         sw var6 = UPLOADS.get(player.method_5667());
         if (var6 == null || var6.uploadId != uploadId) {
            var6 = new sw();
            var6.uploadId = uploadId;
            var6.total = total;
            UPLOADS.put(player.method_5667(), var6);
         }

         if (var6.total == total && !var6.parts.containsKey(part)) {
            var6.bytes += data.length;
            if (var6.bytes > 262144) {
               UPLOADS.remove(player.method_5667());
            } else {
               var6.parts.put(part, data);
               if (var6.parts.size() >= var6.total) {
                  UPLOADS.remove(player.method_5667());
                  if (!isDirector(player) && player.method_5682() != null) {
                     int var7 = player.method_5682().method_3780();
                     Integer var8 = LAST_UPLOAD.get(player.method_5667());
                     if (var8 != null && var7 - var8 < 20) {
                        return;
                     }

                     LAST_UPLOAD.put(player.method_5667(), var7);
                  }

                  ByteArrayOutputStream var11 = new ByteArrayOutputStream(var6.bytes);

                  for (int var12 = 0; var12 < var6.total; var12++) {
                     var11.writeBytes(var6.parts.get(var12));
                  }

                  byte[] var13 = var11.toByteArray();

                  try {
                     sl var9 = sl.fromWire(var13);
                     READY.put(player.method_5667(), new sv(uploadId, var9.toWire(), var9));
                  } catch (RuntimeException | IOException var10) {
                     player.method_7353(class_2561.method_43471("bonfie.director.msg.bad_file").method_27692(class_124.field_1061), false);
                  }
               }
            }
         }
      }
   }

   private static void startPlayback(MinecraftServer server, class_3222 player, int uploadId, int[] ids) {
      sv var4 = READY.get(player.method_5667());
      if (var4 != null && var4.uploadId == uploadId) {
         sl var5 = var4.anim;
         if (ids.length == var5.actors.size()) {
            long var6 = server.method_30002().method_8510();
            Long var8 = LAST_PLAY.get(player.method_5667());
            if (var8 == null || var6 - var8 >= 10L) {
               LAST_PLAY.put(player.method_5667(), var6);
               boolean var9 = isDirector(player);
               if (!var9) {
                  for (se var11 : var5.actors) {
                     if (Math.hypot(var11.offset[0], var11.offset[2]) > 8.0 || Math.abs(var11.offset[1]) > 2.0) {
                        player.method_7353(class_2561.method_43471("bonfie.director.msg.cast_lost").method_27692(class_124.field_1061), false);
                        return;
                     }
                  }
               }

               GirlEntity[] var22 = new GirlEntity[ids.length];
               HashSet var23 = new HashSet();

               for (int var12 = 0; var12 < ids.length; var12++) {
                  se var13 = var5.actors.get(var12);
                  if (var13.isPlayer()) {
                     if (ids[var12] != -1) {
                        return;
                     }
                  } else {
                     GirlEntity var14 = reachable(player, ids[var12], var9);
                     if (var14 != null && tM.sceneBusy(var14, player)) {
                        var14 = null;
                     }

                     if (var14 == null || !var23.add(var14.method_5628())) {
                        player.method_7353(class_2561.method_43471("bonfie.director.msg.cast_lost").method_27692(class_124.field_1061), false);
                        return;
                     }

                     var22[var12] = var14;
                  }
               }

               double[][] var24 = new double[var22.length][];
               double[] var25 = castPlan(player, var5, var22, var24);

               for (int var26 = 0; var26 < var22.length; var26++) {
                  GirlEntity var15 = var22[var26];
                  if (var15 != null && var24[var26] != null) {
                     double[] var16 = var24[var26];
                     if (var15.method_37908() != player.method_37908()
                        || !var15.method_37908()
                           .method_8587(
                              var15,
                              var15.method_5829()
                                 .method_989(var16[0] - var15.method_23317(), var16[1] - var15.method_23318(), var16[2] - var15.method_23321())
                                 .method_1011(1.0E-7)
                           )) {
                        player.method_7353(class_2561.method_43471("bonfie.director.msg.cast_lost").method_27692(class_124.field_1061), false);
                        return;
                     }
                  }
               }

               for (GirlEntity var17 : var22) {
                  if (var17 != null) {
                     for (su var19 : new ArrayList<>(PLAYBACKS.values())) {
                        if (var19.girls.contains(var17.method_5628())) {
                           stop(server, var19);
                        }
                     }
                  }
               }

               stopOwnedBy(server, player.method_5667());

               for (int var28 = 0; var28 < var22.length; var28++) {
                  if (var22[var28] != null && var24[var28] != null) {
                     double[] var31 = var24[var28];
                     var22[var28].getDirectorHold().placeAt(var31[0], var31[1], var31[2], (float)var31[3]);
                  }
               }

               su var29 = new su(nextPlayId++, player.method_5667(), var5.loop);
               int var32 = class_3532.method_15386(var5.length * 20.0F);
               var29.deadline = var5.loop ? var6 + 80L : var6 + var32 + 4L;
               int var34 = var5.loop ? 90 : var32 + 6;
               HashSet var35 = new HashSet();
               var35.add(player);

               for (GirlEntity var21 : var22) {
                  if (var21 != null) {
                     var21.getDirectorHold().hold(var34);
                     var29.girls.add(var21.method_5628());
                     var35.addAll(PlayerLookup.tracking(var21));
                  }
               }

               for (se var40 : var5.actors) {
                  if (var40.isPlayer()) {
                     var35.addAll(PlayerLookup.tracking(player));
                  }
               }

               PLAYBACKS.put(var29.id, var29);
               class_2540 var38 = PacketByteBufs.create();
               var38.writeInt(var29.id);
               var38.method_10813(var4.wire);
               var38.method_10804(ids.length);

               for (int var41 = 0; var41 < ids.length; var41++) {
                  var38.writeInt(var22[var41] != null ? var22[var41].method_5628() : player.method_5628());
               }

               var38.writeLong(player.method_37908().method_8510());

               for (int var42 = 0; var42 < 4; var42++) {
                  var38.writeDouble(var25[var42]);
               }

               for (class_3222 var44 : var35) {
                  var29.audience.add(var44.method_5667());
                  class_2540 var45 = PacketByteBufs.copy(var38);
                  var45.writeBoolean(var44 == player);
                  ServerPlayNetworking.send(var44, S2C_START, var45);
               }
            }
         }
      }
   }

   private static void stop(MinecraftServer server, su p) {
      PLAYBACKS.remove(p.id);

      for (int var3 : p.girls) {
         for (class_3218 var5 : server.method_3738()) {
            if (var5.method_8469(var3) instanceof GirlEntity var7) {
               var7.getDirectorHold().release();
               break;
            }
         }
      }

      class_2540 var8 = PacketByteBufs.create();
      var8.writeInt(p.id);

      for (UUID var10 : p.audience) {
         class_3222 var11 = server.method_3760().method_14602(var10);
         if (var11 != null) {
            ServerPlayNetworking.send(var11, S2C_STOP, PacketByteBufs.copy(var8));
         }
      }
   }

   private static boolean isDirector(class_3222 player) {
      return player.method_5687(2);
   }

   static sl uploaded(UUID player, int uploadId) {
      sv var2 = READY.get(player);
      return var2 != null && var2.uploadId == uploadId ? var2.anim.deepCopy() : null;
   }

   public static boolean isEditing(class_3222 player) {
      Integer var1 = EDITING.get(player.method_5667());
      if (var1 != null && player.method_5682() != null) {
         if (player.method_5682().method_3780() >= var1) {
            EDITING.remove(player.method_5667());
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static int[] readIds(class_2540 buf) {
      int var1 = class_3532.method_15340(buf.method_10816(), 0, 6);
      int[] var2 = new int[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = buf.readInt();
      }

      return var2;
   }

   public static void registerServer() {
      ServerPlayNetworking.registerGlobalReceiver(HOLD, (server, player, handler, buf, sender) -> {
         int[] var5 = readIds(buf);
         int var6 = class_3532.method_15340(buf.readShort(), 1, 200);
         server.execute(() -> {
            if (isDirector(player)) {
               EDITING.put(player.method_5667(), server.method_3780() + var6);

               for (int var7 : var5) {
                  GirlEntity var8 = reachable(player, var7, true);
                  if (var8 != null) {
                     var8.getDirectorHold().hold(var6);
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(RELEASE, (server, player, handler, buf, sender) -> {
         int[] var5 = readIds(buf);
         server.execute(() -> {
            if (isDirector(player)) {
               for (int var5x : var5) {
                  if (player.method_37908().method_8469(var5x) instanceof GirlEntity var7) {
                     var7.getDirectorHold().release();
                  }
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(UPLOAD, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         byte[] var8 = buf.method_10803(30000);
         server.execute(() -> acceptPart(player, var5, var6, var7, var8));
      });
      ServerPlayNetworking.registerGlobalReceiver(PLAY, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         int[] var6 = readIds(buf);
         server.execute(() -> startPlayback(server, player, var5, var6));
      });
      ServerPlayNetworking.registerGlobalReceiver(
         STOP, (server, player, handler, buf, sender) -> server.execute(() -> stopOwnedBy(server, player.method_5667()))
      );
      ServerPlayNetworking.registerGlobalReceiver(KEEP, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            su var3 = PLAYBACKS.get(var5);
            if (var3 != null && var3.owner.equals(player.method_5667()) && var3.loop) {
               long var4 = server.method_30002().method_8510();
               var3.deadline = Math.max(var3.deadline, var4 + 80L);

               for (int var7 : var3.girls) {
                  if (player.method_37908().method_8469(var7) instanceof GirlEntity var9) {
                     var9.getDirectorHold().hold(90);
                  }
               }
            }
         });
      });
      st.registerServer();
      ServerTickEvents.END_SERVER_TICK.register(sx::tick);
      ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> {
         UUID var2 = handler.field_14140.method_5667();
         EDITING.remove(var2);
         UPLOADS.remove(var2);
         READY.remove(var2);
         LAST_PLAY.remove(var2);
         LAST_UPLOAD.remove(var2);
         stopOwnedBy(server, var2);
      });
   }

   private static GirlEntity reachable(class_3222 player, int id, boolean anyOwner) {
      if (!(player.method_37908().method_8469(id) instanceof GirlEntity var4 && var4.method_5805())) {
         return null;
      } else if (var4.method_5858(player) > 1024.0) {
         return null;
      } else {
         return !anyOwner && !var4.method_6171(player) ? null : var4;
      }
   }

   private static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   private static double[] castPlan(class_3222 player, sl anim, GirlEntity[] girls, double[][] spots) {
      int var4 = -1;

      for (int var5 = 0; var5 < anim.actors.size(); var5++) {
         if (anim.actors.get(var5).isPlayer()) {
            var4 = var5;
         }
      }

      double var7;
      double var9;
      float var11;
      double var16;
      if (var4 >= 0) {
         se var12 = anim.actors.get(var4);
         float var13 = player.method_36454();
         var11 = var4 == 0 ? var13 : class_3532.method_15393(var13 - var12.yaw);
         double[] var14 = var4 == 0 ? new double[]{0.0, 0.0} : sm.toWorld(0.0, 0.0, var11, var12.offset[0], var12.offset[2]);
         var16 = player.method_23317() - var14[0];
         var7 = player.method_23318() - (var4 == 0 ? 0.0 : var12.offset[1]);
         var9 = player.method_23321() - var14[1];
      } else {
         if (girls[0] == null) {
            return new double[]{player.method_23317(), player.method_23318(), player.method_23321(), player.method_36454()};
         }

         var16 = girls[0].method_23317();
         var7 = girls[0].method_23318();
         var9 = girls[0].method_23321();
         var11 = girls[0].method_36454();
      }

      for (int var17 = 0; var17 < girls.length; var17++) {
         GirlEntity var18 = girls[var17];
         if (var18 != null) {
            if (var17 == 0) {
               spots[var17] = new double[]{var16, var7, var9, var11};
            } else {
               se var19 = anim.actors.get(var17);
               double[] var15 = sm.toWorld(var16, var9, var11, var19.offset[0], var19.offset[2]);
               spots[var17] = new double[]{var15[0], var7 + var19.offset[1], var15[1], class_3532.method_15393(var11 + var19.yaw)};
            }
         }
      }

      return new double[]{var16, var7, var9, var11};
   }

   private static void stopOwnedBy(MinecraftServer server, UUID owner) {
      for (su var3 : new ArrayList<>(PLAYBACKS.values())) {
         if (var3.owner.equals(owner)) {
            stop(server, var3);
         }
      }
   }

   private sx() {
   }
}
