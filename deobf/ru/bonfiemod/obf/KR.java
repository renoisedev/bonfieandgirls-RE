package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_2561.class_2562;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;

public final class KR {
   private final List<String> asked;
   private int rideMusicTicks;
   private static final int GAP_TICKS = 54000;
   private final GirlEntity girl;
   private static final double DELIVER_RANGE_SQ = 16.0;
   private KQ state = KQ.NONE;
   private KP current;
   private int nextAskTick;
   private static final double BOSS_RANGE_SQ = 4096.0;
   private static final int DEADLINE_TICKS = 36000;
   private int deadlineTick;
   private static final double VISIT_RANGE_SQ = 576.0;

   public void recheck(class_1657 player) {
      this.pullRemote();
      this.checkNow(player);
      this.syncLedger();
   }

   public void tick() {
      if (this.state == KQ.FULFILLED) {
         if (this.current == null) {
            this.reset();
         } else {
            if (this.girl.field_6012 % 60 == 0) {
               this.syncLedger();
            }

            if (this.girl.field_6012 % 20 == 0
               && this.girl.method_35057() instanceof class_1657 var4
               && var4.method_37908() == this.girl.method_37908()
               && this.girl.method_5858(var4) <= 16.0) {
               this.deliver(var4);
            }
         }
      } else if (this.state == KQ.ACTIVE && this.current != null) {
         if (this.girl.field_6012 > this.deadlineTick) {
            this.expire();
         } else {
            if (this.girl.field_6012 % 60 == 0) {
               this.syncLedger();
               if (this.pullRemote()) {
                  return;
               }
            }

            if (this.current.kind() != KN.BRING) {
               if (this.current.target() == KO.RIDE_MUSIC && this.girl.hasRider() && this.girl.hasRideMusic()) {
                  this.rideMusicTicks++;
               }

               int var1 = this.current.target() == KO.FURNISH ? 60 : 20;
               if (this.girl.field_6012 % var1 == 0) {
                  if (this.girl.method_35057() instanceof class_1657 var2) {
                     this.checkNow(var2);
                  }
               }
            }
         }
      }
   }

   public boolean offerItem(class_1657 player, class_1799 stack) {
      if (this.state == KQ.ACTIVE && this.current != null) {
         if (this.current.kind() != KN.BRING) {
            return false;
         } else if (!stack.method_31574(this.current.item())) {
            return false;
         } else {
            if (!player.method_31549().field_7477) {
               stack.method_7934(1);
            }

            this.state = KQ.FULFILLED;
            this.deliver(player);
            return true;
         }
      } else {
         return false;
      }
   }

   public String offer() {
      if (!this.readyToAsk()) {
         return null;
      } else {
         this.current = this.pickNext();
         if (this.current == null) {
            return null;
         } else {
            this.state = KQ.OFFERED;
            this.asked.add(this.current.id());
            return this.current.askKey(this.voice());
         }
      }
   }

   public boolean momentIsRight() {
      BonfieMode var1 = this.girl.getMode();
      return var1 != BonfieMode.FOLLOW && var1 != BonfieMode.REST && var1 != BonfieMode.WANDER
         ? false
         : this.girl.method_5968() == null
            && !this.girl.hasRider()
            && !this.girl.isHeldStill()
            && !this.girl.isLyingInBed()
            && !this.girl.isStormScared()
            && this.girl.method_35057() instanceof class_3222;
   }

