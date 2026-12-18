package ru.bonfiemod.entity.companion;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;

public enum GirlStyle {
   DEFAULT("default", null, false),
   LEFTINA("leftina", "frenni", true),
   CLASSIC("classic", "bonfie", false),
   HOMEY("homey", "bonfie", false),
   LOONA("loona", "fexa", true),
   FEXA_HOMEY("homey", "fexa", false),
   NURSE("nurse", "frenni", false, ""),
   MINER("miner", "fexa", false),
   MORNING_STAR("morningstar", "bonfie", false, "", 2, true),
   STARBUCKS("starbucks", "chiku", false),
   BUNNYSUIT("bunnysuit", "bonfie", false),
   FEXA_DARK("dark", "fexa", false),
   POGRAN("pogran", "bonfie", false),
   VDV("vdv", "chiku", false),
   MARINE("marine", "fexa", false),
   SPECNAZ("specnaz", "frenni", false),
   ROMANTIC("romantic", "bonfie", false),
   BONFIE_NUDE("nude", "bonfie", false, null, 2, true),
   CHIKU_NUDE("nude", "chiku", false, null, 2, true),
   FEXA_NUDE("nude", "fexa", false, null, 2, true),
   FRENNI_NUDE("nude", "frenni", false, null, 2, true),
   NIGHTCLUB("nightclub", "chiku", false),
   AQUAMARINE("aquamarine", "fexa", false),
   RUBIE_HOT("hot", "rubie", false),
   GOLDIE_BIKINI("bikini", "goldie", false),
   MARIE_HYDEE("hydee", "marie", false),
   MARIE_HYDEE_NUDE("hydee_nude", "marie", false),
   ELORA_MAID("maid", "elora", false),
   FRENNI_CLASSIC("classic", "frenni", false),
   BONFIE_HELLDIVER("helldiver", "bonfie", false, null, 2, true),
   FRENNI_HELLDIVER("helldiver", "frenni", false, null, 2, true),
   FRENNI_FREDINA("fredina", "frenni", false),
   MALO_NUDE("nude", "malo", false),
   RENAMON_NUDE("nude", "renamon", false),
   ROXY_NUDE("nude", "roxy", false),
   BONFIE_BUNNY("bunny", "bonfie", false),
   MIKO_DUSHKA_V2("dushka_v2", "miko", false),
   FEXA_CLASSIC("classic", "fexa", false),
   CHIKU_CLASSIC("classic", "chiku", false),
   RENAMON_CASUAL("casual", "renamon", false),
   BONFIE_ROCKSTAR("rockstar", "bonfie", false),
   SAMMY_LUSTFUL_NIGHTS("lustful_nights", "sammy", false),
   POPPI_LUSTFUL_NIGHTS("lustful_nights", "poppi", false),
   POPPI_NUDE("nude", "poppi", false),
   POPPI_NUDE_STOCKINGS("nude_stockings", "poppi", false),
   SAMMY_NUDE("nude", "sammy", false),
   BONFIE_TOY("toy", "bonfie", false),
   FEXA_ROCKSTAR("rockstar", "fexa", false),
   CELESTIA_GLOVES("gloves", "celestia", false),
   CELESTIA_LINGERIE("lingerie", "celestia", false),
   CELESTIA_NUDE("nude", "celestia", false),
   FFREDDY_BONBON("bonbon", "ffreddy", false),
   FFREDDY_BONNET("bonnet", "ffreddy", false),
   FFREDDY_NUDE("nude", "ffreddy", false),
   BALLORA_DRESS("dress", "ballora", false),
   BALLORA_NUDE("nude", "ballora", false),
   FFOXY_NUDE("nude", "ffoxy", false),
   TANGLE_NUDE("nude", "tangle", false),
   BONFIE_ORIGINAL("original", "bonfie", false),
   BONFIE_OVERHAUL_NUDE("overhaul_nude", "bonfie", false),
   CHIKU_RUMI("rumi", "chiku", false),
   CHIKU_RUMI_MAID("rumi_maid", "chiku", false, "rumi"),
   GOLDIE_GOLDA("golda", "goldie", false),
   GOLDIE_GOLDA_NUDE("golda_nude", "goldie", false, "golda"),
   TANGLE_ROMANTIC("romantic", "tangle", false),
   ANKHA_NUDE("nude", "ankha", false),
   FLUTTERSHY_NUDE("nude", "fluttershy", false),
   RORRE_NUDE("nude", "rorre", false),
   TSIRA_NUDE("nude", "tsira", false),
   ELIZA_NUDE("nude", "eliza", false),
   ENNI_NUDE("nude", "enni", false),
   ELIZA_MIC("mic", "eliza", false),
   ARI_NUDE("nude", "ari", false),
   SIERA_NUDE("nude", "siera", false),
   ARI_FULL_NUDE("full_nude", "ari", false),
   MARIE_TEACHER("teacher", "marie", false),
   MAKIMA_DARK_SUIT("dark_suit", "makima", false, ""),
   MAKIMA_PALE_SUIT("pale_suit", "makima", false, ""),
   MAKIMA_FIELD_UNIFORM("field_uniform", "makima", false),
   MAKIMA_NUDE("nude", "makima", false),
   NYX_NUDE("nude", "nyx", false),
   SKELLIGA_NUDE_HANDS("nude_hands", "skelliga", false),
   SKELLIGA_NUDE_NO_HANDS("nude_no_hands", "skelliga", false),
   KABOOM_NUDE("nude", "kaboom", false),
   LOLBIT_NUDE("nude", "lolbit", false),
   VILMA_NUDE("nude", "vilma", false);

