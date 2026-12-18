package ru.bonfiemod.obf;
import ru.bonfiemod.obf.G;

public class H {
   public final G type;
   public final String detail;
   public H(G type, String detail) { this.type = type; this.detail = detail; }
   public G type() { return this.type; }
   public String detail() { return this.detail; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof H)) return false; H o = (H) other; return java.util.Objects.equals(type, o.type) && java.util.Objects.equals(detail, o.detail); }
   @Override public int hashCode() { return java.util.Objects.hash(type, detail); }
   @Override public String toString() { return "H[" + "type=" + type + ", " + "detail=" + detail + "]"; }

   public static H of(G type, String detail) {
      return new H(type, detail);
   }

   public String describe() {
        return this.detail == null || this.detail.isBlank() ? this.type.name() : (((String)this.type.name()) + " (" + (this.detail) + ")");
    }

   public static H of(G type) {
      return new H(type, null);
   }
}
