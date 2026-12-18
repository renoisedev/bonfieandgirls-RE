package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2504;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2350.class_2353;

public class xo extends class_1352 {
   private static final double REACH_SQ = 4.0;
   private class_2338 window;
   private static final int REPATH_INTERVAL = 10;
   private int cooldown;
   private static final int SEA_LEVEL = 75;
   private static final int DONE_COOLDOWN = 3600;
   private int repathTimer;
   private static final int TIER_HIGH = 30;
   private static final int APPROACH_TIMEOUT = 240;
   private static final double LOSE_SQ = 576.0;
   private static final int OUTSIDE_DIST = 2;
   private int approachTicks;
   private final GirlEntity bonfie;
   private static final int SEARCH_R = 8;
   private static final int TIER_TOP = 80;
   private static final String[][][] VIEW_LINES = new String[][][]{
      {
            {"bonfie.react.window.low.bonfie.1", "bonfie.react.window.low.bonfie.2", "bonfie.react.window.low.bonfie.3"},
            {"bonfie.react.window.low.chiku.1", "bonfie.react.window.low.chiku.2", "bonfie.react.window.low.chiku.3"},
            {"bonfie.react.window.low.fexa.1", "bonfie.react.window.low.fexa.2", "bonfie.react.window.low.fexa.3"},
            {"bonfie.react.window.low.frenni.1", "bonfie.react.window.low.frenni.2", "bonfie.react.window.low.frenni.3"},
            {"bonfie.react.window.low.marie.1", "bonfie.react.window.low.marie.2", "bonfie.react.window.low.marie.3"},
            {"bonfie.elora.window.low.1", "bonfie.elora.window.low.2", "bonfie.elora.window.low.3"},
            {"bonfie.lucia.window.low.1", "bonfie.lucia.window.low.2", "bonfie.lucia.window.low.3"},
            {"bonfie.rubie.window.low.1", "bonfie.rubie.window.low.2", "bonfie.rubie.window.low.3"},
            {"bonfie.goldie.window.low.1", "bonfie.goldie.window.low.2", "bonfie.goldie.window.low.3"},
            {"bonfie.malo.window.low.1", "bonfie.malo.window.low.2", "bonfie.malo.window.low.3"},
            {"bonfie.renamon.window.low.1", "bonfie.renamon.window.low.2", "bonfie.renamon.window.low.3"},
            {"bonfie.roxy.window.low.1", "bonfie.roxy.window.low.2", "bonfie.roxy.window.low.3"},
            {"bonfie.miko.window.low.1", "bonfie.miko.window.low.2", "bonfie.miko.window.low.3"},
            {"bonfie.nile.window.low.1", "bonfie.nile.window.low.2", "bonfie.nile.window.low.3"},
            {"bonfie.sammy.window.low.1", "bonfie.sammy.window.low.2", "bonfie.sammy.window.low.3"},
            {"bonfie.poppi.window.low.1", "bonfie.poppi.window.low.2", "bonfie.poppi.window.low.3"},
            {"bonfie.celestia.window.low.1", "bonfie.celestia.window.low.2", "bonfie.celestia.window.low.3"},
            {"bonfie.ballora.window.low.1", "bonfie.ballora.window.low.2", "bonfie.ballora.window.low.3"},
            {"bonfie.ffreddy.window.low.1", "bonfie.ffreddy.window.low.2", "bonfie.ffreddy.window.low.3"},
            {"bonfie.ffoxy.window.low.1", "bonfie.ffoxy.window.low.2", "bonfie.ffoxy.window.low.3"},
            {"bonfie.lolbit.window.low.1", "bonfie.lolbit.window.low.2", "bonfie.lolbit.window.low.3"},
            {"bonfie.tangle.window.low.1", "bonfie.tangle.window.low.2", "bonfie.tangle.window.low.3"},
            {"bonfie.ankha.window.low.1", "bonfie.ankha.window.low.2", "bonfie.ankha.window.low.3"},
            {"bonfie.vilma.window.low.1", "bonfie.vilma.window.low.2", "bonfie.vilma.window.low.3"},
            {"bonfie.eliza.window.low.1", "bonfie.eliza.window.low.2", "bonfie.eliza.window.low.3"},
            {"bonfie.enni.window.low.1", "bonfie.enni.window.low.2", "bonfie.enni.window.low.3"},
            {"bonfie.fluttershy.window.low.1", "bonfie.fluttershy.window.low.2", "bonfie.fluttershy.window.low.3"},
            {"bonfie.rorre.window.low.1", "bonfie.rorre.window.low.2", "bonfie.rorre.window.low.3"},
            {"bonfie.tsira.window.low.1", "bonfie.tsira.window.low.2", "bonfie.tsira.window.low.3"},
            {"bonfie.ari.window.low.1", "bonfie.ari.window.low.2", "bonfie.ari.window.low.3"},
            {"bonfie.siera.window.low.1", "bonfie.siera.window.low.2", "bonfie.siera.window.low.3"},
            {"bonfie.femmi.window.low.1", "bonfie.femmi.window.low.2", "bonfie.femmi.window.low.3"},
            {"bonfie.makima.window.low.1", "bonfie.makima.window.low.2", "bonfie.makima.window.low.3"},
            {"bonfie.mob.nyx.ambient.window_0"},
            {"bonfie.mob.skelliga.ambient.window_0"},
            {"bonfie.mob.kaboom.ambient.window_0"}
      },
      {
            {"bonfie.react.window.high.bonfie.1", "bonfie.react.window.high.bonfie.2", "bonfie.react.window.high.bonfie.3"},
            {"bonfie.react.window.high.chiku.1", "bonfie.react.window.high.chiku.2", "bonfie.react.window.high.chiku.3"},
            {"bonfie.react.window.high.fexa.1", "bonfie.react.window.high.fexa.2", "bonfie.react.window.high.fexa.3"},
            {"bonfie.react.window.high.frenni.1", "bonfie.react.window.high.frenni.2", "bonfie.react.window.high.frenni.3"},
            {"bonfie.react.window.high.marie.1", "bonfie.react.window.high.marie.2", "bonfie.react.window.high.marie.3"},
            {"bonfie.elora.window.high.1", "bonfie.elora.window.high.2", "bonfie.elora.window.high.3"},
            {"bonfie.lucia.window.high.1", "bonfie.lucia.window.high.2", "bonfie.lucia.window.high.3"},
            {"bonfie.rubie.window.high.1", "bonfie.rubie.window.high.2", "bonfie.rubie.window.high.3"},
            {"bonfie.goldie.window.high.1", "bonfie.goldie.window.high.2", "bonfie.goldie.window.high.3"},
            {"bonfie.malo.window.high.1", "bonfie.malo.window.high.2", "bonfie.malo.window.high.3"},
            {"bonfie.renamon.window.high.1", "bonfie.renamon.window.high.2", "bonfie.renamon.window.high.3"},
            {"bonfie.roxy.window.high.1", "bonfie.roxy.window.high.2", "bonfie.roxy.window.high.3"},
            {"bonfie.miko.window.high.1", "bonfie.miko.window.high.2", "bonfie.miko.window.high.3"},
            {"bonfie.nile.window.high.1", "bonfie.nile.window.high.2", "bonfie.nile.window.high.3"},
            {"bonfie.sammy.window.high.1", "bonfie.sammy.window.high.2", "bonfie.sammy.window.high.3"},
            {"bonfie.poppi.window.high.1", "bonfie.poppi.window.high.2", "bonfie.poppi.window.high.3"},
            {"bonfie.celestia.window.high.1", "bonfie.celestia.window.high.2", "bonfie.celestia.window.high.3"},
            {"bonfie.ballora.window.high.1", "bonfie.ballora.window.high.2", "bonfie.ballora.window.high.3"},
            {"bonfie.ffreddy.window.high.1", "bonfie.ffreddy.window.high.2", "bonfie.ffreddy.window.high.3"},
            {"bonfie.ffoxy.window.high.1", "bonfie.ffoxy.window.high.2", "bonfie.ffoxy.window.high.3"},
            {"bonfie.lolbit.window.high.1", "bonfie.lolbit.window.high.2", "bonfie.lolbit.window.high.3"},
            {"bonfie.tangle.window.high.1", "bonfie.tangle.window.high.2", "bonfie.tangle.window.high.3"},
            {"bonfie.ankha.window.high.1", "bonfie.ankha.window.high.2", "bonfie.ankha.window.high.3"},
            {"bonfie.vilma.window.high.1", "bonfie.vilma.window.high.2", "bonfie.vilma.window.high.3"},
            {"bonfie.eliza.window.high.1", "bonfie.eliza.window.high.2", "bonfie.eliza.window.high.3"},
            {"bonfie.enni.window.high.1", "bonfie.enni.window.high.2", "bonfie.enni.window.high.3"},
            {"bonfie.fluttershy.window.high.1", "bonfie.fluttershy.window.high.2", "bonfie.fluttershy.window.high.3"},
            {"bonfie.rorre.window.high.1", "bonfie.rorre.window.high.2", "bonfie.rorre.window.high.3"},
            {"bonfie.tsira.window.high.1", "bonfie.tsira.window.high.2", "bonfie.tsira.window.high.3"},
            {"bonfie.ari.window.high.1", "bonfie.ari.window.high.2", "bonfie.ari.window.high.3"},
            {"bonfie.siera.window.high.1", "bonfie.siera.window.high.2", "bonfie.siera.window.high.3"},
            {"bonfie.femmi.window.high.1", "bonfie.femmi.window.high.2", "bonfie.femmi.window.high.3"},
            {"bonfie.makima.window.high.1", "bonfie.makima.window.high.2", "bonfie.makima.window.high.3"},
            {"bonfie.mob.nyx.ambient.window_1"},
            {"bonfie.mob.skelliga.ambient.window_1"},
            {"bonfie.mob.kaboom.ambient.window_1"}
      },
      {
            {"bonfie.react.window.top.bonfie.1", "bonfie.react.window.top.bonfie.2", "bonfie.react.window.top.bonfie.3"},
            {"bonfie.react.window.top.chiku.1", "bonfie.react.window.top.chiku.2", "bonfie.react.window.top.chiku.3"},
            {"bonfie.react.window.top.fexa.1", "bonfie.react.window.top.fexa.2", "bonfie.react.window.top.fexa.3"},
            {"bonfie.react.window.top.frenni.1", "bonfie.react.window.top.frenni.2", "bonfie.react.window.top.frenni.3"},
            {"bonfie.react.window.top.marie.1", "bonfie.react.window.top.marie.2", "bonfie.react.window.top.marie.3"},
            {"bonfie.elora.window.top.1", "bonfie.elora.window.top.2", "bonfie.elora.window.top.3"},
            {"bonfie.lucia.window.top.1", "bonfie.lucia.window.top.2", "bonfie.lucia.window.top.3"},
            {"bonfie.rubie.window.top.1", "bonfie.rubie.window.top.2", "bonfie.rubie.window.top.3"},
            {"bonfie.goldie.window.top.1", "bonfie.goldie.window.top.2", "bonfie.goldie.window.top.3"},
            {"bonfie.malo.window.top.1", "bonfie.malo.window.top.2", "bonfie.malo.window.top.3"},
            {"bonfie.renamon.window.top.1", "bonfie.renamon.window.top.2", "bonfie.renamon.window.top.3"},
            {"bonfie.roxy.window.top.1", "bonfie.roxy.window.top.2", "bonfie.roxy.window.top.3"},
            {"bonfie.miko.window.top.1", "bonfie.miko.window.top.2", "bonfie.miko.window.top.3"},
            {"bonfie.nile.window.top.1", "bonfie.nile.window.top.2", "bonfie.nile.window.top.3"},
            {"bonfie.sammy.window.top.1", "bonfie.sammy.window.top.2", "bonfie.sammy.window.top.3"},
            {"bonfie.poppi.window.top.1", "bonfie.poppi.window.top.2", "bonfie.poppi.window.top.3"},
            {"bonfie.celestia.window.top.1", "bonfie.celestia.window.top.2", "bonfie.celestia.window.top.3"},
            {"bonfie.ballora.window.top.1", "bonfie.ballora.window.top.2", "bonfie.ballora.window.top.3"},
            {"bonfie.ffreddy.window.top.1", "bonfie.ffreddy.window.top.2", "bonfie.ffreddy.window.top.3"},
            {"bonfie.ffoxy.window.top.1", "bonfie.ffoxy.window.top.2", "bonfie.ffoxy.window.top.3"},
            {"bonfie.lolbit.window.top.1", "bonfie.lolbit.window.top.2", "bonfie.lolbit.window.top.3"},
            {"bonfie.tangle.window.top.1", "bonfie.tangle.window.top.2", "bonfie.tangle.window.top.3"},
            {"bonfie.ankha.window.top.1", "bonfie.ankha.window.top.2", "bonfie.ankha.window.top.3"},
            {"bonfie.vilma.window.top.1", "bonfie.vilma.window.top.2", "bonfie.vilma.window.top.3"},
            {"bonfie.eliza.window.top.1", "bonfie.eliza.window.top.2", "bonfie.eliza.window.top.3"},
            {"bonfie.enni.window.top.1", "bonfie.enni.window.top.2", "bonfie.enni.window.top.3"},
            {"bonfie.fluttershy.window.top.1", "bonfie.fluttershy.window.top.2", "bonfie.fluttershy.window.top.3"},
            {"bonfie.rorre.window.top.1", "bonfie.rorre.window.top.2", "bonfie.rorre.window.top.3"},
            {"bonfie.tsira.window.top.1", "bonfie.tsira.window.top.2", "bonfie.tsira.window.top.3"},
            {"bonfie.ari.window.top.1", "bonfie.ari.window.top.2", "bonfie.ari.window.top.3"},
            {"bonfie.siera.window.top.1", "bonfie.siera.window.top.2", "bonfie.siera.window.top.3"},
            {"bonfie.femmi.window.top.1", "bonfie.femmi.window.top.2", "bonfie.femmi.window.top.3"},
            {"bonfie.makima.window.top.1", "bonfie.makima.window.top.2", "bonfie.makima.window.top.3"},
            {"bonfie.mob.nyx.ambient.window_2"},
            {"bonfie.mob.skelliga.ambient.window_2"},
            {"bonfie.mob.kaboom.ambient.window_2"}
      }
   };
   private static final int CHANCE = 6;
   private static final int EMPTY_COOLDOWN = 400;

