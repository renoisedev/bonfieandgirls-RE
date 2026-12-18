package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2555;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_5250;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2350.class_2353;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;

public class wn extends class_1352 {
   private static final double REACH = 3.6;
   private final List<class_2338> face = new ArrayList<>();
   private static final int MINE_TICKS = 9;
   private final GirlEntity bonfie;
   private class_2338 origin;
   private static final int FALLBACK_BEAT = 8;
   private class_2338 currentBlock;
   private static final String[] STONE_LINES = new String[]{"bonfie.mine_tunnel_goal.4", "bonfie.mine_tunnel_goal.5", "bonfie.mine_tunnel_goal.6"};
   private int mineTicks;
   private int pitch;
   private static final int RESTART_COOLDOWN = 40;
   private int approachTicks;
   private final vx anim;
   private static final int APPROACH_TIMEOUT = 120;
   private boolean breaking;
   private final vE breaker = new vE();
   private class_2350 digDirection;
   private int depth;
   private class_2338 plannedCenter;
   private static final int TORCH_EVERY = 7;
   private boolean noTorchesSaid;
   private int minedBlocks;
   private static final String[] START_LINES = new String[]{"bonfie.mine_tunnel_goal.1", "bonfie.mine_tunnel_goal.2", "bonfie.mine_tunnel_goal.3"};
   private int cooldown;

   public boolean method_6266() {
      return this.isActive() && this.bonfie.getTunnelCenter() != null && this.digDirection != null;
   }

   private boolean pickFromFace() {
      while (!this.face.isEmpty()) {
         class_2338 var1 = this.face.remove(this.face.size() - 1);
         class_2680 var2 = this.bonfie.method_37908().method_8320(var1);
         if (!var2.method_26215()) {
            if (!var2.method_27852(class_2246.field_10164) && !var2.method_27852(class_2246.field_10382)) {
               if (var2.method_26214(this.bonfie.method_37908(), var1) < 0.0F) {
                  continue;
               }

               this.currentBlock = var1;
               this.mineTicks = xq.workTicks(this.bonfie, 9);
               return true;
            }

            this.face.clear();
            this.turnAside("bonfie.mine_tunnel_goal.7");
            return false;
         }
      }

      return false;
   }

   private void maybeTorch() {
      if (vJ.cfg(this.bonfie).torches() && this.depth % 7 == 0 && this.depth != 0) {
         tm var1 = this.bonfie.getBonfieInventory();
         int var2 = -1;

         for (int var3 = 0; var3 < var1.method_5439(); var3++) {
            if (var1.method_5438(var3).method_31574(class_1802.field_8810)) {
               var2 = var3;
               break;
            }
         }

         if (var2 < 0) {
            if (!this.noTorchesSaid) {
               this.noTorchesSaid = true;
               this.bonfie.speakToOwner("bonfie.gather.tunnel_no_torches", 1200);
            }
         } else {
            class_2350 var7 = this.digDirection.method_10170();
            int var4 = vJ.cfg(this.bonfie).tunnelSize() == 1 ? 1 : 0;
            class_2338 var5 = this.slice(this.depth - 1).method_10086(1).method_10079(var7, var4);
            class_2680 var6 = (class_2680)class_2246.field_10099.method_9564().method_11657(class_2555.field_11731, var7.method_10153());
            if (this.bonfie.method_37908().method_8320(var5).method_26215() && var6.method_26184(this.bonfie.method_37908(), var5)) {
               this.bonfie.method_37908().method_8501(var5, var6);
               var1.method_5438(var2).method_7934(1);
            }
         }
      }
   }

   public void method_6269() {
      class_2338 var1 = this.bonfie.getTunnelCenter();
      if (this.digDirection != null && this.origin != null && var1.equals(this.plannedCenter)) {
         this.currentBlock = null;
         this.approachTicks = 0;
         this.buildFace();
      } else {
         this.plannedCenter = var1.method_10062();
         this.digDirection = this.bonfie.getTunnelDirection();
         this.origin = var1.method_10074().method_10079(this.digDirection, -1);
         this.depth = 0;
         this.pitch = 0;
         this.minedBlocks = 0;
         this.approachTicks = 0;
         this.currentBlock = null;
         this.face.clear();
         this.buildFace();
         this.bonfie.speakToOwner(START_LINES[this.bonfie.method_6051().method_43048(START_LINES.length)], 600);
      }
   }

