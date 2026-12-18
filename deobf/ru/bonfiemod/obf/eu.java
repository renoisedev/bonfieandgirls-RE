package ru.bonfiemod.obf;

final class eu {
   final float[] torso;
   float shift;
   float rKnee;
   float lKnee;
   final float[] rArm;
   final float[] head;
   float lElbow;
   float spin;
   final float[] lArm;
   float hop;
   float rElbow;
   final float[] lThigh;
   final float[] rThigh = new float[3];

   private eu() {
      this.lThigh = new float[3];
      this.rArm = new float[3];
      this.lArm = new float[3];
      this.torso = new float[3];
      this.head = new float[3];
   }

   void mix(eu o, float w) {
      for (int var3 = 0; var3 < 3; var3++) {
         this.rThigh[var3] = this.rThigh[var3] + (o.rThigh[var3] - this.rThigh[var3]) * w;
         this.lThigh[var3] = this.lThigh[var3] + (o.lThigh[var3] - this.lThigh[var3]) * w;
         this.rArm[var3] = this.rArm[var3] + (o.rArm[var3] - this.rArm[var3]) * w;
         this.lArm[var3] = this.lArm[var3] + (o.lArm[var3] - this.lArm[var3]) * w;
         this.torso[var3] = this.torso[var3] + (o.torso[var3] - this.torso[var3]) * w;
         this.head[var3] = this.head[var3] + (o.head[var3] - this.head[var3]) * w;
      }

      this.rKnee = this.rKnee + (o.rKnee - this.rKnee) * w;
      this.lKnee = this.lKnee + (o.lKnee - this.lKnee) * w;
      this.rElbow = this.rElbow + (o.rElbow - this.rElbow) * w;
      this.lElbow = this.lElbow + (o.lElbow - this.lElbow) * w;
      this.hop = this.hop + (o.hop - this.hop) * w;
      this.shift = this.shift + (o.shift - this.shift) * w;
      this.spin = this.spin + (o.spin - this.spin) * w;
   }
}
