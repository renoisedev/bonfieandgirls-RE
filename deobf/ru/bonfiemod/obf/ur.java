package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1531;
import net.minecraft.class_1738;
import net.minecraft.class_1740;
import net.minecraft.class_1741;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;

public class ur extends class_1352 {
   private int cooldown;
   private final GirlEntity bonfie;
   private static final double REACH_SQ = 9.0;
   private static final int APPROACH_TIMEOUT = 300;
   private class_1531 target;
   private int approachTicks;
   private static final double SEARCH_RADIUS = 8.0;
   private static final int DONE_COOLDOWN = 1000;
   private static final double LOSE_SQ = 400.0;
   private static final int REPATH_INTERVAL = 10;
   private int repathTimer;

   public boolean method_6266() {
      return this.target != null && this.target.method_5805() && this.approachTicks < 300 && this.bonfie.method_5858(this.target) < 400.0 && this.isActive();
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   public void method_6268() {
      if (this.target != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_35111(this.target);
         if (this.bonfie.method_5858(this.target) > 9.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6335(this.target, 0.9);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.requestAction("think_pose");
            this.bonfie.speakToOwner(this.lineFor(this.armorTier(this.target)), 800);
            this.bonfie.getAttentionMemory().note(uv.token("armor_stand", this.target));
            this.cooldown = 1000;
            this.target = null;
         }
      }
   }

   private int materialTier(class_1738 armor) {
      class_1741 var2 = armor.method_7686();
      if (var2 == class_1740.field_21977) {
         return 6;
      } else if (var2 == class_1740.field_7889) {
         return 5;
      } else if (var2 == class_1740.field_7892) {
         return 4;
      } else if (var2 == class_1740.field_7887) {
         return 3;
      } else if (var2 == class_1740.field_7895) {
         return 2;
      } else {
         return var2 != class_1740.field_7897 && var2 != class_1740.field_7890 ? 1 : 1;
      }
   }

   private int armorTier(class_1531 stand) {
      int var2 = 0;

      for (class_1799 var4 : stand.method_5661()) {
         if (!var4.method_7960() && var4.method_7909() instanceof class_1738 var5) {
            int var7 = this.materialTier(var5);
            if (var7 > var2) {
               var2 = var7;
            }
         }
      }

      return var2;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.target = null;
      this.cooldown = 200;
   }

   public ur(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         class_238 var1 = this.bonfie.method_5829().method_1009(8.0, 4.0, 8.0);
         List var2 = this.bonfie
            .method_37908()
            .method_8390(
               class_1531.class, var1, s -> s.method_5805() && this.armorTier(s) > 0 && this.bonfie.getAttentionMemory().isFresh(uv.token("armor_stand", s))
            );
         if (var2.isEmpty()) {
            this.cooldown = 100;
            return false;
         } else {
            this.target = (class_1531)var2.get(this.bonfie.method_6051().method_43048(var2.size()));
            return true;
         }
      }
   }

   private String lineFor(int tier) {
      return switch (tier) {
         case 2 -> "bonfie.armor_stand_comment_goal.5";
         case 3 -> "bonfie.armor_stand_comment_goal.4";
         case 4 -> "bonfie.armor_stand_comment_goal.3";
         case 5 -> "bonfie.armor_stand_comment_goal.2";
         case 6 -> "bonfie.armor_stand_comment_goal.1";
         default -> "bonfie.armor_stand_comment_goal.6";
      };
   }
}
