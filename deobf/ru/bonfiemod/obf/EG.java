package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_3532;
import ru.bonfiemod.novel.NovelPose;

public final class EG {
   private byte replyLength;
   private float love;
   private int trust = 50;
   private int pairsUntilSummary;
   private static final int MILESTONE_MAX = 16;
   private byte initiative;
   private final Set<String> milestones;
   private String queuedExclusiveScene;
   private int compliments;
   private long totalMessages;
   private static final int SUMMARY_MAX = 900;
   private String summary = "";
   private EF style = EF.ROMANTIC;
   private byte depth = 1;
   private byte queuedDirectorPose;

   public void addMilestone(String value) {
      String var2 = clean(value, 120);
      if (!var2.isBlank() && !this.milestones.contains(var2)) {
         if (this.milestones.size() >= 16) {
            String var3 = this.milestones.stream().filter(item -> !isExclusiveScene(item)).findFirst().orElse(null);
            if (var3 == null) {
               return;
            }

            this.milestones.remove(var3);
         }

         this.milestones.add(var2);
      }
   }

   private static boolean isExclusiveSceneId(String value) {
      return "moonlit_walk".equals(value)
         || "confession".equals(value)
         || "symbolic_promise".equals(value)
         || "chronicle".equals(value)
         || "epilogue".equals(value);
   }

   public void addTrust(int amount) {
      this.trust = class_3532.method_15340(this.trust + amount, 0, 100);
   }

   public String getSummary() {
      return this.summary;
   }

   public void setReplyLength(int value) {
      this.replyLength = (byte)class_3532.method_15340(value, 0, 2);
   }

   public EF getStyle() {
      return this.style;
   }

   public void resetSummaryCounter() {
      this.pairsUntilSummary = 0;
   }

   public void setDepth(int value) {
      this.depth = (byte)class_3532.method_15340(value, 0, 2);
   }

   public void addLove(float amount, float affection) {
      this.love = class_3532.method_15363(this.love + amount, 0.0F, Math.max(0.0F, affection));
   }

   public String takeQueuedExclusiveScene() {
      String var1 = this.queuedExclusiveScene;
      this.queuedExclusiveScene = "";
      return var1;
   }

   public int getInitiative() {
      return this.initiative;
   }

   public void setLoveForTesting(int value, float affection) {
      this.love = class_3532.method_15363(value, 0.0F, Math.max(0.0F, affection));
   }

   public int getReplyLength() {
      return this.replyLength;
   }

   public boolean unlockStoryScene(String scene) {
      if (isExclusiveSceneId(scene) && !this.milestones.contains(sceneMilestone(scene))) {
         this.addMilestone(sceneMilestone(scene));
         this.queuedExclusiveScene = scene;
         return true;
      } else {
         return false;
      }
   }

   public void setInitiative(int value) {
      this.initiative = (byte)class_3532.method_15340(value, 0, 2);
   }

   public void queueDirectorPose(NovelPose pose) {
      this.queuedDirectorPose = pose == null ? NovelPose.NONE.id() : pose.id();
   }

   public int getCompliments() {
      return this.compliments;
   }

   public void setSummary(String value) {
      this.summary = clean(value, 900);
   }

   public void clearHistory() {
      this.love = 0.0F;
      this.pairsUntilSummary = 0;
      this.totalMessages = 0L;
      this.compliments = 0;
      this.summary = "";
      this.queuedExclusiveScene = "";
      this.milestones.clear();
   }

   private static boolean isExclusiveScene(String value) {
      return isExclusiveSceneId(value.startsWith("scene_") ? value.substring(6) : value);
   }

   public void clampLove(float affection) {
      this.love = Math.min(this.love, Math.max(0.0F, affection));
   }

