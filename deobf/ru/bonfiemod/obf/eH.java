package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import ru.bonfiemod.client.render.PartialTick;

@Environment(EnvType.CLIENT)
public final class eH {
   private boolean placed;
   public class_243 pan;
   public float yaw;
   private dR camera;
   private double[] shown;
   public float pitch = 12.0F;
   public float distance = 4.2F;

   public void shot(class_310 mc, class_1297 focus, double[] pose) {
      this.ensure(mc, focus);
      if (this.camera != null) {
         this.camera.snap(new class_243(pose[0], pose[1], pose[2]), (float)pose[3], (float)pose[4]);
      }

      this.shown = (double[])pose.clone();
   }

   public void frontOf(class_1297 girl) {
      this.yaw = class_3532.method_15393(girl.method_36454() + 180.0F);
      this.pitch = 12.0F;
      this.distance = 4.2F;
      this.pan = class_243.field_1353;
      this.placed = true;
   }

   private class_243 target(class_1297 focus) {
      return focus.method_30950(PartialTick.now()).method_1031(0.0, 1.45, 0.0).method_1019(this.pan);
   }

   public double[] shown() {
      return this.shown;
   }

   public eH() {
      this.pan = class_243.field_1353;
   }

   public void orbit(double dx, double dy) {
      this.yaw = class_3532.method_15393(this.yaw + (float)dx * 0.5F);
      this.pitch = class_3532.method_15363(this.pitch + (float)dy * 0.5F, -85.0F, 85.0F);
   }

   public boolean isPlaced() {
      return this.placed;
   }

   public void update(class_310 mc, class_1297 focus) {
      if (focus != null) {
         this.ensure(mc, focus);
         class_243 var3 = this.eye(focus);
         if (this.camera != null) {
            this.camera.snap(var3, this.yaw, this.pitch);
         }

         this.shown = new double[]{var3.field_1352, var3.field_1351, var3.field_1350, this.yaw, this.pitch};
      }
   }

   public void release(class_310 mc) {
      if (this.camera != null) {
         this.camera.despawn(mc);
      }

      this.camera = null;
   }

   public void ensure(class_310 mc, class_1297 focus) {
      if (this.camera == null || mc.field_1687 == null || this.camera.method_37908() != mc.field_1687 || mc.method_1560() != this.camera) {
         if (!this.placed && focus != null) {
            this.frontOf(focus);
         }

         class_243 var3 = focus == null ? (mc.field_1724 == null ? class_243.field_1353 : mc.field_1724.method_33571()) : this.eye(focus);
         this.camera = dR.spawn(mc, var3, this.yaw, this.pitch);
      }
   }

   public void zoom(double amount) {
      this.distance = class_3532.method_15363(this.distance * (float)Math.pow(0.88, amount), 0.8F, 24.0F);
   }

   public void slide(double dx, double dy) {
      float var5 = (float)Math.toRadians(this.yaw);
      float var6 = (float)Math.toRadians(this.pitch);
      class_243 var7 = new class_243(-class_3532.method_15362(var5), 0.0, -class_3532.method_15374(var5));
      class_243 var8 = new class_243(
         -class_3532.method_15374(var5) * -class_3532.method_15374(var6),
         class_3532.method_15362(var6),
         class_3532.method_15362(var5) * -class_3532.method_15374(var6)
      );
      double var9 = this.distance * 0.0025;
      this.pan = this.pan.method_1019(var7.method_1021(dx * var9)).method_1019(var8.method_1021(dy * var9));
      if (this.pan.method_1033() > 6.0) {
         this.pan = this.pan.method_1029().method_1021(6.0);
      }
   }

   private class_243 eye(class_1297 focus) {
      class_243 var2 = this.target(focus);
      float var3 = (float)Math.toRadians(this.yaw);
      float var4 = (float)Math.toRadians(this.pitch);
      class_243 var5 = new class_243(
         -class_3532.method_15374(var3) * class_3532.method_15362(var4),
         -class_3532.method_15374(var4),
         class_3532.method_15362(var3) * class_3532.method_15362(var4)
      );
      return var2.method_1020(var5.method_1021(this.distance));
   }
}
