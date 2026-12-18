package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_3419;
import net.minecraft.class_1792.class_1793;
import ru.bonfiemod.entity.companion.CompanionVariant;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class Cv extends class_1747 implements Cr {
   private final String girlId;
   private static final float CHIBI_SCALE = 0.3F;
   private static final float FULL_HEIGHT = 48.4F;
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private static final float CHIBI_HEIGHT = 33.9F;
   private static final Set<String> CHIBI_GIRLS = Set.of("bonfie", "chiku", "elora", "fexa", "frenni", "goldie", "marie");

   public static float renderScale(String girlId) {
      return hasChibiAsset(girlIdx) ? 0.3F : 0.21012399F;
   }

   public void registerControllers(ControllerRegistrar controllers) {
   }

   public static class_2960 textureResource(String girlId) {
      String var1 = hasChibiAsset(girlIdx)
         ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/block/chibi_",".png">(girlIdx)
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/",".png">(girlIdx);
      return new class_2960("bonfie", var1);
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public class_2960 guiModelId() {
      return new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","item/","_plush_gui">(this.girlId)
      );
   }

   @Override
   public String getGirlId() {
      return this.girlId;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 player, class_1268 hand) {
      class_1799 var4 = player.method_5998(hand);
      if (!world.field_9236 && player.method_6118(class_1304.field_6169).method_7960()) {
         class_1799 var5 = var4.method_7972();
         var5.method_7939(1);
         player.method_5673(class_1304.field_6169, var5);
         if (!player.method_31549().field_7477) {
            var4.method_7934(1);
         }

         player.method_5783(Hn.GIGGLE, 0.78F, voicePitchFor(this.girlId));
         return class_1271.method_22428(var4);
      } else {
         if (!world.field_9236) {
            world.method_43128(
               null,
               player.method_23317(),
               player.method_23318(),
               player.method_23321(),
               Hn.GIGGLE,
               class_3419.field_15254,
               0.78F,
               voicePitchFor(this.girlId) * (0.97F + world.field_9229.method_43057() * 0.06F)
            );
         }

         return new class_1271(class_1269.field_5812, var4);
      }
   }

   public Cv(class_2248 block, String girlId, class_1793 settings) {
      super(block, settings.method_7889(1));
      this.girlId = girlIdx;
   }

   public static float voicePitchFor(String girlId) {
      return switch (girlIdx) {
         case "chiku" -> CompanionVariant.CHIKU.getVoicePitch();
         case "fexa" -> CompanionVariant.FEXA.getVoicePitch();
         case "frenni" -> CompanionVariant.FRENNI.getVoicePitch();
         case "marie" -> CompanionVariant.MARIE.getVoicePitch();
         case "elora" -> CompanionVariant.ELORA.getVoicePitch();
         case "lucia" -> CompanionVariant.LUCIA.getVoicePitch();
         case "rubie" -> CompanionVariant.RUBIE.getVoicePitch();
         case "goldie" -> CompanionVariant.GOLDIE.getVoicePitch();
         case "malo" -> CompanionVariant.MALO.getVoicePitch();
         case "renamon" -> CompanionVariant.RENAMON.getVoicePitch();
         case "roxy" -> CompanionVariant.ROXY.getVoicePitch();
         case "miko" -> CompanionVariant.MIKO.getVoicePitch();
         case "nile" -> CompanionVariant.NILE.getVoicePitch();
         case "sammy" -> CompanionVariant.SAMMY.getVoicePitch();
         case "poppi" -> CompanionVariant.POPPI.getVoicePitch();
         case "celestia" -> CompanionVariant.CELESTIA.getVoicePitch();
         case "ballora" -> CompanionVariant.BALLORA.getVoicePitch();
         case "ffreddy" -> CompanionVariant.FFREDDY.getVoicePitch();
         case "ffoxy" -> CompanionVariant.FFOXY.getVoicePitch();
         case "lolbit" -> CompanionVariant.LOLBIT.getVoicePitch();
         case "ankha" -> CompanionVariant.ANKHA.getVoicePitch();
         case "vilma" -> CompanionVariant.VILMA.getVoicePitch();
         case "eliza" -> CompanionVariant.ELIZA.getVoicePitch();
         case "enni" -> CompanionVariant.ENNI.getVoicePitch();
         case "fluttershy" -> CompanionVariant.FLUTTERSHY.getVoicePitch();
         case "rorre" -> CompanionVariant.RORRE.getVoicePitch();
         case "tsira" -> CompanionVariant.TSIRA.getVoicePitch();
         case "nyx" -> CompanionVariant.NYX.getVoicePitch();
         case "skelliga" -> CompanionVariant.SKELLIGA.getVoicePitch();
         case "kaboom" -> CompanionVariant.KABOOM.getVoicePitch();
         case "tangle" -> CompanionVariant.TANGLE.getVoicePitch();
         default -> 1.0F;
      };
   }

   public static boolean hasChibiAsset(String girlId) {
      return CHIBI_GIRLS.contains(girlIdx);
   }

   public static class_2960 modelResource(String girlId) {
      String var1 = hasChibiAsset(girlIdx)
         ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/chibi_",".geo.json">(girlIdx)
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/",".geo.json">(girlIdx);
      return new class_2960("bonfie", var1);
   }

   public void method_7888(class_1799 stack, class_1937 world, class_1297 entity, int slot, boolean selected) {
      if (!world.field_9236 && entity instanceof class_1657 var6 && var6.method_6118(class_1304.field_6169) == stack && var6.field_6012 % 20 == 0) {
         String var8 = this.girlId;

         class_1293 var7 = switch (var8) {
            case "chiku" -> new class_1293(class_1294.field_5924, 45, 0, true, false, true);
            case "fexa" -> new class_1293(class_1294.field_5907, 45, 0, true, false, true);
            case "frenni" -> new class_1293(class_1294.field_5925, 230, 0, true, false, true);
            case "marie" -> new class_1293(class_1294.field_5917, 45, 0, true, false, true);
            case "elora" -> new class_1293(class_1294.field_5926, 45, 0, true, false, true);
            case "goldie" -> new class_1293(class_1294.field_5925, 230, 0, true, false, true);
            case "malo" -> new class_1293(class_1294.field_5906, 45, 0, true, false, true);
            case "renamon" -> new class_1293(class_1294.field_5913, 45, 0, true, false, true);
            case "roxy" -> new class_1293(class_1294.field_5904, 90, 0, true, false, true);
            case "miko" -> new class_1293(class_1294.field_5925, 120, 0, true, false, true);
            case "nyx" -> new class_1293(class_1294.field_5906, 45, 0, true, false, true);
            case "skelliga" -> new class_1293(class_1294.field_5925, 230, 0, true, false, true);
            case "kaboom" -> new class_1293(class_1294.field_5918, 45, 0, true, false, true);
            default -> new class_1293(class_1294.field_5904, 45, 0, true, false, true);
         };
         var6.method_6092(var7);
      }
   }

   public String method_7876() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","item.bonfie.","_plush">(this.girlId);
   }
}
