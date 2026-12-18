package ru.bonfiemod.obf;

class eP {
   public final String bone;
   public final sh channel;
   public final float dt;
   public final float[] v;
   public final String ease;
   public eP(String bone, sh channel, float dt, float[] v, String ease) { this.bone = bone; this.channel = channel; this.dt = dt; this.v = v; this.ease = ease; }
   public String bone() { return this.bone; }
   public sh channel() { return this.channel; }
   public float dt() { return this.dt; }
   public float[] v() { return this.v; }
   public String ease() { return this.ease; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eP)) return false; eP o = (eP) other; return java.util.Objects.equals(bone, o.bone) && java.util.Objects.equals(channel, o.channel) && dt == o.dt && java.util.Arrays.equals(v, o.v) && java.util.Objects.equals(ease, o.ease); }
   @Override public int hashCode() { return java.util.Objects.hash(bone, channel, dt, java.util.Arrays.hashCode(v), ease); }
   @Override public String toString() { return "eP[" + "bone=" + bone + ", " + "channel=" + channel + ", " + "dt=" + dt + ", " + "v=" + java.util.Arrays.toString(v) + ", " + "ease=" + ease + "]"; }

}