   public void syncLedger() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         Lb var6 = Lb.get(var1.method_8503());
         UUID var3 = this.girl.method_6139();
         if (this.current != null && this.state != KQ.NONE && this.state != KQ.OFFERED && var3 != null) {
            La var4 = var6.find(this.girl.method_5667());
            boolean var5 = var4 != null && var4.remoteDone && this.current.id().equals(var4.wishId);
            if (var4 == null) {
               var4 = new La();
            }

            var4.girl = this.girl.method_5667();
            var4.owner = var3;
            var4.assetId = this.girl.girlAssetId();
            var4.nameJson = class_2562.method_10867(this.girl.girlDisplayName());
            var4.wishId = this.current.id();
            var4.state = this.state.ordinal();
            var4.secondsLeft = this.secondsLeft();
            var4.home = this.girl.getHomePos().orElse(null);
            var4.homeWorld = var4.home == null ? null : this.girl.method_37908().method_27983().method_29177().toString();
            var4.rideTicks = this.rideMusicTicks;
            var4.remoteDone = var5;
            var6.put(var4);
         } else {
            var6.remove(this.girl.method_5667());
         }
      }
   }

   public void deliver(class_1657 player) {
      if (this.hasFulfilledWish()) {
         KP var2 = this.current;
         this.reset();
         Ed.onStoryInteraction(this.girl, 8.0F, 20.0F);
         this.girl.setMoodReason(MoodReason.GIFT);
         this.girl.remember(MemoryKind.WISH);
         this.girl.requestActionForced("laugh");
         this.girl.playGiggleSound();
         this.say(player, var2.doneKey(this.voice()), SpeechPriority.RESPONSE);
      }
   }

   public KP getCurrent() {
      return this.current;
   }

   public void tickWhileOff() {
      if (this.current != null) {
         if (this.state == KQ.ACTIVE || this.state == KQ.OFFERED) {
            this.deadlineTick++;
         }

         if (this.state == KQ.ACTIVE) {
            if (this.girl.field_6012 % 60 == 0) {
               this.syncLedger();
               if (this.pullRemote()) {
                  return;
               }
            }

            if (this.current.kind() != KN.BRING && this.girl.field_6012 % 20 == 0) {
               if (this.girl.method_35057() instanceof class_1657 var1 && this.conditionsMet(var1)) {
                  this.state = KQ.FULFILLED;
                  this.syncLedger();
                  if (var1 instanceof class_3222 var3) {
                     var3.method_7353(class_2561.method_43469("bonfie.quest.remote_done", new Object[]{this.girl.girlDisplayName()}), true);
                  }
               }
            }
         }
      }
   }

   public int secondsLeft() {
      return this.state != KQ.ACTIVE ? 0 : Math.max(0, (this.deadlineTick - this.girl.field_6012) / 20);
   }

   private void expire() {
      this.reset();
      Ed.decayMood(this.girl, 6.0F);
      this.girl.setMoodReason(MoodReason.LONELY);
      if (this.girl.method_35057() instanceof class_1657 var1) {
         this.say(
            var1,
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.wish.expired.">(this.voice()),
            SpeechPriority.REACTION
         );
      }
   }

   public void askSoon() {
      if (this.state == KQ.NONE) {
         this.nextAskTick = this.girl.field_6012;
      }
   }

   public boolean hasFulfilledWish() {
      return this.state == KQ.FULFILLED && this.current != null;
   }

   public void respond(class_1657 player, boolean accepted) {
      if (this.state == KQ.OFFERED && this.current != null) {
         if (accepted) {
            this.state = KQ.ACTIVE;
            this.deadlineTick = this.girl.field_6012 + 36000;
            this.rideMusicTicks = 0;
            Ed.onPositiveInteraction(this.girl, 6.0F);
            this.girl.setMoodReason(MoodReason.TOGETHER);
            this.say(
               player,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.wish.accepted.">(this.voice()),
               SpeechPriority.RESPONSE
            );
            this.girl.requestAction("nod_smile");
            this.checkNow(player);
            this.syncLedger();
         } else {
            this.reset();
            Ed.decayMood(this.girl, 4.0F);
            this.girl.setMoodReason(MoodReason.REFUSED);
            this.say(
               player,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.wish.refused.">(this.voice()),
               SpeechPriority.RESPONSE
            );
            this.girl.requestAction("refuse");
         }
      }
   }

   private KP pickNext() {
      ArrayList var1 = new ArrayList();

      for (KP var3 : KT.forGirl(this.girl)) {
         if (var3.isAvailable(this.girl)) {
            var1.add(var3);
         }
      }

      ArrayList var5 = new ArrayList();

      for (KP var4 : var1) {
         if (!this.asked.contains(var4.id())) {
            var5.add(var4);
         }
      }

      if (var5.isEmpty()) {
         this.asked.clear();
         var5 = new ArrayList(var1);
      }

      return var5.isEmpty() ? null : (KP)var5.get(this.girl.method_6051().method_43048(var5.size()));
   }

   private boolean pullRemote() {
      if (this.state == KQ.ACTIVE && this.current != null) {
         if (this.girl.method_37908() instanceof class_3218 var1) {
            La var3 = Lb.get(var1.method_8503()).find(this.girl.method_5667());
            if (var3 != null && var3.remoteDone && this.current.id().equals(var3.wishId)) {
               this.fulfil();
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public KQ getState() {
      return this.state;
   }

   private boolean conditionsMet(class_1657 owner) {
      if (this.state == KQ.ACTIVE && this.current != null) {
         if (this.current.kind() == KN.BRING) {
            return false;
         } else {
            return this.current.target() == KO.BOSS ? false : KY.allMet(this.progress(owner));
         }
      } else {
         return false;
      }
   }

   public class_2561 describe() {
      return this.current == null ? class_2561.method_43471("bonfie.wish.none") : class_2561.method_43471(this.current.askKey(this.voice()));
   }

   public boolean hasActiveWish() {
      return this.state == KQ.ACTIVE && this.current != null;
   }

   private void fulfil() {
      this.state = KQ.FULFILLED;
      this.syncLedger();
      if (this.girl.method_35057() instanceof class_1657 var1 && var1.method_37908() == this.girl.method_37908() && this.girl.method_5858(var1) <= 576.0) {
         this.deliver(var1);
      }
   }

   public List<KV> progress(class_1657 owner) {
      return this.current == null ? List.of() : KY.conditions(this.current, this.probe(owner));
   }

   private static boolean wasThere(class_1297 who, class_1297 victim) {
      return who != null && who.method_37908() == victim.method_37908() && who.method_5858(victim) <= 4096.0;
   }

   public void writeNbt(class_2487 nbt) {
      if (this.current != null && this.state != KQ.NONE) {
         nbt.method_10582("BonfieWish", this.current.id());
         nbt.method_10567("BonfieWishState", (byte)this.state.ordinal());
         nbt.method_10569("BonfieWishLeft", Math.max(0, this.deadlineTick - this.girl.field_6012));
      }

      nbt.method_10582("BonfieWishAsked", String.join(",", this.asked));
      nbt.method_10569("BonfieWishAskLeft", Math.max(0, this.nextAskTick - this.girl.field_6012));
   }

   private void checkNow(class_1657 owner) {
      if (this.conditionsMet(owner)) {
         this.fulfil();
      }
   }

   private void reset() {
      this.state = KQ.NONE;
      this.current = null;
      this.rideMusicTicks = 0;
      this.nextAskTick = this.girl.field_6012 + 54000;
      this.syncLedger();
   }

   public void onDefeated(class_1297 victim) {
      if (this.state == KQ.ACTIVE && this.current != null) {
         if (this.current.target() == KO.BOSS && this.current.boss() != null) {
            if (victim.method_5864() == this.current.boss()) {
               if (wasThere(this.girl, victim) || wasThere(this.girl.method_35057(), victim)) {
                  this.fulfil();
               }
            }
         }
      }
   }

   private String voice() {
      return this.girl.girlAssetId();
   }

   public boolean readyToAsk() {
      return this.state == KQ.NONE && this.girl.field_6012 >= this.nextAskTick && this.pickNext() != null;
   }

   public boolean startWish(String id) {
      KP var2 = KT.byId(this.girl, id);
      if (var2 == null) {
         return false;
      } else {
         this.current = var2;
         this.state = KQ.ACTIVE;
         this.deadlineTick = this.girl.field_6012 + 36000;
         this.rideMusicTicks = 0;
         this.syncLedger();
         return true;
      }
   }

   private void say(class_1657 player, String key, SpeechPriority priority) {
      this.girl.sayTo(player, key, priority, "wish");
   }

   public KX probe(class_1657 owner) {
      class_2338 var2 = this.girl.getHomePos().orElse(null);
      KW var3 = KY.layoutHome(this.girl.method_5682(), this.girl.method_6139());
      return new KX(
         this.girl,
         owner,
         var2,
         var2 == null ? null : this.girl.method_37908(),
         this.rideMusicTicks,
         this.state == KQ.FULFILLED,
         var3 == null ? null : var3.centre(),
         var3 == null ? null : var3.world()
      );
   }

   public boolean handIn(class_1657 player) {
      if (this.hasFulfilledWish()) {
         this.deliver(player);
         return true;
      } else if (this.state != KQ.ACTIVE || this.current == null) {
         return false;
      } else if (this.pullRemote() && this.hasFulfilledWish()) {
         this.deliver(player);
         return true;
      } else {
         if (this.current.kind() == KN.BRING) {
            if (!KY.takeOne(player, this.current.item())) {
               return false;
            }
         } else if (!this.conditionsMet(player)) {
            return false;
         }

         this.state = KQ.FULFILLED;
         this.deliver(player);
         return true;
      }
   }

   public void readNbt(class_2487 nbt) {
      if (nbt.method_10545("BonfieWishAskLeft")) {
         this.nextAskTick = this.girl.field_6012 + Math.max(0, nbt.method_10550("BonfieWishAskLeft"));
      }

      this.asked.clear();
      String var2 = nbt.method_10558("BonfieWishAsked");
      if (var2 != null && !var2.isEmpty()) {
         for (String var6 : var2.split(",")) {
            if (!var6.isEmpty()) {
               this.asked.add(var6);
            }
         }
      }

      if (nbt.method_10545("BonfieWish")) {
         this.current = KT.byId(this.girl, nbt.method_10558("BonfieWish"));
         if (this.current != null) {
            KQ[] var7 = KQ.values();
            byte var8 = nbt.method_10571("BonfieWishState");
            this.state = var8 >= 0 && var8 < var7.length ? var7[var8] : KQ.NONE;
            this.deadlineTick = this.girl.field_6012 + nbt.method_10550("BonfieWishLeft");
         }
      }
   }

   public KR(GirlEntity girl) {
      this.asked = new ArrayList<>();
      this.girl = girlx;
      this.nextAskTick = 54000;
   }
}
