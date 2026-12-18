package ru.bonfiemod.entity.interaction;

public enum DirectTouchPart {
   HAIR("bonfie.touch.part.hair", DirectTouchPart.Zone.FACE),
   HEAD("bonfie.touch.part.head", DirectTouchPart.Zone.FACE),
   LEFT_CHEEK("bonfie.touch.part.left_cheek", DirectTouchPart.Zone.FACE),
   RIGHT_CHEEK("bonfie.touch.part.right_cheek", DirectTouchPart.Zone.FACE),
   LEFT_EAR("bonfie.touch.part.left_ear", DirectTouchPart.Zone.FACE),
   RIGHT_EAR("bonfie.touch.part.right_ear", DirectTouchPart.Zone.FACE),
   NECK("bonfie.touch.part.neck", DirectTouchPart.Zone.BODY),
   LEFT_SHOULDER("bonfie.touch.part.left_shoulder", DirectTouchPart.Zone.ARM),
   RIGHT_SHOULDER("bonfie.touch.part.right_shoulder", DirectTouchPart.Zone.ARM),
   CHEST("bonfie.touch.part.chest", DirectTouchPart.Zone.CHEST),
   TORSO("bonfie.touch.part.torso", DirectTouchPart.Zone.BODY),
   WAIST("bonfie.touch.part.waist", DirectTouchPart.Zone.BODY),
   LEFT_UPPER_ARM("bonfie.touch.part.left_upper_arm", DirectTouchPart.Zone.ARM),
   RIGHT_UPPER_ARM("bonfie.touch.part.right_upper_arm", DirectTouchPart.Zone.ARM),
   LEFT_FOREARM("bonfie.touch.part.left_forearm", DirectTouchPart.Zone.ARM),
   RIGHT_FOREARM("bonfie.touch.part.right_forearm", DirectTouchPart.Zone.ARM),
   LEFT_HAND("bonfie.touch.part.left_hand", DirectTouchPart.Zone.HAND),
   RIGHT_HAND("bonfie.touch.part.right_hand", DirectTouchPart.Zone.HAND),
   LEFT_FINGERS("bonfie.touch.part.left_fingers", DirectTouchPart.Zone.HAND),
   RIGHT_FINGERS("bonfie.touch.part.right_fingers", DirectTouchPart.Zone.HAND),
   LEFT_THIGH("bonfie.touch.part.left_thigh", DirectTouchPart.Zone.LEG),
   RIGHT_THIGH("bonfie.touch.part.right_thigh", DirectTouchPart.Zone.LEG),
   LEFT_SHIN("bonfie.touch.part.left_shin", DirectTouchPart.Zone.LEG),
   RIGHT_SHIN("bonfie.touch.part.right_shin", DirectTouchPart.Zone.LEG),
   FACE("bonfie.touch.part.face", DirectTouchPart.Zone.FACE),
   LEFT_EYE("bonfie.touch.part.left_eye", DirectTouchPart.Zone.FACE),
   RIGHT_EYE("bonfie.touch.part.right_eye", DirectTouchPart.Zone.FACE),
   LEFT_THUMB("bonfie.touch.part.left_thumb", DirectTouchPart.Zone.HAND),
   LEFT_INDEX_FINGER("bonfie.touch.part.left_index_finger", DirectTouchPart.Zone.HAND),
   LEFT_MIDDLE_FINGER("bonfie.touch.part.left_middle_finger", DirectTouchPart.Zone.HAND),
   LEFT_LITTLE_FINGER("bonfie.touch.part.left_little_finger", DirectTouchPart.Zone.HAND),
   RIGHT_THUMB("bonfie.touch.part.right_thumb", DirectTouchPart.Zone.HAND),
   RIGHT_INDEX_FINGER("bonfie.touch.part.right_index_finger", DirectTouchPart.Zone.HAND),
   RIGHT_MIDDLE_FINGER("bonfie.touch.part.right_middle_finger", DirectTouchPart.Zone.HAND),
   RIGHT_LITTLE_FINGER("bonfie.touch.part.right_little_finger", DirectTouchPart.Zone.HAND),
   NAPE("bonfie.touch.part.nape", DirectTouchPart.Zone.FACE),
   UPPER_BACK("bonfie.touch.part.upper_back", DirectTouchPart.Zone.BODY),
   LEFT_SHOULDER_BLADE("bonfie.touch.part.left_shoulder_blade", DirectTouchPart.Zone.BODY),
   RIGHT_SHOULDER_BLADE("bonfie.touch.part.right_shoulder_blade", DirectTouchPart.Zone.BODY),
   BACK("bonfie.touch.part.back", DirectTouchPart.Zone.BODY),
   LEFT_BUTTOCK("bonfie.touch.part.left_buttock", DirectTouchPart.Zone.HIPS),
   RIGHT_BUTTOCK("bonfie.touch.part.right_buttock", DirectTouchPart.Zone.HIPS),
   TAIL("bonfie.touch.part.tail", DirectTouchPart.Zone.HIPS),
   BRAID("bonfie.touch.part.braid", DirectTouchPart.Zone.FACE),
   PONYTAIL("bonfie.touch.part.ponytail", DirectTouchPart.Zone.FACE),
   LEFT_HEEL("bonfie.touch.part.left_heel", DirectTouchPart.Zone.FOOT),
   RIGHT_HEEL("bonfie.touch.part.right_heel", DirectTouchPart.Zone.FOOT),
   LEFT_SOLE("bonfie.touch.part.left_sole", DirectTouchPart.Zone.FOOT),
   RIGHT_SOLE("bonfie.touch.part.right_sole", DirectTouchPart.Zone.FOOT),
   LEFT_BIG_TOE("bonfie.touch.part.left_big_toe", DirectTouchPart.Zone.FOOT),
   LEFT_SECOND_TOE("bonfie.touch.part.left_second_toe", DirectTouchPart.Zone.FOOT),
   LEFT_THIRD_TOE("bonfie.touch.part.left_third_toe", DirectTouchPart.Zone.FOOT),
   LEFT_LITTLE_TOE("bonfie.touch.part.left_little_toe", DirectTouchPart.Zone.FOOT),
   RIGHT_BIG_TOE("bonfie.touch.part.right_big_toe", DirectTouchPart.Zone.FOOT),
   RIGHT_SECOND_TOE("bonfie.touch.part.right_second_toe", DirectTouchPart.Zone.FOOT),
   RIGHT_THIRD_TOE("bonfie.touch.part.right_third_toe", DirectTouchPart.Zone.FOOT),
   RIGHT_LITTLE_TOE("bonfie.touch.part.right_little_toe", DirectTouchPart.Zone.FOOT);

