package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2387;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2621;
import net.minecraft.class_2636;
import net.minecraft.class_2770;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_8103;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class xL {
   static final int DANCE_SONG_TICKS = 1626;
   private static final int MELODY_COOLDOWN = 1200;
   private static final int DANCE_COOLDOWN = 3600;
   private static final Map<UUID, xK> PLAYING = new HashMap<>();
   static final double LULLABY_RADIUS = 12.0;
   static final int CACHE_RADIUS = 64;
   private static final int CACHE_COOLDOWN = 2400;
   private static final double SONG_STOP_RANGE = 48.0;
   static final int DANCE_CLIP_TICKS = 260;
   private static final Map<UUID, xJ> DANCES = new HashMap<>();
   static final double DANCE_LEASH = 15.0;
   private static final int LULLABY_COOLDOWN = 1800;
   private static final int[][] MELODIES = new int[][]{{6, 10, 13, 18, 13, 10, 6, 1}, {13, 11, 10, 8, 6, 8, 10, 6}, {1, 6, 10, 13, 10, 13, 18, 22}};

   private static void lullaby(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "lullaby", now, xM.cooldown())) {
         List var5 = zr.monsters(world, girl, 12.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, xM.lullabyNone()));
         } else {
            zr.cooldown(girl, "lullaby", now, 1800);
            int var6 = girl.sisterScale().tier() >= 3 ? 240 : 160;

            for (class_1308 var8 : var5) {
               var8.method_5980(null);
               var8.method_5942().method_6340();
               zr.hidden(var8, class_1294.field_5909, var6, 2);
               world.method_14199(class_2398.field_11224, var8.method_23317(), var8.method_23320() + 0.4, var8.method_23321(), 3, 0.3, 0.2, 0.3, 0.5);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_26980, class_3419.field_15254, 1.2F, 0.7F);
            girl.requestAction("frenni_sway");
            girl.sayTo(owner, zr.pick(girl, xM.lullaby()));
            zr.addScale(girl, owner, 3.0F);
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      xK var4 = PLAYING.get(girl.method_5667());
      if (var4 != null) {
         int[] var5 = MELODIES[var4.index()];
         if (var4.note() >= var5.length) {
            PLAYING.remove(girl.method_5667());
         } else {
            int var6 = var5[var4.note()];
            float var7 = (float)Math.pow(2.0, (var6 - 12) / 12.0);
            world.method_8396(null, girl.method_24515(), (class_3414)class_3417.field_14725.comp_349(), class_3419.field_15247, 1.0F, var7);
            world.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23320() + 0.6, girl.method_23321(), 1, 0.0, 0.0, 0.0, var6 / 24.0);
            PLAYING.put(girl.method_5667(), new xK(var4.index(), var4.note() + 1));
         }
      }
   }

   private static void cache(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "cache", now, xM.cooldown())) {
         List var5 = xq.blockEntities(world, girl.method_24515(), 64, 48, xL::isCache);
         class_2338 var6 = null;
         double var7 = Double.MAX_VALUE;

         for (class_2338 var10 : var5) {
            double var11 = var10.method_19770(girl.method_19538());
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }

         if (var6 == null) {
            girl.sayTo(owner, zr.pick(girl, xM.cacheNone()));
         } else {
            zr.cooldown(girl, "cache", now, 2400);
            double var14 = var6.method_10263() + 0.5 - girl.method_23317();
            double var15 = var6.method_10260() + 0.5 - girl.method_23321();
            int var13 = (int)Math.round(Math.sqrt(var14 * var14 + var15 * var15));
            girl.method_5988().method_20248(var6.method_10263() + 0.5, var6.method_10264() + 0.5, var6.method_10260() + 0.5);
            girl.requestAction("head_tilt_left");
            girl.sayTo(
               owner,
               class_2561.method_43469(
                  zr.pick(girl, xM.cache()), new Object[]{class_2561.method_43471(zr.direction(CompanionVariant.BALLORA, var14, var15)), var13}
               )
            );
         }
      }
   }

   static void onChat(class_3218 world, xY girl, class_3222 player, String text) {
      if (zr.isCompliment(text)) {
         long var4 = zr.now(world);
         if (!zr.ready(girl, "compliment", var4)) {
            return;
         }

         zr.cooldown(girl, "compliment", var4, 400);
         girl.triggerBlushFace(60);
         zr.addScale(girl, player, 3.0F);
      }
   }

   public static void stopDance(xY girl) {
      xJ var1 = DANCES.remove(girl.method_5667());
      if (girl.isLoopDancing()) {
         girl.setLoopDancing(false);
      }

      if (var1 != null && girl.method_37908() instanceof class_3218 var2) {
         if (girl.getContactAction() == null && !girl.isDirectTouched()) {
            girl.requestActionForced("ballora_reverence");
         }

         class_2770 var6 = new class_2770(Hn.BALLORA_CRUMBLING_DREAMS.method_14833(), class_3419.field_15247);

         for (class_3222 var5 : var2.method_18456()) {
            if (var5.method_5858(girl) <= 2304.0) {
               var5.field_13987.method_14364(var6);
            }
         }
      }
   }

   public static void danceTick(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         xJ var10 = DANCES.get(girl.method_5667());
         if (var10 == null) {
            if (girl.isLoopDancing()) {
               girl.setLoopDancing(false);
            }
         } else {
            class_3222 var3 = var1.method_8503().method_3760().method_14602(var10.owner());
            if (var3 == null || var3.method_37908() != var1 || var3.method_5858(girl) > 225.0) {
               stopDance(girl);
               if (var3 != null) {
                  girl.sayTo(var3, zr.pick(girl, xM.danceLeft()));
               }
            } else if (girl.getContactAction() == null
               && !girl.isDirectTouched()
               && !girl.isPoweredOff()
               && !girl.method_6113()
               && !girl.method_5765()
               && !girl.method_5782()
               && !girl.isLyingInBed()
               && girl.method_5968() == null) {
               long var4 = zr.now(var1);
               girl.method_5942().method_6340();
               girl.method_36456(var10.yaw());
               girl.field_6283 = var10.yaw();
               long var6 = var10.clipAt();
               long var8 = var10.songAt();
               if (var4 >= var6 || !girl.isActionPlaying()) {
                  girl.requestActionForced("ballora_dance_solo");
                  var6 = var4 + 260L;
                  var1.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23323(1.1), girl.method_23321(), 4, 0.6, 0.4, 0.6, 1.0);
               }

               if (var4 >= var8) {
                  var1.method_8396(null, girl.method_24515(), Hn.BALLORA_CRUMBLING_DREAMS, class_3419.field_15247, 1.0F, 1.0F);
                  var8 = var4 + 1626L;
               }

               if (var6 != var10.clipAt() || var8 != var10.songAt()) {
                  DANCES.put(girl.method_5667(), new xJ(var10.owner(), var6, var8, var10.yaw()));
               }
            } else {
               stopDance(girl);
            }
         }
      }
   }

   private static boolean isCache(class_2586 be) {
      if (be instanceof class_2636) {
         return true;
      } else {
         return !(be instanceof class_2621) ? false : be.method_38244().method_10545("LootTable");
      }
   }

   public static void onNoteBlock(class_3218 world, class_2338 pos) {
      for (xY var3 : world.method_18023(
         tU.BALLORA, new class_238(pos).method_1014(16.0), g -> g.method_5805() && !g.isPoweredOff() && !g.isDlcDormant() && !g.method_6113()
      )) {
         long var4 = zr.now(world);
         zr.addScale(var3, null, 0.5F);
         if (zr.ready(var3, "note", var4)
            && var3.method_35057() instanceof class_3222 var6
            && var6.method_37908() == world
            && !(var6.method_5858(var3) > 576.0)) {
            zr.cooldown(var3, "note", var4, 900);
            var3.method_5988().method_20248(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
            var3.requestAction("head_tilt_right");
            var3.sayTo(var6, zr.pick(var3, xM.traitNote()), SpeechPriority.REACTION, "ballora_note");
         }
      }
   }

   private static void melody(class_3218 world, xY girl, class_3222 owner, long now) {
      if (PLAYING.containsKey(girl.method_5667())) {
         girl.sayTo(owner, zr.pick(girl, xM.busy()));
      } else if (!zr.waiting(girl, owner, "melody", now, xM.cooldown())) {
         zr.cooldown(girl, "melody", now, 1200);
         PLAYING.put(girl.method_5667(), new xK(girl.method_6051().method_43048(MELODIES.length), 0));
         girl.requestAction("frenni_listen");
         girl.sayTo(owner, zr.pick(girl, xM.melody()));
         zr.addScale(girl, owner, 15.0F);
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "ballora_lullaby":
            lullaby(world, girl, owner, now);
            break;
         case "ballora_dance":
            dance(world, girl, owner, now);
            break;
         case "ballora_cache":
            cache(world, girl, owner, now);
            break;
         case "ballora_melody":
            melody(world, girl, owner, now);
      }
   }

   private xL() {
   }

   private static boolean jukeboxPlaying(class_3218 world, xY girl) {
      class_2338 var2 = girl.method_24515();

      for (class_2338 var4 : xq.blockEntities(world, var2, 12, 6, be -> be.method_11010().method_27852(class_2246.field_10223))) {
         if ((Boolean)world.method_8320(var4).method_11654(class_2387.field_11180)) {
            return true;
         }
      }

      return false;
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      girl.method_6016(class_1294.field_5919);
      girl.method_6016(class_1294.field_38092);
      if (owner.method_5858(girl) <= 64.0 && (owner.method_6059(class_1294.field_38092) || owner.method_6059(class_1294.field_5919))) {
         owner.method_6016(class_1294.field_38092);
         owner.method_6016(class_1294.field_5919);
         if (zr.ready(girl, "dark_line", now)) {
            zr.cooldown(girl, "dark_line", now, 2400);
            girl.sayTo(owner, zr.pick(girl, xM.traitDark()), SpeechPriority.REACTION, "ballora_dark");
         }
      }

      if (now % 100L < 10L && jukeboxPlaying(world, girl)) {
         zr.addScale(girl, owner, 1.5F);
         if (zr.ready(girl, "jukebox", now) && !zr.busy(girl)) {
            zr.cooldown(girl, "jukebox", now, 2400);
            girl.requestAction("bonfie_twirl");
            girl.sayTo(owner, zr.pick(girl, xM.mannerJukebox()), SpeechPriority.REACTION, "ballora_jukebox");
         }
      }

      boolean var5 = world.method_23886();
      if (var5 && owner.method_5624() && owner.method_5858(girl) < 100.0 && zr.ready(girl, "hush", now)) {
         zr.cooldown(girl, "hush", now, 3600);
         girl.sayTo(owner, zr.pick(girl, xM.mannerHush()), SpeechPriority.REACTION, "ballora_hush");
      }

      if (now % 600L < 10L) {
         if (girl.method_5968() != null) {
            zr.addScale(girl, owner, -2.0F);
         } else if (var5 && owner.method_5858(girl) < 144.0) {
            zr.addScale(girl, owner, 1.0F);
         }
      }

      if (girl.method_6051().method_43057() < 0.0016666667F) {
         girl.sayTo(owner, zr.pick(girl, xM.mannerCount()), SpeechPriority.AMBIENT, "ballora_count");
      }
   }

   static boolean pirouette(xY girl, class_1282 source) {
      if (source.method_48789(class_8103.field_42247)) {
         return false;
      } else if (source.method_5529() instanceof class_1309 var2) {
         if (!(var2.method_5858(girl) > 16.0) && !girl.isPoweredOff() && !girl.method_6113()) {
            if (girl.method_6051().method_43057() >= 0.25F) {
               return false;
            } else {
               if (girl.method_37908() instanceof class_3218 var8) {
                  var8.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23323(0.8), girl.method_23321(), 4, 0.5, 0.3, 0.5, 0.8);
                  long var9 = zr.now(var8);
                  if (zr.ready(girl, "pirouette_line", var9) && girl.method_35057() instanceof class_3222 var6 && var6.method_5858(girl) < 576.0) {
                     zr.cooldown(girl, "pirouette_line", var9, 600);
                     girl.sayTo(var6, zr.pick(girl, xM.traitPirouette()), SpeechPriority.REACTION, "ballora_pirouette");
                  }
               }

               girl.requestAction("bonfie_twirl");
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void dance(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.isLoopDancing()) {
         stopDance(girl);
         girl.sayTo(owner, zr.pick(girl, xM.danceStop()));
      } else if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, xM.busy()));
      } else {
         girl.method_5942().method_6340();
         float var5 = (float)Math.toDegrees(Math.atan2(owner.method_23321() - girl.method_23321(), owner.method_23317() - girl.method_23317())) - 90.0F;
         girl.setLoopDancing(true);
         DANCES.put(girl.method_5667(), new xJ(owner.method_5667(), now, now, var5));
         if (zr.ready(girl, "dance", now)) {
            zr.cooldown(girl, "dance", now, 3600);
            if (owner.method_37908() == world && owner.method_5858(girl) <= 64.0) {
               zr.hidden(owner, class_1294.field_5924, 200, 1);
               zr.hidden(owner, class_1294.field_5922, 4, 0);
            }

            zr.addScale(girl, owner, 5.0F);
         }

         world.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23323(1.1), girl.method_23321(), 8, 0.6, 0.4, 0.6, 1.0);
         girl.sayTo(owner, zr.pick(girl, xM.dance()));
      }
   }
}
