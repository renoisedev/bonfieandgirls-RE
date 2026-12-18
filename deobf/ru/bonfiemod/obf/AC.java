package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2487;
import ru.bonfiemod.entity.BonfieChopTask;
import ru.bonfiemod.entity.BonfieDigTask;
import ru.bonfiemod.entity.BonfieMineTask;

public final class AC {
   private final AD mine;
   private final AD sawmill;
   private final GirlEntity girl;
   private class_2338 tunnelCenter;
   private class_2350 pendingTurn;
   private BonfieMineTask mineTask = BonfieMineTask.NONE;
   private boolean turnRequested;
   private final Av gatherSettings;
   private BonfieChopTask chopTask;
   private int pendingPitch;
   private BonfieDigTask digTask = BonfieDigTask.NONE;
   private class_2350 tunnelDirection;
   private final An careSettings;

   public AC(GirlEntity girl) {
      this.chopTask = BonfieChopTask.ALL;
      this.mine = new AD("BonfieMine", new int[]{100, 200, 300, 500});
      this.sawmill = new AD("BonfieSawmill", new int[]{30, 60, 120, 300});
      this.gatherSettings = new Av();
      this.careSettings = new An();
      this.tunnelCenter = null;
      this.tunnelDirection = class_2350.field_11043;
      this.girl = girlx;
   }

   public boolean hasTurnRequest() {
      return this.turnRequested;
   }

   public void designateTunnelQuietly(class_2338 pos, class_2350 facing) {
      this.tunnelCenter = pos.method_10062();
      this.tunnelDirection = facing;
      this.girl.method_5942().method_6340();
   }

   public void designateTunnelCenter(class_2338 pos, class_2350 facing) {
      this.designateTunnelQuietly(pos, facing);
      this.girl.speakToOwner("bonfie.entity.81", 0);
   }

   public void setChopTask(BonfieChopTask task) {
      this.chopTask = task;
      this.girl.method_5942().method_6340();
   }

   public void setMineTask(BonfieMineTask task) {
      this.mineTask = task;
      this.tunnelCenter = null;
      this.girl.method_5942().method_6340();
   }

   public class_2350 getTunnelDirection() {
      return this.tunnelDirection;
   }

   public BonfieMineTask getMineTask() {
      return this.mineTask;
   }

   public int takeTurnPitch() {
      return this.pendingPitch;
   }

   public AD getMine() {
      return this.mine;
   }

   public class_2338 getTunnelCenter() {
      return this.tunnelCenter;
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10567("BonfieMineTask", (byte)this.mineTask.getId());
      nbt.method_10567("BonfieDigTask", (byte)this.digTask.getId());
      nbt.method_10567("BonfieChopTask", (byte)this.chopTask.getId());
      this.mine.writeNbt(nbt);
      this.sawmill.writeNbt(nbt);
      nbt.method_10566("BonfieGatherCfg", this.gatherSettings.toNbt());
      nbt.method_10566("BonfieCareCfg", this.careSettings.toNbt());
   }

   public BonfieChopTask getChopTask() {
      return this.chopTask;
   }

   public void awaitTunnelDesignation() {
      this.tunnelCenter = null;
      this.girl.speakToOwner("bonfie.entity.82", 0);
   }

   public BonfieDigTask getDigTask() {
      return this.digTask;
   }

   public class_2350 takeTurnDirection() {
      return this.pendingTurn;
   }

   public An getCareSettings() {
      return this.careSettings;
   }

   public Av getGatherSettings() {
      return this.gatherSettings;
   }

   public void clearTunnelCenter() {
      this.tunnelCenter = null;
   }

   public void clearTurnRequest() {
      this.turnRequested = false;
      this.pendingTurn = null;
      this.pendingPitch = 0;
   }

   public void setDigTask(BonfieDigTask task) {
      this.digTask = task;
      this.girl.method_5942().method_6340();
   }

   public void readNbt(class_2487 nbt) {
      this.mineTask = BonfieMineTask.byId(nbt.method_10545("BonfieMineTask") ? nbt.method_10571("BonfieMineTask") : 0);
      this.digTask = BonfieDigTask.byId(nbt.method_10545("BonfieDigTask") ? nbt.method_10571("BonfieDigTask") : 0);
      this.chopTask = BonfieChopTask.byId(nbt.method_10545("BonfieChopTask") ? nbt.method_10571("BonfieChopTask") : 0);
      this.mine.readNbt(nbt);
      this.sawmill.readNbt(nbt);
      if (nbt.method_10545("BonfieGatherCfg")) {
         this.gatherSettings.fromNbt(nbt.method_10562("BonfieGatherCfg"));
      }

      if (nbt.method_10545("BonfieCareCfg")) {
         this.careSettings.fromNbt(nbt.method_10562("BonfieCareCfg"));
      }
   }

   public void requestTunnelTurn(class_2350 direction, int pitch) {
      this.pendingTurn = direction;
      this.pendingPitch = Math.max(-1, Math.min(1, pitch));
      this.turnRequested = true;
   }

   public AD getSawmill() {
      return this.sawmill;
   }
}
