package ru.bonfiemod.obf;

import net.minecraft.class_243;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import software.bernie.geckolib.core.state.BoneSnapshot;

final class fk {
   float[] screen;
   Matrix3f worldToPos;
   double radius;
   Vector3f[] boneAxes = new Vector3f[3];
   BoneSnapshot rest;
   Quaternionf parent;
   Quaternionf local;
   Matrix3f posToWorld;
   float[] values;
   class_243 center;

   private fk() {
   }
}
