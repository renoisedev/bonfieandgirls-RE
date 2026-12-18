package ru.bonfiemod.obf;

import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.core.util.Vec3f;
import java.lang.invoke.StringConcatFactory;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_742;
import org.jetbrains.annotations.NotNull;

@Environment(EnvType.CLIENT)
public final class fG implements IAnimation {
   private final float[] tmp = new float[3];
   public static final int PRIORITY = 950;
   private final class_742 player;

   public void setupAnim(float tickDelta) {
   }

   public void tick() {
      this.player.method_5636(this.player.method_36454());
      this.player.field_6220 = this.player.field_5982;
   }

   private fH binding() {
      fH var1 = fI.of(this.player.method_5628());
      if (var1 != null && var1.actor() >= 0 && var1.actor() < var1.anim().actors.size()) {
         return var1.anim().actors.get(var1.actor()).isPlayer() ? var1 : null;
      } else {
         return null;
      }
   }

   private static float rad(float deg) {
      return (float)Math.toRadians(deg);
   }

   @NotNull
   public Vec3f get3DTransform(@NotNull String part, @NotNull TransformType type, float tickDelta, @NotNull Vec3f value0) {
      fH var5 = this.binding();
      if (var5 == null) {
         return value0;
      } else {
         se var6 = var5.anim().actors.get(var5.actor());
         float var7 = sm.clipTime(var5.anim(), var5.seconds().getAsDouble());
         boolean var8 = var6.clean && !part.equals("head");
         switch (type) {
            case ROTATION:
               sf var12 = var6.bones.get(part);
               if (var12 != null && sm.sample(var12.rotation, var7, this.tmp)) {
                  Vec3f var10 = new Vec3f(rad(this.tmp[0]), rad(this.tmp[1]), rad(this.tmp[2]));
                  return var6.clean ? var10 : value0.add(var10);
               }

               return var8 ? Vec3f.ZERO : value0;
            case POSITION:
               sf var11 = var6.bones.get(part);
               if (var11 != null && sm.sample(var11.position, var7, this.tmp)) {
                  if (part.equals("body")) {
                     return value0.add(new Vec3f(this.tmp[0] / 16.0F, this.tmp[1] / 16.0F, -this.tmp[2] / 16.0F));
                  }

                  return value0.add(new Vec3f(-this.tmp[0], -this.tmp[1], -this.tmp[2]));
               }

               return value0;
            case BEND:
               sf var9 = var6.bones.get(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_bend">(part));
               if (var9 != null && sm.sample(var9.rotation, var7, this.tmp)) {
                  return new Vec3f(rad(this.tmp[1]), rad(this.tmp[0]), 0.0F);
               }

               return var8 ? Vec3f.ZERO : value0;
            default:
               return value0;
         }
      }
   }

   public fG(class_742 player) {
      this.player = playerx;
   }

   public boolean isActive() {
      return this.binding() != null;
   }
}
