package ru.bonfiemod.obf;

import net.minecraft.class_3414;

public enum Hp {
   SLAP(Hn.CONTACT_SLAP, 0.75F),
   SKIN_STROKE(Hn.CONTACT_SKIN_STROKE, 0.4F),
   FUR_RUB(Hn.CONTACT_FUR_RUB, 0.45F),
   HUG(Hn.CONTACT_HUG, 0.6F),
   SERVO(Hn.CONTACT_SERVO, 0.28F),
   HAIR_STROKE(Hn.CONTACT_HAIR_STROKE, 0.5F),
   SQUEEZE(Hn.CONTACT_SQUEEZE, 0.62F),
   SOFT_PAT(Hn.CONTACT_SOFT_PAT, 0.46F),
   LIFT(Hn.CONTACT_LIFT, 0.6F),
   CLOTH_STROKE(Hn.CONTACT_CLOTH_STROKE, 0.4F),
   FOOT_TOUCH(Hn.CONTACT_FOOT_TOUCH, 0.45F),
   HAND_GRASP(Hn.CONTACT_HAND_GRASP, 0.4F);
   private final class_3414 sound;
   // $VF: synthetic field
   private static final Hp[] $VALUES = $values();
   private final float volume;

   public class_3414 sound() {
      return this.sound;
   }

   public float volume() {
      return this.volume;
   }

   private Hp(class_3414 var3, float var4) {
      this.sound = var3;
      this.volume = var4;
   }
}
