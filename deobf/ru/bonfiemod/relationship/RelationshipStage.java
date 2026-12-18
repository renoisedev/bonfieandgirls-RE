package ru.bonfiemod.relationship;

import net.minecraft.class_2561;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.obf.GirlEntity;

public enum RelationshipStage {
   STRANGER("stranger", 0.0F),
   PARTNER("partner", 20.0F),
   FRIEND("friend", 40.0F),
   CLOSE("close", 60.0F),
   DEAREST("dearest", 80.0F);

   private final String id;
   private final float floor;

   private RelationshipStage(String var3, float var4) {
      this.id = var3;
      this.floor = var4;
   }

   public String getId() {
      return this.id;
   }

   public float getFloor() {
      return this.floor;
   }

   public String getNameKey() {
      return "bonfie.stage." + this.id;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.getNameKey());
   }

   public String reachedKey(String girl) {
      return "bonfie.stage_up." + this.id + "." + girl;
   }

   public boolean isUnlocked(GirlEntity girl, float affection) {
      if (affection < this.floor) {
         return false;
      } else {
         return switch (this) {
            case STRANGER, PARTNER -> true;
            case FRIEND -> girl.getFacts().known() >= 1;
            case CLOSE -> girl.getMemory().count(MemoryKind.WISH) >= 1 && sharedDanger(girl);
            case DEAREST -> girl.getFacts().known() >= 5 && girl.getMemory().count(MemoryKind.WISH) >= 2 && girl.getMemory().distinctKinds() >= 6;
         };
      }
   }

   private static boolean sharedDanger(GirlEntity girl) {
      return girl.getMemory().remembers(MemoryKind.RESCUE)
         || girl.getMemory().remembers(MemoryKind.BOSS)
         || girl.getMemory().remembers(MemoryKind.CLOSE_CALL)
         || girl.getMemory().remembers(MemoryKind.RAID);
   }

   public static RelationshipStage current(GirlEntity girl, float affection) {
      RelationshipStage var2 = STRANGER;

      for (RelationshipStage var6 : values()) {
         if (var6.isUnlocked(girl, affection)) {
            var2 = var6;
         }
      }

      return var2;
   }

   public static RelationshipStage byId(String id) {
      for (RelationshipStage var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return STRANGER;
   }
}
