package ru.bonfiemod.obf;

class qm {
   public final float lid;
   public final float smile;
   public final float blush;
   public final String calmMouth;
   public final float shy;
   public final float passion;
   public final float happy;
   public final int widest;
   public qm(float lid, float smile, float blush, String calmMouth, float shy, float passion, float happy, int widest) { this.lid = lid; this.smile = smile; this.blush = blush; this.calmMouth = calmMouth; this.shy = shy; this.passion = passion; this.happy = happy; this.widest = widest; }
   public float lid() { return this.lid; }
   public float smile() { return this.smile; }
   public float blush() { return this.blush; }
   public String calmMouth() { return this.calmMouth; }
   public float shy() { return this.shy; }
   public float passion() { return this.passion; }
   public float happy() { return this.happy; }
   public int widest() { return this.widest; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qm)) return false; qm o = (qm) other; return lid == o.lid && smile == o.smile && blush == o.blush && java.util.Objects.equals(calmMouth, o.calmMouth) && shy == o.shy && passion == o.passion && happy == o.happy && widest == o.widest; }
   @Override public int hashCode() { return java.util.Objects.hash(lid, smile, blush, calmMouth, shy, passion, happy, widest); }
   @Override public String toString() { return "qm[" + "lid=" + lid + ", " + "smile=" + smile + ", " + "blush=" + blush + ", " + "calmMouth=" + calmMouth + ", " + "shy=" + shy + ", " + "passion=" + passion + ", " + "happy=" + happy + ", " + "widest=" + widest + "]"; }

}
