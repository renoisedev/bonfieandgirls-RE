package ru.bonfiemod.obf;

public class El {
   public final String fileName;
   public final String reasonKey;
   public El(String fileName, String reasonKey) { this.fileName = fileName; this.reasonKey = reasonKey; }
   public String fileName() { return this.fileName; }
   public String reasonKey() { return this.reasonKey; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof El)) return false; El o = (El) other; return java.util.Objects.equals(fileName, o.fileName) && java.util.Objects.equals(reasonKey, o.reasonKey); }
   @Override public int hashCode() { return java.util.Objects.hash(fileName, reasonKey); }
   @Override public String toString() { return "El[" + "fileName=" + fileName + ", " + "reasonKey=" + reasonKey + "]"; }

}
