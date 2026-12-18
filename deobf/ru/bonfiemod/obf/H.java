package ru.bonfiemod.obf;

public record H(G type, String detail) {
   public static H of(G type, String detail) {
      return new H(typex, detailx);
   }

   public String describe() {
      return this.detail != null && !this.detail.isBlank() ? this.type.name() + this.detail : this.type.name();
   }

   public static H of(G type) {
      return new H(typex, null);
   }
}
