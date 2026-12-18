package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public final class sf {
   public List<sj> rotation = new ArrayList<>();
   public List<sj> position = new ArrayList<>();
   public List<sj> scale = new ArrayList<>();

   public boolean isEmpty() {
      return this.rotation.isEmpty() && this.position.isEmpty() && this.scale.isEmpty();
   }

   public List<sj> channel(sh c) {
      return switch (c) {
         case ROTATION -> this.rotation;
         case POSITION -> this.position;
         case SCALE -> this.scale;
      };
   }
}