   public void method_6268() {
      if (this.window != null) {
         this.approachTicks++;
         double var1 = this.window.method_10263() + 0.5;
         double var3 = this.window.method_10264() + 0.5;
         double var5 = this.window.method_10260() + 0.5;
         this.bonfie.method_5988().method_20248(var1, var3, var5);
         if (this.bonfie.method_5649(var1, var3, var5) > 4.0) {
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               this.bonfie.method_5942().method_6337(var1, var3, var5, 0.7);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.bonfie.requestAction("look_around");
            String[] var7 = VIEW_LINES[this.tierIndex()][this.variantIndex()];
            this.bonfie.speakToOwner(var7[this.bonfie.method_6051().method_43048(var7.length)], 800);
            this.bonfie.getAttentionMemory().note(uv.token("window", this.window));
            this.cooldown = 3600;
            this.window = null;
         }
      }
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else if (this.bonfie.method_6051().method_43048(6) != 0) {
         this.cooldown = 400;
         return false;
      } else {
         this.window = this.findWindow();
         if (this.window == null) {
            this.cooldown = 400;
            return false;
         } else {
            return true;
         }
      }
   }

   private int tierIndex() {
      int var1 = this.bonfie.method_24515().method_10264() - 75;
      if (var1 >= 80) {
         return 2;
      } else {
         return var1 >= 30 ? 1 : 0;
      }
   }

