package ru.bonfiemod.obf;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_1297.class_5529;

@Environment(EnvType.CLIENT)
public final class dR extends class_742 {
   private boolean savedChunkCulling;
   private static final int CAMERA_ID = -1801;

   public dR(class_638 world) {
      super(world, new GameProfile(UUID.randomUUID(), "BonfieCamera"));
      this.method_5838(-1801);
      this.field_5960 = true;
      this.method_5648(true);
      this.method_5803(true);
      this.method_5875(true);
      this.method_31549().field_7479 = true;
      this.method_31549().field_7478 = true;
   }

   public static dR spawn(class_310 client, class_243 at, float yaw, float pitch) {
      if (!dV.canStart(client)) {
         return null;
      } else {
         dR var4 = new dR(client.field_1687);
         var4.savedChunkCulling = client.field_1730;
         var4.snap(at, yaw, pitch);
         client.field_1687.method_2942(var4.method_5628(), var4);
         client.method_1504(var4);
         client.field_1730 = false;
         return var4;
      }
   }

   public void moveTo(class_243 pos, float yaw, float pitch) {
      this.field_6014 = this.method_23317();
      this.field_6036 = this.method_23318();
      this.field_5969 = this.method_23321();
      this.field_6038 = this.field_6014;
      this.field_5971 = this.field_6036;
      this.field_5989 = this.field_5969;
      this.field_5982 = this.method_36454();
      this.field_6004 = this.method_36455();
      this.field_6259 = this.method_5791();
      this.method_23327(pos.field_1352, pos.field_1351, pos.field_1350);
      this.method_36456(yaw);
      this.method_36457(pitch);
      this.method_5847(yaw);
   }

   public void despawn(class_310 client) {
      if (!(client.method_1560() instanceof dR var2 && var2 != this)) {
         client.field_1730 = this.savedChunkCulling;
      }

      if (client.method_1560() == this && client.field_1724 != null) {
         client.method_1504(client.field_1724);
      }

      if (client.field_1687 != null) {
         client.field_1687.method_2945(this.method_5628(), class_5529.field_26999);
      }
   }

   public void method_5773() {
   }

   public void snap(class_243 pos, float yaw, float pitch) {
      this.method_23327(pos.field_1352, pos.field_1351, pos.field_1350);
      this.field_6014 = this.field_6038 = pos.field_1352;
      this.field_6036 = this.field_5971 = pos.field_1351;
      this.field_5969 = this.field_5989 = pos.field_1350;
      this.method_36456(yaw);
      this.method_36457(pitch);
      this.field_5982 = yaw;
      this.field_6004 = pitch;
      this.method_5847(yaw);
      this.field_6259 = yaw;
   }

   public boolean method_7337() {
      return false;
   }

   public float method_18394(class_4050 pose, class_4048 dimensions) {
      return 0.0F;
   }

   public boolean method_7325() {
      return false;
   }
}
