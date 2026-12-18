package ru.bonfiemod.scene;

import org.jetbrains.annotations.Nullable;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.FV;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

public enum ContactGesture {
   PET("pet", "pet_kneel_long", "pet", ContactGesture.Face.PET, 1.0, 1.78, 3.0F, 4.0F),
   HUG("hug", "hug_long", "hug", ContactGesture.Face.BLUSH, FV.HUG.playerOrigin().method_1033(), 2.42, 4.0F, 5.0F, 150),
   HANDSHAKE("handshake", "hold_hands", "hold_hands", ContactGesture.Face.BLUSH, FV.HOLD_HANDS.playerOrigin().method_1033(), 2.42, 1.0F, 2.0F, 142),
   KISS("kiss", "kiss_scene", "kiss", ContactGesture.Face.KISS, FV.KISS.playerOrigin().method_1033(), 1.78, 6.0F, 6.0F, 218, 99, 91),
   SCRATCH_EAR("scratch_ear", "scratch_ear_scene", "scratch_ear", ContactGesture.Face.BLUSH, FV.SCRATCH_EAR.playerOrigin().method_1033(), 1.78, 2.0F, 5.0F, 155),
   SCRATCH_TAIL("scratch_tail", "scratch_tail_scene", "scratch_tail", ContactGesture.Face.BLUSH, 1.15, 1.9, 3.0F, 6.0F),
   TOUCH_CHEST("touch_chest", "touch_chest_scene", "touch_chest", ContactGesture.Face.BLUSH, FV.TOUCH_CHEST.playerOrigin().method_1033(), 2.42, 3.0F, 4.0F, 161),
   RUB_BELLY("rub_belly", "rub_belly_scene", "rub_belly", ContactGesture.Face.LAUGH, 0.9, 2.42, 3.0F, 6.0F),
   SPANK("spank", "spank_scene", "spank", ContactGesture.Face.BLUSH, 0.9, 2.2, 2.0F, 3.0F),
   PAT_ME("pat_me", "pat_me_scene", "pat_me", ContactGesture.Face.PET, 1.1, 2.2, 3.0F, 5.0F),
   HER_HUG("her_hug", "her_hug_long", "her_hug_long", ContactGesture.Face.BLUSH, 0.85, 2.42, 4.0F, 6.0F),
   BIRTHDAY_HUG("birthday_hug", "her_hug_final", "her_hug_final", ContactGesture.Face.BLUSH, 0.85, 2.42, 6.0F, 10.0F, 310);

   public static final int CLIP_TICKS = 150;
   public static final int FACE_TICKS = 146;
   private final String id;
   private final String girlClip;
   private final String playerClip;
   private final ContactGesture.Face face;
   private final double distance;
   private final double faceY;
   private final float affection;
   private final float mood;
   private final int faceDelayTicks;
   private final int faceTicks;
   private final int clipTicks;
   private static final double FEXA_TAIL_DISTANCE = 1.26;
   private static final double FEXA_TAIL_SIDE = 0.6;
   private static final double FEXA_TAIL_AIM = 0.9;
   private static final double SMALL_TAIL_AIM = 0.36;

   private ContactGesture(String var3, String var4, String var5, ContactGesture.Face var6, double var7, double var9, float var11, float var12) {
      this(var3, var4, var5, var6, var7, var9, var11, var12, 150);
   }

   private ContactGesture(String var3, String var4, String var5, ContactGesture.Face var6, double var7, double var9, float var11, float var12, int var13) {
      this(var3, var4, var5, var6, var7, var9, var11, var12, var13, 0, var13 - 4);
   }

   private ContactGesture(
      String var3, String var4, String var5, ContactGesture.Face var6, double var7, double var9, float var11, float var12, int var13, int var14, int var15
   ) {
      this.clipTicks = var13;
      this.faceDelayTicks = var14;
      this.faceTicks = var15;
      this.id = var3;
      this.girlClip = var4;
      this.playerClip = var5;
      this.face = var6;
      this.distance = var7;
      this.faceY = var9;
      this.affection = var11;
      this.mood = var12;
   }

   public String id() {
      return this.id;
   }

   public String playerClip() {
      return this.playerClip;
   }

   public ContactGesture.Face face() {
      return this.face;
   }

   public double distance() {
      return this.distance;
   }

   public double faceY() {
      return this.faceY;
   }

   public float affection() {
      return this.affection;
   }

   public float mood() {
      return this.mood;
   }

   public int clipTicks() {
      return this.clipTicks;
   }

