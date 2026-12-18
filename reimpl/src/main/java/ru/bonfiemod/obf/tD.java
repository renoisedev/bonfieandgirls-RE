package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_5321;

public class tD {
   public final UUID uuid;
   public final UUID owner;
   public final String nameKey;
   public final class_5321<class_1937> world;
   public final class_2338 pos;
   public final byte mode;
   public final boolean frozen;
   public tD(UUID uuid, UUID owner, String nameKey, class_5321<class_1937> world, class_2338 pos, byte mode, boolean frozen) { this.uuid = uuid; this.owner = owner; this.nameKey = nameKey; this.world = world; this.pos = pos; this.mode = mode; this.frozen = frozen; }
   public UUID uuid() { return this.uuid; }
   public UUID owner() { return this.owner; }
   public String nameKey() { return this.nameKey; }
   public class_5321<class_1937> world() { return this.world; }
   public class_2338 pos() { return this.pos; }
   public byte mode() { return this.mode; }
   public boolean frozen() { return this.frozen; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof tD)) return false; tD o = (tD) other; return java.util.Objects.equals(uuid, o.uuid) && java.util.Objects.equals(owner, o.owner) && java.util.Objects.equals(nameKey, o.nameKey) && java.util.Objects.equals(world, o.world) && java.util.Objects.equals(pos, o.pos) && mode == o.mode && frozen == o.frozen; }
   @Override public int hashCode() { return java.util.Objects.hash(uuid, owner, nameKey, world, pos, mode, frozen); }
   @Override public String toString() { return "tD[" + "uuid=" + uuid + ", " + "owner=" + owner + ", " + "nameKey=" + nameKey + ", " + "world=" + world + ", " + "pos=" + pos + ", " + "mode=" + mode + ", " + "frozen=" + frozen + "]"; }

}
