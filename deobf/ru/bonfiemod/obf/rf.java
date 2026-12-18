package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1011;
import net.minecraft.class_2540;
import net.minecraft.class_310;

public final class rf {
   private static final int CHUNK = 28000;
   private static final int MAX_BYTES = 716800;
   private static final int MAX_SIDE = 512;

   static byte[] encode(class_1011 source, int maxSide) throws Exception {
      class_1011 var2 = downscale(source, maxSide);

      byte[] var3;
      try {
         var3 = var2.method_24036();
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return var3;
   }

   private static void deliver(int token, byte[] png) {
      if (png != null && png.length != 0 && png.length <= 716800) {
         send(token, png);
      }
   }

   private static class_1011 downscale(class_1011 source, int maxSide) {
      int var2 = source.method_4307();
      int var3 = source.method_4323();
      int var4 = Math.max(1, (Math.max(var2, var3) + maxSide - 1) / maxSide);
      if (var4 == 1) {
         class_1011 var22 = new class_1011(var2, var3, false);
         var22.method_4317(source);
         return var22;
      } else {
         int var5 = Math.max(1, var2 / var4);
         int var6 = Math.max(1, var3 / var4);
         class_1011 var7 = new class_1011(var5, var6, false);

         for (int var8 = 0; var8 < var6; var8++) {
            for (int var9 = 0; var9 < var5; var9++) {
               long var10 = 0L;
               long var12 = 0L;
               long var14 = 0L;
               int var16 = 0;

               for (int var17 = 0; var17 < var4; var17++) {
                  int var18 = var8 * var4 + var17;
                  if (var18 >= var3) {
                     break;
                  }

                  for (int var19 = 0; var19 < var4; var19++) {
                     int var20 = var9 * var4 + var19;
                     if (var20 >= var2) {
                        break;
                     }

                     int var21 = source.method_4315(var20, var18);
                     var10 += var21 & 0xFF;
                     var12 += var21 >> 8 & 0xFF;
                     var14 += var21 >> 16 & 0xFF;
                     var16++;
                  }
               }

               if (var16 == 0) {
                  var16 = 1;
               }

               int var23 = 0xFF000000 | (int)(var14 / var16) << 16 | (int)(var12 / var16) << 8 | (int)(var10 / var16);
               var7.method_4305(var9, var8, var23);
            }
         }

         return var7;
      }
   }

   static byte[] encode(class_1011 source) throws Exception {
      return encode(source, 512);
   }

   private rf() {
   }

   private static void fromPlayer(class_310 client, int token) {
      rd.request(shot -> {
         if (shot != null) {
            byte[] var2;
            try {
               RenderSystem.assertOnRenderThread();
               var2 = encode(shot);
            } catch (Exception var4) {
               System.err.println(var4 + "");
               return;
            }

            deliver(token, var2);
         }
      });
   }

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.REQUEST_SCREENSHOT, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         client.execute(() -> capture(client, var4));
      });
      re.init();
   }

   private static void capture(class_310 client, int token) {
      if (client.field_1687 != null && client.method_1522() != null) {
         if (!re.request(client, png -> {
            if (png != null) {
               deliver(token, png);
            } else {
               fromPlayer(client, token);
            }
         })) {
            fromPlayer(client, token);
         }
      }
   }

   private static void send(int token, byte[] png) {
      int var2 = (png.length + 28000 - 1) / 28000;

      for (int var3 = 0; var3 < var2; var3++) {
         int var4 = var3 * 28000;
         int var5 = Math.min(28000, png.length - var4);
         byte[] var6 = new byte[var5];
         System.arraycopy(png, var4, var6, 0, var5);
         class_2540 var7 = PacketByteBufs.create();
         var7.writeInt(token);
         var7.writeInt(var3);
         var7.writeInt(var2);
         var7.method_10813(var6);
         ClientPlayNetworking.send(Ev.SCREENSHOT_CHUNK, var7);
      }
   }
}
