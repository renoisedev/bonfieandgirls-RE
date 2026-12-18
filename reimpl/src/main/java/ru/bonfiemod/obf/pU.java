package ru.bonfiemod.obf;

public class pU {
   public final boolean active;
   public final boolean scene;
   public final pE phase;
   public final float elapsedSeconds;
   public final float alpha;
   public final float progress;
   public final boolean audioReady;
   public final boolean audioStarted;
   public final int headFrames;
   public final int presentsFrames;
   public final int creditFrames;
   public final long readyAt;
   public final long startedAt;
   public pU(boolean active, boolean scene, pE phase, float elapsedSeconds, float alpha, float progress, boolean audioReady, boolean audioStarted, int headFrames, int presentsFrames, int creditFrames, long readyAt, long startedAt) { this.active = active; this.scene = scene; this.phase = phase; this.elapsedSeconds = elapsedSeconds; this.alpha = alpha; this.progress = progress; this.audioReady = audioReady; this.audioStarted = audioStarted; this.headFrames = headFrames; this.presentsFrames = presentsFrames; this.creditFrames = creditFrames; this.readyAt = readyAt; this.startedAt = startedAt; }
   public boolean active() { return this.active; }
   public boolean scene() { return this.scene; }
   public pE phase() { return this.phase; }
   public float elapsedSeconds() { return this.elapsedSeconds; }
   public float alpha() { return this.alpha; }
   public float progress() { return this.progress; }
   public boolean audioReady() { return this.audioReady; }
   public boolean audioStarted() { return this.audioStarted; }
   public int headFrames() { return this.headFrames; }
   public int presentsFrames() { return this.presentsFrames; }
   public int creditFrames() { return this.creditFrames; }
   public long readyAt() { return this.readyAt; }
   public long startedAt() { return this.startedAt; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pU)) return false; pU o = (pU) other; return active == o.active && scene == o.scene && java.util.Objects.equals(phase, o.phase) && elapsedSeconds == o.elapsedSeconds && alpha == o.alpha && progress == o.progress && audioReady == o.audioReady && audioStarted == o.audioStarted && headFrames == o.headFrames && presentsFrames == o.presentsFrames && creditFrames == o.creditFrames && readyAt == o.readyAt && startedAt == o.startedAt; }
   @Override public int hashCode() { return java.util.Objects.hash(active, scene, phase, elapsedSeconds, alpha, progress, audioReady, audioStarted, headFrames, presentsFrames, creditFrames, readyAt, startedAt); }
   @Override public String toString() { return "pU[" + "active=" + active + ", " + "scene=" + scene + ", " + "phase=" + phase + ", " + "elapsedSeconds=" + elapsedSeconds + ", " + "alpha=" + alpha + ", " + "progress=" + progress + ", " + "audioReady=" + audioReady + ", " + "audioStarted=" + audioStarted + ", " + "headFrames=" + headFrames + ", " + "presentsFrames=" + presentsFrames + ", " + "creditFrames=" + creditFrames + ", " + "readyAt=" + readyAt + ", " + "startedAt=" + startedAt + "]"; }

}
