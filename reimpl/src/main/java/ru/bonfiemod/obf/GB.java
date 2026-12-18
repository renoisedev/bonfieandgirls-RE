package ru.bonfiemod.obf;

public class GB {
   public final int tick;
   public final GD kind;
   public final String name;
   public final float a;
   public final float b;
   public final int dur;
   public GB(int tick, GD kind, String name, float a, float b, int dur) { this.tick = tick; this.kind = kind; this.name = name; this.a = a; this.b = b; this.dur = dur; }
   public int tick() { return this.tick; }
   public GD kind() { return this.kind; }
   public String name() { return this.name; }
   public float a() { return this.a; }
   public float b() { return this.b; }
   public int dur() { return this.dur; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GB)) return false; GB o = (GB) other; return tick == o.tick && java.util.Objects.equals(kind, o.kind) && java.util.Objects.equals(name, o.name) && a == o.a && b == o.b && dur == o.dur; }
   @Override public int hashCode() { return java.util.Objects.hash(tick, kind, name, a, b, dur); }
   @Override public String toString() { return "GB[" + "tick=" + tick + ", " + "kind=" + kind + ", " + "name=" + name + ", " + "a=" + a + ", " + "b=" + b + ", " + "dur=" + dur + "]"; }

}
