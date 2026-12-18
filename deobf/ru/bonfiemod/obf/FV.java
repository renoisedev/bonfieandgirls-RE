package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_243;
import ru.bonfiemod.entity.companion.CompanionVariant;

public enum FV {
   TOUCH_CHEST("touch_chest", 161, 0.0, 0.0, -0.88125),
   SCRATCH_EAR("scratch_ear", 155, 0.0, 0.0, -1.3125),
   HUG("hug", 150, 0.0, 0.0, -0.5625),
   HOLD_HANDS("hold_hands", 142, 0.0, 0.0, -1.1875),
   KISS("kiss", 218, 0.0, 0.0, -0.94375);
   // $VF: synthetic field
   private static final FV[] $VALUES = $values();
   public static final int RETURN_TICKS = 10;
   private final class_243 origin;
   private final String clip;
   private final int ticks;

   public static FV byClip(String clip) {
      for (FV var4 : values()) {
         if (var4.clip.equals(clipx)) {
            return var4;
         }
      }

      return null;
   }

   public class_243 offset(float girlYaw) {
      return this.origin.method_1024((float)Math.toRadians(180.0F - girlYaw));
   }

   public String animationClipFor(GirlEntity girl) {
      if (this == SCRATCH_EAR && "poppi".equals(girl.girlAssetId())) {
         return "scratch_ear_poppi";
      } else if (this == KISS && "celestia".equals(girl.girlAssetId())) {
         return "kiss_celestia";
      } else if (this != KISS || !"sammy".equals(girl.rigId()) && !"poppi".equals(girl.rigId())) {
         return girl instanceof xY var2 && var2.getVariant() == CompanionVariant.RUBIE && this != SCRATCH_EAR
            ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_rubie">(this.clip)
            : this.clip;
      } else {
         return this.clip + girl.rigId();
      }
   }

   public class_243 playerOrigin() {
      return this.origin;
   }

   private FV(String var3, int var4, double var5, double var7, double var9) {
      this.clip = var3;
      this.ticks = var4;
      this.origin = new class_243(var5, var7, var9);
   }

   public String clip() {
      return this.clip;
   }

   public int ticks() {
      return this.ticks;
   }
}
