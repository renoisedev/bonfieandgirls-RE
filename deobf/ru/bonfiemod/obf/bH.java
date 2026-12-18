package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2750;
import net.minecraft.class_2754;
import net.minecraft.class_2756;
import net.minecraft.class_2769;
import net.minecraft.class_3419;
import net.minecraft.class_3965;
import net.minecraft.class_4538;
import net.minecraft.class_5712;
import net.minecraft.class_8177;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2689.class_2690;
import net.minecraft.class_4970.class_2251;
import org.jetbrains.annotations.Nullable;
import ru.bonfiemod.block.TallDoorSection;

public class bH extends class_2323 {
   public static final class_2754<TallDoorSection> SECTION = class_2754.method_11850("section", TallDoorSection.class);

   public void method_9612(class_2680 state, class_1937 world, class_2338 pos, class_2248 sourceBlock, class_2338 sourcePos, boolean notify) {
      if (sourceBlock != this) {
         class_2338 var7 = lowerPos(pos, state);
         boolean var8 = world.method_49803(var7) || world.method_49803(var7.method_10084()) || world.method_49803(var7.method_10086(2));
         if (var8 != (Boolean)state.method_11654(field_10940)) {
            if (var8 != (Boolean)state.method_11654(field_10945)) {
               this.playToggleSound(null, world, pos, var8);
               world.method_33596(null, var8 ? class_5712.field_28168 : class_5712.field_28169, pos);
            }

            this.writeWholeDoor(world, var7, (class_2680)((class_2680)state.method_11657(field_10940, var8)).method_11657(field_10945, var8));
         }
      }
   }

   protected void method_9515(class_2690<class_2248, class_2680> builder) {
      builder.method_11667(new class_2769[]{field_10938, field_10945, field_10941, field_10940, field_10946, SECTION});
   }

   public class_1269 method_9534(class_2680 state, class_1937 world, class_2338 pos, class_1657 player, class_1268 hand, class_3965 hit) {
      if (!this.method_51169().comp_1471()) {
         return class_1269.field_5811;
      } else {
         boolean var7 = !(Boolean)state.method_11654(field_10945);
         this.writeWholeDoor(world, lowerPos(pos, state), (class_2680)state.method_11657(field_10945, var7));
         this.playToggleSound(player, world, pos, var7);
         world.method_33596(player, var7 ? class_5712.field_28168 : class_5712.field_28169, pos);
         return class_1269.method_29236(world.field_9236);
      }
   }

   private class_2680 sectionState(class_2680 lower, TallDoorSection section) {
      return (class_2680)((class_2680)lower.method_11657(SECTION, section))
         .method_11657(field_10946, section == TallDoorSection.LOWER ? class_2756.field_12607 : class_2756.field_12609);
   }

   public bH(class_2251 settings, class_8177 blockSetType) {
      super(settings, blockSetType);
      this.method_9590(
         (class_2680)((class_2680)this.method_9564().method_11657(SECTION, TallDoorSection.LOWER)).method_11657(field_10946, class_2756.field_12607)
      );
   }

   private static class_2338 lowerPos(class_2338 pos, class_2680 state) {
      return pos.method_10087(((TallDoorSection)state.method_11654(SECTION)).ordinal());
   }

   private void writeWholeDoor(class_1937 world, class_2338 lower, class_2680 state) {
      for (TallDoorSection var7 : TallDoorSection.values()) {
         class_2338 var8 = lower.method_10086(var7.ordinal());
         class_2680 var9 = world.method_8320(var8);
         if (var9.method_27852(this)) {
            world.method_8652(var8, this.sectionState(state, var7), 10);
         }
      }
   }

   private void playToggleSound(@Nullable class_1297 entity, class_1937 world, class_2338 pos, boolean open) {
      world.method_45445(
         entity,
         pos,
         open ? this.method_51169().comp_1292() : this.method_51169().comp_1291(),
         class_3419.field_15245,
         1.0F,
         world.method_8409().method_43057() * 0.1F + 0.9F
      );
   }

   private class_2750 hingeSide(class_1750 ctx) {
      class_1937 var2 = ctx.method_8045();
      class_2338 var3 = ctx.method_8037();
      class_2350 var4 = ctx.method_8042();
      class_2350 var5 = var4.method_10160();
      class_2350 var6 = var4.method_10170();
      int var7 = 0;

      for (int var8 = 0; var8 < 3; var8++) {
         class_2338 var9 = var3.method_10086(var8).method_10093(var5);
         class_2338 var10 = var3.method_10086(var8).method_10093(var6);
         if (var2.method_8320(var9).method_26234(var2, var9)) {
            var7--;
         }

         if (var2.method_8320(var10).method_26234(var2, var10)) {
            var7++;
         }
      }

      class_2680 var19 = var2.method_8320(var3.method_10093(var5));
      class_2680 var20 = var2.method_8320(var3.method_10093(var6));
      boolean var21 = var19.method_27852(this) && var19.method_11654(SECTION) == TallDoorSection.LOWER;
      boolean var11 = var20.method_27852(this) && var20.method_11654(SECTION) == TallDoorSection.LOWER;
      if ((!var21 || var11) && var7 <= 0) {
         if ((!var11 || var21) && var7 >= 0) {
            int var12 = var4.method_10148();
            int var13 = var4.method_10165();
            class_243 var14 = ctx.method_17698();
            double var15 = var14.field_1352 - var3.method_10263();
            double var17 = var14.field_1350 - var3.method_10260();
            return var12 < 0 && !(var17 >= 0.5) || var12 > 0 && !(var17 <= 0.5) || var13 < 0 && !(var15 <= 0.5) || var13 > 0 && !(var15 >= 0.5)
               ? class_2750.field_12586
               : class_2750.field_12588;
         } else {
            return class_2750.field_12588;
         }
      } else {
         return class_2750.field_12586;
      }
   }

