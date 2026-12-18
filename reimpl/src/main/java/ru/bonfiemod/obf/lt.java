package ru.bonfiemod.obf;

import java.util.List;

class lt {
   public final float near;
   public final boolean alarm;
   public final List<ls> chat;
   public lt(float near, boolean alarm, List<ls> chat) { this.near = near; this.alarm = alarm; this.chat = chat; }
   public float near() { return this.near; }
   public boolean alarm() { return this.alarm; }
   public List<ls> chat() { return this.chat; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lt)) return false; lt o = (lt) other; return near == o.near && alarm == o.alarm && java.util.Objects.equals(chat, o.chat); }
   @Override public int hashCode() { return java.util.Objects.hash(near, alarm, chat); }
   @Override public String toString() { return "lt[" + "near=" + near + ", " + "alarm=" + alarm + ", " + "chat=" + chat + "]"; }

}
