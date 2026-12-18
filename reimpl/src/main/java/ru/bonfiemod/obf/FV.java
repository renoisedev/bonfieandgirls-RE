package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_243;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

public enum FV {
   TOUCH_CHEST("touch_chest", 161, 0.0, 0.0, -0.88125),
   SCRATCH_EAR("scratch_ear", 155, 0.0, 0.0, -1.3125),
   HUG("hug", 150, 0.0, 0.0, -0.5625),
   HOLD_HANDS("hold_hands", 142, 0.0, 0.0, -1.1875),
   KISS("kiss", 218, 0.0, 0.0, -0.94375);
   public static final int RETURN_TICKS = 10;
   final class_243 origin;
   final String clip;
   final int ticks;

   public static FV byClip(String clip) {
      for (FV var4 : values()) {
         if (var4.clip.equals(clip)) {
            return var4;
         }
      }

      return null;
   }

   public class_243 offset(float girlYaw) {
      return this.origin.method_1024((float)Math.toRadians(180.0F - girlYaw));
   }

   public String animationClipFor(GirlEntity girlEntity) {
        xY xY2;
        if (this == SCRATCH_EAR && "poppi".equals(girlEntity.girlAssetId())) {
            return "scratch_ear_poppi";
        }
        if (this == KISS && "celestia".equals(girlEntity.girlAssetId())) {
            return "kiss_celestia";
        }
        if (this == KISS && ("sammy".equals(girlEntity.rigId()) || "poppi".equals(girlEntity.rigId()))) {
            return (((String)this.clip) + "_" + (girlEntity.rigId()));
        }
        return girlEntity instanceof xY && (xY2 = (xY)girlEntity).getVariant() == CompanionVariant.RUBIE && this != SCRATCH_EAR ? (((String)this.clip) + "_rubie") : this.clip;
    }

   public class_243 playerOrigin() {
      return this.origin;
   }

   FV(String var3, int var4, double var5, double var7, double var9) {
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
