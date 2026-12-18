package ru.bonfiemod.obf;

public record fS(String file, boolean builtIn, sl anim) {
   public String title() {
      return this.anim.name.isEmpty() ? this.file : this.anim.name;
   }
}
