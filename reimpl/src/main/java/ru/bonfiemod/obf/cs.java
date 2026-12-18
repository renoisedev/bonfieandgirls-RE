package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class cs {
   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.DIARY_LIST, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         ArrayList var5 = new ArrayList(var4);

         for (int var6 = 0; var6 < var4; var6++) {
            class_2561 var7 = buf.method_10808();
            String var8 = buf.method_10800(32);
            String var9 = buf.method_10800(128);
            long var10 = buf.readLong();
            long var12 = buf.readLong();
            var5.add(new hC(var7, var8, var9, var10, var12));
         }

         client.execute(() -> client.method_1507(new hD(var5)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.TALK_NOTES, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         int var5 = Math.min(32, buf.readInt());
         ArrayList var6 = new ArrayList(var5);

         for (int var7 = 0; var7 < var5; var7++) {
            var6.add(buf.method_10800(128));
         }

         client.execute(() -> {
            int var3 = 0;
            class_437 var4x = client.field_1755;
            if (var4x instanceof ho var5x) {
               var4x = var5x.parent();
            }

            if (var4x instanceof kc var6x && var6x.entityId() == var4) {
               var3 = var6x.page();
            }

            client.method_1507(new kc(var4, var6, var3));
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_MINIGAMES, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         String var5 = buf.method_10800(32);
         client.execute(() -> {
            MiniGame var3 = MiniGame.byId(var5);
            if (var3 != null && var3.isReady()) {
               iu.send(var4, var3, iu.difficulty());
            } else {
               client.method_1507(new iu(var4));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.MINIGAME_STATE, (client, handler, buf, sender) -> {
         String var4 = buf.method_10800(32);
         long var5 = buf.readLong();
         int var7 = Math.min(256, buf.readInt());
         int[] var8 = new int[var7];

         for (int var9 = 0; var9 < var7; var9++) {
            var8[var9] = buf.readInt();
         }

         int[] var17 = null;
         if (buf.readBoolean()) {
            var17 = new int[var7];

            for (int var10 = 0; var10 < var7; var10++) {
               var17[var10] = buf.readInt();
            }
         }

         byte var18 = buf.readByte();
         StakeItem var11 = StakeItem.byId(buf.method_10800(32));
         int var12 = buf.readInt();
         int var13 = Math.min(8, buf.readInt());
         ArrayList<class_2561> var14 = new ArrayList<>(var13);

         for (int var15 = 0; var15 < var13; var15++) {
            var14.add(buf.method_10808());
         }

         int[] var19 = var17;
         MiniGame var16 = MiniGame.byId(var4);
         if (var16 != null) {
            client.execute(() -> {
               if (de.accepts(var16, var5)) {
                  if (var16 == MiniGame.BATTLE_CITY && client.field_1755 instanceof gf var20) {
                     var20.applyTurn(var8, var19, var18, var14, var11, var12);
                  } else if (var16 == MiniGame.DOOMCRAFT && client.field_1755 instanceof le var19x) {
                     var19x.applyTurn(var8, var19, var18, var14, var11, var12);
                  } else if (var16 == MiniGame.TETRIS && client.field_1755 instanceof mb var18x) {
                     var18x.applyTurn(var8, var19, var18, var14, var11, var12);
                  } else if (var16 == MiniGame.BONFIE_RUNNER && client.field_1755 instanceof jr var17x) {
                     var17x.applyTurn(var8, var19, var18, var14, var11, var12);
                  } else if (client.field_1755 instanceof iw var16x) {
                     var16x.applyTurn(var8, var19, var18, var14, var11, var12);
                  } else if (var16 == MiniGame.BATTLE_CITY) {
                     gf var15x = new gf(de.lastGirl(), var8, var18, var11, var12);
                     var14.forEach(var15x::addLine);
                     client.method_1507(var15x);
                  } else if (var16 == MiniGame.DOOMCRAFT) {
                     le var14x = new le(de.lastGirl(), var8, var18, var11, var12);
                     var14.forEach(var14x::addLine);
                     client.method_1507(var14x);
                  } else if (var16 == MiniGame.TETRIS) {
                     mb var13x = new mb(de.lastGirl(), var8, var18, var11, var12);
                     var14.forEach(var13x::addLine);
                     client.method_1507(var13x);
                  } else if (var16 == MiniGame.BONFIE_RUNNER) {
                     jr var12x = new jr(de.lastGirl(), var8, var18, var11, var12);
                     var14.forEach(var12x::addLine);
                     client.method_1507(var12x);
                  } else {
                     iw var10x = new iw(de.lastGirl(), var16, var8, var18, var11, var12);
                     var14.forEach(var10x::addLine);
                     client.method_1507(var10x);
                  }
               }
            });
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.STAKE_STATE, (client, handler, buf, sender) -> {
         StakeItem var4 = StakeItem.byId(buf.method_10800(32));
         client.execute(() -> {
            de.setStake(var4);
            if (client.field_1755 instanceof jK var2) {
               var2.rebuild();
            } else if (client.field_1755 instanceof iu var3) {
               var3.rebuild();
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.AI_SETTINGS, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         byte var5 = buf.readByte();
         boolean var6 = buf.readBoolean();
         String var7 = buf.method_10800(64);
         String var8 = buf.method_10800(128);
         String var9 = buf.method_10800(256);
         boolean var10 = buf.readBoolean();
         boolean var11 = buf.readBoolean();
         int var12 = buf.readInt();
         double var13 = buf.readDouble();
         boolean var15 = buf.readBoolean();
         String var16 = buf.method_10800(16);
         boolean var17 = buf.readBoolean();
         boolean var18 = buf.readBoolean();
         String var19 = buf.method_10800(1000);
         boolean var20 = buf.readBoolean();
         boolean var21 = buf.readBoolean();
         boolean var22 = buf.readBoolean();
         gH var23 = new gH(var5, var6, var7, var8, var9, var10, var11, var12, var13, var15, var16, var17, var18, var19, var20, var21, var22);
         client.execute(() -> client.method_1507(new gI(var4, var23)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.AI_STATUS, (client, handler, buf, sender) -> {
         byte var4 = buf.readByte();
         String var5 = buf.method_10800(64);
         String var6 = buf.method_10800(128);
         byte var7 = buf.readByte();
         String var8 = buf.method_10800(64);
         String var9 = buf.method_10800(128);
         boolean var10 = buf.readBoolean();
         long var11 = buf.readLong();
         long var13 = buf.readLong();
         long var15 = buf.readLong();
         long var17 = buf.readLong();
         boolean var19 = buf.readBoolean();
         ArrayList var20 = new ArrayList(3);

         for (int var21 = 0; var21 < 3; var21++) {
            int var22 = buf.readInt();
            int var23 = buf.readInt();
            int var24 = buf.readInt();
            String var25 = buf.method_10800(256);
            int var26 = buf.readInt();
            int var27 = buf.readInt();
            var20.add(new gJ(var22, var23, var24, var25, var26, var27));
         }

         gL var28 = new gL(var4, var5, var6, var7, var8, var9, var10, var20, new gK(var11, var13, var15, var17, var19));
         client.execute(() -> client.method_1507(new gM(var28)));
      });
   }

   cs() {
   }
}
