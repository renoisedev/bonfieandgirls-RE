package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1074;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2404;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_342;
import net.minecraft.class_5250;
import net.minecraft.class_7923;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;

public class hP extends iX {
   private final List<int[]> suggestionSlots;
   private int pollTicks;
   private String query = "";
   private boolean queryFocused = true;
   private final List<iU> suggestionRows = new ArrayList<>();
   private class_342 field;
   private static final int SUGGESTIONS = 5;
   private final BonfieGatherTask task;

   private Av cfg() {
      return cP.settings();
   }

   static List<class_2248> search(String raw) {
      String var1 = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();
      if (var1.isEmpty()) {
         return var2;
      } else {
         String var3 = var1.replace(' ', '_');
         ArrayList var4 = new ArrayList();

         for (class_2248 var6 : class_7923.field_41175) {
            if (selectable(var6)) {
               class_2960 var7 = class_7923.field_41175.method_10221(var6);
               String var8 = class_1074.method_4662(var6.method_9539(), new Object[0]).toLowerCase(Locale.ROOT);
               String var9 = var7.method_12832();
               byte var10;
               if (var8.startsWith(var1)) {
                  var10 = 0;
               } else if (wordStarts(var8, var1)) {
                  var10 = 1;
               } else if (var9.startsWith(var3) || wordStarts(var9.replace('_', ' '), var1)) {
                  var10 = 2;
               } else if (var8.contains(var1)) {
                  var10 = 3;
               } else {
                  if (!var9.contains(var3)) {
                     continue;
                  }

                  var10 = 4;
               }

               var4.add(new hO(var6, var10, var8.length()));
            }
         }

         var4.sort(Comparator.comparingInt(hO::rank).thenComparingInt(hO::len));

         for (hO var12 : var4) {
            var2.add(var12.block());
            if (var2.size() >= 5) {
               break;
            }
         }

         return var2;
      }
   }

   private void set(int key, int value) {
      cP.set(this.entityId, this.task.getId(), key, value);
   }

   private void queryRow() {
      int[] var1 = this.reserveRow();
      this.field = new class_342(this.field_22793, var1[0] + 2, var1[1] + 2, var1[2] - 4, var1[3] - 4, class_2561.method_43471("bonfie.gather.ui.search"));
      this.field.method_1880(48);
      this.field.method_47404(class_2561.method_43471("bonfie.gather.ui.search"));
      this.field.method_1852(this.query);
      this.field.method_1863(s -> {
         this.query = s;
         this.refreshSuggestions();
      });
      this.method_37063(this.field);
      if (this.queryFocused) {
         this.method_25395(this.field);
         this.field.method_25365(true);
      }
   }

   public hP(int entityId, BonfieGatherTask task) {
      super(class_2561.method_43471("bonfie.gather.ui.title"), taskx.getDisplayName(), class_2561.method_43471("bonfie.gather.ui.subtitle"), entityId);
      this.suggestionSlots = new ArrayList<>();
      this.task = taskx;
   }

   private static class_2561 lengthText(int len) {
      return len <= 0 ? class_2561.method_43471("bonfie.gather.ui.unlimited") : class_2561.method_43470(Integer.toString(len));
   }

