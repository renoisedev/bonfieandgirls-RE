package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public final class kz extends iX implements qV {
   private final String girl;
   private boolean requested;

   private void open(Ia group) {
      this.field_22787.method_1507(new ky(this.entityId, this.girl, group));
   }

   @Override
   public String virtualGirl() {
      return this.girl;
   }

   private void backRow() {
      this.row(
         "bonfie.settings_screen.14",
         new class_1799(class_1802.field_8449),
         b -> this.field_22787.method_1507(this.entityId >= 0 ? new hG(this.entityId) : null)
      );
   }

   public kz(int entityId, String girl) {
      super(
         class_2561.method_43471("bonfie.virtual.screen"),
         class_2561.method_43471("bonfie.virtual.screen"),
         class_2561.method_43469(
            "bonfie.virtual.screen_sub",
            new Object[]{
               class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(girlx))
            }
         ),
         entityId
      );
      this.girl = girlx;
   }

   protected void method_25426() {
      if (!this.requested) {
         this.requested = true;
         qW.sendAction(this.girl, this.entityId, (byte)5);
      }

      qU var1 = qW.state(this.girl);
      if (var1 == null) {
         this.beginPanel(2, 224);
         this.infoRow(class_2561.method_43471("bonfie.virtual.loading"), new class_1799(class_1802.field_8557));
         this.backRow();
      } else {
         boolean var2 = qW.inside(this.girl);
         this.beginPanel(9, 224);
         if (var1.regenerating()) {
            this.infoRow(class_2561.method_43471("bonfie.virtual.regen_running"), new class_1799(class_1802.field_8557));
         } else if (var2) {
            this.row("bonfie.virtual.leave", new class_1799(class_1802.field_8691), b -> {
               qW.sendAction(this.girl, this.entityId, (byte)1);
               this.field_22787.method_1507(null);
            });
         } else if (this.entityId >= 0) {
            this.hintRow("bonfie.virtual.enter", "bonfie.virtual.enter_hint", new class_1799(class_1802.field_8634), b -> {
               qW.sendAction(this.girl, this.entityId, (byte)0);
               this.field_22787.method_1507(null);
            });
         } else {
            this.infoRow(class_2561.method_43471("bonfie.virtual.enter_from_menu"), new class_1799(class_1802.field_8634));
         }

         this.row(
            class_2561.method_43469(
               "bonfie.virtual.row", new Object[]{class_2561.method_43471("bonfie.virtual.group.weather"), class_2561.method_43471(var1.weather.nameKey())}
            ),
            new class_1799(class_1802.field_17525),
            b -> this.open(Ia.WEATHER)
         );
         this.row("bonfie.virtual.group.sky", new class_1799(class_1802.field_8153), b -> this.open(Ia.SKY));
         this.row("bonfie.virtual.group.lights", new class_1799(class_1802.field_8601), b -> this.open(Ia.LIGHTS));
         this.row("bonfie.virtual.group.nature", new class_1799(class_1802.field_42696), b -> this.open(Ia.NATURE));
         this.row("bonfie.virtual.group.rules", new class_1799(class_1802.field_8674), b -> this.open(Ia.RULES));
         class_5250 var3 = class_2561.method_43471(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(this.girl)
         );
         if (var1.hostessInside()) {
            this.row(
               class_2561.method_43469("bonfie.virtual.expel", new Object[]{var3}),
               new class_1799(class_1802.field_8691),
               b -> qW.sendAction(this.girl, this.entityId, (byte)3)
            );
         } else {
            this.hintRow("bonfie.virtual.summon", "bonfie.virtual.summon_hint", new class_1799(class_1802.field_16315), b -> {
               qW.sendAction(this.girl, this.entityId, (byte)2);
               this.field_22787.method_1507(null);
            });
         }

         if (var1.regenerating()) {
            this.infoRow(class_2561.method_43471("bonfie.virtual.restore"), new class_1799(class_1802.field_20392));
            this.infoRow(class_2561.method_43471("bonfie.virtual.regenerate"), new class_1799(class_1802.field_8626));
         } else {
            this.row(
               "bonfie.virtual.restore",
               new class_1799(class_1802.field_20392),
               b -> this.field_22787
                  .method_1507(
                     new ho(
                        class_2561.method_43471("bonfie.virtual.restore"),
                        this,
                        List.of(
                           class_2561.method_43471("bonfie.virtual.restore_confirm.1"),
                           class_2561.method_43471("bonfie.virtual.restore_confirm.2"),
                           class_2561.method_43471("bonfie.virtual.restore_confirm.3")
                        ),
                        () -> {
                           qW.sendAction(this.girl, this.entityId, (byte)7);
                           this.field_22787.method_1507(null);
                        }
                     )
                  )
            );
            this.row(
               "bonfie.virtual.regenerate",
               new class_1799(class_1802.field_8626),
               b -> this.field_22787
                  .method_1507(
                     new ho(
                        class_2561.method_43471("bonfie.virtual.regenerate"),
                        this,
                        List.of(class_2561.method_43471("bonfie.virtual.regenerate_confirm.1"), class_2561.method_43471("bonfie.virtual.regenerate_confirm.2")),
                        () -> {
                           qW.sendAction(this.girl, this.entityId, (byte)4);
                           this.field_22787.method_1507(null);
                        }
                     )
                  )
            );
         }

         this.backRow();
      }
   }
}
