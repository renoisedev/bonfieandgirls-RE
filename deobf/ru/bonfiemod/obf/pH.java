package ru.bonfiemod.obf;

import org.joml.Vector3f;

record pH(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
   float span() {
      return Math.max(this.maxX - this.minX, this.maxY - this.minY);
   }

   Vector3f center() {
      return new Vector3f((this.minX + this.maxX) * 0.5F, (this.minY + this.maxY) * 0.5F, (this.minZ + this.maxZ) * 0.5F);
   }
}
