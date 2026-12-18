package ru.bonfiemod.entity.companion;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.obf.DlcManager;
import ru.bonfiemod.obf.zW;

public enum CompanionVariant {
   CHIKU("chiku", class_124.field_1054, 1.12F, class_1802.field_8491, -0.63F, 1.7F, -0.9F, false),
   FEXA("fexa", class_124.field_1061, 0.78F, class_1802.field_8209, 1.4F, 2.3F, -1.2F, true),
   FRENNI("frenni", class_124.field_1065, 0.92F, class_1802.field_16998, -0.18F, 2.2F, -0.9F, false),
   MARIE("marie", class_124.field_1075, 0.85F, class_1802.field_8229, -0.36F, 2.44F, -0.5F, false),
   ELORA("elora", class_124.field_1080, 1.05F, class_1802.field_28659, 1.4F, 2.3F, -1.2F, false),
   LUCIA("lucia", class_124.field_1060, 0.98F, class_1802.field_8606, 1.4F, 2.3F, -1.2F, false),
   RUBIE("rubie", class_124.field_1079, 1.18F, class_1802.field_8179, 0.0F, 0.12F, -0.75F, false, zW.RUBIE, true),
   GOLDIE("goldie", class_124.field_1065, 0.7F, class_1802.field_8601, 0.0F, 0.0F, 0.0F, false, zW.GOLDIE, false, true),
   MALO("malo", class_124.field_1068, 0.74F, class_1802.field_38746, 0.0F, 0.0F, 0.0F, false, zW.DEFAULT, false, false),
   RENAMON("renamon", class_124.field_1078, 0.88F, class_1802.field_20417, 0.0F, 0.0F, 0.0F, false, zW.DEFAULT, false, false),
   ROXY("roxy", class_124.field_1064, 1.08F, class_1802.field_8643, 1.4F, 2.3F, -1.2F, false),
   MIKO("miko", class_124.field_1064, 0.96F, class_1802.field_42694, 1.33F, 2.3F, -1.2F, false, zW.MIKO, false),
   NILE("nile", class_124.field_1062, 1.02F, class_1802.field_8429, 1.4F, 2.3F, -1.2F, false),
   SAMMY("sammy", class_124.field_1065, 0.9F, class_1802.field_8407, 1.4183F, 2.37F, -1.2F, false),
   POPPI("poppi", class_124.field_1061, 1.09F, class_1802.field_8725, 1.4415F, 2.51F, -1.2F, false),
   CELESTIA("celestia", class_124.field_1076, 0.84F, class_1802.field_8233, 1.338F, 2.37F, -1.2F, false, zW.CELESTIA, false),
   BALLORA("ballora", class_124.field_1078, 0.94F, class_1802.field_17499, 0.86F, 4.67F, 0.0F, false, zW.DEFAULT, false, false),
   FFREDDY("ffreddy", class_124.field_1068, 1.0F, class_1802.field_8423, -0.11F, 2.4F, -1.15F, false),
   FFOXY("ffoxy", class_124.field_1076, 1.14F, class_1802.field_28410, 1.4F, 2.3F, -1.2F, false),
   LOLBIT("lolbit", class_124.field_1065, 1.22F, class_1802.field_27022, 1.4F, 2.3F, -1.2F, false),
   TANGLE("tangle", class_124.field_1068, 1.26F, class_1802.field_8276, 1.4F, 2.3F, -1.2F, false),
   ANKHA("ankha", class_124.field_1054, 1.04F, class_1802.field_8695, 1.4F, 2.3F, -1.2F, false),
   VILMA("vilma", class_124.field_1077, 0.8F, class_1802.field_8705, 1.33F, 2.4F, -1.2F, false),
   ELIZA("eliza", class_124.field_1061, 1.1F, class_1802.field_8543, 0.0F, 19.5F, 0.0F, false, zW.CELESTIA, false),
   ENNI("enni", class_124.field_1063, 0.95F, class_1802.field_23983, 0.0F, 19.5F, 0.0F, false, zW.CELESTIA, false),
   FLUTTERSHY("fluttershy", class_124.field_1076, 1.16F, class_1802.field_8317, 0.0F, 2.45F, 0.0F, false),
   RORRE("rorre", class_124.field_1075, 1.06F, class_1802.field_27063, 0.0F, 2.45F, 0.0F, false, zW.RORRE, false),
   TSIRA("tsira", class_124.field_1060, 0.86F, class_1802.field_8354, 0.0F, 3.45F, 0.0F, false, zW.TSIRA, false),
   ARI("ari", class_124.field_1062, 1.02F, class_1802.field_8479, 0.0F, 2.5F, 0.0F, false),
   SIERA("siera", class_124.field_1064, 0.8F, class_1802.field_8176, 0.0F, 0.12F, 0.0F, false, zW.SIERA, true),
   FEMMI("femmi", class_124.field_1065, 0.94F, class_1802.field_39057, -0.92F, 2.2F, -0.8F, false),
   MAKIMA("makima", class_124.field_1079, 0.88F, class_1802.field_8529, 0.0F, 2.8F, 0.0F, false),
   NYX("nyx", class_124.field_1064, 0.78F, class_1802.field_8634, 1.2F, 2.37F, -1.2F, false, zW.NYX, false),
   SKELLIGA("skelliga", class_124.field_1062, 0.72F, class_1802.field_8287, 1.2F, 2.37F, -1.2F, false),
   KABOOM("kaboom", class_124.field_1060, 1.18F, class_1802.field_8054, 1.2F, 2.37F, -1.2F, false);