   private boolean hasOutsideView(class_2338 pos) {
      for (class_2350 var3 : class_2353.field_11062) {
         class_2338 var4 = pos.method_10079(var3, 2);
         if (this.bonfie.method_37908().method_22347(var4) && this.bonfie.method_37908().method_22348(var4)) {
            return true;
         }
      }

      return false;
   }

   private int variantIndex() {
      if (this.bonfie instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> 1;
            case FEXA -> 2;
            case FRENNI -> 3;
            case MARIE -> 4;
            case ELORA -> 5;
            case LUCIA -> 6;
            case RUBIE -> 7;
            case GOLDIE -> 8;
            case MALO -> 9;
            case RENAMON -> 10;
            case ROXY -> 11;
            case MIKO -> 12;
            case NILE -> 13;
            case SAMMY -> 14;
            case POPPI -> 15;
            case CELESTIA -> 16;
            case BALLORA -> 17;
            case FFREDDY -> 18;
            case FFOXY -> 19;
            case LOLBIT -> 20;
            case ANKHA -> 22;
            case VILMA -> 23;
            case ELIZA -> 24;
            case ENNI -> 25;
            case FLUTTERSHY -> 26;
            case RORRE -> 27;
            case TSIRA -> 28;
            case ARI -> 29;
            case SIERA -> 30;
            case FEMMI -> 31;
            case MAKIMA -> 32;
            case TANGLE -> 21;
            case NYX -> 33;
            case SKELLIGA -> 34;
            case KABOOM -> 35;
         };
      } else {
         return 0;
      }
   }

   public xo(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private static boolean isGlass(class_2680 st) {
      return st.method_26164(class_3481.field_15490) || st.method_27852(class_2246.field_10285) || st.method_26204() instanceof class_2504;
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.window = null;
      this.cooldown = 400;
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   private class_2338 findWindow() {
      class_2338 var1 = this.bonfie.method_24515();
      ArrayList var2 = new ArrayList();

      for (class_2338 var4 : class_2338.method_10097(var1.method_10069(-8, -2, -8), var1.method_10069(8, 3, 8))) {
         if (isGlass(this.bonfie.method_37908().method_8320(var4))) {
            class_2338 var5 = var4.method_10062();
            if (this.bonfie.getAttentionMemory().isFresh(uv.token("window", var5)) && this.hasOutsideView(var4)) {
               var2.add(var5);
            }
         }
      }

      return var2.isEmpty() ? null : (class_2338)var2.get(this.bonfie.method_6051().method_43048(var2.size()));
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
   }

   public boolean method_6266() {
      return this.window != null
         && this.approachTicks < 240
         && this.bonfie.method_5649(this.window.method_10263() + 0.5, this.window.method_10264() + 0.5, this.window.method_10260() + 0.5) < 576.0
         && this.isActive();
   }
}