   private static String sceneMilestone(String scene) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","scene_">(scene);
   }

   private static String clean(String value, int max) {
      if (value == null) {
         return "";
      } else {
         String var2 = value.replaceAll("[\\r\\n\\t]+", " ").replaceAll("\\s{2,}", " ").trim();
         return var2.length() <= max ? var2 : var2.substring(0, max);
      }
   }

   public int getDepth() {
      return this.depth;
   }

   public long getTotalMessages() {
      return this.totalMessages;
   }

   public byte takeDirectorPose() {
      byte var1 = this.queuedDirectorPose;
      this.queuedDirectorPose = NovelPose.NONE.id();
      return var1;
   }

   private static String exclusiveSceneId(int index) {
      return switch (index) {
         case 0 -> "moonlit_walk";
         case 1 -> "confession";
         case 2 -> "symbolic_promise";
         case 3 -> "chronicle";
         case 4 -> "epilogue";
         default -> "";
      };
   }

   public void countMessage() {
      if (this.totalMessages < Long.MAX_VALUE) {
         this.totalMessages++;
      }
   }

   public boolean countPair() {
      return ++this.pairsUntilSummary >= 10;
   }

   public boolean willSummarizeAfterNextPair() {
      return this.pairsUntilSummary >= 9;
   }

   public int getTrust() {
      return this.trust;
   }

   public EG() {
      this.replyLength = 1;
      this.initiative = 1;
      this.queuedExclusiveScene = "";
      this.milestones = new LinkedHashSet<>();
   }

   public void countCompliment() {
      if (this.compliments < Integer.MAX_VALUE) {
         this.compliments++;
      }
   }

   public Set<String> getMilestones() {
      return Set.copyOf(this.milestones);
   }

   public void readNbt(class_2487 nbt, float affection) {
      this.love = 0.0F;
      this.trust = 50;
      this.pairsUntilSummary = 0;
      this.totalMessages = 0L;
      this.compliments = 0;
      this.summary = "";
      this.style = EF.ROMANTIC;
      this.depth = 1;
      this.replyLength = 1;
      this.initiative = 1;
      this.queuedDirectorPose = NovelPose.NONE.id();
      this.queuedExclusiveScene = "";
      this.milestones.clear();
      if (nbt.method_10545("BonfieNovel")) {
         class_2487 var3 = nbt.method_10562("BonfieNovel");
         this.love = class_3532.method_15363(var3.method_10583("Love"), 0.0F, Math.max(0.0F, affection));
         this.trust = class_3532.method_15340(var3.method_10550("Trust"), 0, 100);
         this.pairsUntilSummary = class_3532.method_15340(var3.method_10550("Pairs"), 0, 9);
         this.totalMessages = Math.max(0L, var3.method_10537("Messages"));
         this.compliments = Math.max(0, var3.method_10550("Compliments"));
         this.summary = clean(var3.method_10558("Summary"), 900);
         this.style = EF.byId(var3.method_10558("Style"));
         this.depth = (byte)class_3532.method_15340(var3.method_10571("Depth"), 0, 2);
         this.replyLength = (byte)class_3532.method_15340(var3.method_10571("ReplyLength"), 0, 2);
         this.initiative = (byte)(
            var3.method_10573("Initiative", 1) ? class_3532.method_15340(var3.method_10571("Initiative"), 0, 2) : (var3.method_10577("Initiative") ? 1 : 0)
         );
         this.queuedDirectorPose = NovelPose.byId(var3.method_10571("QueuedPose")).id();
         String var4 = var3.method_10558("QueuedScene");
         this.queuedExclusiveScene = isExclusiveSceneId(var4) ? var4 : "";
         class_2499 var5 = var3.method_10554("Milestones", 8);

         for (int var6 = 0; var6 < var5.size(); var6++) {
            this.addMilestone(var5.method_10608(var6));
         }
      }
   }

   public void writeNbt(class_2487 nbt) {
      class_2487 var2 = new class_2487();
      var2.method_10548("Love", this.love);
      var2.method_10569("Trust", this.trust);
      var2.method_10569("Pairs", this.pairsUntilSummary);
      var2.method_10544("Messages", this.totalMessages);
      var2.method_10569("Compliments", this.compliments);
      var2.method_10582("Summary", this.summary);
      var2.method_10582("Style", this.style.id());
      var2.method_10567("Depth", this.depth);
      var2.method_10567("ReplyLength", this.replyLength);
      var2.method_10567("Initiative", this.initiative);
      var2.method_10567("QueuedPose", this.queuedDirectorPose);
      if (!this.queuedExclusiveScene.isBlank()) {
         var2.method_10582("QueuedScene", this.queuedExclusiveScene);
      }

      class_2499 var3 = new class_2499();

      for (String var5 : this.milestones) {
         var3.add(class_2519.method_23256(var5));
      }

      var2.method_10566("Milestones", var3);
      nbt.method_10566("BonfieNovel", var2);
   }

   public String unlockExclusiveScene() {
      if (this.love > 30.0F && !this.milestones.contains("scene_moonlit_walk")) {
         this.addMilestone("scene_moonlit_walk");
         return "moonlit_walk";
      } else if (this.love > 60.0F && !this.milestones.contains("scene_confession")) {
         this.addMilestone("scene_confession");
         return "confession";
      } else if (this.love > 80.0F && !this.milestones.contains("scene_symbolic_promise")) {
         this.addMilestone("scene_symbolic_promise");
         return "symbolic_promise";
      } else {
         return "";
      }
   }

   public float getLove(float affection) {
      return Math.min(this.love, Math.max(0.0F, affection));
   }

   public void setStyle(EF value) {
      this.style = value == null ? EF.ROMANTIC : value;
   }

   public boolean queueExclusiveScene(int index) {
      String var2 = exclusiveSceneId(index);
      if (var2.isBlank()) {
         return false;
      } else {
         this.addMilestone(sceneMilestone(var2));
         this.queuedExclusiveScene = var2;
         return true;
      }
   }
}