   private static boolean wordStarts(String text, String q) {
      int var3 = 0;

      while ((var3 = text.indexOf(32, var3)) >= 0) {
         if (text.startsWith(q, ++var3)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void method_25393() {
      super.method_25393();
      if (this.field != null) {
         this.queryFocused = this.field.method_25370();
      }

      if (--this.pollTicks <= 0) {
         this.pollTicks = 20;
         cP.request(this.entityId);
      }
   }

   private static class_2561 limitText(int limit) {
      return limit <= 0 ? class_2561.method_43471("bonfie.gather.ui.unlimited") : class_2561.method_43470(Integer.toString(limit));
   }

   protected void method_25426() {
      if (!cP.has(this.entityId)) {
         cP.request(this.entityId);
      }

      Av var1 = this.cfg();
      ArrayList var2 = new ArrayList();
      this.suggestionRows.clear();
      this.suggestionSlots.clear();
      var2.add(() -> this.infoRow(this.statusText(), new class_1799(class_1802.field_8557)));
      switch (this.task) {
         case CHOP:
            BonfieChopTask var8 = BonfieChopTask.byId(cP.chopKind());
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.trees", new Object[]{var8.getDisplayName()}),
                  new class_1799(class_1802.field_8583),
                  b -> this.set(12, (var8.ordinal() + 1) % BonfieChopTask.values().length)
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.replant", new Object[]{onOff(var1.replant())}),
                  new class_1799(class_1802.field_17535),
                  b -> this.set(3, var1.replant() ? 0 : 1)
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.leaves", new Object[]{onOff(var1.takeLeaves())}),
                  new class_1799(class_1802.field_17503),
                  b -> this.set(4, var1.takeLeaves() ? 0 : 1)
               )
            );
            break;
         case MINE:
            BonfieMineTask var7 = BonfieMineTask.byId(cP.mineKind());
            boolean var11 = var7 == BonfieMineTask.TUNNEL;
            var2.add(
               () -> this.row(
                  class_2561.method_43469(
                     "bonfie.gather.ui.method",
                     new Object[]{class_2561.method_43471(var11 ? "bonfie.gather.ui.method.tunnel" : "bonfie.gather.ui.method.ores")}
                  ),
                  new class_1799(var11 ? class_1802.field_8129 : class_1802.field_33400),
                  b -> this.set(13, (var11 ? BonfieMineTask.ORES : BonfieMineTask.TUNNEL).getId())
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.ore", new Object[]{class_2561.method_43471(var1.ore().key())}),
                  new class_1799(class_1802.field_8477),
                  b -> this.set(5, (var1.ore().ordinal() + 1) % At.values().length)
               )
            );
            if (var11) {
               var2.add(
                  () -> this.row(
                     class_2561.method_43469("bonfie.gather.ui.tunnel_len", new Object[]{lengthText(var1.tunnelLength())}),
                     new class_1799(class_1802.field_8403),
                     b -> this.set(6, (var1.tunnelLenIdx() + 1) % Av.TUNNEL_LENGTHS.length)
                  )
               );
               boolean var5 = var1.tunnelSize() == 1;
               var2.add(
                  () -> this.row(
                     class_2561.method_43469(
                        "bonfie.gather.ui.tunnel_size",
                        new Object[]{class_2561.method_43471(var5 ? "bonfie.gather.ui.tunnel_wide" : "bonfie.gather.ui.tunnel_narrow")}
                     ),
                     new class_1799(class_1802.field_20391),
                     b -> this.set(7, var5 ? 0 : 1)
                  )
               );
               var2.add(
                  () -> this.row(
                     class_2561.method_43469("bonfie.gather.ui.torches", new Object[]{onOff(var1.torches())}),
                     new class_1799(class_1802.field_8810),
                     b -> this.set(8, var1.torches() ? 0 : 1)
                  )
               );
            } else {
               var2.add(() -> this.radiusRow(var1));
            }
            break;
         case DIG:
            BonfieDigTask var6 = BonfieDigTask.byId(cP.digKind());
            BonfieDigTask var10 = var6 == BonfieDigTask.NONE ? BonfieDigTask.DIRT : var6;
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.material", new Object[]{var10.getDisplayName()}),
                  new class_1799(
                     var10 == BonfieDigTask.SAND ? class_1802.field_8858 : (var10 == BonfieDigTask.GRAVEL ? class_1802.field_8110 : class_1802.field_8831)
                  ),
                  b -> this.set(
                     14,
                     var10 == BonfieDigTask.DIRT
                        ? BonfieDigTask.SAND.getId()
                        : (var10 == BonfieDigTask.SAND ? BonfieDigTask.GRAVEL.getId() : BonfieDigTask.DIRT.getId())
                  )
               )
            );
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.depth", new Object[]{var1.depth()}),
                  new class_1799(class_1802.field_8699),
                  b -> this.set(9, (var1.depthIdx() + 1) % Av.DEPTHS.length)
               )
            );
            var2.add(() -> this.radiusRow(var1));
            break;
         case FISH:
            var2.add(() -> this.radiusRow(var1));
            var2.add(
               () -> this.row(
                  class_2561.method_43469("bonfie.gather.ui.junk", new Object[]{onOff(var1.keepJunk())}),
                  new class_1799(class_1802.field_8370),
                  b -> this.set(10, var1.keepJunk() ? 0 : 1)
               )
            );
            break;
         case MINE_BLOCK:
            class_2248 var3 = var1.customBlock();
            var2.add(
               () -> this.infoRow(
                  var3 == null
                     ? class_2561.method_43471("bonfie.gather.ui.block_unset")
                     : class_2561.method_43469("bonfie.gather.ui.block", new Object[]{var3.method_9518()}),
                  var3 == null ? new class_1799(class_1802.field_8077) : new class_1799(var3.method_8389())
               )
            );
            var2.add(this::queryRow);

            for (int var4 = 0; var4 < 5; var4++) {
               var2.add(() -> this.suggestionSlots.add(this.reserveRow()));
            }

            var2.add(() -> this.radiusRow(var1));
      }

      var2.add(
         () -> this.row(
            class_2561.method_43469("bonfie.gather.ui.limit", new Object[]{limitText(var1.limit(this.task))}),
            new class_1799(class_1802.field_8106),
            b -> this.set(0, (var1.limitIdx(this.task) + 1) % Av.LIMITS.length)
         )
      );
      var2.add(
         () -> this.row(
            class_2561.method_43469(
               "bonfie.gather.ui.full",
               new Object[]{class_2561.method_43471(var1.fullAction() == 0 ? "bonfie.gather.ui.full.chest" : "bonfie.gather.ui.full.stop")}
            ),
            new class_1799(class_1802.field_16307),
            b -> this.set(2, var1.fullAction() == 0 ? 1 : 0)
         )
      );
      if (this.task != BonfieGatherTask.FISH) {
         var2.add(
            () -> this.row(
               class_2561.method_43469("bonfie.gather.ui.protect", new Object[]{onOff(var1.protectHome())}),
               new class_1799(class_1802.field_8691),
               b -> this.set(11, var1.protectHome() ? 0 : 1)
            )
         );
      }

      var2.add(() -> this.row(class_2561.method_43471("bonfie.gather.ui.start"), new class_1799(class_1802.field_8687), b -> {
         cP.start(this.entityId, this.task.getId());
         cP.request(this.entityId);
      }));
      var2.add(
         () -> this.row(
            class_2561.method_43471("bonfie.gather_task_screen.4"),
            new class_1799(class_1802.field_8449),
            b -> this.field_22787.method_1507(new hR(this.entityId))
         )
      );
      this.beginPanel(var2.size(), 260);

      for (Runnable var12 : var2) {
         var12.run();
      }

      if (this.task == BonfieGatherTask.MINE_BLOCK) {
         this.refreshSuggestions();
      }
   }

   @Override
   protected int trackedSignature() {
      return cP.has(this.entityId) ? cP.signature() : 0;
   }

   private static boolean selectable(class_2248 b) {
      if (!b.method_9564().method_26215() && !(b instanceof class_2404)) {
         return !(b.method_36555() < 0.0F) && b.method_8389() != class_1802.field_8162
            ? class_7923.field_41178.method_10221(b.method_8389()).equals(class_7923.field_41175.method_10221(b))
            : false;
      } else {
         return false;
      }
   }

   private void refreshSuggestions() {
      for (iU var2 : this.suggestionRows) {
         this.method_37066(var2);
      }

      this.suggestionRows.clear();
      List var7 = search(this.query);

      for (int var8 = 0; var8 < this.suggestionSlots.size(); var8++) {
         int[] var3 = this.suggestionSlots.get(var8);
         iU var4;
         if (var8 < var7.size()) {
            class_2248 var5 = (class_2248)var7.get(var8);
            String var6 = class_7923.field_41175.method_10221(var5).toString();
            var4 = new iU(this.field_22793, var3[0], var3[1], var3[2], var3[3], var5.method_9518(), btn -> {
               cP.chooseBlock(this.entityId, var6);
               cP.request(this.entityId);
            }, new class_1799(var5.method_8389()), this.pal());
         } else {
            class_5250 var9 = var8 == 0 && !this.query.isBlank() ? class_2561.method_43471("bonfie.gather.ui.no_match") : class_2561.method_43473();
            var4 = new iU(this.field_22793, var3[0], var3[1], var3[2], var3[3], var9, btn -> {}, class_1799.field_8037, this.pal(), true);
            var4.field_22763 = false;
         }

         this.suggestionRows.add(var4);
         this.method_37063(var4);
      }
   }

   private class_2561 statusText() {
      Av var1 = this.cfg();
      boolean var2 = cP.task() == this.task.getId();
      class_5250 var3 = !cP.has(this.entityId)
         ? class_2561.method_43471("bonfie.gather.status.idle")
         : (
            !var2 && var1.status() != Au.DEPOSITING
               ? class_2561.method_43471("bonfie.gather.status.idle")
               : class_2561.method_43469(var1.status().key(), new Object[]{var1.statusArg()})
         );
      return class_2561.method_43469("bonfie.gather.ui.status", new Object[]{var3, var1.gathered()});
   }

   private void radiusRow(Av c) {
      this.row(
         class_2561.method_43469("bonfie.gather.ui.radius", new Object[]{c.radius(this.task)}),
         new class_1799(class_1802.field_8251),
         b -> this.set(1, (c.radiusIdx(this.task) + 1) % Av.RADII.length)
      );
   }

   private static class_2561 onOff(boolean on) {
      return class_2561.method_43471(on ? "bonfie.gather.ui.on" : "bonfie.gather.ui.off");
   }
}
