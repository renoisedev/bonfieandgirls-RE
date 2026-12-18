package ru.bonfiemod.obf;

import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_4081;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class uk {
   public static final class_2960 REQUEST = new class_2960("bonfie", "girl_ability_request");
   public static final int ITEM_RANGE = 32;
   public static final class_2960 STATE = new class_2960("bonfie", "girl_ability_state");
   public static final int NEAR_RANGE = 12;
   public static final byte SET_AUTOMATIC = 2;
   public static final byte QUERY = 0;
   public static final byte USE = 1;
   private static boolean registered;
   public static final byte REISSUE = 3;

   public static boolean ownedNearby(GirlEntity girl, class_3222 owner, int range) {
      return owner != null
         && owner.method_5805()
         && girl.method_5805()
         && !girl.method_31481()
         && girl.method_6181()
         && girl.method_6171(owner)
         && owner.method_37908() == girl.method_37908()
         && girl.method_5858(owner) <= (double)range * range
         && !girl.isDlcDormant()
         && uo.available(girl.girlAssetId());
   }

   public static boolean bindCreativeItem(class_1799 stack, class_3222 owner, GirlEntity girl) {
      if (stack.method_7909() instanceof Cf var3
         && var3.girl().equals(girl.girlAssetId())
         && (!stack.method_7985() || !stack.method_7969().method_25928("Girl"))
         && ownedNearby(girl, owner, 12)) {
         stack.method_7980(Co.bound(girl).method_7969());
         sync(girl, owner, true);
         return true;
      } else {
         return false;
      }
   }

   public static boolean authorized(GirlEntity girl, class_3222 owner, boolean allowItem) {
      return ownedNearby(girl, owner, 12) || allowItem && ownedNearby(girl, owner, 32) && hasBoundItem(owner, girl);
   }

   private static boolean available(GirlEntity girl) {
      return !girl.isPoweredOff()
         && !girl.isAwaitingBoot()
         && !girl.method_6113()
         && !girl.isAwakening()
         && !girl.isLyingInBed()
         && !girl.isInNovelScene()
         && !girl.inContactSequence()
         && girl.getContactAction() == null
         && !girl.isHeldStill()
         && !Gn.active(girl)
         && !GW.active(girl)
         && !Bn.playing(girl)
         && !rV.playing(girl);
   }

   public static boolean setAutomatic(GirlEntity girl, class_3222 owner, boolean automatic) {
      if (!authorized(girl, owner, true)) {
         return false;
      } else {
         girl.abilityState().automatic(automatic);
         sync(girl, owner, false);
         return true;
      }
   }

   private static boolean harmful(class_1309 entity) {
      return entity.method_6026().stream().anyMatch(effect -> effect.method_5579().method_18792() == class_4081.field_18272);
   }

   private static boolean damaged(class_1799 stack, float fraction) {
      return stack.method_7963() && stack.method_7919() >= stack.method_7936() * fraction;
   }

   public static void register() {
      if (!registered) {
         registered = true;
         ServerPlayNetworking.registerGlobalReceiver(REQUEST, (server, player, handler, buf, response) -> {
            byte var5 = buf.readByte();
            int var6 = buf.method_10816();
            UUID var7 = buf.method_10790();
            String var8 = var5 == 1 ? buf.method_10800(80) : "";
            boolean var9 = var5 == 2 && buf.readBoolean();
            server.execute(() -> {
               if (player.method_51469().method_8469(var6) instanceof GirlEntity var7x && var7x.method_5667().equals(var7)) {
                  switch (var5) {
                     case 0:
                        if (authorized(var7x, player, true)) {
                           sync(var7x, player, false);
                        }
                        break;
                     case 1:
                        request(var7x, player, var8);
                        break;
                     case 2:
                        setAutomatic(var7x, player, var9);
                        break;
                     case 3:
                        reissue(var7x, player);
                  }
               }
            });
         });
      }
   }

   public static void tick(GirlEntity girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         long var10 = var1.method_8503().method_30002().method_8510();
         if (girl.abilityState().poll(var10)) {
            if (girl.method_35057() instanceof class_3222 var4) {
               issueInitial(girl, var4);
               if (ownedNearby(girl, var4, 32) && girl instanceof xY var11 && mayAutomaticallyAct(var11)) {
                  uj var6 = new uj(var1, var11, var4);

                  for (um var8 : uo.entries(girl.girlAssetId())) {
                     if (!var8.passive()
                        && var8.trigger() != un.NEVER
                        && girl.abilityState().mayTry(var8.action(), var10)
                        && yz.ready(var11, var8.action(), var10)
                        && var6.wanted(var8)) {
                        boolean var9 = yz.dispatchAutomatic(var11, var4, var8);
                        girl.abilityState().tried(var8.action(), var10, var9);
                        if (var9) {
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int range(String action) {
      return switch (action) {
         case "femmi_horn_ram", "skelliga_slam", "fluttershy_stare", "ankha_sandstorm" -> 8;
         case "vilma_springlock" -> 5;
         case "femmi_hoof_stomp", "kaboom_burst", "nile_sandstorm" -> 7;
         case "ballora_lullaby", "nile_gaze" -> 12;
         case "ffoxy_spotlight", "rorre_hologram", "enni_wires", "skelliga_roar" -> 16;
         case "eliza_icecream" -> 10;
         case "nyx_stasis" -> 18;
         case "makima_halt" -> 14;
         default -> 20;
      };
   }

   private static boolean give(GirlEntity girl, class_3222 owner) {
      class_1799 var2 = Co.bound(girl);
      if (var2.method_7960()) {
         return false;
      } else if (!owner.method_31548().method_7394(var2)) {
         return false;
      } else {
         owner.method_31548().method_5431();
         return true;
      }
   }

   public static boolean request(GirlEntity girl, class_3222 owner, String action) {
      if (authorized(girl, owner, true) && girl instanceof xY var3) {
         um var4 = uo.entry(girl.girlAssetId(), action);
         if (var4 == null || var4.passive()) {
            return false;
         } else if (!action.equals("poppi_switch") && !available(girl)) {
            return false;
         } else if (!action.equals("poppi_switch") && Ev.declinesOrder(girl)) {
            return false;
         } else {
            boolean var5 = yz.dispatch(var3, owner, var4);
            sync(girl, owner, false);
            return var5;
         }
      } else {
         return false;
      }
   }

   public static boolean reissue(GirlEntity girl, class_3222 owner) {
      if (!ownedNearby(girl, owner, 12)) {
         return false;
      } else if (hasBoundItem(owner, girl)) {
         owner.method_7353(class_2561.method_43471("bonfie.abilities.already_owned"), true);
         return false;
      } else if (!give(girl, owner)) {
         owner.method_7353(class_2561.method_43471("bonfie.abilities.inventory_full"), true);
         return false;
      } else {
         girl.abilityState().issued(owner.method_5667());
         owner.method_7353(class_2561.method_43469("bonfie.abilities.reissued", new Object[]{girl.girlDisplayName()}), true);
         return true;
      }
   }

   public static boolean mayAutomaticallyAct(xY girl) {
      return girl.getVariant() == CompanionVariant.FEMMI
            && girl.method_35057() instanceof class_3222 var1
            && girl.method_5858(var1) > 256.0
            && !hasBoundItem(var1, girl)
         ? false
         : automaticEnabled(girl) && available(girl) && !girl.hasRider() && !yz.busy(girl);
   }

   public static boolean issueInitial(GirlEntity girl, class_3222 owner) {
      if (!ownedNearby(girl, owner, 32) || girl.abilityState().issuedTo(owner.method_5667())) {
         return false;
      } else if (!hasBoundItem(owner, girl) && !give(girl, owner)) {
         return false;
      } else {
         girl.abilityState().issued(owner.method_5667());
         return true;
      }
   }

   private static void sync(GirlEntity girl, class_3222 owner, boolean open) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10804(girl.method_5628());
      var3.method_10797(girl.method_5667());
      var3.method_10814(girl.girlAssetId());
      var3.writeBoolean(girl.abilityState().automatic());
      var3.writeBoolean(open);
      ServerPlayNetworking.send(owner, STATE, var3);
   }

   public static boolean matches(class_1799 stack, GirlEntity girl, class_3222 owner) {
      if (stack.method_7909() instanceof Cf var3 && var3.girl().equals(girl.girlAssetId()) && stack.method_7985()) {
         class_2487 var5 = stack.method_7969();
         return var5.method_25928("Girl")
            && var5.method_25926("Girl").equals(girl.method_5667())
            && var5.method_25928("Owner")
            && var5.method_25926("Owner").equals(owner.method_5667());
      } else {
         return false;
      }
   }

   private uk() {
   }

   public static void openItem(class_3222 owner, class_1799 stack) {
      class_2487 var2 = stack.method_7969();
      if (var2 != null && var2.method_25928("Girl")) {
         if (owner.method_51469().method_14190(var2.method_25926("Girl")) instanceof GirlEntity var9
            && matches(stack, var9, owner)
            && ownedNearby(var9, owner, 32)) {
            sync(var9, owner, true);
         } else {
            owner.method_7353(class_2561.method_43469("bonfie.abilities.unavailable", new Object[]{32}), true);
         }
      } else {
         if (stack.method_7909() instanceof Cf var3) {
            GirlEntity var8 = null;

            for (GirlEntity var6 : owner.method_51469()
               .method_8390(
                  GirlEntity.class, owner.method_5829().method_1014(12.0), girl -> var3.girl().equals(girl.girlAssetId()) && ownedNearby(girl, owner, 12)
               )) {
               if (var8 == null || var6.method_5858(owner) < var8.method_5858(owner)) {
                  var8 = var6;
               }
            }

            if (var8 != null && bindCreativeItem(stack, owner, var8)) {
               return;
            }
         }

         owner.method_7353(class_2561.method_43471("bonfie.abilities.unbound"), true);
      }
   }

   public static boolean automaticEnabled(GirlEntity girl) {
      return girl.abilityState().automatic();
   }

   public static boolean hasBoundItem(class_3222 owner, GirlEntity girl) {
      for (int var2 = 0; var2 < owner.method_31548().method_5439(); var2++) {
         if (matches(owner.method_31548().method_5438(var2), girl, owner)) {
            return true;
         }
      }

      return false;
   }
}
