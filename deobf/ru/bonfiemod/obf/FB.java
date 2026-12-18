package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;

public final class FB {
   private final GirlEntity girl;
   private int trackIndex = -1;
   private FA activeTrack;
   private class_243 trackPos;

   public int currentTrackIndex() {
      return this.trackIndex;
   }

   public void stop() {
      if (this.activeTrack != null) {
         if (this.girl.method_37908() instanceof class_3218 var1) {
            Ev.stopTrackAround(var1, this.activeTrack.soundId());
         }

         this.trackIndex = -1;
         this.trackPos = null;
         this.activeTrack = null;
      }
   }

   public FB(GirlEntity girl) {
      this.girl = girlx;
   }

   private void step(class_1657 listener, Fz mode, int delta) {
      List var4 = this.playlist(listener);
      if (!var4.isEmpty() && this.girl.method_37908() instanceof class_3218 var5) {
         int var10 = this.trackIndex;
         this.stop();
         this.trackIndex = Math.floorMod(var10 + delta, var4.size());
         FA var7 = (FA)var4.get(this.trackIndex);
         this.activeTrack = var7;
         if (mode == Fz.PHANTOM) {
            class_243 var9 = this.girl.method_5828(1.0F).method_1021(-1.5);
            this.trackPos = new class_243(
               this.girl.method_23317() + var9.field_1352, this.girl.method_23318() + 0.5, this.girl.method_23321() + var9.field_1350
            );
            if (var7.serverSound() != null) {
               var5.method_43128(
                  null,
                  this.trackPos.field_1352,
                  this.trackPos.field_1351,
                  this.trackPos.field_1350,
                  var7.serverSound(),
                  class_3419.field_15247,
                  var7.volume(),
                  1.0F
               );
            } else {
               Ev.playLocalTrackAround(var5, var7.soundId(), this.trackPos, var7.volume());
            }
         } else if (listener instanceof class_3222 var8) {
            this.trackPos = null;
            Ev.playTrackFor(var8, this.girl, var7.soundId());
         }

         if (listener instanceof class_3222 var11) {
            var11.method_7353(class_2561.method_43469("bonfie.msg.ride_music_now", new Object[]{var7.name()}).method_27692(class_124.field_1075), true);
         }

         String var12 = co.pick(this.girl, "ride/track", var7.lines());
         if (var12 != null) {
            this.girl.sayTo(listener, var12);
         }
      }
   }

   public void next(class_1657 listener, Fz mode) {
      this.step(listener, mode, 1);
   }

   public boolean hasMusic() {
      return this.activeTrack != null;
   }

   private List<FA> playlist(class_1657 listener) {
      FR[] var2 = FS.playlistOf(this.girl);
      ArrayList var3 = new ArrayList(var2.length);

      for (FR var7 : var2) {
         var3.add(new FA(var7.sound().method_14833(), var7.sound(), var7.name(), var7.volume(), var7.lines()));
      }

      if (listener instanceof class_3222 var8) {
         for (Ei var10 : Eh.get(var8.method_5667())) {
            var3.add(new FA(var10.soundId(), null, class_2561.method_43470(var10.displayName()), 2.0F, this.girl.rideLinePool()));
         }
      }

      return var3;
   }

   public void previous(class_1657 listener, Fz mode) {
      this.step(listener, mode, -1);
   }
}
