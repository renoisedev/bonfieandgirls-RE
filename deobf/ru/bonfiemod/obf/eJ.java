package ru.bonfiemod.obf;

import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess.AnimationRegister;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_7923;
import net.minecraft.class_3675.class_307;

@Environment(EnvType.CLIENT)
public final class eJ {
   private static int uploadCounter = (int)(System.nanoTime() >>> 7);
   private static class_304 menuKey;
   private static int orphanTicks;
   private static int keepTimer;
   private static boolean ownLoop;
   private static int ownPlayId = -1;

   public static void hold(int[] ids) {
      if (ids.length != 0) {
         class_2540 var1 = PacketByteBufs.create();
         var1.method_10804(ids.length);

         for (int var5 : ids) {
            var1.writeInt(var5);
         }

         var1.writeShort(60);
         ClientPlayNetworking.send(sx.HOLD, var1);
      }
   }

   public static class_2561 typeName(String type) {
      class_2960 var1 = class_2960.method_12829(type);
      return (class_2561)(var1 != null && class_7923.field_41177.method_10250(var1)
         ? ((class_1299)class_7923.field_41177.method_10223(var1)).method_5897()
         : class_2561.method_43470(type.isEmpty() ? "?" : type));
   }

   public static void play(sl anim, int[] ids) {
      int var2 = upload(anim);
      if (var2 == 0) {
         class_310 var8 = class_310.method_1551();
         if (var8.field_1724 != null) {
            var8.field_1724.method_7353(class_2561.method_43471("bonfie.director.msg.too_big").method_27692(class_124.field_1061), false);
         }
      } else {
         class_2540 var3 = PacketByteBufs.create();
         var3.writeInt(var2);
         var3.method_10804(ids.length);

         for (int var7 : ids) {
            var3.writeInt(var7);
         }

         ClientPlayNetworking.send(sx.PLAY, var3);
      }
   }

