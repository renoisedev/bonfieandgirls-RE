package ru.bonfiemod.obf;

import net.minecraft.class_2248;

class JY {
   public final class_2248 pedestal;
   public final class_2248 legs;
   public final class_2248 torso;
   public final class_2248 arms;
   public final class_2248 head;
   public JY(class_2248 pedestal, class_2248 legs, class_2248 torso, class_2248 arms, class_2248 head) { this.pedestal = pedestal; this.legs = legs; this.torso = torso; this.arms = arms; this.head = head; }
   public class_2248 pedestal() { return this.pedestal; }
   public class_2248 legs() { return this.legs; }
   public class_2248 torso() { return this.torso; }
   public class_2248 arms() { return this.arms; }
   public class_2248 head() { return this.head; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JY)) return false; JY o = (JY) other; return java.util.Objects.equals(pedestal, o.pedestal) && java.util.Objects.equals(legs, o.legs) && java.util.Objects.equals(torso, o.torso) && java.util.Objects.equals(arms, o.arms) && java.util.Objects.equals(head, o.head); }
   @Override public int hashCode() { return java.util.Objects.hash(pedestal, legs, torso, arms, head); }
   @Override public String toString() { return "JY[" + "pedestal=" + pedestal + ", " + "legs=" + legs + ", " + "torso=" + torso + ", " + "arms=" + arms + ", " + "head=" + head + "]"; }

}
