package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.relationship.RelationshipStage;

public final class Fw {
   private final EG novel;
   private static final float SATIATION_CAP = 5.0F;
   private boolean stageReactionPending;
   private static final int ABSENCE_CHECK = 200;
   private static final float REPEAT_KIND_GAIN = 0.5F;
   private static final float NEW_KIND_GAIN = 5.0F;
   public static final float STORY_SCALE = 0.5F;
   public static final int CONTACT_RECOVERY = 12000;
   public static final float FRESH_BONUS = 2.0F;
   private static final int ABSENCE_TICKS = 72000;
   public static final float SATIATION_ZERO = 4.0F;
   private final Map<String, Fv> satiation;
   private static final float ABSENCE_DECAY = 0.4F;
   private RelationshipStage stage = RelationshipStage.STRANGER;
   private final GirlEntity girl;
   private static final float SATIATION_STEP = 0.5F;
   public static final String CONTACT = "contact";
   public static final int TALK_RECOVERY = 12000;
   public static final String TALK = "talk";
   public static final float ROUTINE_SCALE = 0.1F;
   private boolean plushGiftGiven;

   public void tick() {
      this.playStageReaction();
      if (this.girl.field_6012 % 200 == 0 && this.girl.field_6012 != 0) {
         this.checkStageUp();
         if (this.girl.ticksSinceInteraction() >= 72000) {
            float var1 = this.floor();
            if (!(this.girl.getAffection() <= var1)) {
               this.girl.setAffection(Math.max(var1, this.girl.getAffection() - 0.4F));
               this.novel.clampLove(this.girl.getAffection());
            }
         }
      }
   }

   private void playStageReaction() {
      if (this.stageReactionPending && !this.girl.isActionPlaying()) {
         this.girl.requestAction("laugh");
         if (this.girl.isActionPlaying()) {
            this.stageReactionPending = false;
         }
      }
   }

   private void relax(Fv s, int recoveryTicks) {
      if (s.updatedAt != 0 && recoveryTicks > 0) {
         s.level = Math.max(0.0F, s.level - (float)(this.girl.field_6012 - s.updatedAt) / recoveryTicks);
      }
   }

   private void advance(Fv s) {
      s.level = Math.min(5.0F, s.level + 1.0F);
      s.updatedAt = this.girl.field_6012;
   }

   private void addAffection(float amount) {
      if (!(amount <= 0.0F)) {
         this.girl.setAffection(Math.min(100.0F, this.girl.getAffection() + amount));
         this.novel.clampLove(this.girl.getAffection());
         this.checkStageUp();
      }
   }

   private void announce() {
      if (this.girl.method_35057() instanceof class_1657 var1) {
         this.girl.sayTo(var1, this.stage.reachedKey(ci.girlId(this.girl)), SpeechPriority.URGENT, "stage_up");
         this.stageReactionPending = true;
         this.playStageReaction();
         this.girl.playGiggleSound();
         if (this.girl.method_37908() instanceof class_3218 var4) {
            var4.method_14199(EW.CONTACT_HEART, this.girl.method_23317(), this.girl.method_23323(1.0), this.girl.method_23321(), 12, 0.4, 0.4, 0.4, 0.02);
         }
      }
   }

   public float diminish(String action, float base, int recoveryTicks) {
      Fv var4 = this.satiation.computeIfAbsent(action, k -> new Fv());
      this.relax(var4, recoveryTicks);
      float var5 = base * (float)Math.pow(0.5, var4.level);
      this.advance(var4);
      return var5;
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10582("BonfieStage", this.stage.getId());
      nbt.method_10556("BonfiePlushGiftGiven", this.plushGiftGiven);
      class_2487 var2 = new class_2487();

      for (Entry var4 : this.satiation.entrySet()) {
         var2.method_10548((String)var4.getKey(), ((Fv)var4.getValue()).level);
      }

      nbt.method_10566("BonfieSatiation", var2);
      this.novel.writeNbt(nbt);
   }

   private void givePlushAtFullDevotion() {
      if (!this.plushGiftGiven && this.stage == RelationshipStage.DEAREST && !(this.girl.getAffection() < 100.0F)) {
         if (this.girl.method_35057() instanceof class_1657 var1 && !this.girl.method_37908().field_9236) {
            class_1799 var5 = new class_1799(CH.plushItem(ci.girlId(this.girl)));
            if (!var1.method_31548().method_7394(var5)) {
               var1.method_7328(var5, false);
            }

            this.plushGiftGiven = true;
            this.girl.sayTo(var1, plushGiftLine(ci.girlId(this.girl)), SpeechPriority.URGENT, "plush_gift");
            this.girl.requestActionForced("gift_soft");
            this.girl.playGiggleSound();
            if (this.girl.method_37908() instanceof class_3218 var3) {
               var3.method_14199(EW.CONTACT_HEART, this.girl.method_23317(), this.girl.method_23323(1.0), this.girl.method_23321(), 8, 0.25, 0.25, 0.25, 0.02);
            }
         }
      }
   }

