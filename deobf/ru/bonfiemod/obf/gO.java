package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_437;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class gO extends iX {
   private final String group;
   public static final String MAIN = "";

   static class_2561 groupLabel(String id) {
      if (id != null && !"".equals(id)) {
         String var1 = id;
         String var2 = class_310.method_1551().method_1526().method_4669();

         for (sE var4 : DlcManager.packs()) {
            if (var4.getId().equals(id)) {
               var1 = var4.displayName(var2 != null && var2.startsWith("en"));
            }
         }

         return class_2561.method_43469("bonfie.anim_test.group.dlc", new Object[]{var1});
      } else {
         return class_2561.method_43471("bonfie.anim_test.group.main");
      }
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }

   protected void method_25426() {
      Map var1 = groups();
      if (this.group == null) {
         this.beginPanel(var1.size() + 1, 240);

         for (String var7 : var1.keySet()) {
            this.row(
               groupLabel(var7),
               new class_1799("".equals(var7) ? class_1802.field_8694 : class_1802.field_8106),
               b -> this.field_22787.method_1507(new gO(this.entityId, var7))
            );
         }

         this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gT(this.entityId)));
      } else {
         List var2 = var1.getOrDefault(this.group, List.of());
         this.beginPanel(var2.size() + 1, 240);

         for (String var4 : var2) {
            String var5 = var4.startsWith("ffreddy_")
               ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.anim_test.puppet.">(var4)
               : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(var4);
            this.row(
               var5,
               new class_1799(class_1802.field_8694),
               b -> this.field_22787
                  .method_1507(
                     (class_437)("tangle".equals(var4)
                        ? new gQ(this.entityId)
                        : new gR(this.entityId, var5, yT.all(var4).length > 0 ? yT.all(var4) : tA.personal(var4), id -> new gO(id, this.group)))
                  )
            );
         }

         this.row("bonfie.anim_test_list_screen.3", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gO(this.entityId)));
      }
   }

   static String dlcOf(String girl) {
      String var1 = girl.startsWith("ffreddy_") ? "ffreddy" : girl;

      for (CompanionVariant var5 : CompanionVariant.values()) {
         if (var5.getId().equals(var1)) {
            String var6 = var5.dlcId();
            return var6 == null ? "" : var6;
         }
      }

      return "";
   }

   public gO(int entityId) {
      super("bonfie.anim_test_screen.12", speakerName(entityId), "bonfie.anim_test.group.hint", entityId);
      this.group = null;
   }

   public gO(int entityId, String group) {
      super(class_2561.method_43471("bonfie.anim_test_screen.12"), groupLabel(groupx), class_2561.method_43471("bonfie.anim_test_screen.13"), entityId);
      this.group = groupx;
   }

   private static Map<String, List<String>> groups() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("", new ArrayList());

      for (String var4 : tA.girlsWithGestures()) {
         var0.computeIfAbsent(dlcOf(var4), k -> new ArrayList<>()).add(var4);
      }

      for (String var9 : yT.girlsWithGestures()) {
         List var5 = var0.computeIfAbsent(dlcOf(var9), k -> new ArrayList());
         if (!var5.contains(var9)) {
            var5.add(var9);
         }
      }

      if (((List)var0.get("")).isEmpty()) {
         var0.remove("");
      }

      return var0;
   }
}
