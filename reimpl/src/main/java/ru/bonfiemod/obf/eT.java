package ru.bonfiemod.obf;

public class eT {
   public final String bone;
   public final sh channel;
   public final float t;
   public eT(String bone, sh channel, float t) { this.bone = bone; this.channel = channel; this.t = t; }
   public String bone() { return this.bone; }
   public sh channel() { return this.channel; }
   public float t() { return this.t; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eT)) return false; eT o = (eT) other; return java.util.Objects.equals(bone, o.bone) && java.util.Objects.equals(channel, o.channel) && t == o.t; }
   @Override public int hashCode() { return java.util.Objects.hash(bone, channel, t); }
   @Override public String toString() { return "eT[" + "bone=" + bone + ", " + "channel=" + channel + ", " + "t=" + t + "]"; }

   public boolean isFace() {
      return "#face".equals(this.bone);
   }
}
