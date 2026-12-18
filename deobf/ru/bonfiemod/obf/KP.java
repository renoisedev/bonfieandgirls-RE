package ru.bonfiemod.obf;

import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_5321;

public record KP(String id, KN kind, class_1792 item, class_5321<class_1959> biome, class_5321<class_1937> dimension, class_1299<?> boss, KO target) {
   public static final int HIGH_Y = 200;
   public static final int DEEP_Y = -40;

   public String askKey(String girl) {
      return this.id + girl;
   }

   public String doneKey(String girl) {
      return this.id + girl;
   }

   public static KP visitBiome(String id, class_5321<class_1959> biome) {
      return new KP(idx, KN.VISIT, null, biomex, null, null, KO.BIOME);
   }

   public static KP deed(String id, KO target) {
      return new KP(idx, KN.DEED, null, null, null, null, targetx);
   }

   public boolean isAvailable(GirlEntity girl) {
      return this.target != KO.FURNISH || girl.getHomePos().isPresent();
   }

   public static KP visitVillage(String id) {
      return new KP(idx, KN.VISIT, null, null, null, null, KO.VILLAGE);
   }

   public static KP situation(String id, KO target) {
      return new KP(idx, KN.VISIT, null, null, null, null, targetx);
   }

   public static KP defeat(String id, class_1299<?> boss) {
      return new KP(idx, KN.DEED, null, null, null, bossx, KO.BOSS);
   }

   public static KP visitDimension(String id, class_5321<class_1937> dimension) {
      return new KP(idx, KN.VISIT, null, null, dimensionx, null, KO.DIMENSION);
   }

   public static KP bring(String id, class_1792 item) {
      return new KP(idx, KN.BRING, itemx, null, null, null, KO.NONE);
   }
}
