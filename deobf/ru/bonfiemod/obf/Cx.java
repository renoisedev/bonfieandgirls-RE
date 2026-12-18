package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2404;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3468;
import net.minecraft.class_3730;
import net.minecraft.class_3965;
import net.minecraft.class_5712;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import ru.bonfiemod.entity.companion.CompanionVariant;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class Cx extends class_1826 implements Cr {
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private final String girlId;

   public class_2960 guiModelId() {
      return new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","item/","_spawn_egg_gui">(this.girlId)
      );
   }

   public void registerControllers(ControllerRegistrar controllers) {
   }

   @Override
   public String getGirlId() {
      return this.girlId;
   }

   public boolean hasFlatIcon() {
      return !"marie".equals(this.girlId)
         && !"elora".equals(this.girlId)
         && !"lucia".equals(this.girlId)
         && !"malo".equals(this.girlId)
         && !"renamon".equals(this.girlId)
         && !"roxy".equals(this.girlId)
         && !"miko".equals(this.girlId)
         && !"nile".equals(this.girlId)
         && !"sammy".equals(this.girlId)
         && !"poppi".equals(this.girlId)
         && !"celestia".equals(this.girlId)
         && !"ballora".equals(this.girlId)
         && !"ffreddy".equals(this.girlId)
         && !"ffoxy".equals(this.girlId)
         && !"lolbit".equals(this.girlId)
         && !"tangle".equals(this.girlId)
         && !Set.of("ankha", "vilma", "eliza", "enni", "fluttershy", "rorre", "tsira", "ari", "siera").contains(this.girlId);
   }

   public Cx(class_1299<? extends class_1308> type, int primaryColor, int secondaryColor, String girlId, class_1793 settings) {
      super(type, primaryColor, secondaryColor, settings);
      this.girlId = girlIdx;
   }

   public class_1271<class_1799> method_7836(class_1937 world, class_1657 player, class_1268 hand) {
      class_1799 var4 = player.method_5998(hand);
      if (this.refuseWithoutDlc(world, player)) {
         return class_1271.method_22431(var4);
      } else {
         class_3965 var5 = method_7872(world, player, class_242.field_1345);
         if (var5.method_17783() != class_240.field_1332) {
            return class_1271.method_22430(var4);
         } else if (world.field_9236) {
            return class_1271.method_22427(var4);
         } else {
            class_2338 var6 = var5.method_17777();
            if (!(world.method_8320(var6).method_26204() instanceof class_2404)) {
               return class_1271.method_22430(var4);
            } else if (world.method_8505(player, var6) && player.method_7343(var6, var5.method_17780(), var4)) {
               class_1297 var7 = this.method_8015(var4.method_7969()).method_5894((class_3218)world, var4, player, var6, class_3730.field_16465, false, false);
               if (var7 == null) {
                  return class_1271.method_22430(var4);
               } else {
                  this.activate(var7, player);
                  if (!player.method_31549().field_7477) {
                     var4.method_7934(1);
                  }

                  player.method_7259(class_3468.field_15372.method_14956(this));
                  world.method_43275(player, class_5712.field_28738, var7.method_19538());
                  return class_1271.method_22428(var4);
               }
            } else {
               return class_1271.method_22431(var4);
            }
         }
      }
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   private boolean refuseWithoutDlc(class_1937 world, class_1657 player) {
      for (CompanionVariant var6 : CompanionVariant.values()) {
         if (var6.getId().equals(this.girlId)) {
            if (var6.isAvailable()) {
               return false;
            }

            if (!world.field_9236 && player != null) {
               player.method_7353(class_2561.method_43469("bonfie.dlc.girl_missing", new Object[]{var6.getDisplayName()}), true);
            }

            return true;
         }
      }

      return false;
   }

   private void activate(class_1297 entity, class_1657 player) {
      if (entity instanceof GirlEntity var3) {
         var3.activateForOwner(player);
         if (player instanceof class_3222 var4) {
            e.grant(var4, e.PROGRESS);
         }
      }
   }

   public class_1269 method_7884(class_1838 context) {
      class_1937 var2 = context.method_8045();
      if (this.refuseWithoutDlc(var2, context.method_8036())) {
         return class_1269.field_5814;
      } else if (var2.field_9236) {
         return class_1269.field_5812;
      } else {
         class_1799 var3 = context.method_8041();
         class_2338 var4 = context.method_8037();
         class_2350 var5 = context.method_8038();
         if (var2.method_8320(var4).method_27852(class_2246.field_10260)) {
            return super.method_7884(context);
         } else {
            class_2338 var6 = var2.method_8320(var4).method_26220(var2, var4).method_1110() ? var4 : var4.method_10093(var5);
            class_1297 var7 = this.method_8015(var3.method_7969())
               .method_5894(
                  (class_3218)var2, var3, context.method_8036(), var6, class_3730.field_16465, true, !var4.equals(var6) && var5 == class_2350.field_11036
               );
            if (var7 != null) {
               this.activate(var7, context.method_8036());
               var3.method_7934(1);
               var2.method_33596(context.method_8036(), class_5712.field_28738, var4);
            }

            return class_1269.field_21466;
         }
      }
   }
}
