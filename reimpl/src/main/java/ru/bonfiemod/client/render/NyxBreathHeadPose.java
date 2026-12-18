package ru.bonfiemod.client.render;

import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.xY;
import software.bernie.geckolib.cache.object.GeoBone;

public final class NyxBreathHeadPose implements AutoCloseable {
   final GeoBone head;
   final float x;
   final float y;
   final float z;
   final float px;
   final float py;
   final float pz;

   public NyxBreathHeadPose(xY girl, GeoBone head, float partialTick) {
      this(head, modelDirection(girl, partialTick));
   }

   static Vector3f modelDirection(xY girl, float partialTick) {
      class_243 var2 = girl.nyxBreathAim();
      float var3 = class_3532.method_17821(partialTick, girl.field_6220, girl.field_6283);
      return new Vector3f((float)var2.field_1352, (float)var2.field_1351, (float)var2.field_1350).rotateY((float)Math.toRadians(var3) - (float) Math.PI);
   }

   public static NyxBreathHeadPose aim(GeoBone head, Vector3f modelDirection) {
      return new NyxBreathHeadPose(head, modelDirection);
   }

   NyxBreathHeadPose(GeoBone head, Vector3f modelDirection) {
      this.head = head;
      this.x = head.getRotX();
      this.y = head.getRotY();
      this.z = head.getRotZ();
      this.px = head.getPosX();
      this.py = head.getPosY();
      this.pz = head.getPosZ();
      if (!(modelDirection.lengthSquared() < 0.01F)) {
         Vector3f var3 = new Vector3f(modelDirection).normalize();
         Matrix3f var4 = new Matrix3f().rotationY((float)Math.atan2(-var3.x, -var3.z)).rotateX((float)Math.asin(class_3532.method_15363(var3.y, -1.0F, 1.0F)));
         Vector3f var5 = rotation(head.getParent()).invert().mul(var4).getEulerAnglesZYX(new Vector3f());
         head.setRotX(var5.x);
         head.setRotY(var5.y);
         head.setRotZ(var5.z);
         head.setPosX(0.0F);
         head.setPosY(0.0F);
         head.setPosZ(0.0F);
      }
   }

   static Matrix3f rotation(GeoBone bone) {
      return bone == null ? new Matrix3f() : rotation(bone.getParent()).rotateZ(bone.getRotZ()).rotateY(bone.getRotY()).rotateX(bone.getRotX());
   }

   @Override
   public void close() {
      this.head.setRotX(this.x);
      this.head.setRotY(this.y);
      this.head.setRotZ(this.z);
      this.head.setPosX(this.px);
      this.head.setPosY(this.py);
      this.head.setPosZ(this.pz);
   }
}
