package ru.bonfiemod.obf;

import org.joml.Matrix4d;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

final class nl {
   final GeoBone bone;
   final double[] angle;
   final Vector3d scale;
   final Matrix4d world;
   final Vector3d position;
   final double[] rest = new double[3];
   int revision;
   final Vector3d pivot;
   nl parent;

   nl(GeoBone bone) {
      this.angle = new double[3];
      this.position = new Vector3d();
      this.scale = new Vector3d(1.0);
      this.world = new Matrix4d();
      this.revision = -1;
      this.bone = bonex;
      this.pivot = new Vector3d(-bonex.getPivotX(), bonex.getPivotY(), bonex.getPivotZ());
      BoneSnapshot var2 = bonex.getInitialSnapshot();
      this.rest[0] = var2.getRotX();
      this.rest[1] = var2.getRotY();
      this.rest[2] = var2.getRotZ();
   }

   void read() {
      this.angle[0] = this.bone.getRotX();
      this.angle[1] = this.bone.getRotY();
      this.angle[2] = this.bone.getRotZ();
      this.position.set(this.bone.getPosX(), this.bone.getPosY(), this.bone.getPosZ());
      this.scale.set(this.bone.getScaleX(), this.bone.getScaleY(), this.bone.getScaleZ());
   }

   void write() {
      this.bone.setRotX((float)this.angle[0]);
      this.bone.setRotY((float)this.angle[1]);
      this.bone.setRotZ((float)this.angle[2]);
      this.bone.setPosX((float)this.position.x);
      this.bone.setPosY((float)this.position.y);
      this.bone.setPosZ((float)this.position.z);
      this.bone.setScaleX((float)this.scale.x);
      this.bone.setScaleY((float)this.scale.y);
      this.bone.setScaleZ((float)this.scale.z);
   }

   void copy(nl source) {
      BoneSnapshot var2 = this.bone.getInitialSnapshot();

      for (int var3 = 0; var3 < 3; var3++) {
         this.angle[var3] = source == null ? this.rest[var3] : source.angle[var3] - source.rest[var3] + this.rest[var3];
      }

      if (source == null) {
         this.position.set(var2.getOffsetX(), var2.getOffsetY(), var2.getOffsetZ());
         this.scale.set(var2.getScaleX(), var2.getScaleY(), var2.getScaleZ());
      } else {
         this.position.set(source.position);
         this.scale.set(source.scale);
      }
   }

   Matrix4d matrix(int current) {
      if (this.revision == current) {
         return this.world;
      } else {
         if (this.parent == null) {
            this.world.identity().translate(this.pivot).translate(this.position);
         } else {
            this.world
               .set(this.parent.matrix(current))
               .translate(
                  this.pivot.x - this.parent.pivot.x + this.position.x,
                  this.pivot.y - this.parent.pivot.y + this.position.y,
                  this.pivot.z - this.parent.pivot.z + this.position.z
               );
         }

         this.world.rotateZ(-this.angle[2]).rotateY(-this.angle[1]).rotateX(this.angle[0]).scale(this.scale);
         this.revision = current;
         return this.world;
      }
   }
}