   public void method_10033(@Nullable class_1297 entity, class_1937 world, class_2680 state, class_2338 pos, boolean open) {
      if (state.method_27852(this) && (Boolean)state.method_11654(field_10945) != open) {
         this.writeWholeDoor(world, lowerPos(pos, state), (class_2680)state.method_11657(field_10945, open));
         this.playToggleSound(entity, world, pos, open);
         world.method_33596(entity, open ? class_5712.field_28168 : class_5712.field_28169, pos);
      }
   }

   public void method_9576(class_1937 world, class_2338 pos, class_2680 state, class_1657 player) {
      if (!world.field_9236 && player.method_7337()) {
         TallDoorSection var5 = (TallDoorSection)state.method_11654(SECTION);
         if (var5 != TallDoorSection.LOWER) {
            class_2338 var6 = lowerPos(pos, state);
            class_2680 var7 = world.method_8320(var6);
            if (var7.method_27852(this) && var7.method_11654(SECTION) == TallDoorSection.LOWER) {
               world.method_8652(var6, class_2246.field_10124.method_9564(), 35);
               world.method_8444(player, 2001, var6, class_2248.method_9507(var7));
            }
         }
      }

      super.method_9576(world, pos, state, player);
   }

   @Nullable
   public class_2680 method_9605(class_1750 ctx) {
      class_2338 var2 = ctx.method_8037();
      class_1937 var3 = ctx.method_8045();
      if (var2.method_10264() >= var3.method_31600() - 2) {
         return null;
      } else if (!var3.method_8320(var2.method_10084()).method_26166(ctx)) {
         return null;
      } else if (!var3.method_8320(var2.method_10086(2)).method_26166(ctx)) {
         return null;
      } else {
         boolean var4 = var3.method_49803(var2) || var3.method_49803(var2.method_10084()) || var3.method_49803(var2.method_10086(2));
         return (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)this.method_9564().method_11657(field_10938, ctx.method_8042()))
                        .method_11657(field_10941, this.hingeSide(ctx)))
                     .method_11657(field_10940, var4))
                  .method_11657(field_10945, var4))
               .method_11657(field_10946, class_2756.field_12607))
            .method_11657(SECTION, TallDoorSection.LOWER);
      }
   }

   public boolean method_9558(class_2680 state, class_4538 world, class_2338 pos) {
      class_2338 var4 = pos.method_10074();
      class_2680 var5 = world.method_8320(var4);
      return state.method_11654(SECTION) == TallDoorSection.LOWER ? var5.method_26206(world, var4, class_2350.field_11036) : var5.method_27852(this);
   }

   public void method_9567(class_1937 world, class_2338 pos, class_2680 state, class_1309 placer, class_1799 stack) {
      world.method_8652(pos.method_10086(2), this.sectionState(state, TallDoorSection.UPPER), 18);
      world.method_8652(pos.method_10084(), this.sectionState(state, TallDoorSection.MIDDLE), 3);
   }

   public class_2680 method_9559(class_2680 state, class_2350 direction, class_2680 neighborState, class_1936 world, class_2338 pos, class_2338 neighborPos) {
      if (direction.method_10166() != class_2351.field_11052) {
         return state;
      } else {
         TallDoorSection var7 = (TallDoorSection)state.method_11654(SECTION);
         boolean var8 = direction == class_2350.field_11036;
         TallDoorSection var9 = var8 ? var7.above() : var7.below();
         if (var9 != null) {
            return neighborState.method_27852(this) && neighborState.method_11654(SECTION) == var9
               ? (class_2680)((class_2680)((class_2680)((class_2680)state.method_11657(field_10938, (class_2350)neighborState.method_11654(field_10938)))
                        .method_11657(field_10945, (Boolean)neighborState.method_11654(field_10945)))
                     .method_11657(field_10941, (class_2750)neighborState.method_11654(field_10941)))
                  .method_11657(field_10940, (Boolean)neighborState.method_11654(field_10940))
               : class_2246.field_10124.method_9564();
         } else {
            return !var8 && !state.method_26184(world, pos) ? class_2246.field_10124.method_9564() : state;
         }
      }
   }
}
