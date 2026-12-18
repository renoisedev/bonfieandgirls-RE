package ru.bonfiemod.obf;

public class di {
   public final int style;
   public final int depth;
   public final int replyLength;
   public final int initiative;
   public final float mood;
   public final float affection;
   public final float love;
   public final int trust;
   public final long messages;
   public final int compliments;
   public final int gifts;
   public final int adventures;
   public final long daysTogether;
   public final int relationshipStage;
   public final int milestones;
   public di(int style, int depth, int replyLength, int initiative, float mood, float affection, float love, int trust, long messages, int compliments, int gifts, int adventures, long daysTogether, int relationshipStage, int milestones) { this.style = style; this.depth = depth; this.replyLength = replyLength; this.initiative = initiative; this.mood = mood; this.affection = affection; this.love = love; this.trust = trust; this.messages = messages; this.compliments = compliments; this.gifts = gifts; this.adventures = adventures; this.daysTogether = daysTogether; this.relationshipStage = relationshipStage; this.milestones = milestones; }
   public int style() { return this.style; }
   public int depth() { return this.depth; }
   public int replyLength() { return this.replyLength; }
   public int initiative() { return this.initiative; }
   public float mood() { return this.mood; }
   public float affection() { return this.affection; }
   public float love() { return this.love; }
   public int trust() { return this.trust; }
   public long messages() { return this.messages; }
   public int compliments() { return this.compliments; }
   public int gifts() { return this.gifts; }
   public int adventures() { return this.adventures; }
   public long daysTogether() { return this.daysTogether; }
   public int relationshipStage() { return this.relationshipStage; }
   public int milestones() { return this.milestones; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof di)) return false; di o = (di) other; return style == o.style && depth == o.depth && replyLength == o.replyLength && initiative == o.initiative && mood == o.mood && affection == o.affection && love == o.love && trust == o.trust && messages == o.messages && compliments == o.compliments && gifts == o.gifts && adventures == o.adventures && daysTogether == o.daysTogether && relationshipStage == o.relationshipStage && milestones == o.milestones; }
   @Override public int hashCode() { return java.util.Objects.hash(style, depth, replyLength, initiative, mood, affection, love, trust, messages, compliments, gifts, adventures, daysTogether, relationshipStage, milestones); }
   @Override public String toString() { return "di[" + "style=" + style + ", " + "depth=" + depth + ", " + "replyLength=" + replyLength + ", " + "initiative=" + initiative + ", " + "mood=" + mood + ", " + "affection=" + affection + ", " + "love=" + love + ", " + "trust=" + trust + ", " + "messages=" + messages + ", " + "compliments=" + compliments + ", " + "gifts=" + gifts + ", " + "adventures=" + adventures + ", " + "daysTogether=" + daysTogether + ", " + "relationshipStage=" + relationshipStage + ", " + "milestones=" + milestones + "]"; }

}
