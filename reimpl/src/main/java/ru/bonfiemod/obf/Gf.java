package ru.bonfiemod.obf;

import java.util.Map;
import net.minecraft.class_243;

public class Gf {
   public final Map<String, String> girlClips;
   public final Map<String, String> playerClips;
   public final String playerGeo;
   public final String playerGeoSlim;
   public final String playerAnimation;
   public final class_243 playerOrigin;
   public final String eyeBone;
   public final class_243 eyeOffset;
   public final float standingYaw;
   public final double[] bounds;
   public final class_243 restCentre;
   public Gf(Map<String, String> girlClips, Map<String, String> playerClips, String playerGeo, String playerGeoSlim, String playerAnimation, class_243 playerOrigin, String eyeBone, class_243 eyeOffset, float standingYaw, double[] bounds, class_243 restCentre) { this.girlClips = girlClips; this.playerClips = playerClips; this.playerGeo = playerGeo; this.playerGeoSlim = playerGeoSlim; this.playerAnimation = playerAnimation; this.playerOrigin = playerOrigin; this.eyeBone = eyeBone; this.eyeOffset = eyeOffset; this.standingYaw = standingYaw; this.bounds = bounds; this.restCentre = restCentre; }
   public Map<String, String> girlClips() { return this.girlClips; }
   public Map<String, String> playerClips() { return this.playerClips; }
   public String playerGeo() { return this.playerGeo; }
   public String playerGeoSlim() { return this.playerGeoSlim; }
   public String playerAnimation() { return this.playerAnimation; }
   public class_243 playerOrigin() { return this.playerOrigin; }
   public String eyeBone() { return this.eyeBone; }
   public class_243 eyeOffset() { return this.eyeOffset; }
   public float standingYaw() { return this.standingYaw; }
   public double[] bounds() { return this.bounds; }
   public class_243 restCentre() { return this.restCentre; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Gf)) return false; Gf o = (Gf) other; return java.util.Objects.equals(girlClips, o.girlClips) && java.util.Objects.equals(playerClips, o.playerClips) && java.util.Objects.equals(playerGeo, o.playerGeo) && java.util.Objects.equals(playerGeoSlim, o.playerGeoSlim) && java.util.Objects.equals(playerAnimation, o.playerAnimation) && java.util.Objects.equals(playerOrigin, o.playerOrigin) && java.util.Objects.equals(eyeBone, o.eyeBone) && java.util.Objects.equals(eyeOffset, o.eyeOffset) && standingYaw == o.standingYaw && java.util.Arrays.equals(bounds, o.bounds) && java.util.Objects.equals(restCentre, o.restCentre); }
   @Override public int hashCode() { return java.util.Objects.hash(girlClips, playerClips, playerGeo, playerGeoSlim, playerAnimation, playerOrigin, eyeBone, eyeOffset, standingYaw, java.util.Arrays.hashCode(bounds), restCentre); }
   @Override public String toString() { return "Gf[" + "girlClips=" + girlClips + ", " + "playerClips=" + playerClips + ", " + "playerGeo=" + playerGeo + ", " + "playerGeoSlim=" + playerGeoSlim + ", " + "playerAnimation=" + playerAnimation + ", " + "playerOrigin=" + playerOrigin + ", " + "eyeBone=" + eyeBone + ", " + "eyeOffset=" + eyeOffset + ", " + "standingYaw=" + standingYaw + ", " + "bounds=" + java.util.Arrays.toString(bounds) + ", " + "restCentre=" + restCentre + "]"; }

}
