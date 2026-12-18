package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_3222;
import ru.bonfiemod.ai.AiTask;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.EG;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.K;
import ru.bonfiemod.obf.L;
import ru.bonfiemod.obf.Q;
import ru.bonfiemod.obf.ah;
import ru.bonfiemod.obf.aj;
import ru.bonfiemod.obf.ao;
import ru.bonfiemod.obf.u;

final class Ez {
   static String build(u u2, class_3222 class_32222, GirlEntity girlEntity, boolean bl, String string) {
        EG eG = girlEntity.getRelationship().getNovel();
        String string2 = Q.build(u2, ah.capture(girlEntity, (class_1657)class_32222), aj.capture(girlEntity), girlEntity.getProfile().asPromptBlock(), AiTask.idsFor(girlEntity), K.idsFor(girlEntity), false, L.rule((class_1657)class_32222), eG.getDepth() > 0, ah.instructionFor(girlEntity), ao.forGirl(girlEntity));
        String string3 = switch (eG.getReplyLength()) {
            case 0 -> "one short sentence";
            case 2 -> "two or three substantial sentences";
            default -> "one or two sentences";
        };
        return (((String)string2) + "\n\nYou are inside a private visual-novel scene. Never perform game actions; return an empty actions array. Keep consent, boundaries and the relationship level believable. Do not use markdown, stage directions, or names before speech.\nRelationship: affection=" + ((int)Math.round(girlEntity.getAffection())) + ", love=" + (Math.round(eG.getLove(girlEntity.getAffection()))) + ", trust=" + (eG.getTrust()) + ", tone=" + (eG.getStyle().id()) + ", initiative level=" + (eG.getInitiative()) + ((String)(eG.getSummary().isBlank() ? "" : ("\nCompact memory: " + ((String)eG.getSummary())))) + ((String)(eG.getMilestones().isEmpty() ? "" : ("\nUnlocked relationship milestones: " + ((String)String.join((CharSequence)", ", eG.getMilestones()))))) + ((String)(string == null || string.isBlank() ? "" : ("\nA shared memory about " + ((String)string) + " was just shown to the player. Let it naturally colour your answer without naming a card or reciting a log."))) + "\nReply length: " + (string3) + "\n\nReturn exactly one JSON object with fields dialogue and actions. actions must be []. dialogue must have exactly twelve fields separated by ||| in this order: spoken reply ||| choice 1 ||| choice 2 ||| choice 3 ||| pose ||| mood delta ||| affection delta ||| trust delta ||| love delta ||| compact memory ||| milestone ||| compliment. Use pose only from: neutral, cute, flirt, sad, angry, shy, passionate, surprised, happy, thoughtful, crying. Mood delta is an integer from -5 to 5; affection delta is a number from -2 to 2; trust delta is an integer from -5 to 5; love delta is a number from -5 to 5. Memory and milestone may be empty. Choices are short, distinct first-person replies the player can select. Compliment is 1 only if the current player line is a sincere compliment to you; otherwise it is 0. Do not put ||| inside any field." + (bl ? " This is the tenth player exchange since the previous saved memory. Put a compact three- or four-sentence summary of the relationship and important emotional moments into compact memory." : " Leave compact memory empty; it is saved only every tenth player exchange."));
    }

   Ez() {
   }
}
