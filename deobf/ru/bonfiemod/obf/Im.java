package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.class_1299;
import net.minecraft.class_1311;
import net.minecraft.class_1621;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_2378;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_4048;
import net.minecraft.class_7923;
import net.minecraft.class_1792.class_1793;

public final class Im {
   public static final class_1792 EGG = (class_1792)class_2378.method_10230(
      class_7923.field_41178, new class_2960("bonfie", "virtual_slime_spawn_egg"), new class_1826(Im.TYPE, 5232836, 2789254, new class_1793())
   );
   public static final class_1299<Il> TYPE = (class_1299<Il>)class_2378.method_10230(
      class_7923.field_41177,
      new class_2960("bonfie", "virtual_slime"),
      FabricEntityTypeBuilder.create(class_1311.field_6294, Il::new).dimensions(class_4048.method_18385(0.52F, 0.52F)).trackRangeChunks(8).build()
   );

   private Im() {
   }

   static void register() {
      FabricDefaultAttributeRegistry.register(TYPE, Il.attributes());
      ItemGroupEvents.modifyEntriesEvent(Iu.KEY)
         .register(
            (ModifyEntries)entries -> {
               for (int var1 = 0; var1 < Il.COLORS.length; var1++) {
                  class_1799 var2 = new class_1799(EGG);
                  var2.method_7911("EntityTag").method_10569("SlimeColor", var1);
                  String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","item.bonfie.virtual_slime_spawn_egg.">(
                     Il.COLORS[var1]
                  );
                  var2.method_7977(class_2561.method_43471(var3));
                  entries.method_45420(var2);
               }
            }
         );
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (entity.method_5864() == class_1299.field_6069 && !entity.method_16914() && In.isVirtual(world)) {
            if (((class_1621)entity).method_7152() <= 1) {
               world.method_8503().execute(() -> {
                  if (!entity.method_31481()) {
                     Il var2 = (Il)TYPE.method_5883(world);
                     if (var2 != null) {
                        var2.method_5808(entity.method_23317(), entity.method_23318(), entity.method_23321(), entity.method_36454(), 0.0F);
                        var2.setColor(world.method_8409().method_43048(Il.COLORS.length));
                        entity.method_31472();
                        world.method_8649(var2);
                     }
                  }
               });
            }
         }
      });
   }
}
