package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.BonfieCareTask;

public class hc extends iX {
   static final String[] MATERIAL_KEYS = new String[]{
      "bonfie.care.ui.any", "bonfie.care.tier.iron", "bonfie.care.material.chain", "bonfie.care.tier.gold", "bonfie.care.tier.diamond"
   };
   private int pollTicks;
   static final String[] TOOL_KEYS = new String[]{
      "bonfie.care.ui.any", "bonfie.care.tool.pickaxe", "bonfie.care.tool.axe", "bonfie.care.tool.shovel", "bonfie.care.tool.hoe", "bonfie.care.tool.sword"
   };
   static final String[] SEW_KEYS = new String[]{
      "bonfie.care.ui.any", "bonfie.care.sew.wool", "bonfie.care.sew.dyes", "bonfie.care.sew.leather", "bonfie.care.sew.banners"
   };
   static final String[] PIECE_KEYS = new String[]{
      "bonfie.care.ui.any", "bonfie.care.piece.helmet", "bonfie.care.piece.chestplate", "bonfie.care.piece.leggings", "bonfie.care.piece.boots"
   };
   private final BonfieCareTask task;
   static final String[] TIER_KEYS = new String[]{"bonfie.care.ui.any", "bonfie.care.tier.iron", "bonfie.care.tier.gold", "bonfie.care.tier.diamond"};

   private int get(int key) {
      return this.cfg().get(this.task, key);
   }

   private class_2561 statusText() {
      boolean var1 = cA.has(this.entityId) && cA.task() == this.task.getId();
      class_5250 var2 = class_2561.method_43471(var1 ? "bonfie.care.ui.busy" : "bonfie.care.ui.idle");
      return this.task == BonfieCareTask.SORT
         ? class_2561.method_43469("bonfie.care.ui.status_sort", new Object[]{var2})
         : class_2561.method_43469("bonfie.care.ui.status", new Object[]{var2, this.cfg().produced(this.task)});
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (--this.pollTicks <= 0) {
         this.pollTicks = 20;
         cA.request(this.entityId);
      }
   }

   private void choiceRow(String key, int setting, String[] names, class_1799 icon) {
      int var5 = Math.min(this.get(setting), names.length - 1);
      this.row(class_2561.method_43469(key, new Object[]{class_2561.method_43471(names[var5])}), icon, b -> this.cycle(setting));
   }

   private static class_2561 onOff(boolean on) {
      return class_2561.method_43471(on ? "bonfie.gather.ui.on" : "bonfie.gather.ui.off");
   }

   private void radiusRow(An c) {
      this.row(class_2561.method_43469("bonfie.care.ui.radius", new Object[]{c.radius(this.task)}), new class_1799(class_1802.field_8251), b -> this.cycle(8));
   }

   static class_2561 limitText(int limit) {
      return limit <= 0 ? class_2561.method_43471("bonfie.gather.ui.unlimited") : class_2561.method_43470(Integer.toString(limit));
   }

   public hc(int entityId, BonfieCareTask task) {
      super(class_2561.method_43471("bonfie.care.ui.title"), taskx.getDisplayName(), class_2561.method_43471("bonfie.care.ui.subtitle"), entityId);
      this.task = taskx;
   }

   private void toggleRow(String key, int setting, class_1799 icon) {
      boolean var4 = this.cfg().flag(this.task, setting);
      this.row(class_2561.method_43469(key, new Object[]{onOff(var4)}), icon, b -> this.set(setting, var4 ? 0 : 1));
   }

   private void productRow() {
      List var1 = Ag.list(this.task, companionVariant(this.entityId));
      int var2 = this.cfg().product(this.task);
      boolean var3 = var2 > 0 && var2 <= var1.size();
      Object var4 = var3 ? ((class_1799)var1.get(var2 - 1)).method_7964() : class_2561.method_43471("bonfie.care.ui.any");
      this.row(
         class_2561.method_43469("bonfie.care.ui.product", new Object[]{var4}),
         var3 ? (class_1799)var1.get(var2 - 1) : new class_1799(class_1802.field_8465),
         b -> this.field_22787.method_1507(new ha(this.entityId, this.task))
      );
   }

   private An cfg() {
      return cA.settings();
   }

   private void cycle(int key) {
      this.set(key, (this.get(key) + 1) % An.options(key));
   }

