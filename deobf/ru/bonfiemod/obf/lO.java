package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.BonfieWanderRange;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class lO extends iX {
   private final BonfieMode category;

   private lO(int entityId, BonfieMode category) {
      super(
         class_2561.method_43471("bonfie.quick.select_title"),
         (class_2561)(categoryx == null ? class_2561.method_43471("bonfie.quick.select_mode") : categoryx.getDisplayName()),
         class_2561.method_43471(categoryx == null ? "bonfie.quick.select_category_hint" : "bonfie.quick.select_choice_hint"),
         entityId
      );
      this.category = categoryx;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1799 careIcon(BonfieCareTask task) {
      return new class_1799(switch (lM.$SwitchMap$ru$bonfiemod$entity$BonfieCareTask[task.ordinal()]) {
         case 1 -> class_1802.field_8137;
         case 2 -> class_1802.field_8106;
         case 3 -> class_1802.field_8732;
         case 4 -> class_1802.field_8861;
         case 5 -> class_1802.field_8740;
         case 6 -> class_1802.field_8544;
         case 7 -> class_1802.field_16305;
         case 8 -> class_1802.field_8598;
         case 9 -> class_1802.field_16308;
         case 10 -> class_1802.field_8077;
         case 11 -> class_1802.field_8071;
         case 12 -> class_1802.field_8782;
         case 13 -> class_1802.field_8772;
         case 14 -> class_1802.field_8892;
         case 15 -> class_1802.field_8810;
         case 16 -> class_1802.field_17346;
         default -> throw new IncompatibleClassChangeError();
      });
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1799 gatherIcon(BonfieGatherTask task) {
      return new class_1799(switch (lM.$SwitchMap$ru$bonfiemod$entity$BonfieGatherTask[task.ordinal()]) {
         case 1 -> class_1802.field_8475;
         case 2 -> class_1802.field_8403;
         case 3 -> class_1802.field_8176;
         case 4 -> class_1802.field_8378;
         case 5 -> class_1802.field_8868;
         case 6 -> class_1802.field_8699;
         case 7 -> class_1802.field_8880;
         case 8 -> class_1802.field_20417;
         case 9 -> class_1802.field_8077;
         case 10 -> class_1802.field_8426;
         case 11 -> class_1802.field_8317;
         case 12 -> class_1802.field_8397;
         case 13 -> class_1802.field_8279;
         case 14 -> class_1802.field_8606;
         case 15 -> class_1802.field_16307;
         case 16 -> class_1802.field_27070;
         default -> throw new IncompatibleClassChangeError();
      });
   }

   private void addGatherChoices(List<lN> result, CompanionVariant variant) {
      for (BonfieGatherTask var6 : BonfieGatherTask.values()) {
         if (var6.availableFor(variant)) {
            if (var6 == BonfieGatherTask.CHOP) {
               for (BonfieChopTask var18 : BonfieChopTask.values()) {
                  result.add(subChoice(var6, var18.getDisplayName(), new class_1799(class_1802.field_8475), Ev.SET_CHOP_TASK, var18.getId()));
               }
            } else if (var6 == BonfieGatherTask.MINE) {
               for (BonfieMineTask var17 : BonfieMineTask.values()) {
                  result.add(subChoice(var6, var17.getDisplayName(), new class_1799(class_1802.field_8403), Ev.SET_MINE_TASK, var17.getId()));
               }
            } else if (var6 == BonfieGatherTask.DIG) {
               for (BonfieDigTask var10 : BonfieDigTask.values()) {
                  result.add(subChoice(var6, var10.getDisplayName(), new class_1799(class_1802.field_8699), Ev.SET_DIG_TASK, var10.getId()));
               }
            } else {
               result.add(new lN(var6.getDisplayName(), gatherIcon(var6), Ev.SET_GATHER_TASK, var6.getId()));
            }
         }
      }
   }

   protected void method_25426() {
      if (this.category == null) {
         boolean var7 = ov.isSimple();
         int var8 = 0;

         for (BonfieMode var6 : BonfieMode.values()) {
            if (!var7 || Fj.allowsInSimple(var6)) {
               var8++;
            }
         }

         this.beginPanel(var8 + 1, 250);

         for (BonfieMode var13 : BonfieMode.values()) {
            if (!var7 || Fj.allowsInSimple(var13)) {
               this.row(var13.getDisplayName(), modeIcon(var13), button -> this.field_22787.method_1507(new lO(this.entityId, var13)));
            }
         }

         this.row("bonfie.quick.cancel", new class_1799(class_1802.field_8077), button -> this.method_25419());
      } else {
         List var1 = this.choices(this.category);
         this.beginPanel(var1.size() + 1, var1.size() > 18 ? 276 : 250);

         for (lN var3 : var1) {
            this.row(var3.label(), var3.icon(), button -> this.choose(var3));
         }

         this.row("bonfie.quick.back_categories", new class_1799(class_1802.field_8107), button -> this.field_22787.method_1507(new lO(this.entityId)));
      }
   }

   private static lN subChoice(BonfieGatherTask task, class_2561 sub, class_1799 icon, class_2960 channel, int value) {
      return new lN(class_2561.method_43473().method_10852(task.getDisplayName()).method_27693(" — ").method_10852(sub), icon, channel, value);
   }

   private List<lN> choices(BonfieMode mode) {
      ArrayList var2 = new ArrayList();
      switch (mode) {
         case FOLLOW:
            for (BonfieFollowPolicy var15 : BonfieFollowPolicy.values()) {
               var2.add(new lN(var15.getDisplayName(), new class_1799(class_1802.field_8255), Ev.SET_FOLLOW_POLICY, var15.getId()));
            }
            break;
         case WANDER:
            for (BonfieWanderRange var14 : BonfieWanderRange.values()) {
               var2.add(new lN(var14.getDisplayName(), new class_1799(class_1802.field_8251), Ev.SET_WANDER_RANGE, var14.getId()));
            }
            break;
         case CARETAKER:
            CompanionVariant var3 = companionVariant(this.entityId);

            for (BonfieCareTask var7 : BonfieCareTask.values()) {
               if (var7.availableFor(var3)) {
                  var2.add(new lN(var7.getDisplayName(), careIcon(var7), Ev.SET_CARE_TASK, var7.getId()));
               }
            }
            break;
         case GATHER:
            this.addGatherChoices(var2, companionVariant(this.entityId));
            break;
         case RIDE:
            var2.add(new lN(class_2561.method_43471("bonfie.quick.start_ride"), new class_1799(class_1802.field_8175), Ev.START_RIDE, -1));
            break;
         default:
            var2.add(new lN(class_2561.method_43469("bonfie.quick.use_mode", new Object[]{mode.getDisplayName()}), modeIcon(mode), Ev.SET_MODE, mode.getId()));
      }

      return var2;
   }

   public lO(int entityId) {
      this(entityId, null);
   }

   private void choose(lN choice) {
      if (this.category == BonfieMode.FOLLOW) {
         this.sendByte(Ev.SET_MODE, BonfieMode.FOLLOW.getId());
      }

      if (choice.value() < 0) {
         this.sendEmpty(choice.channel());
      } else {
         this.sendByte(choice.channel(), choice.value());
      }

      this.method_25419();
   }

   private static class_1799 modeIcon(BonfieMode mode) {
      return new class_1799(switch (mode) {
         case FOLLOW -> class_1802.field_8719;
         case WANDER -> class_1802.field_8251;
         case CARETAKER -> class_1802.field_8106;
         case GATHER -> class_1802.field_8403;
         case RIDE -> class_1802.field_8175;
         case GUARD -> class_1802.field_8255;
         case TREASURE -> class_1802.field_8687;
         case REST -> class_1802.field_8789;
      });
   }
}