   private static final DirectTouchPart[] VALUES = values();
   private final String translationKey;
   private final DirectTouchPart.Zone zone;
   public static final String[] KISS_GROUPS = new String[]{"face", "ear", "hair", "neck", "arm", "hand", "chest", "body", "hips", "leg", "foot", "toes"};

   private DirectTouchPart(String var3, DirectTouchPart.Zone var4) {
      this.translationKey = var3;
      this.zone = var4;
   }

   public String translationKey() {
      return this.translationKey;
   }

   public String dativeTranslationKey() {
      return this.translationKey + ".dative";
   }

   public DirectTouchPart.Zone zone() {
      return this.zone;
   }

   public String playerGestureClip() {
      return switch (this) {
         case HAIR, HEAD, LEFT_CHEEK, RIGHT_CHEEK, LEFT_EAR, RIGHT_EAR, FACE, LEFT_EYE, RIGHT_EYE, NAPE -> "direct_touch_high";
         case NECK, LEFT_SHOULDER, RIGHT_SHOULDER, CHEST, UPPER_BACK, LEFT_SHOULDER_BLADE, RIGHT_SHOULDER_BLADE -> "direct_touch_upper";
         case TORSO, WAIST, LEFT_UPPER_ARM, RIGHT_UPPER_ARM, LEFT_FOREARM, RIGHT_FOREARM, BACK -> "direct_touch_middle";
         case LEFT_HAND, RIGHT_HAND, LEFT_FINGERS, RIGHT_FINGERS, LEFT_THUMB, LEFT_INDEX_FINGER, LEFT_MIDDLE_FINGER, LEFT_LITTLE_FINGER, RIGHT_THUMB, RIGHT_INDEX_FINGER, RIGHT_MIDDLE_FINGER, RIGHT_LITTLE_FINGER, LEFT_THIGH, RIGHT_THIGH, LEFT_SHIN, RIGHT_SHIN, LEFT_BUTTOCK, RIGHT_BUTTOCK, TAIL -> "direct_touch_low";
         case BRAID, PONYTAIL -> "direct_touch_high";
         case LEFT_HEEL, RIGHT_HEEL, LEFT_SOLE, RIGHT_SOLE, LEFT_BIG_TOE, LEFT_SECOND_TOE, LEFT_THIRD_TOE, LEFT_LITTLE_TOE, RIGHT_BIG_TOE, RIGHT_SECOND_TOE, RIGHT_THIRD_TOE, RIGHT_LITTLE_TOE -> "direct_touch_low";
      };
   }

