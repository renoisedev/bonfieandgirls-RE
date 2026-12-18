package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_1792.class_1793;
import net.minecraft.server.MinecraftServer;

public class Cl extends class_1792 {
   public Cl(class_1793 settings) {
      super(settings);
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
      class_1799 var4 = user.method_5998(hand);
      if (!(!world.field_9236 && user instanceof class_3222 var5 && world instanceof class_3218 var6)) {
         return class_1271.method_29237(var4, world.field_9236);
      } else if (LD.isInside(var5)) {
         var5.method_7353(class_2561.method_43471("bonfie.inner.remote.blocked"), true);
         return class_1271.method_22431(var4);
      } else {
         MinecraftServer var7 = var6.method_8503();
         tE.recoverLoadedForOwner(var7, var5.method_5667());
         ArrayList<Ck> var8 = new ArrayList();

         for (tD var10 : tE.forOwner(var7, var5.method_5667())) {
            GirlEntity var11 = tE.findLoaded(var7, var10.uuid());
            boolean var12;
            int var13;
            byte var14;
            boolean var15;
            if (var11 != null) {
               var12 = var11.method_37908() == var5.method_37908();
               var13 = var12 ? (int)Math.round(Math.sqrt(var5.method_5858(var11))) : -1;
               var14 = (byte)var11.getMode().getId();
               var15 = var11.isHeldStill();
            } else {
               var12 = var10.world() == var5.method_37908().method_27983();
               var13 = var12 ? (int)Math.round(Math.sqrt(var10.pos().method_19770(var5.method_19538()))) : -1;
               var14 = var10.mode();
               var15 = var10.frozen();
            }

            var8.add(new Ck(var10.uuid(), var10.nameKey(), var13, var14, var15, var12, var11 != null));
         }

         LinkedHashMap var17 = new LinkedHashMap();

         for (Ck var20 : var8) {
            Ck var24 = (Ck)var17.get(var20.name());
            if (var24 == null || !var24.loaded() && var20.loaded()) {
               var17.put(var20.name(), var20);
            }
         }

         var8 = new ArrayList(var17.values());
         HashSet var19 = new HashSet();

         for (Ck var25 : var8) {
            var19.add(var25.uuid());
         }

         for (GirlEntity var26 : var6.method_8390(
            GirlEntity.class, var5.method_5829().method_1014(256.0), g -> g.method_5805() && var5.equals(g.method_35057())
         )) {
            if (!var19.contains(var26.method_5667())) {
               var8.add(
                  new Ck(
                     var26.method_5667(),
                     var26.girlNameKey(),
                     (int)Math.round(Math.sqrt(var5.method_5858(var26))),
                     (byte)var26.getMode().getId(),
                     var26.isHeldStill(),
                     true,
                     true
                  )
               );
            }
         }

         var8.sort(Comparator.<Ck>comparingInt(r -> r.distance() < 0 ? 1 : 0).thenComparingInt(Ck::distance));
         class_2540 var23 = PacketByteBufs.create();
         var23.writeInt(var8.size());

         for (Ck var28 : var8) {
            var23.method_10797(var28.uuid());
            var23.method_10814(var28.name());
            var23.writeInt(var28.distance());
            var23.writeByte(var28.mode());
            var23.writeBoolean(var28.frozen());
         }

         ServerPlayNetworking.send(var5, Ev.REMOTE_OPEN, var23);
         return class_1271.method_22427(var4);
      }
   }
}
