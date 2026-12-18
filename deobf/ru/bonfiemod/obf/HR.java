package ru.bonfiemod.obf;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_3218;
import net.minecraft.class_3562;
import net.minecraft.class_3568;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;
import org.slf4j.LoggerFactory;

public final class HR {
   private static int light(class_2168 source) {
      class_2338 var1 = class_2338.method_49638(source.method_9222());
      class_3568 var2 = source.method_9225().method_22336();
      int var3 = var2.method_15562(class_1944.field_9284).method_15543(var1);
      int var4 = var2.method_15562(class_1944.field_9282).method_15543(var1);
      source.method_9226(() -> class_2561.method_43470(var1.method_23854() + var3 + var4), false);
      return 1;
   }

   private static int lightScan(class_2168 source) {
      class_3218 var1 = source.method_9225();
      class_3562 var2 = var1.method_22336().method_15562(class_1944.field_9284);
      class_1923 var3 = new class_1923(class_2338.method_49638(source.method_9222()));
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      String var10 = "";
      class_2339 var11 = new class_2339();

      for (int var12 = var3.field_9180 - 5; var12 <= var3.field_9180 + 5; var12++) {
         for (int var13 = var3.field_9181 - 5; var13 <= var3.field_9181 + 5; var13++) {
            if (var1.method_8393(var13, var12)) {
               var4++;
               class_2818 var14 = var1.method_8497(var13, var12);

               for (int var15 = 0; var15 < 16; var15++) {
                  for (int var16 = 0; var16 < 16; var16++) {
                     int var17 = (var13 << 4) + var16;
                     int var18 = (var12 << 4) + var15;
                     int var19 = var1.method_31600();

                     while (var19 > var1.method_31607() && var14.method_8320(var11.method_10103(var17, var19 - 1, var18)).method_26215()) {
                        var19--;
                     }

                     int var20 = var19;

                     while (var20 > var1.method_31607() && !var14.method_8320(var11.method_10103(var17, var20 - 1, var18)).method_26227().method_15769()) {
                        var20--;
                     }

                     if (var14.method_12005(class_2903.field_13202, var16, var15) + 1 != var19) {
                        var9++;
                     }

                     var5++;
                     if (var2.method_15543(var11.method_10103(var17, var19, var18)) < 15 && var6++ == 0) {
                        var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","top ">(var11.method_23854());
                     }

                     int var21 = var19 - var20;
                     if (var21 > 0 && var21 <= 12) {
                        var8++;
                        if (var2.method_15543(var11.method_10103(var17, var20, var18)) == 0 && var7++ == 0 && var10.isEmpty()) {
                           var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","floor ">(var11.method_23854());
                        }
                     }
                  }
               }
            }
         }
      }

      String var22 = ""
         + var4
         + var5
         + var6
         + var8
         + var7
         + var9
         + (var10.isEmpty() ? "" : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001"," first ">(var10));
      source.method_9226(() -> class_2561.method_43470(var22), false);
      return 1;
   }

   private static int regen(class_2168 source) {
      String var1 = In.girlOf(source.method_9225());
      if (var1 == null) {
         source.method_9213(class_2561.method_43470("not a virtual space"));
         return 0;
      } else {
         try {
            If.start(source.method_9211(), var1, null);
         } catch (RuntimeException var3) {
            LoggerFactory.getLogger("bonfie").error("debug regen", var3);
            throw var3;
         }

         source.method_9226(
            () -> class_2561.method_43470(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","regen ">(var1)), false
         );
         return 1;
      }
   }

   private static int where(class_2168 source) {
      class_3218 var1 = source.method_9225();
      if (!(var1.method_14178().method_12129() instanceof Ju var2)) {
         source.method_9213(class_2561.method_43470("not a virtual space"));
         return 0;
      } else {
         Kd var11 = var2.terrain();
         JW var4 = var11.layout;
         StringBuilder var5 = new StringBuilder(var2.girl() + Ir.seedOf(var2.girl()));
         if (var4.volcano != null) {
            int var6 = (int)var4.volcano.x();
            int var7 = (int)var4.volcano.z();
            var5.append("\nvolcano ")
               .append(var6)
               .append(' ')
               .append(var11.at(var6, var7).ground)
               .append(' ')
               .append(var7)
               .append(" lava ")
               .append(var4.lavaLevel);
         }

         if (var4.river != null) {
            int var12 = (int)var4.river.xs[var4.river.xs.length / 2];
            int var21 = (int)var4.river.zs[var4.river.zs.length / 2];
            var5.append("\nriver ").append(var12).append(' ').append(var11.at(var12, var21).ground).append(' ').append(var21);
         }

         for (JV var22 : var4.waterfalls) {
            var5.append("\nwaterfall top ")
               .append(var22.x())
               .append(' ')
               .append(var11.at(var22.x(), var22.z()).water)
               .append(' ')
               .append(var22.z())
               .append(" land ")
               .append(var22.landX())
               .append(' ')
               .append(var22.landZ());
         }

         for (JQ var23 : var4.ponds) {
            var5.append("\npond ")
               .append((int)var23.x)
               .append(' ')
               .append(var23.level)
               .append(' ')
               .append((int)var23.z)
               .append(" kind ")
               .append(var23.water)
               .append(" r ")
               .append((int)var23.radius);
         }

         if (var4.lake != null) {
            var5.append("\nlake ")
               .append((int)var4.lake.x)
               .append(' ')
               .append(var4.lake.level)
               .append(' ')
               .append((int)var4.lake.z)
               .append(" kind ")
               .append(var4.lake.water)
               .append(" r ")
               .append((int)var4.lake.radius);
         }

         for (JQ var24 : var4.muds) {
            var5.append("\nmud ").append((int)var24.x).append(' ').append(var24.level).append(' ').append((int)var24.z);
         }

         for (JS var25 : var4.rockGardens) {
            var5.append("\ngarden ").append(var25.x()).append(' ').append(var11.at(var25.x(), var25.z()).ground).append(' ').append(var25.z());
         }

         for (JS var26 : var4.stoneCircles) {
            var5.append("\ncircle ").append(var26.x()).append(' ').append(var11.at(var26.x(), var26.z()).ground).append(' ').append(var26.z());
         }

         for (JS var27 : var4.mangroves) {
            var5.append("\nmangrove ").append(var27.x()).append(' ').append(var11.at(var27.x(), var27.z()).ground).append(' ').append(var27.z());
         }

         for (JO var28 : var4.geysers) {
            Kc var8 = var11.at(var28.x(), var28.z());
            var5.append("\ngeyser ").append(var28.x()).append(' ').append(var8.ground).append(' ').append(var28.z());
         }

         String[] var20 = new String[]{"camp", "ruins", "statues", "citadel", "mine", "palace", "tomb", "bear", "sacred"};
         List var29 = List.of(var4.camps, var4.ruins, var4.statues, var4.citadels, var4.mines, var4.palaces, var4.tombs, var4.bearDens, var4.sacredTrees);

         for (int var30 = 0; var30 < var20.length; var30++) {
            for (JS var10 : (List)var29.get(var30)) {
               var5.append('\n')
                  .append(var20[var30])
                  .append(' ')
                  .append(var10.x())
                  .append(' ')
                  .append(var11.at(var10.x(), var10.z()).ground)
                  .append(' ')
                  .append(var10.z());
            }
         }

         var5.append('\n').append(JH.summary(var11));
         source.method_9226(() -> class_2561.method_43470(var5.toString()), false);
         return 1;
      }
   }

   private static int set(class_2168 source, String id, int value) {
      String var3 = In.girlOf(source.method_9225());
      Ib var4 = null;

      for (Ib var8 : Ib.values()) {
         if (var8.id.equals(id)) {
            var4 = var8;
         }
      }

      if (var3 != null && var4 != null) {
         Ir var9 = Ir.get(source.method_9211());
         Iq var10 = var9.space(var3);
         if (var10 == null) {
            return 0;
         } else {
            var10.settings.set(var4, value);
            var9.method_80();
            IB.changed(source.method_9211(), var3);
            int var11 = var10.settings.get(var4);
            source.method_9226(() -> class_2561.method_43470(var3 + id + var11), false);
            return 1;
         }
      } else {
         source.method_9213(
            class_2561.method_43470(
               var3 == null ? "not a virtual space" : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","no option ">(id)
            )
         );
         return 0;
      }
   }

   private HR() {
   }

   static void register() {
      CommandRegistrationCallback.EVENT
         .register(
            (CommandRegistrationCallback)(dispatcher, registry, environment) -> dispatcher.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("bonfie_virtual").requires(source -> source.method_9259(2)))
                  .then(
                     ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("debug")
                                    .then(class_2170.method_9247("where").executes(context -> where((class_2168)context.getSource()))))
                                 .then(class_2170.method_9247("light").executes(context -> light((class_2168)context.getSource()))))
                              .then(class_2170.method_9247("lightscan").executes(context -> lightScan((class_2168)context.getSource()))))
                           .then(class_2170.method_9247("regen").executes(context -> regen((class_2168)context.getSource()))))
                        .then(
                           class_2170.method_9247("set")
                              .then(
                                 class_2170.method_9244("option", StringArgumentType.word())
                                    .then(
                                       class_2170.method_9244("value", IntegerArgumentType.integer(0))
                                          .executes(
                                             context -> set(
                                                (class_2168)context.getSource(),
                                                StringArgumentType.getString(context, "option"),
                                                IntegerArgumentType.getInteger(context, "value")
                                             )
                                          )
                                    )
                              )
                        )
                  )
            )
         );
   }
}
