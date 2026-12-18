package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_124;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.bP;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimatableManager;

public class bO extends class_2586 implements GeoBlockEntity {
   static final int LINES = 20;
   final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   int nextGesture = 200;
   static final String[] GESTURES = new String[]{
      "animation.bonfie.wave", "animation.bonfie.wink", "animation.bonfie.nod_smile", "animation.bonfie.laugh", "animation.bonfie.think_pose"
   };
   int nextLine = 600;

   public void registerControllers(ControllerRegistrar controllers) {
      AnimationController<bO> var2 = new AnimationController(this, "hologram", 6, this::idle);

      for (String var6 : GESTURES) {
         var2.triggerableAnim(var6, RawAnimation.begin().thenPlay(var6));
      }

      controllers.add(new AnimationController[]{var2});
   }

   static String nameKey(String girl) {
      return "entity.bonfie." + (girl);
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object blockEntity) {
      return this.field_11863 == null ? 0.0 : this.field_11863.method_8510();
   }

   static String lineKey(String string, int n) {
        if (string.equals("nyx") || string.equals("skelliga") || string.equals("kaboom")) {
            return ("bonfie.mob." + ((String)string) + ".inner.presence");
        }
        return ("bonfie.inner.hologram." + ((String)string) + "." + ((int)n));
    }

   public bO(class_2338 pos, class_2680 state) {
      super(bP.HOLOGRAM, pos, state);
   }

   PlayState idle(AnimationState<bO> state) {
      return state.setAndContinue(RawAnimation.begin().thenLoop("animation.bonfie.idle"));
   }

   public static void tick(class_1937 world, class_2338 pos, class_2680 state, bO be) {
      if (world instanceof class_3218 var4) {
         class_3222 var5 = null;

         for (class_3222 var7 : var4.method_18456()) {
            if (var7.method_5649(pos.method_10263() + 0.5, pos.method_10264() + 1.0, pos.method_10260() + 0.5) < 576.0) {
               var5 = var7;
               break;
            }
         }

         if (var5 != null) {
            if (--be.nextGesture <= 0) {
               be.nextGesture = 500 + var4.method_8409().method_43048(400);
               be.triggerAnim("hologram", GESTURES[var4.method_8409().method_43048(GESTURES.length)]);
            }

            if (--be.nextLine <= 0) {
               be.nextLine = 2200 + var4.method_8409().method_43048(1600);
               String var10 = LD.girlOfWorld(var4);
               int var11 = 1 + var4.method_8409().method_43048(20);
               class_5250 var8 = class_2561.method_43470("[")
                  .method_10852(class_2561.method_43471(nameKey(var10)))
                  .method_27693("] ")
                  .method_27692(class_124.field_1075);
               class_5250 var9 = class_2561.method_43471(lineKey(var10, var11)).method_27692(class_124.field_1068);
               var5.method_7353(var8.method_27661().method_10852(var9), false);
            }
         }
      }
   }
}
