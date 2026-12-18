package ru.bonfiemod.client.render;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.FH;
import ru.bonfiemod.obf.FJ;
import ru.bonfiemod.obf.FK;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.fI;
import ru.bonfiemod.obf.xY;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

public final class NyxMotionPose implements AutoCloseable {
   static final Map<xY, NyxMotionPose.State> STATES = new WeakHashMap<>();
   final BakedGeoModel model;
   final Map<GeoBone, NyxMotionPose.Rotation> saved = new LinkedHashMap<>();

   NyxMotionPose(BakedGeoModel model) {
      this.model = model;
   }

   public static NyxMotionPose begin(xY girl, BakedGeoModel model, float partialTick) {
      NyxMotionPose var3 = new NyxMotionPose(model);
      if (FD.isNyx(girl)
         && !girl.method_6113()
         && !girl.isPoweredOff()
         && !GirlPortrait.active()
         && !Gn.rigShown(girl)
         && !GW.rigShown(girl)
         && fI.of(girl) == null
         && dl.detail(girl, dk.HAIR_DYNAMICS)) {
         NyxMotionPose.State var4 = STATES.computeIfAbsent(girl, NyxMotionPose.State::new);
         var4.update(girl);
         FH var5 = var4.previous.lerp(var4.dynamics.pose(), class_3532.method_15363(partialTick, 0.0F, 1.0F));
         double var6 = (girl.field_6012 + partialTick) / 20.0;
         boolean var8 = girl.nyxFlight().active();
         double var9 = var8 ? 0.0 : Math.min(1.0, var4.speed / 0.24);
         double var11 = 1.0;
         if (girl.nyxFlightState() == 1) {
            var11 = smooth((girl.nyxFlight().animationElapsed(partialTick) - 24.0) / 8.0);
         } else if (girl.nyxFlightState() == 5) {
            var11 = 1.0 - smooth(girl.nyxFlight().animationElapsed(partialTick) / 4.0);
         }

         boolean var13 = girl.hasRider() ? girl.isRideRunning() : var4.speed > 0.26;
         FK.sample(var6, var8, girl.hasRider(), var13, var9, var11, var5).forEach((name, value) -> var3.offset(name, value[0], value[1], value[2]));
         return var3;
      } else {
         return var3;
      }
   }

   static double smooth(double x) {
      x = Math.max(0.0, Math.min(1.0, x));
      return x * x * (3.0 - 2.0 * x);
   }

   void offset(String name, double x, double y, double z) {
      this.model.getBone(name).ifPresent(bone -> {
         NyxMotionPose.Rotation var8 = this.saved.computeIfAbsent(bone, NyxMotionPose.Rotation::new);
         bone.setRotX(var8.x - (float)Math.toRadians(x));
         bone.setRotY(var8.y - (float)Math.toRadians(y));
         bone.setRotZ(var8.z + (float)Math.toRadians(z));
      });
   }

   @Override
   public void close() {
      this.saved.forEach((bone, value) -> {
         bone.setRotX(value.x);
         bone.setRotY(value.y);
         bone.setRotZ(value.z);
      });
   }

   static class Rotation {
      public final float x;
      public final float y;
      public final float z;
      public Rotation(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float z() { return this.z; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Rotation)) return false; Rotation o = (Rotation) other; return x == o.x && y == o.y && z == o.z; }
      @Override public int hashCode() { return java.util.Objects.hash(x, y, z); }
      @Override public String toString() { return "Rotation[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + "]"; }

      Rotation(GeoBone bone) {
         this(bone.getRotX(), bone.getRotY(), bone.getRotZ());
      }
   }

   static final class State {
      long tick;
      float yaw;
      class_243 position;
      class_243 velocity = class_243.field_1353;
      double speed;
      FJ dynamics = new FJ();
      FH previous = this.dynamics.pose();

      State(xY girl) {
         this.tick = girl.method_37908().method_8510();
         this.yaw = girl.field_6283;
         this.position = girl.method_19538();
      }

      void update(xY girl) {
         long var2 = girl.method_37908().method_8510();
         if (var2 != this.tick) {
            long var4 = var2 - this.tick;
            class_243 var6 = girl.method_19538().method_1020(this.position);
            if (var4 > 0L && var4 <= 5L && !(var6.method_1027() > 16.0)) {
               class_243 var7 = var6.method_1021(1.0 / var4);
               class_243 var8 = var7.method_1020(this.velocity).method_1021(1.0 / var4);
               double var9 = Math.toRadians(girl.field_6283);
               double var11 = var8.field_1352 * Math.cos(var9) + var8.field_1350 * Math.sin(var9);
               double var13 = -var8.field_1352 * Math.sin(var9) + var8.field_1350 * Math.cos(var9);
               this.previous = this.dynamics.pose();
               this.dynamics.advance(class_3532.method_15393(girl.field_6283 - this.yaw) / (float)var4, var11, var13, var8.field_1351, var4);
               this.speed = var7.method_37267();
               this.velocity = var7;
            } else {
               this.dynamics = new FJ();
               this.previous = this.dynamics.pose();
               this.velocity = class_243.field_1353;
               this.speed = 0.0;
            }

            this.tick = var2;
            this.yaw = girl.field_6283;
            this.position = girl.method_19538();
         }
      }
   }
}
