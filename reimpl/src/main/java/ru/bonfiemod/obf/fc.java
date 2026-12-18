package ru.bonfiemod.obf;

class fc {
   public final eE group;
   public final String bone;
   public fc(eE group, String bone) { this.group = group; this.bone = bone; }
   public eE group() { return this.group; }
   public String bone() { return this.bone; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fc)) return false; fc o = (fc) other; return java.util.Objects.equals(group, o.group) && java.util.Objects.equals(bone, o.bone); }
   @Override public int hashCode() { return java.util.Objects.hash(group, bone); }
   @Override public String toString() { return "fc[" + "group=" + group + ", " + "bone=" + bone + "]"; }

}
