package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1799;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.scene.ContactGesture;
import ru.bonfiemod.survival.SecretEvent;
import ru.bonfiemod.survival.SurvivalEvent;

public final class HK {
   public static final byte STAGE_RESULT = 2;
   private static final Map<UUID, HJ> BY_OWNER = new HashMap<>();
   public static final byte STAGE_CLOSED = 3;
   public static final String CONTACT_ACTION = "survival_event";
   public static final byte STAGE_APPROACH = 0;
   private static final int CONTACT_HOLD_TICKS = 36000;
   public static final byte STAGE_DIALOGUE = 1;
   private static final long APPROACH_TIMEOUT = 6000L;

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> BY_OWNER.clear());
   }

   public static void reply(class_3222 owner, int entityId, int choice) {
      HJ var3 = BY_OWNER.get(owner.method_5667());
      if (var3 != null && var3.ready && var3.girl.method_5628() == entityId && choice >= 0 && choice < 3) {
         GirlEntity var4 = var3.girl;
         switch (choice) {
            case 0:
               var4.requestActionForced("nod_smile");
               var4.triggerDynamicSmile();
               break;
            case 1:
               var4.requestActionForced("laugh");
               var4.triggerBlushFace(160);
               break;
            default:
               var4.triggerBlushFace(200);
         }

         applyRewards(owner, var4, var3);
         boolean var5 = choice == 2;
         end(owner, var3, (byte)choice);
         if (var5) {
            Ev.runPhysicalContact(var4, owner, ContactGesture.HUG.id());
         }
      }
   }

   public static boolean completeApproach(GirlEntity girl, class_3222 owner) {
      HJ var2 = BY_OWNER.get(owner.method_5667());
      if (var2 != null && var2.girl == girl && !var2.ready) {
         if (girl.method_5805() && girl.method_37908() == owner.method_37908()) {
            var2.ready = true;
            girl.beginContactGesture(owner, "survival_event", 36000, null, -1);
            girl.requestActionForced("wave");
            girl.triggerDynamicSmile();
            Ev.sendSurvivalScene(owner, girl, (byte)1, var2.script, (byte)-1, var2.recalls);
            return true;
         } else {
            end(owner, var2, (byte)-1);
            return true;
         }
      } else {
         return false;
      }
   }

   private static void end(class_3222 owner, HJ session, byte choice) {
      BY_OWNER.remove(session.ownerId);
      session.girl.clearContactSequence();
      Ev.sendSurvivalScene(owner, session.girl, (byte)(choice < 0 ? 3 : 2), session.script, choice, session.recalls);
   }

   public static boolean startSecret(GirlEntity girl, class_3222 owner, SecretEvent secret, int days, boolean real) {
      return start(girl, owner, secret.script(days), null, secret, secret.recalls(), real);
   }

   static void give(class_3222 owner, class_1799 stack) {
      if (!owner.method_31548().method_7394(stack)) {
         owner.method_7328(stack, false);
      }
   }

   private static boolean start(GirlEntity girl, class_3222 owner, HH script, SurvivalEvent milestone, SecretEvent secret, int recallCount, boolean real) {
      if (!BY_OWNER.containsKey(owner.method_5667())
         && girl.method_37908() == owner.method_37908()
         && girl.method_5805()
         && !girl.isPoweredOff()
         && !girl.isDlcDormant()) {
         List var7 = pickRecalls(girl, recallCount);
         BY_OWNER.put(owner.method_5667(), new HJ(owner.method_5667(), girl, script, milestone, secret, var7, real, girl.method_37908().method_8510()));
         Ev.sendSurvivalScene(owner, girl, (byte)0, script, (byte)-1, var7);
         girl.startContactApproach(owner, "survival_event", 2.0);
         return true;
      } else {
         return false;
      }
   }

   private HK() {
   }

   public static boolean isActive(class_3222 owner) {
      return BY_OWNER.containsKey(owner.method_5667());
   }

   public static boolean simulateSecret(class_3222 owner, GirlEntity girl, SecretEvent secret) {
      return secret != null && startSecret(girl, owner, secret, 0, false);
   }

   public static List<HI> pickRecalls(GirlEntity girl, int count) {
      ArrayList var2 = new ArrayList();
      if (count <= 0) {
         return var2;
      } else {
         EnumSet var3 = EnumSet.noneOf(MemoryKind.class);

         for (int var4 = 0; var4 < count * 6 && var2.size() < count; var4++) {
            Dk var5 = girl.getMemory().recall();
            if (var5 == null) {
               break;
            }

            if (var3.add(var5.kind())) {
               int var6 = ci.lineVariants(ci.girlId(girl));
               var2.add(new HI(var5.kind().getId(), 1 + girl.method_6051().method_43048(var6)));
            }
         }

         return var2;
      }
   }

   private static void applyRewards(class_3222 owner, GirlEntity girl, HJ session) {
      if (session.real) {
         if (session.secret != null) {
            Ed.onStoryInteraction(girl, session.secret.affection(), session.secret.mood());
         } else {
            SurvivalEvent var3 = session.milestone;
            if (var3 != null) {
               float var4 = HE.rewardMultiplier(owner, girl, var3);
               Ed.onStoryInteraction(girl, var3.affection() * var4, var3.mood() * var4);
               girl.getMemory().remember(var3.isGrand() ? MemoryKind.JUBILEE : MemoryKind.SURVIVAL);
               HG.grant(owner, girl, var3);
            }
         }
      }
   }

   static void checkFullRuns(class_3222 owner, GirlEntity girl) {
      HM var2 = HN.get(owner.method_5682()).find(owner.method_5667(), girl.girlAssetId());
      if (var2 != null) {
         if (var2.passedAllUpTo(500)) {
            e.grant(owner, e.VETERAN);
         }

         if (var2.passedAllUpTo(1000)) {
            e.grant(owner, e.LEGEND);
         }
      }
   }

   public static boolean startMilestone(GirlEntity girl, class_3222 owner, SurvivalEvent event, boolean real) {
      boolean var4 = start(girl, owner, event.script(), event, null, event.recalls(), real);
      if (var4 && real) {
         HN.get(owner.method_5682()).markTriggered(owner.method_5667(), girl.girlAssetId(), event.day());
      }

      return var4;
   }

   public static void tick(MinecraftServer server) {
      for (HJ var2 : List.copyOf(BY_OWNER.values())) {
         class_3222 var3 = server.method_3760().method_14602(var2.ownerId);
         boolean var4 = var3 == null
            || var2.girl.method_31481()
            || var2.girl.isPoweredOff()
            || var2.girl.isDlcDormant()
            || var3 != null && var3.method_37908() != var2.girl.method_37908()
            || !var2.ready && !var2.girl.isContactApproaching()
            || !var2.ready && var2.girl.method_37908().method_8510() - var2.startedAt > 6000L;
         if (var4) {
            if (var3 != null) {
               end(var3, var2, (byte)-1);
            } else {
               BY_OWNER.remove(var2.ownerId);
            }
         }
      }
   }

   public static boolean simulate(class_3222 owner, GirlEntity girl, SurvivalEvent event) {
      return event != null && startMilestone(girl, owner, event, false);
   }
}