   private final String id;
   private final class_124 chatColor;
   private final float voicePitch;
   private final class_1792 tamingItem;
   private final float eyelidCloseY;
   private final float eyelidCloseScale;
   private final float eyelidLowerCloseY;
   private final boolean patchedEye;
   private final zW pupilReach;
   private final boolean lidlessEye;
   private final boolean lampEyes;
   public static final Set<CompanionVariant> SHELVED = EnumSet.noneOf(CompanionVariant.class);

   private CompanionVariant(String var3, class_124 var4, float var5, class_1792 var6, float var7, float var8, float var9, boolean var10) {
      this(var3, var4, var5, var6, var7, var8, var9, var10, zW.DEFAULT, false, false);
   }

   private CompanionVariant(
      String var3, class_124 var4, float var5, class_1792 var6, float var7, float var8, float var9, boolean var10, zW var11, boolean var12
   ) {
      this(var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   private CompanionVariant(
      String var3, class_124 var4, float var5, class_1792 var6, float var7, float var8, float var9, boolean var10, zW var11, boolean var12, boolean var13
   ) {
      this.lampEyes = var13;
      this.id = var3;
      this.chatColor = var4;
      this.voicePitch = var5;
      this.tamingItem = var6;
      this.eyelidCloseY = var7;
      this.eyelidCloseScale = var8;
      this.eyelidLowerCloseY = var9;
      this.patchedEye = var10;
      this.pupilReach = var11;
      this.lidlessEye = var12;
   }

   public String getId() {
      return this.id;
   }

   public String getNameKey() {
      return "entity.bonfie." + this.id;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.getNameKey());
   }

   public class_124 getChatColor() {
      return this.chatColor;
   }

   public float getVoicePitch() {
      return this.voicePitch;
   }

   public class_1792 getTamingItem() {
      return this.tamingItem;
   }

   public float getEyelidCloseY() {
      return this.eyelidCloseY;
   }

   public float getEyelidCloseScale() {
      return this.eyelidCloseScale;
   }

   public float getEyelidLowerCloseY() {
      return this.eyelidLowerCloseY;
   }

   public boolean hasEyePatch() {
      return this.patchedEye;
   }

   public zW pupilReach() {
      return this.pupilReach;
   }

   public boolean hasEyelids() {
      return !this.lidlessEye;
   }

   public boolean hasLampEyes() {
      return this.lampEyes;
   }

   public boolean hasOwnEyes() {
      return this.lampEyes || this == MALO || this == RENAMON || this == NILE || this == BALLORA;
   }

   public boolean isSisterLocation() {
      return this == BALLORA || this == FFREDDY || this == FFOXY || this == LOLBIT || this == VILMA || this == ELIZA || this == ENNI;
   }

   public boolean hasSisterKit() {
      return this.isSisterLocation() || this == ANKHA || this == FLUTTERSHY || this == RORRE || this == TSIRA || this == FEMMI || this == MAKIMA;
   }

   public boolean isMobGirl() {
      return this == NYX || this == SKELLIGA || this == KABOOM;
   }

   public boolean usesFexaTailRig() {
      return this == FEXA
         || this == ELORA
         || this == LUCIA
         || this == MALO
         || this == ROXY
         || this == SAMMY
         || this == FFOXY
         || this == LOLBIT
         || this == TANGLE
         || this == ANKHA;
   }

   public boolean hasCrossEye() {
      return this == TANGLE || this == ARI;
   }

   public boolean hasEndlessCharge() {
      return this == VILMA;
   }

   public static boolean endlessChargeOf(String girlId) {
      for (CompanionVariant var4 : values()) {
         if (var4.id.equals(girlId)) {
            return var4.hasEndlessCharge();
         }
      }

      return false;
   }

   public String dlcId() {
      return switch (this) {
         case LUCIA -> "lucia";
         case MALO -> "scp";
         case RENAMON, ANKHA, FLUTTERSHY, FEMMI -> "furry";
         case ROXY -> "security_breach";
         case MIKO -> "genshin";
         case NILE, SAMMY, POPPI, ARI -> "in_heat";
         case CELESTIA, NYX, SKELLIGA, KABOOM -> "mobs";
         case BALLORA, FFREDDY, FFOXY, LOLBIT, VILMA, ELIZA, ENNI -> "sister_location";
         case RORRE, TSIRA, SIERA, MAKIMA -> "mythic";
         default -> null;
      };
   }

   public boolean isAvailable() {
      return this.isShelved() ? false : DlcManager.isInstalled(this.dlcId());
   }

   public boolean isShelved() {
      return SHELVED.contains(this);
   }

   public static CompanionVariant byId(int ordinal) {
      CompanionVariant[] var1 = values();
      return var1[Math.floorMod(ordinal, var1.length)];
   }
}
