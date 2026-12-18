package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.minecraft.class_1747;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;

public final class Iu {
   public static final class_1792 GEYSER_ITEM = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "virtual_geyser"), new class_1747(HS.GEYSER, new class_1793())
   );
   public static final int FIRST_VIRTUAL_DOOR = 11;
   public static final class_5321<class_1761> KEY = class_5321.method_29179(class_7923.field_44687.method_30517(), new class_2960("bonfie", "virtual_space"));
   public static final class_1761 GROUP = (class_1761)class_2378.method_39197(
      class_7923.field_44687,
      KEY,
      FabricItemGroup.builder()
         .method_47320(() -> new class_1799(KI.HEARTWOOD.sapling))
         .method_47321(class_2561.method_43471("itemGroup.bonfie.virtual_space"))
         .method_47324()
   );

   static void register() {
      ItemGroupEvents.modifyEntriesEvent(KEY).register((ModifyEntries)entries -> {
         for (int var1 = 0; var1 < KI.ALL.size(); var1++) {
            KH var2 = KI.ALL.get(var1);

            for (class_2248 var4 : var2.creative()) {
               entries.method_45421(var4);
            }

            entries.method_45421(bs.TALL_DOORS[11 + var1]);
         }

         entries.method_45421(KI.HEART_PETALS);
         entries.method_45421(KI.WILLOW_STRANDS);
         entries.method_45421(KI.LANTERN_FRUIT);
         entries.method_45421(KA.PEAR);
         entries.method_45421(KA.GOLDEN_PEAR);

         for (class_2248 var8 : Kj.SMALL_FLOWERS) {
            entries.method_45421(var8);
         }

         entries.method_45421(Kj.CLOUD_BUSH);
         entries.method_45421(Kj.CRYSTAL_CLOVER);
         entries.method_45421(Kj.DEWDROP_FERN);
         entries.method_45421(Kj.SUGARBERRY_SHRUB);
         entries.method_45421(Kj.GLOWCAP_CLUSTER);
         entries.method_45421(Kj.CATTAIL);
         entries.method_45421(Kj.SKY_LOTUS);
         EO.WATERS.forEach(water -> entries.method_45421(water.bucket));
         entries.method_45421(EM.BUCKET);
         entries.method_45421(GEYSER_ITEM);

         for (IC var9 : ID.ALL) {
            entries.method_45421(var9.slab());
            entries.method_45421(var9.stairs());
         }

         for (Is var10 : It.ALL) {
            for (class_2248 var12 : var10.all()) {
               entries.method_45421(var12);
            }
         }
      });
   }

   private Iu() {
   }
}
