package ru.bonfiemod.obf;

public final class si {
   public float t;
   public int blush;
   public String emotion = "NEUTRAL";
   public boolean talk;

   public si() {
      this.blush = 0;
      this.talk = false;
   }

   public si copy() {
      si var1 = new si();
      var1.t = this.t;
      var1.emotion = this.emotion;
      var1.blush = this.blush;
      var1.talk = this.talk;
      return var1;
   }
}