   protected void method_25426() {
      if (!cA.has(this.entityId)) {
         cA.request(this.entityId);
      }

      An var1 = this.cfg();
      ArrayList var2 = new ArrayList();
      var2.add(() -> this.infoRow(this.statusText(), new class_1799(class_1802.field_8557)));
      switch (this.task) {
         case SORT:
            var2.add(() -> this.toggleRow("bonfie.care.ui.sort_auto", 1, new class_1799(class_1802.field_8106)));
            var2.add(() -> this.toggleRow("bonfie.care.ui.sort_frames", 2, new class_1799(class_1802.field_8143)));
            var2.add(() -> this.infoRow(class_2561.method_43471("bonfie.care.ui.sort_hint"), new class_1799(CH.CHEST_SORTER)));
            break;
         case COOK:
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.smelt", new Object[]{class_2561.method_43471(var1.smeltWhat().key())}),
                  new class_1799(class_1802.field_33400),
                  b -> this.cycle(3)
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.fuel", new Object[]{class_2561.method_43471(var1.fuel().key())}),
                  new class_1799(class_1802.field_8713),
                  b -> this.cycle(4)
               )
            );
            break;
         case CROPS:
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.crop", new Object[]{class_2561.method_43471(var1.crop().key())}),
                  new class_1799(var1.crop().icon()),
                  b -> this.cycle(5)
               )
            );
            var2.add(() -> this.toggleRow("bonfie.care.ui.replant", 6, new class_1799(class_1802.field_8317)));
            var2.add(() -> this.toggleRow("bonfie.care.ui.crop_bag", 7, new class_1799(class_1802.field_27023)));
            var2.add(() -> this.radiusRow(var1));
            break;
         case BREW:
         case COOKFOOD:
         case MASON:
            var2.add(this::productRow);
            break;
         case BOOKS:
            var2.add(() -> this.toggleRow("bonfie.care.ui.plain_books", 14, new class_1799(class_1802.field_8529)));
            break;
         case SMITH:
            var2.add(() -> this.choiceRow("bonfie.care.ui.tier", 10, TIER_KEYS, new class_1799(class_1802.field_8620)));
            var2.add(() -> this.choiceRow("bonfie.care.ui.tool", 11, TOOL_KEYS, new class_1799(class_1802.field_8403)));
            break;
         case ARMORER:
            var2.add(() -> this.choiceRow("bonfie.care.ui.material", 12, MATERIAL_KEYS, new class_1799(class_1802.field_23983)));
            var2.add(() -> this.choiceRow("bonfie.care.ui.piece", 13, PIECE_KEYS, new class_1799(class_1802.field_8523)));
            break;
         case SEWING:
            var2.add(() -> this.choiceRow("bonfie.care.ui.sew", 19, SEW_KEYS, new class_1799(class_1802.field_19044)));
            break;
         case BREED:
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.animal", new Object[]{class_2561.method_43471(var1.animal().key())}),
                  new class_1799(var1.animal().icon()),
                  b -> this.cycle(15)
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.herd", new Object[]{var1.herd()}), new class_1799(class_1802.field_8719), b -> this.cycle(16)
               )
            );
            break;
         case WARDS:
            var2.add(() -> this.radiusRow(var1));
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.dark", new Object[]{var1.darkLevel()}), new class_1799(class_1802.field_22016), b -> this.cycle(17)
               )
            );
            break;
         case HEARTH:
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.care.ui.hearth", new Object[]{class_2561.method_43471(var1.hearthFood().key())}),
                  new class_1799(class_1802.field_8046),
                  b -> this.cycle(18)
               )
            );
      }

      if (this.task != BonfieCareTask.SORT) {
         var2.add(
            () -> this.row(
               class_2561.method_43469("bonfie.care.ui.limit", new Object[]{limitText(var1.limit(this.task))}),
               new class_1799(class_1802.field_16307),
               b -> this.cycle(0)
            )
         );
      }

      var2.add(() -> this.row(class_2561.method_43471("bonfie.care.ui.start"), new class_1799(class_1802.field_8687), b -> {
         this.sendByte(Ev.SET_CARE_TASK, this.task.getId());
         cA.request(this.entityId);
      }));
      var2.add(
         () -> this.row(
            class_2561.method_43471("bonfie.care_task_screen.4"),
            new class_1799(class_1802.field_8449),
            b -> this.field_22787.method_1507(new he(this.entityId))
         )
      );
      this.beginPanel(var2.size(), 260);

      for (Runnable var4 : var2) {
         var4.run();
      }
   }

   @Override
   protected int trackedSignature() {
      return cA.has(this.entityId) ? cA.signature() : 0;
   }

   private void set(int key, int value) {
      cA.set(this.entityId, this.task.getId(), key, value);
   }
}
