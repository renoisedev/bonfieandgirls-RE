package ru.bonfiemod.obf;

public class m {
   public final byte[] audioWav;
   public final byte[] imagePng;
   public m(byte[] audioWav, byte[] imagePng) { this.audioWav = audioWav; this.imagePng = imagePng; }
   public byte[] audioWav() { return this.audioWav; }
   public byte[] imagePng() { return this.imagePng; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof m)) return false; m o = (m) other; return java.util.Arrays.equals(audioWav, o.audioWav) && java.util.Arrays.equals(imagePng, o.imagePng); }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(audioWav), java.util.Arrays.hashCode(imagePng)); }
   @Override public String toString() { return "m[" + "audioWav=" + java.util.Arrays.toString(audioWav) + ", " + "imagePng=" + java.util.Arrays.toString(imagePng) + "]"; }

   public static final m NONE = new m(null, null);

   public static m audio(byte[] wav) {
      return new m(wav, null);
   }

   public boolean hasAudio() {
      return this.audioWav != null && this.audioWav.length > 0;
   }

   public m withImage(byte[] png) {
      return new m(this.audioWav, png);
   }

   public boolean hasImage() {
      return this.imagePng != null && this.imagePng.length > 0;
   }
}
