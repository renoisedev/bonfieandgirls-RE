package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_3222;
import ru.bonfiemod.ai.AiTask;

final class Ez {
   static String build(u config, class_3222 player, GirlEntity girl, boolean summarizeAfterReply, String memoryFocus) {
      EG var5 = girl.getRelationship().getNovel();
      String var6 = Q.build(
         config,
         ah.capture(girl, player),
         aj.capture(girl),
         girl.getProfile().asPromptBlock(),
         AiTask.idsFor(girl),
         K.idsFor(girl),
         false,
         L.rule(player),
         var5.getDepth() > 0,
         ah.instructionFor(girl),
         ao.forGirl(girl)
      );

      String var7 = switch (var5.getReplyLength()) {
         case 0 -> "one short sentence";
         case 2 -> "two or three substantial sentences";
         default -> "one or two sentences";
      };
      return var6
         + Math.round(girl.getAffection())
         + Math.round(var5.getLove(girl.getAffection()))
         + var5.getTrust()
         + var5.getStyle().id()
         + var5.getInitiative()
         + (
            var5.getSummary().isBlank()
               ? ""
               : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","\nCompact memory: ">(var5.getSummary())
         )
         + (
            var5.getMilestones().isEmpty()
               ? ""
               : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","\nUnlocked relationship milestones: ">(
                  String.join(", ", var5.getMilestones())
               )
         )
         + (
            memoryFocus != null && !memoryFocus.isBlank()
               ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","\nA shared memory about "," was just shown to the player. Let it naturally colour your answer without naming a card or reciting a log.">(
                  memoryFocus
               )
               : ""
         )
         + var7
         + (
            summarizeAfterReply
               ? " This is the tenth player exchange since the previous saved memory. Put a compact three- or four-sentence summary of the relationship and important emotional moments into compact memory."
               : " Leave compact memory empty; it is saved only every tenth player exchange."
         );
   }

   private Ez() {
   }
}