   public static void init() {
      fI.init();
      menuKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.director_menu", class_307.field_1668, -1, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register(eJ::tick);
      WorldRenderEvents.LAST.register(fX::capture);
      WorldRenderEvents.AFTER_ENTITIES.register(eM::render);
      PlayerAnimationAccess.REGISTER_ANIMATION_EVENT.register((AnimationRegister)(player, stack) -> stack.addAnimLayer(950, new fG(player)));
      ClientPlayNetworking.registerGlobalReceiver(sx.S2C_START, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         byte[] var5 = buf.method_10803(262144);
         int var6 = Math.min(buf.method_10816(), 6);
         int[] var7 = new int[var6];

         for (int var8 = 0; var8 < var6; var8++) {
            var7[var8] = buf.readInt();
         }

         long var12 = buf.readLong();
         double[] var10 = new double[]{buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble()};
         boolean var11 = buf.readBoolean();
         client.execute(() -> startFromServer(var4, var5, var7, var12, var10, var11));
      });
      ClientPlayNetworking.registerGlobalReceiver(sx.S2C_STOP, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         client.execute(() -> {
            fI.unbindPlay(var4);
            fM.onStop(client, var4);
            if (var4 == ownPlayId) {
               ownPlayId = -1;
            }
         });
      });
      fw.init();
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> {
         fw.forget();
         fI.clear();
         fM.stop(client);
         ownPlayId = -1;
      });
   }

   public static void stopOwn() {
      ClientPlayNetworking.send(sx.STOP, PacketByteBufs.create());
   }

   public static eI cast(sl anim) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1724 != null) {
         ArrayList var2 = new ArrayList(var1.field_1687.method_8390(GirlEntity.class, var1.field_1724.method_5829().method_1014(16.0), class_1297::method_5805));
         GirlEntity var3 = var1.field_1765 instanceof class_3966 var5 && var5.method_17782() instanceof GirlEntity var4 ? var4 : null;
         var2.sort(Comparator.comparingDouble(g -> g == var3 ? -1.0 : g.method_5858(var1.field_1724)));
         int[] var11 = new int[anim.actors.size()];
         HashSet var12 = new HashSet();
         boolean var14 = false;

         for (int var7 = 0; var7 < var11.length; var7++) {
            se var8 = anim.actors.get(var7);
            var11[var7] = Integer.MIN_VALUE;
            if (var8.isPlayer()) {
               var11[var7] = -1;
            } else {
               for (GirlEntity var10 : var2) {
                  if (!var12.contains(var10.method_5628()) && typeId(var10).equals(var8.type)) {
                     var11[var7] = var10.method_5628();
                     var12.add(var10.method_5628());
                     break;
                  }
               }
            }
         }

         for (int var15 = 0; var15 < var11.length; var15++) {
            if (var11[var15] == Integer.MIN_VALUE) {
               for (GirlEntity var17 : var2) {
                  if (!var12.contains(var17.method_5628())) {
                     var11[var15] = var17.method_5628();
                     var12.add(var17.method_5628());
                     var14 = true;
                     break;
                  }
               }

               if (var11[var15] == Integer.MIN_VALUE) {
                  return new eI(null, class_2561.method_43469("bonfie.director.msg.need_girl", new Object[]{typeName(anim.actors.get(var15).type)}), false);
               }
            }
         }

         return new eI(var11, null, var14);
      } else {
         return new eI(null, class_2561.method_43473(), false);
      }
   }

   private static void tick(class_310 client) {
      eY var1 = eY.current();
      if (var1 != null) {
         if (client.field_1687 != null && client.field_1755 instanceof fL) {
            orphanTicks = 0;
            var1.tick();
         } else if (++orphanTicks > 5) {
            var1.close();
         }
      }

      while (menuKey.method_1436()) {
         if (client.field_1724 != null && client.field_1755 == null) {
            client.method_1507(new fD(null));
         }
      }

      if (ownPlayId >= 0 && ownLoop && ++keepTimer >= 20) {
         keepTimer = 0;
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(ownPlayId);
         ClientPlayNetworking.send(sx.KEEP, var2);
      }
   }

   private static void startFromServer(int playId, byte[] wire, int[] ids, long start, double[] anchor, boolean own) {
      sl var7;
      try {
         var7 = sl.fromWire(wire);
      } catch (IOException var9) {
         return;
      }

      for (int var8 = 0; var8 < ids.length && var8 < var7.actors.size(); var8++) {
         fI.unbind(ids[var8]);
         fI.bind(ids[var8], new fH(var7, var8, fI.sinceWorldTick(start), playId));
      }

      if (own) {
         ownPlayId = playId;
         ownLoop = var7.loop;
         keepTimer = 0;
         fM.start(class_310.method_1551(), playId, var7, anchor, fI.sinceWorldTick(start));
      }
   }

   public static void release(int[] ids) {
      if (ids.length != 0) {
         class_2540 var1 = PacketByteBufs.create();
         var1.method_10804(ids.length);

         for (int var5 : ids) {
            var1.writeInt(var5);
         }

         ClientPlayNetworking.send(sx.RELEASE, var1);
      }
   }

   static int upload(sl anim) {
      byte[] var1 = anim.forSharing().toWire();
      if (var1.length > 262144) {
         return 0;
      } else {
         int var2 = ++uploadCounter;
         if (var2 == 0) {
            var2 = ++uploadCounter;
         }

         int var3 = Math.max(1, (var1.length + 30000 - 1) / 30000);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var4 * 30000;
            int var6 = Math.min(var1.length, var5 + 30000);
            class_2540 var7 = PacketByteBufs.create();
            var7.writeInt(var2);
            var7.method_10804(var4);
            var7.method_10804(var3);
            var7.method_10813(Arrays.copyOfRange(var1, var5, var6));
            ClientPlayNetworking.send(sx.UPLOAD, var7);
         }

         return var2;
      }
   }

   public static boolean isPlayingOwn() {
      return ownPlayId >= 0;
   }

   public static String typeId(class_1297 e) {
      return class_7923.field_41177.method_10221(e.method_5864()).toString();
   }

   private eJ() {
   }
}
