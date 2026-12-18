package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_2561;

public class iO {
   public final int entityId;
   public final String sceneId;
   public final class_2561 memoryCard;
   public final String line;
   public final List<String> choices;
   public final boolean waiting;
   public final float mood;
   public final float affection;
   public final float love;
   public final int trust;
   public iO(int entityId, String sceneId, class_2561 memoryCard, String line, List<String> choices, boolean waiting, float mood, float affection, float love, int trust) { this.entityId = entityId; this.sceneId = sceneId; this.memoryCard = memoryCard; this.line = line; this.choices = choices; this.waiting = waiting; this.mood = mood; this.affection = affection; this.love = love; this.trust = trust; }
   public int entityId() { return this.entityId; }
   public String sceneId() { return this.sceneId; }
   public class_2561 memoryCard() { return this.memoryCard; }
   public String line() { return this.line; }
   public List<String> choices() { return this.choices; }
   public boolean waiting() { return this.waiting; }
   public float mood() { return this.mood; }
   public float affection() { return this.affection; }
   public float love() { return this.love; }
   public int trust() { return this.trust; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof iO)) return false; iO o = (iO) other; return entityId == o.entityId && java.util.Objects.equals(sceneId, o.sceneId) && java.util.Objects.equals(memoryCard, o.memoryCard) && java.util.Objects.equals(line, o.line) && java.util.Objects.equals(choices, o.choices) && waiting == o.waiting && mood == o.mood && affection == o.affection && love == o.love && trust == o.trust; }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, sceneId, memoryCard, line, choices, waiting, mood, affection, love, trust); }
   @Override public String toString() { return "iO[" + "entityId=" + entityId + ", " + "sceneId=" + sceneId + ", " + "memoryCard=" + memoryCard + ", " + "line=" + line + ", " + "choices=" + choices + ", " + "waiting=" + waiting + ", " + "mood=" + mood + ", " + "affection=" + affection + ", " + "love=" + love + ", " + "trust=" + trust + "]"; }

}
