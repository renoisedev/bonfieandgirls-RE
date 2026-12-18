package ru.bonfiemod.obf;

import java.util.List;
import java.util.Set;
import net.minecraft.class_2960;
import org.joml.Matrix4f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

class qB {
   public final int slot;
   public final String id;
   public final BakedGeoModel model;
   public final float[] pose;
   public final List<GeoBone> bones;
   public final boolean[] hidden;
   public final boolean[] children;
   public final Matrix4f transform;
   public final class_2960 texture;
   public final Set<String> movedPlates;
   public qB(int slot, String id, BakedGeoModel model, float[] pose, List<GeoBone> bones, boolean[] hidden, boolean[] children, Matrix4f transform, class_2960 texture, Set<String> movedPlates) { this.slot = slot; this.id = id; this.model = model; this.pose = pose; this.bones = bones; this.hidden = hidden; this.children = children; this.transform = transform; this.texture = texture; this.movedPlates = movedPlates; }
   public int slot() { return this.slot; }
   public String id() { return this.id; }
   public BakedGeoModel model() { return this.model; }
   public float[] pose() { return this.pose; }
   public List<GeoBone> bones() { return this.bones; }
   public boolean[] hidden() { return this.hidden; }
   public boolean[] children() { return this.children; }
   public Matrix4f transform() { return this.transform; }
   public class_2960 texture() { return this.texture; }
   public Set<String> movedPlates() { return this.movedPlates; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qB)) return false; qB o = (qB) other; return slot == o.slot && java.util.Objects.equals(id, o.id) && java.util.Objects.equals(model, o.model) && java.util.Arrays.equals(pose, o.pose) && java.util.Objects.equals(bones, o.bones) && java.util.Arrays.equals(hidden, o.hidden) && java.util.Arrays.equals(children, o.children) && java.util.Objects.equals(transform, o.transform) && java.util.Objects.equals(texture, o.texture) && java.util.Objects.equals(movedPlates, o.movedPlates); }
   @Override public int hashCode() { return java.util.Objects.hash(slot, id, model, java.util.Arrays.hashCode(pose), bones, java.util.Arrays.hashCode(hidden), java.util.Arrays.hashCode(children), transform, texture, movedPlates); }
   @Override public String toString() { return "qB[" + "slot=" + slot + ", " + "id=" + id + ", " + "model=" + model + ", " + "pose=" + java.util.Arrays.toString(pose) + ", " + "bones=" + bones + ", " + "hidden=" + java.util.Arrays.toString(hidden) + ", " + "children=" + java.util.Arrays.toString(children) + ", " + "transform=" + transform + ", " + "texture=" + texture + ", " + "movedPlates=" + movedPlates + "]"; }

}
