package ru.bonfiemod.obf;

import net.minecraft.class_2248;

class JL {
   public final class_2248 log;
   public final class_2248 stripped;
   public final class_2248 leaves;
   public final class_2248 fence;
   public JL(class_2248 log, class_2248 stripped, class_2248 leaves, class_2248 fence) { this.log = log; this.stripped = stripped; this.leaves = leaves; this.fence = fence; }
   public class_2248 log() { return this.log; }
   public class_2248 stripped() { return this.stripped; }
   public class_2248 leaves() { return this.leaves; }
   public class_2248 fence() { return this.fence; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JL)) return false; JL o = (JL) other; return java.util.Objects.equals(log, o.log) && java.util.Objects.equals(stripped, o.stripped) && java.util.Objects.equals(leaves, o.leaves) && java.util.Objects.equals(fence, o.fence); }
   @Override public int hashCode() { return java.util.Objects.hash(log, stripped, leaves, fence); }
   @Override public String toString() { return "JL[" + "log=" + log + ", " + "stripped=" + stripped + ", " + "leaves=" + leaves + ", " + "fence=" + fence + "]"; }

}
