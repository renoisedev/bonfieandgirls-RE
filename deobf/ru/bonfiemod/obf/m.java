package ru.bonfiemod.obf;

public record m(byte[] audioWav, byte[] imagePng) {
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
