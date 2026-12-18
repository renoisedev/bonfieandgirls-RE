package ru.bonfiemod.obf;

public final class qa {
   public String data = "0".repeat(160);
   public int number;
   public long id;
   public long modifiedAt;

   public qa() {
   }

   public qa(long id, int number, String data, long modifiedAt) {
      this.id = idx;
      this.number = numberx;
      this.data = datax;
      this.modifiedAt = modifiedAtx;
      this.repair();
   }

   private void repair() {
      if (this.data == null || this.data.length() != 160) {
         this.data = "0".repeat(160);
      }

      if (this.id <= 0L) {
         this.id = 1L;
      }

      if (this.number <= 0) {
         this.number = 1;
      }

      if (this.modifiedAt <= 0L) {
         this.modifiedAt = System.currentTimeMillis();
      }
   }
}
