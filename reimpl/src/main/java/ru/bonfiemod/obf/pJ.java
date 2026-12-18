package ru.bonfiemod.obf;

class pJ {
   public final float mouth;
   public final float rightLid;
   public final float leftLid;
   public final float yaw;
   public final float pitch;
   public final float roll;
   public final float lift;
   public pJ(float mouth, float rightLid, float leftLid, float yaw, float pitch, float roll, float lift) { this.mouth = mouth; this.rightLid = rightLid; this.leftLid = leftLid; this.yaw = yaw; this.pitch = pitch; this.roll = roll; this.lift = lift; }
   public float mouth() { return this.mouth; }
   public float rightLid() { return this.rightLid; }
   public float leftLid() { return this.leftLid; }
   public float yaw() { return this.yaw; }
   public float pitch() { return this.pitch; }
   public float roll() { return this.roll; }
   public float lift() { return this.lift; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pJ)) return false; pJ o = (pJ) other; return mouth == o.mouth && rightLid == o.rightLid && leftLid == o.leftLid && yaw == o.yaw && pitch == o.pitch && roll == o.roll && lift == o.lift; }
   @Override public int hashCode() { return java.util.Objects.hash(mouth, rightLid, leftLid, yaw, pitch, roll, lift); }
   @Override public String toString() { return "pJ[" + "mouth=" + mouth + ", " + "rightLid=" + rightLid + ", " + "leftLid=" + leftLid + ", " + "yaw=" + yaw + ", " + "pitch=" + pitch + ", " + "roll=" + roll + ", " + "lift=" + lift + "]"; }

}
