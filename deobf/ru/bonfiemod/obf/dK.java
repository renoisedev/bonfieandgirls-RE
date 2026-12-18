package ru.bonfiemod.obf;

import net.minecraft.class_3532;

final class dK {
   float targetX;
   float squeezeTarget;
   final boolean limb;
   float velocityX;
   float targetY;
   float squeeze;
   boolean held;
   float y;
   float x;
   float velocityY;
   boolean pinned;

   void impulse(float x, float y) {
      this.velocityX = class_3532.method_15363(this.velocityX + xx, -4.0F, 4.0F);
      this.velocityY = class_3532.method_15363(this.velocityY + yx, -3.5F, 3.5F);
   }

   void step(float dt) {
      float var2 = this.limb ? 20.0F : 42.0F;
      float var3 = this.limb ? 9.0F : 13.0F;
      this.velocityX = this.velocityX + ((this.targetX - this.x) * var2 - this.velocityX * var3) * dt;
      this.velocityY = this.velocityY + ((this.targetY - this.y) * var2 - this.velocityY * var3) * dt;
      this.x = this.x + this.velocityX * dt;
      this.y = this.y + this.velocityY * dt;
      float var4 = this.squeezeTarget > this.squeeze ? 14.0F : 7.0F;
      this.squeeze = this.squeeze + class_3532.method_15363(this.squeezeTarget - this.squeeze, -var4 * dt, var4 * dt);
   }

   boolean settled() {
      return !this.held
         && !this.pinned
         && this.squeezeTarget == 0.0F
         && this.squeeze < 0.002F
         && Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.velocityX) + Math.abs(this.velocityY) < 0.002F;
   }

   dK(boolean limb) {
      this.limb = limbx;
   }
}