   public boolean lyingOnly() {
      return this.zone == DirectTouchPart.Zone.FOOT && this != LEFT_SOLE && this != RIGHT_SOLE;
   }

   public boolean toe() {
      return this.zone == DirectTouchPart.Zone.FOOT && this.name().endsWith("_TOE");
   }

   public String kissGroup() {
      return switch (this) {
         case HAIR, NAPE, BRAID, PONYTAIL -> "hair";
         case HEAD, LEFT_CHEEK, RIGHT_CHEEK, FACE, LEFT_EYE, RIGHT_EYE -> "face";
         case LEFT_EAR, RIGHT_EAR -> "ear";
         case NECK -> "neck";
         case LEFT_SHOULDER, RIGHT_SHOULDER, LEFT_UPPER_ARM, RIGHT_UPPER_ARM, LEFT_FOREARM, RIGHT_FOREARM -> "arm";
         case CHEST -> "chest";
         case UPPER_BACK, LEFT_SHOULDER_BLADE, RIGHT_SHOULDER_BLADE, TORSO, WAIST, BACK -> "body";
         case LEFT_HAND, RIGHT_HAND, LEFT_FINGERS, RIGHT_FINGERS, LEFT_THUMB, LEFT_INDEX_FINGER, LEFT_MIDDLE_FINGER, LEFT_LITTLE_FINGER, RIGHT_THUMB, RIGHT_INDEX_FINGER, RIGHT_MIDDLE_FINGER, RIGHT_LITTLE_FINGER -> "hand";
         case LEFT_THIGH, RIGHT_THIGH, LEFT_SHIN, RIGHT_SHIN -> "leg";
         case LEFT_BUTTOCK, RIGHT_BUTTOCK, TAIL -> "hips";
         case LEFT_HEEL, RIGHT_HEEL, LEFT_SOLE, RIGHT_SOLE -> "foot";
         case LEFT_BIG_TOE, LEFT_SECOND_TOE, LEFT_THIRD_TOE, LEFT_LITTLE_TOE, RIGHT_BIG_TOE, RIGHT_SECOND_TOE, RIGHT_THIRD_TOE, RIGHT_LITTLE_TOE -> "toes";
      };
   }

   public boolean squeezable() {
      return switch (this) {
         case CHEST, LEFT_THIGH, RIGHT_THIGH, LEFT_BUTTOCK, RIGHT_BUTTOCK, TAIL -> true;
         default -> false;
      };
   }

   public boolean frontOnly() {
      return switch (this) {
         case LEFT_CHEEK, RIGHT_CHEEK, FACE, LEFT_EYE, RIGHT_EYE, CHEST -> true;
         default -> false;
      };
   }

   public boolean behind() {
      return switch (this) {
         case NAPE, UPPER_BACK, LEFT_SHOULDER_BLADE, RIGHT_SHOULDER_BLADE, BACK, LEFT_BUTTOCK, RIGHT_BUTTOCK, TAIL, BRAID, PONYTAIL -> true;
         default -> false;
      };
   }

   public static DirectTouchPart byId(int id) {
      return id >= 0 && id < VALUES.length ? VALUES[id] : null;
   }

   public static enum Zone {
      FACE,
      ARM,
      CHEST,
      BODY,
      HAND,
      LEG,
      HIPS,
      FOOT;
   }
}
