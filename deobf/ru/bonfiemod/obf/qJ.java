package ru.bonfiemod.obf;

import software.bernie.geckolib.cache.object.GeoBone;

record qJ(float x, float y, float z) {
   static qJ capture(GeoBone bone) {
      return new qJ(bone.getRotX(), bone.getRotY(), bone.getRotZ());
   }
}
