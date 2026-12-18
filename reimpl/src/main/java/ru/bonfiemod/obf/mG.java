package ru.bonfiemod.obf;

import net.minecraft.class_1799;

class mG {
   public final String recipe;
   public final String item;
   public final class_1799 result;
   public mG(String recipe, String item, class_1799 result) { this.recipe = recipe; this.item = item; this.result = result; }
   public String recipe() { return this.recipe; }
   public String item() { return this.item; }
   public class_1799 result() { return this.result; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mG)) return false; mG o = (mG) other; return java.util.Objects.equals(recipe, o.recipe) && java.util.Objects.equals(item, o.item) && java.util.Objects.equals(result, o.result); }
   @Override public int hashCode() { return java.util.Objects.hash(recipe, item, result); }
   @Override public String toString() { return "mG[" + "recipe=" + recipe + ", " + "item=" + item + ", " + "result=" + result + "]"; }

}