   public int promptTicks() {
      return this.clipTicks + (FV.byClip(this.playerClip) == null ? 0 : 10);
   }

   public int faceDelayTicks() {
      return this.faceDelayTicks;
   }

   public int faceTicks() {
      return this.faceTicks;
   }

   public boolean repeatable() {
      return this != BIRTHDAY_HUG;
   }

   public boolean repeatableFor(GirlEntity girl) {
      return this.repeatable() && (this != SPANK || !isCelestia(girl));
   }

   public String playerClipFor(GirlEntity girl) {
      if (isCelestia(girl)) {
         if (this == SPANK) {
            return "cel_spank";
         }

         if (this == PET) {
            return "cel_pet";
         }
      }

      return this.playerClip;
   }

   public double faceYFor(GirlEntity girl) {
      if (isCelestia(girl)) {
         if (this == SPANK) {
            return 1.948;
         }

         if (this == PET) {
            return 1.719;
         }
      }

      return this.faceY;
   }

   public double facingTurnFor(GirlEntity girl) {
      if (isCelestia(girl)) {
         if (this == SPANK) {
            return 90.0;
         }

         if (this == PET) {
            return Math.toDegrees(Math.atan2(-0.25, 1.1));
         }
      }

      return Double.NaN;
   }

   private static boolean isCelestia(GirlEntity girl) {
      return "celestia".equals(girl.girlAssetId());
   }

   public double distanceFor(GirlEntity girl) {
      if (isCelestia(girl)) {
         if (this == SPANK) {
            return 0.7;
         }

         if (this == PET) {
            return Math.hypot(1.1, -0.25);
         }
      }

      return this == SCRATCH_TAIL && hasFexaTailRig(girl) ? 1.26 : this.distance;
   }

   public double sideOffsetFor(GirlEntity girl) {
      return this == SCRATCH_TAIL && hasFexaTailRig(girl) ? 0.6 : 0.0;
   }

   public double aimDepthFor(GirlEntity girl) {
      if (this != SCRATCH_TAIL) {
         return 0.0;
      } else {
         return hasFexaTailRig(girl) ? 0.9 : 0.36;
      }
   }

   public String girlClipFor(GirlEntity girl) {
      if (this == SCRATCH_EAR && "poppi".equals(girl.girlAssetId())) {
         return "scratch_ear_scene_poppi";
      } else if (this == KISS && "poppi".equals(girl.girlAssetId())) {
         return "kiss_scene_poppi";
      } else {
         String var2 = this.celestiaClip(girl);
         if (var2 != null) {
            return var2;
         } else if (variantOf(girl) == CompanionVariant.RUBIE && FV.byClip(this.playerClip) != null && this != SCRATCH_EAR) {
            return this.girlClip + "_rubie";
         } else {
            return this == SCRATCH_TAIL && hasFexaTailRig(girl) ? "fexa_tail_scene" : this.girlClip;
         }
      }
   }

   @Nullable
   public String celestiaClip(GirlEntity girl) {
      if (!"celestia".equals(girl.girlAssetId())) {
         return null;
      } else {
         return switch (this) {
            case KISS -> "kiss_scene_celestia";
            case SPANK -> "cel_spank_scene";
            case PET -> "cel_pet_scene";
            default -> null;
         };
      }
   }

   @Nullable
   public static ContactGesture byId(String id) {
      if (idx == null) {
         return null;
      } else {
         for (ContactGesture var4 : values()) {
            if (var4.id.equals(idx)) {
               return var4;
            }
         }

         return null;
      }
   }

   public boolean availableFor(GirlEntity girl) {
      return switch (this) {
         case SCRATCH_EAR -> variantOf(girl) == null || variantOf(girl) == CompanionVariant.POPPI;
         case SCRATCH_TAIL -> hasTail(girl);
         default -> true;
      };
   }

   public static boolean hasTail(GirlEntity girl) {
      CompanionVariant var1 = variantOf(girl);
      return var1 == null ? true : var1.usesFexaTailRig() || var1 == CompanionVariant.FRENNI || var1 == CompanionVariant.GOLDIE;
   }

   private static boolean hasFexaTailRig(GirlEntity girl) {
      CompanionVariant var1 = variantOf(girl);
      return var1 != null && var1.usesFexaTailRig();
   }

   @Nullable
   private static CompanionVariant variantOf(GirlEntity girl) {
      return girl instanceof xY var1 ? var1.getVariant() : null;
   }

   public static enum Face {
      PET,
      BLUSH,
      KISS,
      LAUGH;
   }
}
