package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.class_1765;
import net.minecraft.class_1792;
import net.minecraft.class_1822;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2323;
import net.minecraft.class_2349;
import net.minecraft.class_2354;
import net.minecraft.class_2362;
import net.minecraft.class_2397;
import net.minecraft.class_2440;
import net.minecraft.class_2465;
import net.minecraft.class_2473;
import net.minecraft.class_2482;
import net.minecraft.class_2498;
import net.minecraft.class_2508;
import net.minecraft.class_2510;
import net.minecraft.class_2533;
import net.minecraft.class_2551;
import net.minecraft.class_2960;
import net.minecraft.class_3619;
import net.minecraft.class_3620;
import net.minecraft.class_4719;
import net.minecraft.class_7707;
import net.minecraft.class_7713;
import net.minecraft.class_7715;
import net.minecraft.class_8177;
import net.minecraft.class_1792.class_1793;
import net.minecraft.class_2440.class_2441;

public final class KH {
   public final class_2248 hangingSign;
   public final class_2248 stairs;
   public final class_2248 sign;
   public final class_2248 pressurePlate;
   public final class_2248 strippedWood;
   public final class_2248 door;
   public final class_2248 slab;
   public final class_2248 fence;
   public final class_2248 sapling;
   public final class_2248 fenceGate;
   public final Kw fruit;
   public final class_2248 wallSign;
   public final class_2248 planks;
   public final class_2248 wood;
   public final class_8177 setType;
   public final String id;
   public final class_2248 pottedSapling;
   public final class_4719 woodType;
   public final class_2248 wallHangingSign;
   public final class_2248 trapdoor;
   public final class_2248 leaves;
   public final class_2248 button;
   public final class_2248 strippedLog;
   public final class_2248 log;

   public List<class_2248> creative() {
      return List.of(
         this.log,
         this.wood,
         this.strippedLog,
         this.strippedWood,
         this.planks,
         this.stairs,
         this.slab,
         this.fence,
         this.fenceGate,
         this.door,
         this.trapdoor,
         this.pressurePlate,
         this.button,
         this.sign,
         this.hangingSign,
         this.leaves,
         this.sapling
      );
   }

   KH(String id, boolean cherry, class_3620 bark, class_3620 inner, class_3620 foliage, KE kind) {
      this(id, cherry, bark, inner, foliage, kind, null);
   }

