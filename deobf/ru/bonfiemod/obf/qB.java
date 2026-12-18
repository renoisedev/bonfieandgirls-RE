package ru.bonfiemod.obf;

import java.util.List;
import java.util.Set;
import net.minecraft.class_2960;
import org.joml.Matrix4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

record qB(
   int slot,
   String id,
   BakedGeoModel model,
   float[] pose,
   List<GeoBone> bones,
   boolean[] hidden,
   boolean[] children,
   Matrix4f transform,
   class_2960 texture,
   Set<String> movedPlates
) {
}
