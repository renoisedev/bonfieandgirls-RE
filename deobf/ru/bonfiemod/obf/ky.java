package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1074;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_339;
import net.minecraft.class_5250;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

public final class ky extends iX implements qV {
   private final String girl;
   private final Ia group;

   protected void method_25426() {
      qU var1 = qW.state(this.girl);
      if (var1 == null) {
         this.beginPanel(1, 224);
         this.backRow();
      } else {
         ArrayList var2 = new ArrayList();

         for (Ib var6 : Ib.values()) {
            if (var6.group == this.group
               && (var6 != Ib.WEATHER || !var1.settings.cycling())
               && (var6 != Ib.CYCLE_MINUTES || var1.settings.cycling())
               && (var6 != Ib.MUSIC_VOLUME || var1.settings.on(Ib.MUSIC))) {
               var2.add(var6);
            }
         }

         boolean var16 = this.group == Ia.WEATHER && var1.settings.cycling();
         boolean var17 = this.group == Ia.WEATHER;
         this.beginPanel(var2.size() + (var16 ? 1 : 0) + (var17 ? 1 : 0) + 1, 240);
         if (var17) {
            this.row(
               class_2561.method_43469("bonfie.virtual.force_row", new Object[]{class_2561.method_43471(var1.weather.nameKey())}),
               new class_1799(class_1802.field_27051),
               b -> this.field_22787.method_1507(new kw(this.entityId, this.girl))
            );
         }

         for (Ib var19 : var2) {
            int var7 = var1.settings.get(var19);
            class_5250 var8 = class_2561.method_43469(
               "bonfie.virtual.row", new Object[]{class_2561.method_43471(var19.labelKey()), class_2561.method_43471(var19.valueKey(var7))}
            );
            String var9 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",".hint">(var19.labelKey());
            class_1799 var10 = new class_1799(icon(var19));
            if (class_1074.method_4663(var9)) {
               class_4241 var11 = b -> qW.sendSet(this.girl, this.entityId, var19, var7 + 1);
               this.rowWithHint(var8, var9, var10, var11);
            } else {
               this.row(var8, var10, b -> qW.sendSet(this.girl, this.entityId, var19, var7 + 1));
            }

            if (var19 == Ib.CYCLE_MINUTES && var16) {
               int var20 = 0;

               for (Iz var15 : Iz.values()) {
                  if (var1.settings.inCycle(var15)) {
                     var20++;
                  }
               }

               this.row(
                  class_2561.method_43469("bonfie.virtual.cycle_list", new Object[]{var20, Iz.values().length}),
                  new class_1799(class_1802.field_8251),
                  b -> this.field_22787.method_1507(new kv(this.entityId, this.girl))
               );
            }
         }

         this.backRow();
      }
   }

   private void backRow() {
      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new kz(this.entityId, this.girl)));
   }

   static String key(Ia group) {
      return groupx.name().toLowerCase(Locale.ROOT);
   }

   public ky(int entityId, String girl, Ia group) {
      super(
         class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.virtual.group.">(key(groupx))),
         class_2561.method_43471("bonfie.virtual.screen"),
         class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.virtual.group.">(key(groupx))),
         entityId
      );
      this.girl = girlx;
      this.group = groupx;
   }

   private void rowWithHint(class_2561 label, String hintKey, class_1799 icon, class_4241 press) {
      this.row(label, icon, press);
      List var5 = this.method_25396();
      if (!var5.isEmpty() && var5.get(var5.size() - 1) instanceof class_339 var6) {
         var6.method_47400(class_7919.method_47407(class_2561.method_43471(hintKey)));
      }
   }

   private static class_1792 icon(Ib option) {
      return switch (option) {
         case WEATHER_MODE -> class_1802.field_8557;
         case WEATHER -> class_1802.field_17525;
         case CYCLE_MINUTES -> class_1802.field_8619;
         case SEASON -> class_1802.field_8543;
         case TIME -> class_1802.field_8557;
         case SKY -> class_1802.field_8273;
         case STARS -> class_1802.field_8137;
         case CLOUDS -> class_1802.field_19044;
         case CLOUD_COLOR -> class_1802.field_8330;
         case CLOUD_HEIGHT -> class_1802.field_8121;
         case CLOUD_SPEED -> class_1802.field_8153;
         case SUN_COLOR -> class_1802.field_8601;
         case SUN_SIZE -> class_1802.field_22017;
         case MOON_COLOR -> class_1802.field_8305;
         case MOON_SIZE -> class_1802.field_8449;
         case AIR -> class_1802.field_27063;
         case AIR_DENSITY -> class_1802.field_8469;
         case FOLIAGE -> class_1802.field_17503;
         case MUSIC -> class_1802.field_8565;
         case MUSIC_VOLUME -> class_1802.field_8643;
         case ALLOW_BREAK -> class_1802.field_8403;
         case ALLOW_PLACE -> class_1802.field_20390;
         case ALLOW_GROWTH -> class_1802.field_8317;
         case ALLOW_FIRE -> class_1802.field_8884;
         case ALLOW_LEAF_DECAY -> class_1802.field_17535;
         case ALLOW_EXPLOSIONS -> class_1802.field_8626;
         case ALLOW_HOSTILES -> class_1802.field_8470;
         case ALLOW_ANIMALS -> class_1802.field_8861;
         case KEEP_INVENTORY -> class_1802.field_8106;
         case ALLOW_PVP -> class_1802.field_8371;
         case ORE_REGROWTH -> class_1802.field_8787;
         case MOB_COUNT -> class_1802.field_8803;
      };
   }

   @Override
   public String virtualGirl() {
      return this.girl;
   }
}