   public static final String BONFIE_OVERHAUL = "bonfie_overhaul";
   public static final float BONFIE_OVERHAUL_MODEL_SCALE = 0.92F;
   private final String id;
   private final String owner;
   private final boolean renames;
   private final int variants;
   private final boolean variantModels;
   private final String paintedOn;

   private GirlStyle(String var3, String var4, boolean var5) {
      this(var3, var4, var5, null, 1);
   }

   private GirlStyle(String var3, String var4, boolean var5, String var6) {
      this(var3, var4, var5, var6, 1);
   }

   private GirlStyle(String var3, String var4, boolean var5, String var6, int var7) {
      this(var3, var4, var5, var6, var7, false);
   }

   private GirlStyle(String var3, String var4, boolean var5, String var6, int var7, boolean var8) {
      this.id = var3;
      this.owner = var4;
      this.renames = var5;
      this.paintedOn = var6;
      this.variants = var7;
      this.variantModels = var8;
   }

   public boolean renamesGirl() {
      return this.renames;
   }

   public String getId() {
      return this.id;
   }

   public String getOwner() {
      return this.owner;
   }

   public boolean appliesTo(String girlId) {
      return this.owner == null || this.owner.equals(girlId);
   }

   public boolean isCustom() {
      return this.owner != null;
   }

   public String assetName(String girlId) {
      if (this == BONFIE_ORIGINAL) {
         return "bonfie";
      } else if (!this.isCustom()) {
         return "bonfie".equals(girlId) ? "bonfie_overhaul" : girlId;
      } else {
         return girlId + "_" + this.id;
      }
   }

   public boolean hasAppearance() {
      return !this.isCustom() || this == BONFIE_ORIGINAL;
   }

   public boolean hasOwnEyes() {
      return this == CHIKU_RUMI || this == CHIKU_RUMI_MAID || this == GOLDIE_GOLDA || this == GOLDIE_GOLDA_NUDE;
   }

   public boolean isBonfieOverhaul(String girlId) {
      return "bonfie".equals(girlId) && (this == DEFAULT || this == BONFIE_OVERHAUL_NUDE);
   }

   public int getVariants() {
      return this.variants;
   }

   public boolean hasVariants() {
      return this.variants > 1;
   }

   public int clampVariant(int variant) {
      return variant >= 0 && variant < this.variants ? variant : 0;
   }

   public String textureName(String girlId, int variant) {
      int var3 = this.clampVariant(variant);
      return var3 == 0 ? this.assetName(girlId) : this.assetName(girlId) + "_v" + (var3 + 1);
   }

   public static class_2561 variantName(int variant) {
      return class_2561.method_43469("bonfie.ui.style_variant", new Object[]{variant + 1});
   }

   public class_2561 getVariantDisplayName(int variant) {
      int var2 = this.clampVariant(variant);
      if ("nude".equals(this.id)) {
         return class_2561.method_43471(var2 == 0 ? "bonfie.style.nude" : "bonfie.style.full_nude");
      } else {
         return (class_2561)("helldiver".equals(this.id)
            ? class_2561.method_43471(var2 == 0 ? "bonfie.style.variant_suit" : "bonfie.style.nude")
            : variantName(var2));
      }
   }

   public boolean isTextureOnly() {
      return this.paintedOn != null;
   }

   public String geoName(String girlId) {
      if (this.paintedOn == null) {
         return this.assetName(girlId);
      } else {
         return this.paintedOn.isEmpty() ? girlId : girlId + "_" + this.paintedOn;
      }
   }

   public String geoName(String girlId, int variant) {
      int var3 = this.clampVariant(variant);
      return var3 > 0 && this.variantModels ? this.assetName(girlId) + "_v" + (var3 + 1) : this.geoName(girlId);
   }

   public String getNameKey() {
      return "bonfie.style." + this.id;
   }

   public class_2561 getDisplayName() {
      return class_2561.method_43471(this.getNameKey());
   }

   public static List<GirlStyle> forGirl(String girlId) {
      ArrayList var1 = new ArrayList();

      for (GirlStyle var5 : values()) {
         if (var5.appliesTo(girlId) && (var5 != DEFAULT || defaultFor(girlId) == DEFAULT)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public static boolean hasChoice(String girlId) {
      return forGirl(girlId).size() > 1;
   }

   public static GirlStyle byIndex(int index, String girlId) {
      GirlStyle[] var2 = values();
      if (index > 0 && index < var2.length) {
         GirlStyle var3 = var2[index];
         return girlId != null && var3.appliesTo(girlId) ? var3 : defaultFor(girlId);
      } else {
         return defaultFor(girlId);
      }
   }

   public static GirlStyle atIndex(int index) {
      GirlStyle[] var1 = values();
      return index >= 0 && index < var1.length ? var1[index] : DEFAULT;
   }

   public static GirlStyle byId(String id, String girlId) {
      if ("default".equals(idx)) {
         return defaultFor(girlId);
      } else {
         for (GirlStyle var5 : values()) {
            if (var5.id.equals(idx) && var5.appliesTo(girlId)) {
               return var5;
            }
         }

         return defaultFor(girlId);
      }
   }

   private static GirlStyle defaultFor(String girlId) {
      if ("sammy".equals(girlId)) {
         return SAMMY_LUSTFUL_NIGHTS;
      } else {
         return "poppi".equals(girlId) ? POPPI_LUSTFUL_NIGHTS : DEFAULT;
      }
   }
}
