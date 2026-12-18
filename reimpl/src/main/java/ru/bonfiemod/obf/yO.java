package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_243;

class yO {
   public final xY girl;
   public final UUID owner;
   public final String action;
   public final UUID target;
   public final class_243 direction;
   public final String dimension;
   public final UUID ownerVehicle;
   public final long expires;
   public yO(xY girl, UUID owner, String action, UUID target, class_243 direction, String dimension, UUID ownerVehicle, long expires) { this.girl = girl; this.owner = owner; this.action = action; this.target = target; this.direction = direction; this.dimension = dimension; this.ownerVehicle = ownerVehicle; this.expires = expires; }
   public xY girl() { return this.girl; }
   public UUID owner() { return this.owner; }
   public String action() { return this.action; }
   public UUID target() { return this.target; }
   public class_243 direction() { return this.direction; }
   public String dimension() { return this.dimension; }
   public UUID ownerVehicle() { return this.ownerVehicle; }
   public long expires() { return this.expires; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yO)) return false; yO o = (yO) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(owner, o.owner) && java.util.Objects.equals(action, o.action) && java.util.Objects.equals(target, o.target) && java.util.Objects.equals(direction, o.direction) && java.util.Objects.equals(dimension, o.dimension) && java.util.Objects.equals(ownerVehicle, o.ownerVehicle) && expires == o.expires; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, owner, action, target, direction, dimension, ownerVehicle, expires); }
   @Override public String toString() { return "yO[" + "girl=" + girl + ", " + "owner=" + owner + ", " + "action=" + action + ", " + "target=" + target + ", " + "direction=" + direction + ", " + "dimension=" + dimension + ", " + "ownerVehicle=" + ownerVehicle + ", " + "expires=" + expires + "]"; }

}
