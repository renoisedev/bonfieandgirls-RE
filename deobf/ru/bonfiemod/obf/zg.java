package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_2401;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2533;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2756;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class zg {
   private static final Map<UUID, zf> TEACH = new HashMap<>();
   static final double RANGE = 32.0;
   static final int TEACH_MAX = 2400;
   public static final int MAX = 10;
   static final int TEACH_IDLE = 600;
   public static final class_2960 LIST = new class_2960("bonfie", "poppi_remote");
   static final String NBT = "PoppiRemote";

   private static void hud(class_3222 player, xY girl, long now) {
      zf var4 = TEACH.get(player.method_5667());
      if (var4 != null) {
         xU.sendRaw(player, girl, "teach", (int)(now - var4.start()), (int)Math.max(0L, var4.until() - now), 0, girl.poppiRemote().size(), 0, 0);
      }
   }

   private static void onShown(class_3222 player, class_3218 world, class_2338 pos) {
      zf var3 = TEACH.get(player.method_5667());
      if (var3 != null && world.method_14190(var3.girl()) instanceof xY var4) {
         class_2680 var14 = world.method_8320(pos);
         zd var6 = kindOf(var14);
         if (var6 != null) {
            pos = anchor(var14, pos);
            long var7 = player.method_5682().method_30002().method_8510();
            TEACH.put(player.method_5667(), new zf(var3.girl(), var3.start(), Math.min(var3.start() + 2400L, var7 + 600L)));
            class_2499 var9 = var4.poppiRemote();
            String var10 = world.method_27983().method_29177().toString();

            for (int var11 = 0; var11 < var9.size(); var11++) {
               class_2487 var12 = var9.method_10602(var11);
               if (var10.equals(var12.method_10558("Dim")) && pos.method_10063() == var12.method_10537("Pos")) {
                  var4.sayTo(player, class_2561.method_43469(key("known"), new Object[]{var11 + 1}));
                  return;
               }
            }

            if (!world.method_8505(player, pos)) {
               var4.sayTo(player, "bonfie.poppi.ability.switch.none");
            } else if (var4.method_37908() != world || var4.method_5707(class_243.method_24953(pos)) > 1024.0) {
               var4.sayTo(player, class_2561.method_43469(key("too_far"), new Object[]{32}));
            } else if (var9.size() >= 10) {
               say(var4, player, "full");
            } else {
               class_2487 var15 = new class_2487();
               var15.method_10582("Dim", var10);
               var15.method_10544("Pos", pos.method_10063());
               var15.method_10582("Kind", var6.name());
               var9.add(var15);
               var4.sayTo(player, class_2561.method_43469(key("taught"), new Object[]{var9.size(), class_2561.method_43471(kindKey(var6))}));
               world.method_14199(
                  class_2398.field_29644, pos.method_10263() + 0.5, pos.method_10264() + 0.6, pos.method_10260() + 0.5, 10, 0.25, 0.25, 0.25, 0.02
               );
               hud(player, var4, var7);
            }
         }
      }
   }

   private static void startTeach(xY girl, class_3222 player, long now) {
      TEACH.put(player.method_5667(), new zf(girl.method_5667(), now, now + 600L));
      girl.sayTo(player, "bonfie.poppi.ability.switch.done");
      girl.requestAction("nod_smile");
      hud(player, girl, now);
   }

   private static void bulk(xY girl, class_3222 player, boolean on) {
      class_2499 var3 = girl.poppiRemote();
      if (var3.isEmpty()) {
         say(girl, player, "empty");
      } else {
         int var4 = 0;
         int var5 = 0;

         for (int var6 = 0; var6 < var3.size(); var6++) {
            class_2487 var7 = var3.method_10602(var6);
            ze var8 = status(girl, var7);
            if (var8 != ze.ON && var8 != ze.OFF) {
               var5++;
            } else if (toggle(girl, player, var7, on) != var8) {
               var4++;
            }
         }

         girl.sayTo(player, class_2561.method_43469(key(on ? "all_on" : "all_off"), new Object[]{var4}));
         if (var5 > 0) {
            girl.sayTo(player, class_2561.method_43469(key("some_missing"), new Object[]{var5}));
         }

         girl.requestAction("nod_smile");
      }
   }

   static zd kindOf(class_2680 state) {
      class_2248 var1 = state.method_26204();
      if (var1 instanceof class_2401) {
         return zd.LEVER;
      } else if (var1 instanceof class_2269) {
         return zd.BUTTON;
      } else if (var1 instanceof class_2323) {
         return class_2323.method_24796(state) ? zd.DOOR : null;
      } else if (var1 instanceof class_2533) {
         return var1 == class_2246.field_10453 ? null : zd.TRAPDOOR;
      } else {
         return var1 instanceof class_2349 ? zd.GATE : null;
      }
   }

   static ze toggle(xY girl, class_3222 player, class_2487 e, Boolean want) {
      ze var4 = status(girl, e);
      if (var4 != ze.ON && var4 != ze.OFF) {
         return var4;
      } else {
         class_3218 var5 = (class_3218)girl.method_37908();
         class_2338 var6 = class_2338.method_10092(e.method_10537("Pos"));
         if (!var5.method_8505(player, var6)) {
            return ze.MISSING;
         } else {
            class_2680 var7 = var5.method_8320(var6);
            boolean var8 = var4 == ze.ON;
            if (var7.method_26204() instanceof class_2269) {
               if (var8 || Boolean.FALSE.equals(want)) {
                  return var4;
               }
            } else if (want != null && want == var8) {
               return var4;
            }

            var7.method_26174(var5, player, class_1268.field_5808, new class_3965(class_243.method_24953(var6), class_2350.field_11036, var6, false));
            var5.method_14199(class_2398.field_29644, var6.method_10263() + 0.5, var6.method_10264() + 0.6, var6.method_10260() + 0.5, 6, 0.2, 0.2, 0.2, 0.02);
            var5.method_8396(null, girl.method_24515(), (class_3414)class_3417.field_15204.comp_349(), class_3419.field_15254, 0.4F, 1.6F);
            return status(girl, e);
         }
      }
   }

   private static class_2338 anchor(class_2680 state, class_2338 pos) {
      return state.method_26204() instanceof class_2323 && state.method_11654(class_2323.field_10946) == class_2756.field_12609 ? pos.method_10074() : pos;
   }

   private static void endTeach(class_3222 player, boolean speak) {
      zf var2 = TEACH.remove(player.method_5667());
      if (var2 != null) {
         if (((class_3218)player.method_37908()).method_14190(var2.girl()) instanceof xY var3) {
            if (speak) {
               var3.sayTo(
                  player,
                  class_2561.method_43469(key("taught_total"), new Object[]{var3.poppiRemote().size(), class_2561.method_43472("key.bonfie.circus_remote")})
               );
            }

            clearHud(player, var3);
         }
      }
   }

   private zg() {
   }

   private static void tick(MinecraftServer server) {
      if (!TEACH.isEmpty()) {
         long var1 = server.method_30002().method_8510();

         for (Entry var4 : new ArrayList<>(TEACH.entrySet())) {
            class_3222 var5 = server.method_3760().method_14602((UUID)var4.getKey());
            if (var5 == null) {
               TEACH.remove(var4.getKey());
            } else {
               zf var6 = (zf)var4.getValue();
               if (var1 >= var6.until()
                  || var1 - var6.start() >= 2400L
                  || !(((class_3218)var5.method_37908()).method_14190(var6.girl()) instanceof xY var7 && var7.method_5805())) {
                  endTeach(var5, true);
               } else if (var1 % 10L == 0L) {
                  hud(var5, var7, var1);
               }
            }
         }
      }
   }

   public static String kindKey(zd mech) {
      return switch (mech) {
         case LEVER -> "bonfie.poppi.ability.remote.kind.lever";
         case BUTTON -> "bonfie.poppi.ability.remote.kind.button";
         case DOOR -> "bonfie.poppi.ability.remote.kind.door";
         case TRAPDOOR -> "bonfie.poppi.ability.remote.kind.trapdoor";
         case GATE -> "bonfie.poppi.ability.remote.kind.gate";
      };
   }

   static boolean teaching(class_3222 player) {
      return TEACH.containsKey(player.method_5667());
   }

   static void handle(xY girl, class_3222 player, String command, long now) {
      if (girl.getVariant() == CompanionVariant.POPPI) {
         if (!(girl.method_5858(player) > 4096.0)) {
            if (command.isEmpty()) {
               send(player, girl, true);
            } else if (!girl.isPoweredOff() && !girl.method_6113()) {
               switch (command) {
                  case "_teach":
                     startTeach(girl, player, now);
                     return;
                  case "_done":
                     endTeach(player, true);
                     send(player, girl, false);
                     return;
                  case "_on":
                  case "_off":
                     bulk(girl, player, command.equals("_on"));
                     send(player, girl, false);
                     return;
                  default:
                     int var5;
                     try {
                        var5 = Integer.parseInt(command.substring(2)) - 1;
                     } catch (RuntimeException var7) {
                        return;
                     }

                     class_2499 var8 = girl.poppiRemote();
                     if (var5 >= 0 && var5 < var8.size()) {
                        if (command.startsWith("_f")) {
                           var8.method_10536(var5);
                           girl.sayTo(player, class_2561.method_43469(key("forgot"), new Object[]{var5 + 1}));
                        } else if (command.startsWith("_t")) {
                           switch (toggle(girl, player, var8.method_10602(var5), null)) {
                              case MISSING:
                              case UNLOADED:
                              case OTHER_WORLD:
                                 girl.sayTo(player, class_2561.method_43469(key("missing"), new Object[]{var5 + 1}));
                                 break;
                              case FAR:
                                 girl.sayTo(player, class_2561.method_43469(key("far"), new Object[]{var5 + 1}));
                           }
                        }

                        send(player, girl, false);
                     }
               }
            } else {
               girl.sayTo(player, "bonfie.poppi.ability.busy");
            }
         }
      }
   }

   static ze status(xY girl, class_2487 e) {
      if (girl.method_37908() instanceof class_3218 var2) {
         if (!var2.method_27983().method_29177().toString().equals(e.method_10558("Dim"))) {
            return ze.OTHER_WORLD;
         } else {
            class_2338 var5 = class_2338.method_10092(e.method_10537("Pos"));
            if (!var2.method_8393(var5.method_10263() >> 4, var5.method_10260() >> 4)) {
               return ze.UNLOADED;
            } else {
               class_2680 var4 = var2.method_8320(var5);
               if (kindOf(var4) == null) {
                  return ze.MISSING;
               } else if (girl.method_5707(class_243.method_24953(var5)) > 1024.0) {
                  return ze.FAR;
               } else {
                  return isOn(var4) ? ze.ON : ze.OFF;
               }
            }
         }
      } else {
         return ze.MISSING;
      }
   }

   static void register() {
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!world.field_9236 && hand == class_1268.field_5808 && player instanceof class_3222 var4) {
            onShown(var4, (class_3218)world, hit.method_17777());
         }

         return class_1269.field_5811;
      });
      ServerTickEvents.END_SERVER_TICK.register(zg::tick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> TEACH.clear());
   }

   static void send(class_3222 player, xY girl, boolean open) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.writeBoolean(open);
      var3.writeBoolean(TEACH.containsKey(player.method_5667()));
      class_2499 var4 = girl.poppiRemote();
      var3.method_10804(var4.size());

      for (int var5 = 0; var5 < var4.size(); var5++) {
         class_2487 var6 = var4.method_10602(var5);

         zd var7;
         try {
            var7 = zd.valueOf(var6.method_10558("Kind"));
         } catch (IllegalArgumentException var12) {
            var7 = zd.LEVER;
         }

         class_2338 var8 = class_2338.method_10092(var6.method_10537("Pos"));
         var3.writeByte(var7.ordinal());
         var3.method_10807(var8);
         var3.writeByte(status(girl, var6).ordinal());
         String var9 = "";
         if (girl.method_37908() instanceof class_3218 var10 && var10.method_8393(var8.method_10263() >> 4, var8.method_10260() >> 4)) {
            var9 = class_7923.field_41175.method_10221(var10.method_8320(var8).method_26204()).toString();
         }

         var3.method_10814(var9);
      }

      ServerPlayNetworking.send(player, LIST, var3);
   }

   private static String key(String suffix) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.poppi.ability.remote.">(suffix);
   }

   static boolean isOn(class_2680 state) {
      class_2248 var1 = state.method_26204();
      if (var1 instanceof class_2401 || var1 instanceof class_2269) {
         return (Boolean)state.method_11654(class_2401.field_11265);
      } else if (var1 instanceof class_2323) {
         return (Boolean)state.method_11654(class_2323.field_10945);
      } else if (var1 instanceof class_2533) {
         return (Boolean)state.method_11654(class_2533.field_11631);
      } else {
         return var1 instanceof class_2349 ? (Boolean)state.method_11654(class_2349.field_11026) : false;
      }
   }

   private static void say(xY girl, class_3222 player, String suffix) {
      girl.sayTo(player, key(suffix));
   }

   private static void clearHud(class_3222 player, xY girl) {
      xU.sendRaw(player, girl, "none", 0, 0, 0, 0, 0, 0);
   }
}
