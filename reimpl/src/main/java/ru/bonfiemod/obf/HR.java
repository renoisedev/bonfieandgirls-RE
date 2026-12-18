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
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.Iterator;
import net.minecraft.class_1937;
import net.minecraft.class_2374;
import net.minecraft.class_2902;
import ru.bonfiemod.obf.IB;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.If;
import ru.bonfiemod.obf.In;
import ru.bonfiemod.obf.Iq;
import ru.bonfiemod.obf.Ir;
import ru.bonfiemod.obf.JH;
import ru.bonfiemod.obf.JO;
import ru.bonfiemod.obf.JQ;
import ru.bonfiemod.obf.JS;
import ru.bonfiemod.obf.JV;
import ru.bonfiemod.obf.JW;
import ru.bonfiemod.obf.Ju;
import ru.bonfiemod.obf.Kc;
import ru.bonfiemod.obf.Kd;

public final class HR {
   static int light(class_2168 source) {
      class_2338 var1 = class_2338.method_49638(source.method_9222());
      class_3568 var2 = source.method_9225().method_22336();
      int var3 = var2.method_15562(class_1944.field_9284).method_15543(var1);
      int var4 = var2.method_15562(class_1944.field_9282).method_15543(var1);
      source.method_9226(() -> class_2561.method_43470(var1.method_23854() + var3 + var4), false);
      return 1;
   }

   static int lightScan(class_2168 class_21682) {
        class_3218 class_32182 = class_21682.method_9225();
        class_3562 class_35622 = class_32182.method_22336().method_15562(class_1944.field_9284);
        class_1923 class_19232 = new class_1923(class_2338.method_49638((class_2374)class_21682.method_9222()));
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        Object object = "";
        class_2338.class_2339 class_23392 = new class_2338.class_2339();
        for (int i = class_19232.field_9180 - 5; i <= class_19232.field_9180 + 5; ++i) {
            for (int j = class_19232.field_9181 - 5; j <= class_19232.field_9181 + 5; ++j) {
                if (!class_32182.method_8393(j, i)) continue;
                ++n;
                class_2818 class_28182 = class_32182.method_8497(j, i);
                for (int k = 0; k < 16; ++k) {
                    for (int i2 = 0; i2 < 16; ++i2) {
                        int n7;
                        int n8;
                        int n9;
                        int n10 = (j << 4) + i2;
                        int n11 = (i << 4) + k;
                        for (n9 = class_32182.method_31600(); n9 > class_32182.method_31607() && class_28182.method_8320((class_2338)class_23392.method_10103(n10, n9 - 1, n11)).method_26215(); --n9) {
                        }
                        for (n8 = n9; n8 > class_32182.method_31607() && !class_28182.method_8320((class_2338)class_23392.method_10103(n10, n8 - 1, n11)).method_26227().method_15769(); --n8) {
                        }
                        if (class_28182.method_12005(class_2902.class_2903.field_13202, i2, k) + 1 != n9) {
                            ++n6;
                        }
                        ++n2;
                        if (class_35622.method_15543((class_2338)class_23392.method_10103(n10, n9, n11)) < 15 && n3++ == 0) {
                            object = ("top " + ((String)class_23392.method_23854()));
                        }
                        if ((n7 = n9 - n8) <= 0 || n7 > 12) continue;
                        ++n5;
                        if (class_35622.method_15543((class_2338)class_23392.method_10103(n10, n8, n11)) != 0 || n4++ != 0 || !((String)object).isEmpty()) continue;
                        object = ("floor " + ((String)class_23392.method_23854()));
                    }
                }
            }
        }
        String callSite = ("lightscan chunks=" + ((int)n) + " columns=" + ((int)n2) + " dimTop=" + (n3) + " waterFloors=" + (n5) + " darkFloor=" + (n4) + " heightmapOff=" + (n6) + ((String)(((String)object).isEmpty() ? "" : (" first " + ((String)object)))));
        class_21682.method_9226(() -> class_2561.method_43470(callSite), false);
        return 1;
    }

