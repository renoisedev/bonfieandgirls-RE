package ru.bonfiemod.obf;

public final class qc {
   public boolean delivered;
   public boolean sound;
   public long atMillis;
   public String text = "";

   public qc(String text, long atMillis, boolean sound) {
      this.text = text;
      this.atMillis = atMillis;
      this.sound = sound;
   }

   public qc() {
   }
}
