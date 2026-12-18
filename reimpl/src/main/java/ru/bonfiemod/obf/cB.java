package ru.bonfiemod.obf;

public class cB {
   public final int entityId;
   public final String kind;
   public final int elapsed;
   public final int remaining;
   public final int phase;
   public final int revealed;
   public final int left;
   public final int right;
   public final int successes;
   public final int cue;
   public final int next;
   public final long received;
   public cB(int entityId, String kind, int elapsed, int remaining, int phase, int revealed, int left, int right, int successes, int cue, int next, long received) { this.entityId = entityId; this.kind = kind; this.elapsed = elapsed; this.remaining = remaining; this.phase = phase; this.revealed = revealed; this.left = left; this.right = right; this.successes = successes; this.cue = cue; this.next = next; this.received = received; }
   public int entityId() { return this.entityId; }
   public String kind() { return this.kind; }
   public int elapsed() { return this.elapsed; }
   public int remaining() { return this.remaining; }
   public int phase() { return this.phase; }
   public int revealed() { return this.revealed; }
   public int left() { return this.left; }
   public int right() { return this.right; }
   public int successes() { return this.successes; }
   public int cue() { return this.cue; }
   public int next() { return this.next; }
   public long received() { return this.received; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cB)) return false; cB o = (cB) other; return entityId == o.entityId && java.util.Objects.equals(kind, o.kind) && elapsed == o.elapsed && remaining == o.remaining && phase == o.phase && revealed == o.revealed && left == o.left && right == o.right && successes == o.successes && cue == o.cue && next == o.next && received == o.received; }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, kind, elapsed, remaining, phase, revealed, left, right, successes, cue, next, received); }
   @Override public String toString() { return "cB[" + "entityId=" + entityId + ", " + "kind=" + kind + ", " + "elapsed=" + elapsed + ", " + "remaining=" + remaining + ", " + "phase=" + phase + ", " + "revealed=" + revealed + ", " + "left=" + left + ", " + "right=" + right + ", " + "successes=" + successes + ", " + "cue=" + cue + ", " + "next=" + next + ", " + "received=" + received + "]"; }

   public float nextNow() {
      return this.next - this.since();
   }

   public float since() {
      return Math.min(6.0F, (float)(System.nanoTime() - this.received) / 5.0E7F);
   }

   public float elapsedNow() {
      return this.elapsed + this.since();
   }
}