   public Fw(GirlEntity girl) {
      this.satiation = new HashMap<>();
      this.novel = new EG();
      this.girl = girlx;
   }

   private static String plushGiftLine(String girlId) {
      return switch (girlId) {
         case "chiku" -> "bonfie.plush.gift.chiku";
         case "fexa" -> "bonfie.plush.gift.fexa";
         case "lucia" -> "bonfie.plush.gift.lucia";
         case "frenni" -> "bonfie.plush.gift.frenni";
         case "marie" -> "bonfie.plush.gift.marie";
         case "elora" -> "bonfie.plush.gift.elora";
         case "rubie" -> "bonfie.plush.gift.rubie";
         case "goldie" -> "bonfie.plush.gift.goldie";
         case "malo" -> "bonfie.plush.gift.malo";
         case "renamon" -> "bonfie.plush.gift.renamon";
         case "roxy" -> "bonfie.plush.gift.roxy";
         case "miko" -> "bonfie.plush.gift.miko";
         case "nile" -> "bonfie.plush.gift.nile";
         case "sammy" -> "bonfie.plush.gift.sammy";
         case "poppi" -> "bonfie.plush.gift.poppi";
         case "celestia" -> "bonfie.plush.gift.celestia";
         case "nyx" -> "bonfie.plush.gift.nyx";
         case "skelliga" -> "bonfie.plush.gift.skelliga";
         case "kaboom" -> "bonfie.plush.gift.kaboom";
         case "ballora" -> "bonfie.plush.gift.ballora";
         case "ffreddy" -> "bonfie.plush.gift.ffreddy";
         case "ffoxy" -> "bonfie.plush.gift.ffoxy";
         case "lolbit" -> "bonfie.plush.gift.lolbit";
         case "ankha" -> "bonfie.plush.gift.ankha";
         case "vilma" -> "bonfie.plush.gift.vilma";
         case "eliza" -> "bonfie.plush.gift.eliza";
         case "enni" -> "bonfie.plush.gift.enni";
         case "fluttershy" -> "bonfie.plush.gift.fluttershy";
         case "rorre" -> "bonfie.plush.gift.rorre";
         case "tsira" -> "bonfie.plush.gift.tsira";
         case "ari" -> "bonfie.plush.gift.ari";
         case "siera" -> "bonfie.plush.gift.siera";
         case "tangle" -> "bonfie.plush.gift.tangle";
         default -> "bonfie.plush.gift.bonfie";
      };
   }

   public void onEpisode(MemoryKind kind) {
      boolean var2 = this.girl.getMemory().count(kind) <= 1;
      float var3 = var2 ? 5.0F : 0.5F;
      var3 *= Math.max(0.5F, kind.getWeight() / 6.0F);
      this.addStory(var3);
   }

   public void addRoutine(String action, float base, int recoveryTicks) {
      this.addAffection(this.routineAffection(action, base, recoveryTicks));
   }

   public void addStory(float base) {
      this.addAffection(base * 0.5F);
   }

   public EG getNovel() {
      return this.novel;
   }

   public void checkStageUp() {
      RelationshipStage var1 = RelationshipStage.current(this.girl, this.girl.getAffection());
      if (var1.ordinal() > this.stage.ordinal()) {
         this.stage = var1;
         this.announce();
      }

      this.givePlushAtFullDevotion();
   }

   public RelationshipStage getStage() {
      return this.stage;
   }

   public float routineAffection(String action, float base, int recoveryTicks) {
      Fv var4 = this.satiation.computeIfAbsent(action, k -> new Fv());
      this.relax(var4, recoveryTicks);
      float var5 = var4.level >= 4.0F ? 0.0F : base * 0.1F * 2.0F * (float)Math.pow(0.5, var4.level);
      this.advance(var4);
      return var5;
   }

   public float floor() {
      return this.stage.getFloor();
   }

   public void readNbt(class_2487 nbt) {
      this.stageReactionPending = false;
      this.plushGiftGiven = nbt.method_10577("BonfiePlushGiftGiven");
      this.satiation.clear();
      if (nbt.method_10545("BonfieSatiation")) {
         class_2487 var2 = nbt.method_10562("BonfieSatiation");

         for (String var4 : var2.method_10541()) {
            Fv var5 = new Fv();
            var5.level = var2.method_10583(var4);
            this.satiation.put(var4, var5);
         }
      }

      this.novel.readNbt(nbt, this.girl.getAffection());
      if (nbt.method_10545("BonfieStage")) {
         this.stage = RelationshipStage.byId(nbt.method_10558("BonfieStage"));
      } else {
         this.stage = RelationshipStage.current(this.girl, this.girl.getAffection());
      }
   }
}
