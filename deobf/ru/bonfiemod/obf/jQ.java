package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.survival.SecretEvent;
import ru.bonfiemod.survival.SurvivalEvent;

public class jQ extends iX {
   private static final SurvivalEvent[] EVENTS = SurvivalEvent.values();
   private int index;
   private static final SecretEvent[] SECRETS = SecretEvent.values();
   private int secret;

   private static int indexOf(double value) {
      int var2 = (int)Math.round(value * (EVENTS.length - 1));
      return Math.max(0, Math.min(EVENTS.length - 1, var2));
   }

   private static int secretIndex(double value) {
      int var2 = (int)Math.round(value * (SECRETS.length - 1));
      return Math.max(0, Math.min(SECRETS.length - 1, var2));
   }

   public jQ(int entityId) {
      super("bonfie.admin.survival.title", speakerName(entityId), "bonfie.admin.survival.subtitle", entityId);
   }

   public jQ(int entityId, int index) {
      this(entityId);
      this.index = Math.max(0, Math.min(EVENTS.length - 1, indexx));
   }

   protected void method_25426() {
      this.beginPanel(9, 268);
      this.sliderRow(
         new class_1799(class_1802.field_8557),
         (double)this.index / (EVENTS.length - 1),
         value -> class_2561.method_43469("bonfie.admin.survival.pick", new Object[]{EVENTS[indexOf(value)].day()}),
         value -> this.index = indexOf(value)
      );
      this.row("bonfie.admin.survival.run", new class_1799(class_1802.field_8360), b -> {
         gy.send(this.entityId, (byte)36, (byte)this.index);
         this.method_25419();
      });
      this.row("bonfie.admin.survival.set_day", new class_1799(class_1802.field_8251), b -> {
         gy.send(this.entityId, (byte)37, (byte)this.index);
         this.field_22787.method_1507(new jQ(this.entityId, this.index));
      });
      this.sliderRow(
         new class_1799(class_1802.field_8634),
         SECRETS.length < 2 ? 0.0 : (double)this.secret / (SECRETS.length - 1),
         value -> class_2561.method_43469(
            "bonfie.admin.survival.secret_pick", new Object[]{class_2561.method_43471(SECRETS[secretIndex(value)].script(0).titleKey())}
         ),
         value -> this.secret = secretIndex(value)
      );
      this.row("bonfie.admin.survival.secret", new class_1799(class_1802.field_27063), b -> {
         gy.send(this.entityId, (byte)40, (byte)this.secret);
         this.method_25419();
      });
      this.row("bonfie.admin.survival.quest", new class_1799(class_1802.field_17514), b -> gy.send(this.entityId, (byte)41, (byte)0));
      this.row("bonfie.admin.survival.reset", new class_1799(class_1802.field_8077), b -> gy.send(this.entityId, (byte)38, (byte)0));
      this.row("bonfie.admin.survival.stats", new class_1799(class_1802.field_8407), b -> {
         gy.send(this.entityId, (byte)39, (byte)0);
         this.method_25419();
      });
      this.row("bonfie.admin.birthday.back", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gx(this.entityId)));
   }
}
