package ru.bonfiemod.obf;

import java.util.LinkedHashSet;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class Ew {
   public static final class_2960 ROUTINE_SLOT = new class_2960("bonfie", "routine_slot");
   public static final class_2960 CHEST_RULE_OPEN = new class_2960("bonfie", "chest_rule_open");
   static final double REACH_SQ = 64.0;
   public static final class_2960 CARE_CFG = new class_2960("bonfie", "care_cfg");
   public static final class_2960 CARE_CFG_REQ = new class_2960("bonfie", "care_cfg_req");
   public static final int FIELD_DURATION = 1;
   public static final int FIELD_TASK = 0;
   public static final int FIELD_CLEAR = 2;
   public static final class_2960 CHEST_RULE_SET = new class_2960("bonfie", "chest_rule_set");
   public static final class_2960 CARE_CFG_SYNC = new class_2960("bonfie", "care_cfg_sync");

   static boolean canEdit(class_3222 player, class_2338 pos) {
      if (player.method_5707(pos.method_46558()) > 64.0) {
         return false;
      } else {
         return !player.method_24518(CH.CHEST_SORTER) ? false : Ap.isConfigurable(player.method_37908(), pos);
      }
   }

   static CompanionVariant variantOf(GirlEntity girl) {
      return girl instanceof xY var1 ? var1.getVariant() : null;
   }

   public static void registerServer() {
      ServerPlayNetworking.registerGlobalReceiver(CARE_CFG_REQ, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         server.execute(() -> {
            GirlEntity var2 = Ev.getOwnedBonfie(player, var5);
            if (var2 != null) {
               sendCareCfg(player, var2);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CARE_CFG, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         byte var8 = buf.readByte();
         server.execute(() -> {
            GirlEntity var5x = Ev.getOwnedBonfie(player, var5);
            if (var5x != null) {
               BonfieCareTask var6x = BonfieCareTask.byId(var6);
               if (var6x.availableFor(variantOf(var5x))) {
                  var5x.getCareSettings().apply(var6x, var7, var8, Ag.count(var6x, variantOf(var5x)));
                  sendCareCfg(player, var5x);
               }
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(ROUTINE_SLOT, (server, player, handler, buf, sender) -> {
         int var5 = buf.readInt();
         byte var6 = buf.readByte();
         byte var7 = buf.readByte();
         byte var8 = buf.readByte();
         server.execute(() -> {
            GirlEntity var5x = Ev.getOwnedBonfie(player, var5);
            if (var5x != null) {
               An var6x = var5x.getCareSettings();
               switch (var7) {
                  case 0:
                     BonfieCareTask var7x = var8 < 0 ? null : BonfieCareTask.byId(var8);
                     if (var7x != null && (var7x == BonfieCareTask.NONE || !var7x.availableFor(variantOf(var5x)))) {
                        return;
                     }

                     var6x.setSlotTask(var6, var7x);
                     break;
                  case 1:
                     var6x.setSlotDur(var6, var8);
                     break;
                  case 2:
                     var6x.clearSchedule();
                     break;
                  default:
                     return;
               }

               sendCareCfg(player, var5x);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(CHEST_RULE_SET, (server, player, handler, buf, sender) -> {
         class_2338 var5 = buf.method_10811();
         class_2487 var6 = buf.method_10798();
         server.execute(() -> {
            if (var6 != null && canEdit(player, var5)) {
               class_2338 var4 = Ap.canonical(player.method_37908(), var5);
               BE.get(server).setRule(player.method_37908().method_27983(), var4, BD.fromNbt(var6));
               sendChestRule(player, var5);
            }
         });
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (hand != class_1268.field_5808 && !player.method_5998(class_1268.field_5808).method_7960()) {
            return class_1269.field_5811;
         } else if (!player.method_5998(hand).method_31574(CH.CHEST_SORTER)) {
            return class_1269.field_5811;
         } else if (player.method_7325()) {
            return class_1269.field_5811;
         } else {
            class_2338 var4 = hit.method_17777();
            if (world.field_9236) {
               return world.method_8321(var4) != null ? class_1269.field_5812 : class_1269.field_5811;
            } else if (player instanceof class_3222 var5) {
               if (!Ap.isConfigurable(world, var4)) {
                  var5.method_7353(class_2561.method_43471("bonfie.sorter.not_container"), true);
                  return class_1269.field_5814;
               } else {
                  sendChestRule(var5, var4);
                  return class_1269.field_5812;
               }
            } else {
               return class_1269.field_5811;
            }
         }
      });
   }

   Ew() {
   }

   public static void sendCareCfg(class_3222 player, GirlEntity girl) {
      class_2487 var2 = girl.getCareSettings().toNbt();
      var2.method_10569("Task", girl.getMode() == BonfieMode.CARETAKER ? girl.getCareTask().getId() : -1);
      var2.method_10556("Routine", girl.isOnDailyRoutine());
      var2.method_10569("Remaining", girl.getCareSettings().slotRemainingTicks());
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(girl.method_5628());
      var3.method_10794(var2);
      ServerPlayNetworking.send(player, CARE_CFG_SYNC, var3);
   }

   public static void sendChestRule(class_3222 player, class_2338 pos) {
      class_1937 var2 = player.method_37908();
      class_2338 var3 = Ap.canonical(var2, pos);
      BD var4 = BE.get(player.method_5682()).ruleAt(var2.method_27983(), var3);
      LinkedHashSet<java.lang.String> var5 = new LinkedHashSet();
      Storage<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var6 = Ap.storage(var2, pos);
      if (var6 != null) {
         for (StorageView<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var8 : var6) {
            if (!var8.isResourceBlank() && var8.getAmount() > 0L) {
               var5.add(class_7923.field_41178.method_10221(((ItemVariant)var8.getResource()).getItem()).toString());
               if (var5.size() >= 54) {
                  break;
               }
            }
         }
      }

      class_2540 var10 = PacketByteBufs.create();
      var10.method_10807(pos);
      var10.method_10794(var4.toNbt());
      var10.method_10804(var5.size());

      for (String var9 : var5) {
         var10.method_10814(var9);
      }

      var10.method_10805(var2.method_8320(pos).method_26204().method_9518());
      ServerPlayNetworking.send(player, CHEST_RULE_OPEN, var10);
   }
}
