package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import ru.bonfiemod.novel.NovelPose;

class iE {
   public final String key;
   public final NovelPose pose;
   public final class_1792 icon;
   public iE(String key, NovelPose pose, class_1792 icon) { this.key = key; this.pose = pose; this.icon = icon; }
   public String key() { return this.key; }
   public NovelPose pose() { return this.pose; }
   public class_1792 icon() { return this.icon; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof iE)) return false; iE o = (iE) other; return java.util.Objects.equals(key, o.key) && java.util.Objects.equals(pose, o.pose) && java.util.Objects.equals(icon, o.icon); }
   @Override public int hashCode() { return java.util.Objects.hash(key, pose, icon); }
   @Override public String toString() { return "iE[" + "key=" + key + ", " + "pose=" + pose + ", " + "icon=" + icon + "]"; }

}
