package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import ru.bonfiemod.entity.BonfieCareTask;

public class jp extends iX {
   private boolean draftWork;
   private int draftTask;
   private final BI layout;
   private String draftName = "";
   private int draftColor;
   private final Integer assignTo;
   private static final BonfieCareTask[] TASKS = new BonfieCareTask[]{
      BonfieCareTask.SORT,
      BonfieCareTask.COOK,
      BonfieCareTask.CROPS,
      BonfieCareTask.BREW,
      BonfieCareTask.COOKFOOD,
      BonfieCareTask.MASON,
      BonfieCareTask.BOOKS,
      BonfieCareTask.SMITH,
      BonfieCareTask.BREED,
      BonfieCareTask.ARMORER,
      BonfieCareTask.SEWING,
      BonfieCareTask.PAINT,
      BonfieCareTask.WARDS,
      BonfieCareTask.HEARTH
   };
   private final class_437 parent;
   private static final int[] PALETTE = new int[]{
      10359815, 16382320, 11455620, 5763620, 1351175, 7403945, 2421490, 9471180, 5711090, 6227870, 12611833, 13403322
   };

   public jp(int entityId, class_437 parent, BI layout, Integer assignTo) {
      super("bonfie.home.kind.title", speakerName(entityId), "bonfie.home.kind.sub", entityId);
      this.layout = layoutx;
      this.assignTo = assignTox;
      this.parent = parentx;
   }

   private void sendAssign(int kindId) {
      if (this.assignTo != null) {
         class_2540 var2 = PacketByteBufs.create();
         var2.writeInt(this.entityId);
         var2.method_10804(kindId);
         var2.method_10804(1);
         var2.method_10804(this.assignTo);
         ClientPlayNetworking.send(Ev.SET_ROOM_KIND, var2);
      }
   }

   private void openNamePrompt() {
      if (this.field_22787 != null) {
         this.field_22787
            .method_1507(new gN(this.entityId, this, "bonfie.home.kind.new_name_title", "bonfie.home.kind.new_name_hint", this.draftName, value -> {
               this.draftName = value == null ? "" : value.trim();
               if (this.field_22787 != null) {
                  this.field_22787.method_1507(this);
               }
            }));
      }
   }

   private class_2561 swatch(int index) {
      return class_2561.method_43470("■").method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(PALETTE[index])));
   }

   private void sendKindId(class_2960 channel, int kindId) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.method_10804(kindId);
      ClientPlayNetworking.send(channel, var3);
   }

   private void create() {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(this.entityId);
      var1.method_10788(this.draftName, 24);
      var1.writeInt(PALETTE[this.draftColor]);
      var1.writeBoolean(this.draftWork);
      var1.writeByte(this.draftWork ? TASKS[this.draftTask].getId() : BonfieCareTask.NONE.getId());
      ClientPlayNetworking.send(Ev.ADD_ROOM_KIND, var1);
      this.closeToParent();
   }

   protected void method_25426() {
      int var1 = this.layout.kinds().size();
      boolean var2 = var1 < 8;
      int var3 = (var2 ? (this.draftWork ? 5 : 4) : 1) + var1 + (this.assignTo != null ? 1 : 0) + 1;
      this.beginPanel(var3, 250);
      if (var2) {
         this.row(
            class_2561.method_43469(
               "bonfie.home.kind.new_name",
               new Object[]{this.draftName.isEmpty() ? class_2561.method_43471("bonfie.home.kind.no_name") : class_2561.method_43470(this.draftName)}
            ),
            new class_1799(class_1802.field_8448),
            b -> this.openNamePrompt()
         );
         this.row(
            class_2561.method_43469("bonfie.home.kind.new_color", new Object[]{this.swatch(this.draftColor)}), new class_1799(class_1802.field_8632), b -> {
               this.draftColor = (this.draftColor + 1) % PALETTE.length;
               this.rebuild();
            }
         );
         this.row(
            class_2561.method_43469(
               "bonfie.home.kind.new_type", new Object[]{class_2561.method_43471(this.draftWork ? "bonfie.home.kind.work" : "bonfie.home.kind.decor")}
            ),
            new class_1799(this.draftWork ? class_1802.field_8403 : class_1802.field_8074),
            b -> {
               this.draftWork = !this.draftWork;
               this.rebuild();
            }
         );
         if (this.draftWork) {
            this.row(
               class_2561.method_43469("bonfie.home.kind.new_task", new Object[]{TASKS[this.draftTask].getDisplayName()}),
               new class_1799(class_1802.field_8465),
               b -> {
                  this.draftTask = (this.draftTask + 1) % TASKS.length;
                  this.rebuild();
               }
            );
         }

         this.row(
            class_2561.method_43471("bonfie.home.kind.create").method_27692(class_124.field_1060), new class_1799(class_1802.field_8674), b -> this.create()
         );
      } else {
         this.infoRow(
            class_2561.method_43469("bonfie.home.kind.full", new Object[]{8}).method_27692(class_124.field_1054), new class_1799(class_1802.field_8077)
         );
      }

      for (BO var5 : this.layout.kinds()) {
         class_5250 var6 = class_2561.method_43469(
            this.assignTo != null ? "bonfie.home.kind.assign" : "bonfie.home.kind.remove",
            new Object[]{var5.displayName(), class_2561.method_43471(var5.isWork() ? "bonfie.home.kind.work" : "bonfie.home.kind.decor")}
         );
         this.row(var6, new class_1799(var5.isWork() ? class_1802.field_8403 : class_1802.field_8074), b -> {
            if (this.assignTo != null) {
               this.sendAssign(var5.id());
               this.closeToParent();
            } else {
               this.sendKindId(Ev.DELETE_ROOM_KIND, var5.id());
               this.method_25419();
            }
         });
      }

      if (this.assignTo != null) {
         this.row(class_2561.method_43471("bonfie.home.kind.clear"), new class_1799(class_1802.field_8298), b -> {
            this.sendAssign(0);
            this.closeToParent();
         });
      }

      this.row("bonfie.home.kind.back", new class_1799(class_1802.field_8107), b -> this.closeToParent());
   }

   private void closeToParent() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }
}
