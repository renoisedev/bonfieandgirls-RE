package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;
import ru.bonfiemod.entity.BonfieMode;

public class iA extends iX {
   private static boolean closesMenu(BonfieMode mode) {
      return mode == BonfieMode.RIDE || mode == BonfieMode.TREASURE;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void subTaskRow(BonfieMode current) {
      switch (current) {
         case FOLLOW:
            this.row(
               class_2561.method_43469("bonfie.ui.row_defence", new Object[]{dd.getPolicy().getDisplayName()}),
               new class_1799(class_1802.field_8371),
               b -> this.field_22787.method_1507(new hM(this.entityId))
            );
         case GUARD:
         case TREASURE:
         case RIDE:
         default:
            break;
         case WANDER:
            this.row(
               class_2561.method_43469("bonfie.ui.row_radius", new Object[]{dd.getWanderRange().getRadius()}),
               new class_1799(class_1802.field_8792),
               b -> this.field_22787.method_1507(new kC(this.entityId))
            );
            break;
         case CARETAKER:
            this.row(
               class_2561.method_43469("bonfie.ui.row_care", new Object[]{dd.getCareTask().getDisplayName()}),
               new class_1799(class_1802.field_8732),
               b -> this.field_22787.method_1507(new he(this.entityId))
            );
            break;
         case GATHER:
            this.row(
               class_2561.method_43469("bonfie.ui.row_gather", new Object[]{dd.getGatherTask().getDisplayName()}),
               new class_1799(class_1802.field_8403),
               b -> this.field_22787.method_1507(new hR(this.entityId))
            );
            break;
         case REST:
            this.row("bonfie.ui.row_chores", new class_1799(class_1802.field_42716), b -> this.field_22787.method_1507(new hk(this.entityId)));
      }
   }

   protected void method_25426() {
      if (ov.isSimple()) {
         this.initSimple();
      } else {
         BonfieMode var1 = dd.getMode();
         boolean var2 = var1 == BonfieMode.FOLLOW
            || var1 == BonfieMode.GATHER
            || var1 == BonfieMode.CARETAKER
            || var1 == BonfieMode.WANDER
            || var1 == BonfieMode.REST;
         GirlEntity var3 = this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var4
            ? var4
            : null;
         boolean var10 = var3 == null || var3.supportsShoulderRide();
         this.beginPanel(BonfieMode.values().length + 5 + (var2 ? 1 : 0) - (var10 ? 0 : 1), 224);
         boolean var11 = cH.isAutonomous(this.entityId);
         this.row(
            class_2561.method_43469("bonfie.ui.row_autonomy", new Object[]{class_2561.method_43471(var11 ? "bonfie.ui.on" : "bonfie.ui.off")}),
            new class_1799(class_1802.field_8251),
            b -> this.sendEmpty(Ev.TOGGLE_AUTONOMY)
         );
         if (var2) {
            this.subTaskRow(var1);
         }

         for (BonfieMode var9 : BonfieMode.values()) {
            if (var9 != BonfieMode.RIDE || var10) {
               if (!tT.modeAvailable(durability(this.entityId), var9)) {
                  this.lockedRow(var9.getDisplayName(), iconFor(var9));
               } else {
                  this.row(var9.getNameKey(), iconFor(var9), b -> {
                     if (tT.modeAvailable(durability(this.entityId), var9)) {
                        if (var9 == BonfieMode.RIDE) {
                           this.askAboutRide();
                        } else {
                           this.sendByte(Ev.SET_MODE, var9.getId());
                           if (closesMenu(var9)) {
                              this.method_25419();
                           }
                        }
                     }
                  });
               }
            }
         }

         this.row("bonfie.quick.touch", new class_1799(class_1802.field_8330), b -> {
            if (var3 != null) {
               dH.toggle(var3);
            }

            this.method_25419();
         });
         this.row("bonfie.menu_screen.2", new class_1799(class_1802.field_8077), b -> this.sendEmpty(Ev.CANCEL_TASKS));
         this.sitRow();
         this.row("bonfie.mode_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
         Tutorials.offerLater(Tutorial.MODES, this, this.entityId);
      }
   }

   private void initSimple() {
      this.beginPanel(5, 224);

      for (BonfieMode var4 : BonfieMode.values()) {
         if (Fj.allowsInSimple(var4)) {
            this.row(var4.getNameKey(), iconFor(var4), b -> this.sendByte(Ev.SET_MODE, var4.getId()));
         }
      }

      this.sitRow();
      this.row("bonfie.menu_screen.2", new class_1799(class_1802.field_8077), b -> this.sendEmpty(Ev.CANCEL_TASKS));
      this.row("bonfie.mode_screen.4", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ir(this.entityId)));
   }

   private static String rideInviteKey(int entityId) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null && var1.field_1687.method_8469(entityId) instanceof GirlEntity var2 ? var2.rideInviteKey() : "bonfie.ride.invite.bonfie";
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1799 iconFor(BonfieMode mode) {
      return switch (mode) {
         case FOLLOW -> new class_1799(class_1802.field_8719);
         case GUARD -> new class_1799(class_1802.field_8255);
         case WANDER -> new class_1799(class_1802.field_8270);
         case CARETAKER -> new class_1799(class_1802.field_8732);
         case GATHER -> new class_1799(class_1802.field_8403);
         case TREASURE -> new class_1799(class_1802.field_8204);
         case RIDE -> new class_1799(class_1802.field_8175);
         case REST -> new class_1799(class_1802.field_8789);
      };
   }

   @Override
   protected int trackedSignature() {
      return tT.limited(durability(this.entityId)) ? 1 : 0;
   }

   private void sitRow() {
      boolean var1 = dd.isSitting();
      this.row(var1 ? "bonfie.menu_screen.7" : "bonfie.menu_screen.8", new class_1799(class_1802.field_8175), b -> {
         if (var1) {
            this.sendEmpty(Ev.TOGGLE_SIT);
         } else {
            this.field_22787.method_1507(new jy(this.entityId));
         }
      });
   }

   public iA(int entityId) {
      super("bonfie.mode_screen.1", "bonfie.mode_screen.2", "bonfie.mode_screen.3", entityId);
   }

   private void askAboutRide() {
      this.field_22787
         .method_1507(new ho(class_2561.method_43471("bonfie.ui.row_ride_title"), this, List.of(class_2561.method_43471(rideInviteKey(this.entityId))), () -> {
            this.sendEmpty(Ev.START_RIDE);
            this.field_22787.method_1507(null);
         }));
   }
}