   static int regen(class_2168 source) {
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
            () -> class_2561.method_43470("regen " + (var1)), false
         );
         return 1;
      }
   }

   static int where(class_2168 class_21682) {
        int n;
        int n2;
        class_3218 class_32182 = class_21682.method_9225();
        Object object = class_32182.method_14178().method_12129();
        if (!(object instanceof Ju)) {
            class_21682.method_9213((class_2561)class_2561.method_43470((String)"not a virtual space"));
            return 0;
        }
        Ju ju = (Ju)((Object)object);
        object = ju.terrain();
        JW jW = ((Kd)object).layout;
        StringBuilder stringBuilder = new StringBuilder((String)((Object)("virtual " + ((String)ju.girl()) + " seed " + ((long)Ir.seedOf(ju.girl())))));
        if (jW.volcano != null) {
            n2 = (int)jW.volcano.x();
            n = (int)jW.volcano.z();
            stringBuilder.append("\nvolcano ").append(n2).append(' ').append(((Kd)object).at((int)n2, (int)n).ground).append(' ').append(n).append(" lava ").append(jW.lavaLevel);
        }
        if (jW.river != null) {
            n2 = (int)jW.river.xs[jW.river.xs.length / 2];
            n = (int)jW.river.zs[jW.river.zs.length / 2];
            stringBuilder.append("\nriver ").append(n2).append(' ').append(((Kd)object).at((int)n2, (int)n).ground).append(' ').append(n);
        }
        for (JV jV : jW.waterfalls) {
            stringBuilder.append("\nwaterfall top ").append(jV.x()).append(' ').append(((Kd)object).at((int)jV.x(), (int)jV.z()).water).append(' ').append(jV.z()).append(" land ").append(jV.landX()).append(' ').append(jV.landZ());
        }
        for (JQ jQ : jW.ponds) {
            stringBuilder.append("\npond ").append((int)jQ.x).append(' ').append(jQ.level).append(' ').append((int)jQ.z).append(" kind ").append(jQ.water).append(" r ").append((int)jQ.radius);
        }
        if (jW.lake != null) {
            stringBuilder.append("\nlake ").append((int)jW.lake.x).append(' ').append(jW.lake.level).append(' ').append((int)jW.lake.z).append(" kind ").append(jW.lake.water).append(" r ").append((int)jW.lake.radius);
        }
        for (JQ jQ : jW.muds) {
            stringBuilder.append("\nmud ").append((int)jQ.x).append(' ').append(jQ.level).append(' ').append((int)jQ.z);
        }
        for (JS jS : jW.rockGardens) {
            stringBuilder.append("\ngarden ").append(jS.x()).append(' ').append(((Kd)object).at((int)jS.x(), (int)jS.z()).ground).append(' ').append(jS.z());
        }
        for (JS jS : jW.stoneCircles) {
            stringBuilder.append("\ncircle ").append(jS.x()).append(' ').append(((Kd)object).at((int)jS.x(), (int)jS.z()).ground).append(' ').append(jS.z());
        }
        for (JS jS : jW.mangroves) {
            stringBuilder.append("\nmangrove ").append(jS.x()).append(' ').append(((Kd)object).at((int)jS.x(), (int)jS.z()).ground).append(' ').append(jS.z());
        }
        for (JO jO : jW.geysers) {
            Kc kc = ((Kd)object).at(jO.x(), jO.z());
            stringBuilder.append("\ngeyser ").append(jO.x()).append(' ').append(kc.ground).append(' ').append(jO.z());
        }
        String[] iterator = new String[]{"camp", "ruins", "statues", "citadel", "mine", "palace", "tomb", "bear", "sacred"};
        List<List<JS>> list = List.of(jW.camps, jW.ruins, jW.statues, jW.citadels, jW.mines, jW.palaces, jW.tombs, jW.bearDens, jW.sacredTrees);
        for (int i = 0; i < iterator.length; ++i) {
            for (JS jS : list.get(i)) {
                stringBuilder.append('\n').append(iterator[i]).append(' ').append(jS.x()).append(' ').append(((Kd)object).at((int)jS.x(), (int)jS.z()).ground).append(' ').append(jS.z());
            }
        }
        stringBuilder.append('\n').append(JH.summary((Kd)object));
        class_21682.method_9226(() -> class_2561.method_43470((String)stringBuilder.toString()), false);
        return 1;
    }

   static int set(class_2168 source, String id, int value) {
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
               var3 == null ? "not a virtual space" : "no option " + (id)
            )
         );
         return 0;
      }
   }

   HR() {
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
