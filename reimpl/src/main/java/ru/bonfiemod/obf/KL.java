package ru.bonfiemod.obf;

import java.util.List;
import java.util.UUID;
import net.minecraft.class_2561;

class KL {
   public final int kind;
   public final UUID id;
   public final class_2561 girl;
   public final class_2561 phrase;
   public final class_2561 goal;
   public final int state;
   public final int left;
   public final boolean near;
   public final List<KV> conditions;
   public KL(int kind, UUID id, class_2561 girl, class_2561 phrase, class_2561 goal, int state, int left, boolean near, List<KV> conditions) { this.kind = kind; this.id = id; this.girl = girl; this.phrase = phrase; this.goal = goal; this.state = state; this.left = left; this.near = near; this.conditions = conditions; }
   public int kind() { return this.kind; }
   public UUID id() { return this.id; }
   public class_2561 girl() { return this.girl; }
   public class_2561 phrase() { return this.phrase; }
   public class_2561 goal() { return this.goal; }
   public int state() { return this.state; }
   public int left() { return this.left; }
   public boolean near() { return this.near; }
   public List<KV> conditions() { return this.conditions; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof KL)) return false; KL o = (KL) other; return kind == o.kind && java.util.Objects.equals(id, o.id) && java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(phrase, o.phrase) && java.util.Objects.equals(goal, o.goal) && state == o.state && left == o.left && near == o.near && java.util.Objects.equals(conditions, o.conditions); }
   @Override public int hashCode() { return java.util.Objects.hash(kind, id, girl, phrase, goal, state, left, near, conditions); }
   @Override public String toString() { return "KL[" + "kind=" + kind + ", " + "id=" + id + ", " + "girl=" + girl + ", " + "phrase=" + phrase + ", " + "goal=" + goal + ", " + "state=" + state + ", " + "left=" + left + ", " + "near=" + near + ", " + "conditions=" + conditions + "]"; }

}
