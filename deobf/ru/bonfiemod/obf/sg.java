package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public final class sg {
   public List<sj> rotation;
   public List<sj> position = new ArrayList<>();

   public sg() {
      this.rotation = new ArrayList<>();
   }

   public boolean isEmpty() {
      return this.position.isEmpty() && this.rotation.isEmpty();
   }
}
