package ru.bonfiemod.obf;

enum Jp {
   BODY("body", 0.0F, 0.0F, 0.0F),
   RIGHT_ARM("right_arm", -5.0F, 2.0F, 0.0F),
   LEFT_LEG("left_leg", 1.9F, 12.0F, 0.0F),
   LEFT_ARM("left_arm", 5.0F, 2.0F, 0.0F),
   RIGHT_LEG("right_leg", -1.9F, 12.0F, 0.0F),
   HEAD("head", 0.0F, 0.0F, 0.0F);

   // $VF: synthetic field
   private static final Jp[] $VALUES = $values();
   final String id;
   final float z;
   final float y;
   final float x;

   private Jp(String var3, float var4, float var5, float var6) {
      this.id = var3;
      this.x = var4;
      this.y = var5;
      this.z = var6;
   }
}