   public void method_6270() {
      this.anim.stop(this.bonfie);
      this.breaker.cancel(this.bonfie);
      this.breaking = false;
      this.bonfie.method_5942().method_6340();
      this.face.clear();
      this.currentBlock = null;
      this.cooldown = xq.cooldownUntil(this.bonfie, 40);
   }

   public void method_6268() {
      if (this.digDirection != null && this.origin != null) {
         this.applyTurnRequest();
         if (this.currentBlock == null && !this.pickFromFace()) {
            this.advance();
         } else {
            class_2680 var1 = this.bonfie.method_37908().method_8320(this.currentBlock);
            if (var1.method_26215()) {
               this.breaker.cancel(this.bonfie);
               this.breaking = false;
               this.currentBlock = null;
            } else {
               this.bonfie
                  .method_5988()
                  .method_20248(this.currentBlock.method_10263() + 0.5, this.currentBlock.method_10264() + 0.5, this.currentBlock.method_10260() + 0.5);
               if (!vJ.canReach(this.bonfie, this.currentBlock, 3.6)) {
                  this.anim.pause(this.bonfie);
                  this.anim.carry(this.bonfie, 1);
                  this.breaking = false;
                  vJ.status(this.bonfie, Au.WALKING, this.depth);
                  if (++this.approachTicks > 120) {
                     class_2338 var3 = this.slice(Math.max(0, this.depth));
                     this.bonfie.method_5808(var3.method_10263() + 0.5, var3.method_10264(), var3.method_10260() + 0.5, this.bonfie.method_36454(), 0.0F);
                     this.bonfie.method_5942().method_6340();
                     this.approachTicks = 0;
                  } else {
                     this.walkToWorkSpot();
                  }
               } else {
                  this.approachTicks = 0;
                  this.bonfie.method_5942().method_6340();
                  if (!this.breaking) {
                     this.breaking = true;
                     this.breaker.begin(this.bonfie, this.currentBlock);
                     vJ.status(this.bonfie, Au.WORKING, this.depth);
                  }

                  class_5250 var2 = this.isOre(var1) ? var1.method_26204().method_9518() : null;
                  if (this.breaker.tick(this.bonfie, this.anim, xq.PICKAXE, 8)) {
                     this.breaking = false;
                     this.currentBlock = null;
                     this.minedBlocks++;
                     if (vJ.blockedByBag(this.bonfie)) {
                        this.anim.stop(this.bonfie);
                     } else {
                        if (var2 != null) {
                           this.bonfie.speakToOwner(class_2561.method_43469("bonfie.msg.tunnel_found", new Object[]{var2}), 400);
                        } else if (this.minedBlocks % 30 == 0) {
                           this.bonfie
                              .speakToOwner(
                                 class_2561.method_43469(
                                    STONE_LINES[this.bonfie.method_6051().method_43048(STONE_LINES.length)], new Object[]{this.bonfie.countInventoryItems()}
                                 ),
                                 800
                              );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public class_2350 getDigDirection() {
      return this.digDirection;
   }

   private void advance() {
      this.depth++;
      this.maybeTorch();
      int var1 = vJ.cfg(this.bonfie).tunnelLength();
      if (var1 > 0 && this.depth >= var1) {
         this.anim.stop(this.bonfie);
         this.bonfie.speakToOwner(class_2561.method_43469("bonfie.gather.tunnel_done", new Object[]{this.depth, this.minedBlocks}), 0);
         this.bonfie.getWork().clearTunnelCenter();
         this.digDirection = null;
         this.origin = null;
         this.plannedCenter = null;
         vJ.status(this.bonfie, Au.DONE, this.depth);
         vJ.finishQuietly(this.bonfie);
      } else {
         this.buildFace();
         this.walkToWorkSpot();
      }
   }

   private class_2338 slice(int step) {
      return this.origin.method_10079(this.digDirection, step).method_10086(this.pitch * step);
   }

   private void buildFace() {
      this.face.clear();
      if (this.digDirection != null && this.origin != null) {
         class_2338 var1 = this.slice(this.depth + 1);
         class_2350 var2 = this.digDirection.method_10170();
         ArrayList var3 = new ArrayList();
         int var4 = vJ.cfg(this.bonfie).tunnelSize() == 1 ? 1 : 0;

         for (int var5 = 0; var5 <= 2; var5++) {
            for (int var6 = -var4; var6 <= var4; var6++) {
               class_2338 var7 = var1.method_10086(var5).method_10079(var2, var6);
               if (this.isOre(this.bonfie.method_37908().method_8320(var7))) {
                  var3.add(var7);
               } else {
                  this.face.add(var7);
               }
            }
         }

         At var10 = vJ.cfg(this.bonfie).ore();

         for (int var11 = -1; var11 <= 3; var11++) {
            for (int var12 = -var4 - 1; var12 <= var4 + 1; var12++) {
               if (var11 < 0 || var11 > 2 || var12 < -var4 || var12 > var4) {
                  class_2338 var8 = var1.method_10086(var11).method_10079(var2, var12);
                  class_2680 var9 = this.bonfie.method_37908().method_8320(var8);
                  if (var10.matches(var9) && vJ.breakable(this.bonfie, var8, var9)) {
                     var3.add(var8);
                  }
               }
            }
         }

         this.face.addAll(var3);
      }
   }

   private boolean isActive() {
      return vJ.canWork(this.bonfie, BonfieGatherTask.MINE) && this.bonfie.getMineTask() == BonfieMineTask.TUNNEL;
   }

   private void walkToWorkSpot() {
      class_2338 var1 = this.slice(this.depth);
      if (this.bonfie.method_5942().method_6357()) {
         this.bonfie.method_5942().method_6337(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, 0.9);
      }
   }

   private boolean isOre(class_2680 state) {
      return xq.isOre(state);
   }

   private void applyTurnRequest() {
      AC var1 = this.bonfie.getWork();
      if (var1.hasTurnRequest()) {
         class_2350 var2 = var1.takeTurnDirection();
         this.pitch = var1.takeTurnPitch();
         var1.clearTurnRequest();
         if (var2 != null) {
            this.digDirection = var2;
         }

         this.origin = this.bonfie.method_24515();
         this.depth = 0;
         this.approachTicks = 0;
         this.currentBlock = null;
         this.buildFace();
      }
   }

   private void turnAside(String line) {
      this.origin = this.bonfie.method_24515();
      this.digDirection = this.chooseBestDirection(this.origin, this.digDirection.method_10170());
      this.depth = 0;
      this.approachTicks = 0;
      this.currentBlock = null;
      this.buildFace();
      this.bonfie.speakToOwner(line, 600);
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (this.bonfie.getTunnelCenter() == null) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else if (vJ.blockedByBag(this.bonfie)) {
         this.cooldown = xq.cooldownUntil(this.bonfie, 40);
         return false;
      } else {
         return true;
      }
   }

   private class_2350 chooseBestDirection(class_2338 base, class_2350 preferred) {
      class_2350 var3 = preferred;
      int var4 = this.countSolidAhead(base, preferred);

      for (class_2350 var6 : class_2353.field_11062) {
         if (var6 != preferred) {
            int var7 = this.countSolidAhead(base, var6);
            if (var7 > var4) {
               var4 = var7;
               var3 = var6;
            }
         }
      }

      return var3;
   }

   public boolean method_38846() {
      return true;
   }

   public wn(GirlEntity bonfie) {
      this.anim = new vx();
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private int countSolidAhead(class_2338 base, class_2350 dir) {
      class_2350 var3 = dir.method_10170();
      int var4 = 0;

      for (int var5 = 1; var5 <= 3; var5++) {
         class_2338 var6 = base.method_10079(dir, var5);

         for (int var7 = 0; var7 <= 2; var7++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               class_2680 var9 = this.bonfie.method_37908().method_8320(var6.method_10086(var7).method_10079(var3, var8));
               if (!var9.method_26215()
                  && !var9.method_27852(class_2246.field_10164)
                  && !var9.method_27852(class_2246.field_10382)
                  && !(var9.method_26214(this.bonfie.method_37908(), var6) < 0.0F)) {
                  var4 += this.isOre(var9) ? 4 : 1;
               }
            }
         }
      }

      return var4;
   }
}
