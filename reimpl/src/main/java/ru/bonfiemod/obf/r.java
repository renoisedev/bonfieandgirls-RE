package ru.bonfiemod.obf;

public final class r extends IllegalStateException {
   final int code;

   public r(int code, String message) {
      super(message);
      this.code = code;
   }

   public int code() {
      return this.code;
   }
}
