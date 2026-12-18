package ru.bonfiemod.obf;

class sv {
   public final int uploadId;
   public final byte[] wire;
   public final sl anim;
   public sv(int uploadId, byte[] wire, sl anim) { this.uploadId = uploadId; this.wire = wire; this.anim = anim; }
   public int uploadId() { return this.uploadId; }
   public byte[] wire() { return this.wire; }
   public sl anim() { return this.anim; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof sv)) return false; sv o = (sv) other; return uploadId == o.uploadId && java.util.Arrays.equals(wire, o.wire) && java.util.Objects.equals(anim, o.anim); }
   @Override public int hashCode() { return java.util.Objects.hash(uploadId, java.util.Arrays.hashCode(wire), anim); }
   @Override public String toString() { return "sv[" + "uploadId=" + uploadId + ", " + "wire=" + java.util.Arrays.toString(wire) + ", " + "anim=" + anim + "]"; }

}