   KH(String id, boolean cherry, class_3620 bark, class_3620 inner, class_3620 foliage, KE kind, Supplier<class_1792> fruitItem) {
      this.id = id;
      class_8177 var8 = cherry ? class_8177.field_42827 : class_8177.field_42823;
      class_4719 var9 = cherry ? class_4719.field_42837 : class_4719.field_21676;
      this.setType = BlockSetTypeBuilder.copyOf(var8).register(new class_2960("bonfie", id));
      this.woodType = WoodTypeBuilder.copyOf(var9).register(new class_2960("bonfie", id), this.setType);
      this.log = KI.block(
         (id) + "_log",
         new class_2465(KI.like(cherry ? class_2246.field_42729 : class_2246.field_10431).mapColor(bark))
      );
      this.strippedLog = KI.block(
         "stripped_" + (id) + "_log",
         new class_2465(KI.like(cherry ? class_2246.field_42732 : class_2246.field_10519).mapColor(inner))
      );
      this.wood = KI.block(
         (id) + "_wood",
         new class_2465(KI.like(cherry ? class_2246.field_42733 : class_2246.field_10126).mapColor(bark))
      );
      this.strippedWood = KI.block(
         "stripped_" + (id) + "_wood",
         new class_2465(KI.like(cherry ? class_2246.field_42730 : class_2246.field_10250).mapColor(inner))
      );
      this.planks = KI.block(
         (id) + "_planks",
         new class_2248(KI.like(cherry ? class_2246.field_42751 : class_2246.field_10161).mapColor(inner))
      );
      this.slab = KI.block(
         (id) + "_slab",
         new class_2482(KI.like(cherry ? class_2246.field_42746 : class_2246.field_10119).mapColor(inner))
      );
      this.stairs = KI.block(
         (id) + "_stairs",
         new class_2510(this.planks.method_9564(), KI.like(cherry ? class_2246.field_42744 : class_2246.field_10563).mapColor(inner))
      );
      this.fence = KI.block(
         (id) + "_fence",
         new class_2354(KI.like(cherry ? class_2246.field_42747 : class_2246.field_10620).mapColor(inner))
      );
      this.fenceGate = KI.block(
         (id) + "_fence_gate",
         new class_2349(KI.like(cherry ? class_2246.field_42745 : class_2246.field_10188).mapColor(inner), this.woodType)
      );
      this.door = KI.register(
         (id) + "_door",
         new class_2323(KI.like(cherry ? class_2246.field_42748 : class_2246.field_10149).mapColor(inner).nonOpaque(), this.setType)
      );
      KI.item((id) + "_door", new class_1765(this.door, new class_1793()));
      this.trapdoor = KI.block(
         (id) + "_trapdoor",
         new class_2533(
            KI.like(cherry ? class_2246.field_42740 : class_2246.field_10137).mapColor(inner).nonOpaque().allowsSpawning((state, world, pos, type) -> false),
            this.setType
         )
      );
      this.button = KI.block(
         (id) + "_button",
         new class_2269(KI.like(cherry ? class_2246.field_42743 : class_2246.field_10057), this.setType, 30, true)
      );
      this.pressurePlate = KI.block(
         (id) + "_pressure_plate",
         new class_2440(class_2441.field_11361, KI.like(cherry ? class_2246.field_42737 : class_2246.field_10484).mapColor(inner), this.setType)
      );
      this.sign = KI.register(
         (id) + "_sign",
         new class_2508(KI.like(cherry ? class_2246.field_42735 : class_2246.field_10121).mapColor(inner), this.woodType)
      );
      this.wallSign = KI.register(
         (id) + "_wall_sign",
         new class_2551(KI.like(cherry ? class_2246.field_42736 : class_2246.field_10187).mapColor(inner).dropsLike(this.sign), this.woodType)
      );
      KI.item(
         (id) + "_sign",
         new class_1822(new class_1793().method_7889(16), this.sign, this.wallSign)
      );
      this.hangingSign = KI.register(
         (id) + "_hanging_sign",
         new class_7713(KI.like(cherry ? class_2246.field_42738 : class_2246.field_40262).mapColor(inner), this.woodType)
      );
      this.wallHangingSign = KI.register(
         (id) + "_wall_hanging_sign",
         new class_7715(KI.like(cherry ? class_2246.field_42739 : class_2246.field_40272).mapColor(inner).dropsLike(this.hangingSign), this.woodType)
      );
      KI.item(
         (id) + "_hanging_sign",
         new class_7707(this.hangingSign, this.wallHangingSign, new class_1793().method_7889(16))
      );
      KC.SIGNS.add(this.sign);
      KC.SIGNS.add(this.wallSign);
      KC.HANGING_SIGNS.add(this.hangingSign);
      KC.HANGING_SIGNS.add(this.wallHangingSign);
      FabricBlockSettings var10 = KI.like(cherry ? class_2246.field_42731 : class_2246.field_10503)
         .mapColor(foliage)
         .nonOpaque()
         .allowsSpawning((state, world, pos, type) -> false)
         .suffocates((state, world, pos) -> false)
         .blockVision((state, world, pos) -> false);
      if (fruitItem != null) {
         this.fruit = (Kw)KI.register(
            (id) + "_fruit",
            new Kw(
               FabricBlockSettings.create()
                  .mapColor(foliage)
                  .noCollision()
                  .strength(0.2F)
                  .ticksRandomly()
                  .sounds(class_2498.field_17579)
                  .nonOpaque()
                  .pistonBehavior(class_3619.field_15971),
               fruitItem,
               KI.FRUIT_SHAPES
            )
         );
         this.leaves = KI.block((id) + "_leaves", new Kx(var10, this.fruit));
      } else {
         this.fruit = null;
         this.leaves = KI.block((id) + "_leaves", new class_2397(var10));
      }

      this.sapling = KI.block(
         (id) + "_sapling",
         new class_2473(new KB(kind), KI.like(cherry ? class_2246.field_42727 : class_2246.field_10394).mapColor(foliage))
      );
      this.pottedSapling = KI.register(
         "potted_" + (id) + "_sapling",
         new class_2362(this.sapling, KI.like(class_2246.field_10468))
      );
   }
}
