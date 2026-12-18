package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1792;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class KM {
   public static final int KIND_WISH = 0;
   public static final int KIND_JUBILEE = 1;

   private KM() {
   }

   private static void addJubilees(class_3222 player, List<KL> rows) {
      HN var2 = HN.get(player.method_5682());
      long var3 = player.method_5682().method_30002().method_8532() / 24000L;
      ArrayList var5 = new ArrayList();
      var5.add("bonfie");

      for (CompanionVariant var9 : CompanionVariant.values()) {
         var5.add(var9.getId());
      }

      for (String var17 : var5) {
         HM var18 = var2.find(player.method_5667(), var17);
         int var19 = HE.pendingFor(var18);
         if (var19 != 0) {
            class_1792 var10 = HE.itemFor(var19);
            if (var10 != null) {
               int var11 = Math.max(0, var19 - var2.dayOf(player.method_5667(), var17, var3));
               boolean var12 = KY.countInInventory(player, var10) > 0;
               List var13 = List.of(
                  new KV(class_2561.method_43469("bonfie.quest.cond.item_have", new Object[]{var10.method_7848()}), var12),
                  new KV(class_2561.method_43471("bonfie.quest.cond.item_give"), false)
               );
               String var14 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(var17);
               String var15 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.survival.quest.ask.">(var17);
               rows.add(
                  new KL(
                     1,
                     UUID.nameUUIDFromBytes(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","jubilee:">(var17).getBytes()),
                     class_2561.method_43471(var14),
                     class_2561.method_43469(var15, new Object[]{var10.method_7848(), var19}),
                     class_2561.method_43469("bonfie.quest.goal.jubilee", new Object[]{var10.method_7848(), var19}),
                     KQ.ACTIVE.ordinal(),
                     var11,
                     false,
                     var13
                  )
               );
            }
         }
      }
   }

   public static void send(class_3222 player, UUID focus) {
      MinecraftServer var2 = player.method_5682();
      ArrayList var3 = new ArrayList();
      HashSet var4 = new HashSet();

      for (class_3218 var6 : var2.method_3738()) {
         for (GirlEntity var8 : var6.method_18198(class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.method_6181() && g.method_6171(player))) {
            KR var9 = var8.getWishes();
            KP var10 = var9.getCurrent();
            if (var10 != null && var9.getState() != KQ.NONE) {
               var4.add(var8.method_5667());
               var3.add(
                  new KL(
                     0,
                     var8.method_5667(),
                     var8.girlDisplayName(),
                     var9.describe(),
                     KY.goal(var10),
                     var9.getState().ordinal(),
                     var9.secondsLeft(),
                     true,
                     var9.getState() == KQ.OFFERED ? List.of() : var9.progress(player)
                  )
               );
            }
         }
      }

      for (La var13 : Lb.get(var2).ofOwner(player.method_5667())) {
         if (!var4.contains(var13.girl)) {
            KP var15 = KT.byAssetId(var13.assetId, var13.wishId);
            if (var15 != null) {
               int var17 = var13.remoteDone ? KQ.FULFILLED.ordinal() : var13.state;
               var3.add(
                  new KL(
                     0,
                     var13.girl,
                     var13.name(),
                     class_2561.method_43471(var15.askKey(var13.assetId)),
                     KY.goal(var15),
                     var17,
                     var13.secondsLeft,
                     false,
                     KY.conditions(var15, KZ.probeOf(var2, var13, player))
                  )
               );
            }
         }
      }

      addJubilees(player, var3);
      class_2540 var12 = PacketByteBufs.create();
      var12.writeBoolean(focus != null);
      if (focus != null) {
         var12.method_10797(focus);
      }

      var12.writeInt(var3.size());

      for (KL var16 : var3) {
         var12.writeByte(var16.kind());
         var12.method_10797(var16.id());
         var12.method_10805(var16.girl());
         var12.method_10805(var16.phrase());
         var12.method_10805(var16.goal());
         var12.writeByte(var16.state());
         var12.writeInt(var16.left());
         var12.writeBoolean(var16.near());
         var12.method_10804(var16.conditions().size());

         for (KV var19 : var16.conditions()) {
            var12.method_10805(var19.label());
            var12.writeBoolean(var19.met());
         }
      }

      ServerPlayNetworking.send(player, Ev.QUEST_LIST, var12);
   }

   public static void recheck(class_3222 player, UUID id) {
      MinecraftServer var2 = player.method_5682();
      GirlEntity var3 = KZ.findGirl(var2, id);
      if (var3 != null && var3.method_6171(player)) {
         var3.getWishes().recheck(player);
      } else {
         La var4 = Lb.get(var2).find(id);
         if (var4 != null && player.method_5667().equals(var4.owner) && var4.state == KQ.ACTIVE.ordinal() && !var4.remoteDone) {
            KZ.evaluateRemote(var2, var4, player);
         }
      }

      send(player, id);
   }
}
