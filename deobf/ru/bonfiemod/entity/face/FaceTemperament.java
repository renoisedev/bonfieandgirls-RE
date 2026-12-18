package ru.bonfiemod.entity.face;

public enum FaceTemperament {
   BONFIE("bonfie", 1.35F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F),
   CHIKU("chiku", 0.9F, 1.25F, 0.85F, 0.1F, 0.45F, 1.15F),
   FEXA("fexa", 0.5F, 1.1F, 1.35F, 0.35F, 0.0F, 1.05F),
   FRENNI("frenni", 0.8F, 0.85F, 0.9F, 0.05F, 0.1F, 0.8F),
   MARIE("marie", 0.7F, 0.8F, 1.0F, 0.1F, 0.05F, 0.75F),
   ELORA("elora", 1.2F, 1.05F, 0.9F, 0.25F, 0.15F, 1.05F),
   LUCIA("lucia", 0.95F, 1.2F, 1.3F, 0.15F, 0.3F, 1.2F),
   RUBIE("rubie", 1.0F, 1.0F, 1.0F, 0.0F, 0.1F, 1.0F),
   GOLDIE("goldie", 1.1F, 0.55F, 1.25F, 0.3F, 0.0F, 0.65F),
   MALO("malo", 1.0F, 1.0F, 1.0F, 0.0F, 0.1F, 1.0F),
   RENAMON("renamon", 1.0F, 1.0F, 1.0F, 0.0F, 0.1F, 1.0F),
   ROXY("roxy", 1.0F, 1.0F, 1.0F, 0.0F, 0.1F, 1.0F),
   MIKO("miko", 0.55F, 1.1F, 0.85F, 0.4F, 0.25F, 0.85F),
   NILE("nile", 1.1F, 1.15F, 1.25F, 0.3F, 0.1F, 1.0F),
   SAMMY("sammy", 0.65F, 0.85F, 0.8F, 0.14F, 0.22F, 0.78F),
   POPPI("poppi", 0.85F, 1.3F, 1.45F, 0.38F, 0.28F, 1.2F),
   CELESTIA("celestia", 0.45F, 0.8F, 1.2F, 0.45F, 0.12F, 0.8F),
   BALLORA("ballora", 1.15F, 0.85F, 0.6F, 0.05F, 0.18F, 0.75F),
   FFREDDY("ffreddy", 0.9F, 1.35F, 0.9F, 0.2F, 0.3F, 1.2F),
   FFOXY("ffoxy", 0.7F, 1.2F, 1.0F, 0.5F, 0.2F, 1.1F),
   LOLBIT("lolbit", 0.8F, 1.25F, 1.1F, 0.35F, 0.22F, 1.3F),
   TANGLE("tangle", 1.2F, 1.15F, 0.75F, 0.4F, 0.2F, 1.2F),
   VILMA("vilma", 0.6F, 0.8F, 1.1F, 0.4F, 0.0F, 0.8F),
   ELIZA("eliza", 0.8F, 1.2F, 1.15F, 0.15F, 0.25F, 1.05F),
   ENNI("enni", 0.5F, 0.9F, 1.25F, 0.3F, 0.05F, 0.9F),
   FLUTTERSHY("fluttershy", 1.45F, 0.95F, 0.4F, 0.0F, 0.15F, 0.85F),
   RORRE("rorre", 1.0F, 0.75F, 0.7F, 0.05F, 0.08F, 0.9F),
   TSIRA("tsira", 0.7F, 0.8F, 0.9F, 0.1F, 0.15F, 0.7F),
   ARI("ari", 0.55F, 0.82F, 1.05F, 0.12F, 0.07F, 0.95F),
   SIERA("siera", 0.65F, 0.95F, 0.85F, 0.18F, 0.22F, 0.85F),
   FEMMI("femmi", 0.8F, 1.05F, 1.1F, 0.16F, 0.08F, 0.98F),
   MAKIMA("makima", 0.35F, 0.65F, 1.15F, 0.08F, 0.12F, 0.72F),
   NYX("nyx", 0.65F, 0.62F, 0.85F, 0.06F, 0.02F, 0.68F),
   SKELLIGA("skelliga", 0.75F, 0.7F, 1.15F, 0.02F, 0.04F, 0.78F),
   KABOOM("kaboom", 1.05F, 1.3F, 0.4F, 0.1F, 0.38F, 1.22F),
   ANKHA("ankha", 0.7F, 1.05F, 1.1F, 0.35F, 0.1F, 0.9F);

   private final String girlId;
   private final float blushGain;
   private final float expressiveness;
   private final float angerGain;
   private final float smileSlant;
   private final float restingSmile;
   private final float pace;

   private FaceTemperament(String var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.girlId = var3;
      this.blushGain = var4;
      this.expressiveness = var5;
      this.angerGain = var6;
      this.smileSlant = var7;
      this.restingSmile = var8;
      this.pace = var9;
   }

   public float blushGain() {
      return this.blushGain;
   }

   public float expressiveness() {
      return this.expressiveness;
   }

   public float angerGain() {
      return this.angerGain;
   }

   public float smileSlant() {
      return this.smileSlant;
   }

   public float restingSmile() {
      return this.restingSmile;
   }

   public float pace() {
      return this.pace;
   }

   public static FaceTemperament forGirl(String girlId) {
      for (FaceTemperament var4 : values()) {
         if (var4.girlId.equals(girlIdx)) {
            return var4;
         }
      }

      return BONFIE;
   }
}
