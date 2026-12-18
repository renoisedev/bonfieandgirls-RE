package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class ms {
   public final class_1792 item;
   public final String nameRu;
   public final String nameEn;
   public final String ru;
   public final String en;
   public ms(class_1792 item, String nameRu, String nameEn, String ru, String en) { this.item = item; this.nameRu = nameRu; this.nameEn = nameEn; this.ru = ru; this.en = en; }
   public class_1792 item() { return this.item; }
   public String nameRu() { return this.nameRu; }
   public String nameEn() { return this.nameEn; }
   public String ru() { return this.ru; }
   public String en() { return this.en; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ms)) return false; ms o = (ms) other; return java.util.Objects.equals(item, o.item) && java.util.Objects.equals(nameRu, o.nameRu) && java.util.Objects.equals(nameEn, o.nameEn) && java.util.Objects.equals(ru, o.ru) && java.util.Objects.equals(en, o.en); }
   @Override public int hashCode() { return java.util.Objects.hash(item, nameRu, nameEn, ru, en); }
   @Override public String toString() { return "ms[" + "item=" + item + ", " + "nameRu=" + nameRu + ", " + "nameEn=" + nameEn + ", " + "ru=" + ru + ", " + "en=" + en + "]"; }

}
