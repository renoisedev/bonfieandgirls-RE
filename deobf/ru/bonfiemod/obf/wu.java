package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1534;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;

public class wu extends class_1352 {
   private int approachTicks;
   private static final int DONE_COOLDOWN = 1000;
   private static final double REACH_SQ = 9.0;
   private static final double SEARCH_RADIUS = 8.0;
   private final GirlEntity bonfie;
   private static final double LOSE_SQ = 400.0;
   private static final String[] ART_LINES = new String[]{
      "bonfie.painting_comment_goal.1",
      "bonfie.painting_comment_goal.2",
      "bonfie.painting_comment_goal.3",
      "bonfie.painting_comment_goal.4",
      "bonfie.painting_comment_goal.5",
      "bonfie.painting_comment_goal.6"
   };
   private int repathTimer;
   private static final int REPATH_INTERVAL = 10;
   private int cooldown;
   private class_1534 target;
   private static final int APPROACH_TIMEOUT = 300;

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
            .method_8390(class_1534.class, var1, p -> p.method_5805() && this.bonfie.getAttentionMemory().isFresh(uv.token("painting", p)));
         if (var2.isEmpty()) {
            this.cooldown = 100;
            return false;
         } else {
            this.target = (class_1534)var2.get(this.bonfie.method_6051().method_43048(var2.size()));
            return true;
         }
      }
   }

   public boolean method_6266() {
      return this.target != null && this.target.method_5805() && this.approachTicks < 300 && this.bonfie.method_5858(this.target) < 400.0 && this.isActive();
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.target = null;
      this.cooldown = 200;
   }

   public wu(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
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
            this.bonfie.speakToOwner(ART_LINES[this.bonfie.method_6051().method_43048(ART_LINES.length)], 800);
            this.bonfie.getAttentionMemory().note(uv.token("painting", this.target));
            this.cooldown = 1000;
            this.target = null;
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }
}
