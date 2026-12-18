package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7924;

public final class AD {
   private class_2338 pos;
   private int radiusIndex;
   public static final double MAX_TRAVEL = 1000.0;
   private class_5321<class_1937> world;
   private final int[] radiusChoices;
   private final String nbtPrefix;

   public void clear() {
      this.pos = null;
      this.world = null;
   }

   public int getRadius() {
      return this.radiusChoices[Math.floorMod(this.radiusIndex, this.radiusChoices.length)];
   }

   public void setRadiusIndex(int index) {
      this.radiusIndex = Math.floorMod(index, this.radiusChoices.length);
   }

   public int getRadiusIndex() {
      return this.radiusIndex;
   }

   public boolean isInWorld(class_5321<class_1937> current) {
      return this.pos != null && (this.world == null || this.world.equals(current));
   }

   public int[] getRadiusChoices() {
      return this.radiusChoices;
   }

   public void writeNbt(class_2487 nbt) {
      if (this.pos != null) {
         nbt.method_10569(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","X">(this.nbtPrefix), this.pos.method_10263());
         nbt.method_10569(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Y">(this.nbtPrefix), this.pos.method_10264());
         nbt.method_10569(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Z">(this.nbtPrefix), this.pos.method_10260());
         nbt.method_10569(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Radius">(this.nbtPrefix), this.radiusIndex);
         if (this.world != null) {
            nbt.method_10582(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","World">(this.nbtPrefix),
               this.world.method_29177().toString()
            );
         }
      }
   }

   public boolean isSet() {
      return this.pos != null;
   }

   public boolean isReachableFrom(class_2338 from, class_5321<class_1937> current) {
      return this.isInWorld(current) && Math.sqrt(this.pos.method_10262(from)) <= 1000.0;
   }

   public void set(class_2338 pos, class_5321<class_1937> world) {
      this.pos = posx == null ? null : posx.method_10062();
      this.world = worldx;
   }

   public class_2338 getPos() {
      return this.pos;
   }

   public AD(String nbtPrefix, int[] radiusChoices) {
      this.nbtPrefix = nbtPrefixx;
      this.radiusChoices = radiusChoicesx;
   }

   public void readNbt(class_2487 nbt) {
      if (!nbt.method_10545(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","X">(this.nbtPrefix))) {
         this.clear();
      } else {
         this.pos = new class_2338(
            nbt.method_10550(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","X">(this.nbtPrefix)),
            nbt.method_10550(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Y">(this.nbtPrefix)),
            nbt.method_10550(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Z">(this.nbtPrefix))
         );
         this.radiusIndex = nbt.method_10550(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Radius">(this.nbtPrefix));
         this.world = nbt.method_10545(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","World">(this.nbtPrefix))
            ? class_5321.method_29179(
               class_7924.field_41223,
               new class_2960(nbt.method_10558(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","World">(this.nbtPrefix)))
            )
            : null;
      }
   }
}
