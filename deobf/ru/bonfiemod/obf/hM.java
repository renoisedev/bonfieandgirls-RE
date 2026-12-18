package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.BonfieFollowPolicy;

public class hM extends iX {
   private static class_1799 iconFor(BonfieFollowPolicy policy) {
      return switch (policy) {
         case PASSIVE -> new class_1799(class_1802.field_8539);
         case HOSTILE_ONLY -> new class_1799(class_1802.field_8371);
         case ALL -> new class_1799(class_1802.field_22022);
      };
   }

   public hM(int entityId) {
      super("bonfie.follow_policy_screen.1", "bonfie.follow_policy_screen.2", "bonfie.follow_policy_screen.3", entityId);
   }

   protected void method_25426() {
      this.beginPanel(BonfieFollowPolicy.values().length + 11 + (isGoldie(this.entityId) ? 1 : 0), 240);

      for (BonfieFollowPolicy var4 : BonfieFollowPolicy.values()) {
         this.row(var4.getNameKey(), iconFor(var4), b -> this.sendByte(Ev.SET_FOLLOW_POLICY, var4.getId()));
      }

      boolean var11 = lootPickup(this.entityId);
      this.row(
         class_2561.method_43469(
            "bonfie.ui.row_loot", new Object[]{class_2561.method_43471(var11 ? "bonfie.follow_policy_screen.4" : "bonfie.follow_policy_screen.5")}
         ),
         new class_1799(class_1802.field_8239),
         b -> this.sendEmpty(Ev.TOGGLE_LOOT)
      );
      boolean var12 = rangedWeapon(this.entityId);
      this.row(
         class_2561.method_43469(
            "bonfie.ui.row_ranged", new Object[]{class_2561.method_43471(var12 ? "bonfie.follow_policy_screen.6" : "bonfie.follow_policy_screen.7")}
         ),
         new class_1799(class_1802.field_8639),
         b -> this.sendEmpty(Ev.TOGGLE_RANGED)
      );
      boolean var13 = sniperInstalled(this.entityId);
      boolean var14 = sniperMode(this.entityId);
      class_5250 var5 = var13
         ? class_2561.method_43469("bonfie.ui.row_sniper", new Object[]{class_2561.method_43471(var14 ? "bonfie.ui.on" : "bonfie.ui.off")})
         : class_2561.method_43471("bonfie.ui.row_sniper_missing");
      this.row(var5, new class_1799(CH.SNIPER_MODULE), b -> {
         if (var13) {
            this.sendEmpty(Ev.TOGGLE_SNIPER);
         }
      });
      boolean var6 = closeFollow(this.entityId);
      this.row(
         class_2561.method_43469(
            "bonfie.ui.row_close_follow", new Object[]{class_2561.method_43471(var6 ? "bonfie.follow_policy_screen.8" : "bonfie.follow_policy_screen.9")}
         ),
         new class_1799(class_1802.field_8719),
         b -> this.sendEmpty(Ev.TOGGLE_CLOSE_FOLLOW)
      );
      boolean var7 = this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var8
         && var8.getHandHolderId() >= 0;
      this.row(var7 ? "bonfie.hand_hold.release" : "bonfie.hand_hold.take", new class_1799(class_1802.field_8719), b -> {
         this.sendEmpty(Ev.TOGGLE_HAND_HOLD);
         if (!var7) {
            this.method_25419();
         }
      });
      boolean var15 = frostWalk(this.entityId);
      this.row(
         class_2561.method_43469("bonfie.ui.row_frost_walk", new Object[]{class_2561.method_43471(var15 ? "bonfie.ui.on" : "bonfie.ui.off")}),
         new class_1799(class_1802.field_8081),
         b -> this.sendEmpty(Ev.TOGGLE_FROST_WALK)
      );
      if (isGoldie(this.entityId)) {
         boolean var16 = escortSlowFall(this.entityId);
         this.row(
            class_2561.method_43469("bonfie.ui.row_escort_fall", new Object[]{class_2561.method_43471(var16 ? "bonfie.ui.on" : "bonfie.ui.off")}),
            new class_1799(class_1802.field_8614),
            b -> this.sendEmpty(Ev.TOGGLE_ESCORT_FALL)
         );
      }

      boolean var17 = aaMode(this.entityId);
      this.row(
         class_2561.method_43469("bonfie.ui.row_aa", new Object[]{class_2561.method_43471(var17 ? "bonfie.ui.on" : "bonfie.ui.off")}),
         new class_1799(class_1802.field_8399),
         b -> this.sendEmpty(Ev.TOGGLE_AA)
      );
      boolean var10 = missileView(this.entityId);
      this.row(
         class_2561.method_43469("bonfie.ui.row_missile_view", new Object[]{class_2561.method_43471(var10 ? "bonfie.ui.on" : "bonfie.ui.off")}),
         new class_1799(class_1802.field_27070),
         b -> this.sendEmpty(Ev.TOGGLE_MISSILE_VIEW)
      );
      this.row("bonfie.ui.row_missile_control", new class_1799(class_1802.field_8450), b -> this.sendEmpty(Ev.LAUNCH_CONTROLLED_MISSILE));
      this.row("bonfie.follow_policy_screen.10", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new iA(this.entityId)));
   }

   @Override
   protected int trackedSignature() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1687.method_8469(this.entityId) instanceof GirlEntity var2) {
         int var4 = 0;
         var4 = var4 << 1 | (var2.isLootPickup() ? 1 : 0);
         var4 = var4 << 1 | (var2.hasRangedWeapon() ? 1 : 0);
         var4 = var4 << 1 | (var2.hasSniperModule() ? 1 : 0);
         var4 = var4 << 1 | (var2.isSniperMode() ? 1 : 0);
         var4 = var4 << 1 | (var2.isCloseFollow() ? 1 : 0);
         var4 = var4 << 1 | (var2.getHandHolderId() >= 0 ? 1 : 0);
         var4 = var4 << 1 | (var2.hasFrostWalk() ? 1 : 0);
         var4 = var4 << 1 | (var2.hasEscortSlowFall() ? 1 : 0);
         var4 = var4 << 1 | (var2.isAaMode() ? 1 : 0);
         return var4 << 1 | (var2.isAaMissileView() ? 1 : 0);
      } else {
         return -1;
      }
   }
}
