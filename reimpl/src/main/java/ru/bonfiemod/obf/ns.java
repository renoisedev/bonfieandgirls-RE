package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3264;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import ru.bonfiemod.guitar.GuitarSong;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;
import software.bernie.geckolib.model.GeoModel;
import java.io.Reader;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import ru.bonfiemod.obf.Bg;
import ru.bonfiemod.obf.Bh;
import ru.bonfiemod.obf.Bi;
import ru.bonfiemod.obf.Bj;
import ru.bonfiemod.obf.Bk;
import ru.bonfiemod.obf.Br;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.ni;
import ru.bonfiemod.obf.nn;
import ru.bonfiemod.obf.no;
import ru.bonfiemod.obf.np;
import ru.bonfiemod.obf.nq;

public final class ns implements SimpleSynchronousResourceReloadListener {
   static final Set<String> RHYTHM = Set.of("ALL", "LeftLeg", "RightLeg", "r_lowerleg2", "r_lowerleg3");
   static final Map<Bk, nq> hands = new WeakHashMap<>();
   static final String[] LANES = new String[]{"left", "down", "up", "right"};
   static final Set<String> PLAYER_PLAYING = Set.of("Left Arm", "Right Arm", "Guitar2");
   static final Set<String> PLAYING = Set.of("RightArm", "bone4", "bone5", "LeftArm", "bone18", "bone19", "Guitar");
   static final Set<String> GIRL = Set.of(
      "ALL", "Body", "Head", "RightArm", "bone4", "bone5", "LeftArm", "bone18", "bone19", "LeftLeg", "RightLeg", "r_lowerleg2", "r_lowerleg3", "Guitar"
   );
   static volatile Map<String, np> dynamics = Map.of();
   static volatile Map<String, no> clips = Map.of();
   static final Set<String> PLAYER = Set.of("Body2", "Head2", "Left Arm", "Right Arm", "Left Leg", "Right Leg", "Guitar2");

   static void secondary(GeoModel<Bk> model, String name, float angle, boolean pitch) {
      CoreGeoBone var4 = model.getAnimationProcessor().getBone(name);
      if (var4 != null) {
         BoneSnapshot var5 = var4.getInitialSnapshot();
         var4.setRotX(var5.getRotX() - (pitch ? (float)Math.toRadians(angle) : 0.0F));
         var4.setRotY(var5.getRotY());
         var4.setRotZ(var5.getRotZ() + (pitch ? 0.0F : (float)Math.toRadians(angle)));
      }
   }

   public class_2960 getFabricId() {
      return new class_2960("bonfie", "guitar_rhythm");
   }

   static JsonObject read(class_3300 resources, String path) {
      try {
         JsonObject var3;
         try (InputStreamReader var2 = new InputStreamReader(
               ((class_3298)resources.method_14486(new class_2960("bonfie", path)).orElseThrow()).method_14482(), StandardCharsets.UTF_8
            )) {
            var3 = JsonParser.parseReader(var2).getAsJsonObject();
         }

         return var3;
      } catch (Exception var7) {
         throw new IllegalStateException(
            "Не удалось загрузить ритм Бонфи: " + (path), var7
         );
      }
   }

   public static void register() {
      ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new ns());
   }

   public void method_14491(class_3300 resources) {
      HashMap<java.lang.String, no> var2 = new HashMap();
      JsonObject var3 = read(resources, "animations/bonfie_fnf.animation.json").getAsJsonObject("animations");
      read(resources, "animations/guitar_stage_v5.animation.json")
         .getAsJsonObject("animations")
         .entrySet()
         .forEach(entry -> var3.add((String)entry.getKey(), (JsonElement)entry.getValue()));

      for (Entry var5 : var3.entrySet()) {
         if (((String)var5.getKey()).startsWith("animation.guitar.")) {
            JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
            HashMap<java.lang.String, java.util.Map<java.lang.String, nn>> var7 = new HashMap();

            for (Entry var9 : var6.getAsJsonObject("bones").entrySet()) {
               if (GIRL.contains(var9.getKey()) || PLAYER.contains(var9.getKey())) {
                  HashMap var10 = new HashMap();

                  for (Entry var12 : ((JsonElement)var9.getValue()).getAsJsonObject().entrySet()) {
                     if (Set.of("rotation", "position", "scale").contains(var12.getKey())) {
                        TreeMap<java.lang.Double, float[]> var13 = new TreeMap();
                        JsonObject var14 = ((JsonElement)var12.getValue()).getAsJsonObject();
                        if (var14.has("vector")) {
                           var13.put(0.0, vector(var14.get("vector")));
                        } else {
                           for (Entry<java.lang.String, com.google.gson.JsonElement> var16 : var14.entrySet()) {
                              if (!Set.of("easing", "lerp_mode").contains(var16.getKey())) {
                                 double var17 = Double.parseDouble((String)var16.getKey());
                                 JsonObject var19 = ((JsonElement)var16.getValue()).getAsJsonObject();
                                 if (var19.has("vector")) {
                                    var13.put(var17, vector(var19.get("vector")));
                                 } else {
                                    var13.put(var17, vector(var19.get("pre")));
                                    var13.put(var17 + 1.0E-7, vector(var19.get("post")));
                                 }
                              }
                           }
                        }

                        var10.put(
                           (String)var12.getKey(),
                           new nn(
                              var13.keySet().stream().mapToDouble(Double::doubleValue).toArray(),
                              var13.values().toArray(float[][]::new),
                              ((String)var12.getKey()).equals("rotation")
                           )
                        );
                     }
                  }

                  var7.put((String)var9.getKey(), var10);
               }
            }

            var2.put((String)var5.getKey(), new no(var6.get("animation_length").getAsDouble(), var7));
         }
      }

      no var20 = (no)var2.get("animation.guitar.idle");

      for (Entry var23 : var2.entrySet()) {
         if (((String)var23.getKey()).matches("animation\\.guitar\\.(passion_)?girl_.*")) {
            ((no)var23.getValue())
               .bones
               .forEach(
                  (name, channels) -> {
                     Map var3x = var20.bones.computeIfAbsent(name, unused -> new HashMap<>());
                     channels.forEach(
                        (kind, channel) -> var3x.computeIfAbsent(
                           kind,
                           unused -> new nn(
                              new double[]{0.0},
                              new float[][]{kind.equals("scale") ? new float[]{1.0F, 1.0F, 1.0F} : new float[]{0.0F, 0.0F, 0.0F}},
                              kind.equals("rotation")
                           )
                        )
                     );
                  }
               );
         }
      }

      HashMap var22 = new HashMap();
      JsonObject var24 = read(resources, "guitar/performance.json");
      read(resources, "guitar/performance_stage_v5.json").entrySet().forEach(entry -> var24.add((String)entry.getKey(), (JsonElement)entry.getValue()));

      for (Entry var26 : var24.entrySet()) {
         JsonObject var27 = ((JsonElement)var26.getValue()).getAsJsonObject();
         JsonArray var28 = var27.getAsJsonArray("energy");
         float[] var29 = new float[var28.size()];

         for (int var30 = 0; var30 < var29.length; var30++) {
            var29[var30] = var28.get(var30).getAsFloat();
         }

         var22.put((String)var26.getKey(), new np(var27.get("barMs").getAsInt(), var29));
      }

      clips = Map.copyOf(var2);
      dynamics = Map.copyOf(var22);
   }

   public static float drive(Bk scene, double songMs) {
      String var3 = scene.song().animationPrefix().replace("_", "");
      np var4 = dynamics.get(var3);
      return var4 == null ? 0.8F : var4.at(songMs);
   }

   static float smooth(float value) {
      value = Math.max(0.0F, Math.min(1.0F, value));
      return value * value * (3.0F - 2.0F * value);
   }

   static float[] mix(float[] a, float[] b, float amount, boolean rotation) {
      float[] var4 = new float[3];

      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = b[var5] - a[var5];
         if (rotation) {
            var6 = (float)Math.IEEEremainder(var6, 360.0);
         }

         var4[var5] = a[var5] + var6 * amount;
      }

      return var4;
   }

   static void write(CoreGeoBone bone, String kind, float[] value) {
      switch (kind) {
         case "rotation":
            BoneSnapshot var5 = bone.getInitialSnapshot();
            bone.setRotX(var5.getRotX() - (float)Math.toRadians(value[0]));
            bone.setRotY(var5.getRotY() - (float)Math.toRadians(value[1]));
            bone.setRotZ(var5.getRotZ() + (float)Math.toRadians(value[2]));
            break;
         case "position":
            bone.setPosX(value[0]);
            bone.setPosY(value[1]);
            bone.setPosZ(value[2]);
            break;
         case "scale":
            bone.setScaleX(value[0]);
            bone.setScaleY(value[1]);
            bone.setScaleZ(value[2]);
      }
   }

   static void applySecondary(GeoModel<Bk> model, nq motion, float seconds) {
      if (!dl.enabled(dk.SECONDARY_GUITAR)) {
         motion.secondaryReady = false;

         for (String var16 : new String[]{"HD_Bang", "bone35", "bone38", "bone39"}) {
            secondary(model, var16, 0.0F, false);
         }

         secondary(model, "booba", 0.0F, true);
      } else {
         CoreGeoBone var3 = model.getAnimationProcessor().getBone("Head");
         CoreGeoBone var4 = model.getAnimationProcessor().getBone("Body");
         if (var3 != null && var4 != null) {
            float[] var5 = current(var3, "rotation");
            float[] var6 = current(var4, "rotation");
            float var7 = var5[2] + 0.3F * var5[0];
            float var8 = var6[0];
            float var9 = 0.0F;
            float var10 = 0.0F;
            if (motion.secondaryReady && seconds > 0.0F) {
               var9 = (float)Math.IEEEremainder(var7 - motion.previousHead, 360.0) / seconds;
               var10 = (float)Math.IEEEremainder(var8 - motion.previousBody, 360.0) / seconds;
            }

            if (seconds > 0.0F || !motion.secondaryReady) {
               motion.previousHead = var7;
               motion.previousBody = var8;
               motion.secondaryReady = true;
            }

            float var11 = motion.hair.step(-var9 * 0.018F, seconds);
            float var12 = motion.chest.step(-var10 * 0.01F, seconds);
            if (model.getAnimationProcessor().getBone("HD_Bang") != null) {
               secondary(model, "HD_Bang", var11 * 0.85F, false);
            } else {
               secondary(model, "bone35", var11 * 0.75F, false);
               secondary(model, "bone38", var11, false);
               secondary(model, "bone39", var11 * 0.95F, false);
            }

            secondary(model, "booba", var12, true);
         }
      }
   }

   public static void apply(GeoModel<Bk> geoModel, Bk bk, float f) {
        double d;
        Object object;
        Object object2;
        double d2;
        double d3;
        Bi bi;
        if (!bk.song().rebuiltChoreography() && !ni.ownsScene(bk)) {
            return;
        }
        String callSite = ("animation.guitar." + ((String)bk.song().animationPrefix()));
        no no2 = clips.get((((String)((Object)callSite)) + "idle"));
        no no3 = clips.get((((String)((Object)callSite)) + "calm"));
        no no4 = clips.get((((String)((Object)callSite)) + "feel"));
        if (no2 == null) {
            no2 = clips.get("animation.guitar.idle");
        }
        if (no3 == null) {
            no3 = no2;
        }
        if (no4 == null) {
            no4 = no2;
        }
        if (no2 == null) {
            return;
        }
        double d4 = (double)System.nanoTime() / 1000000.0;
        nq nq2 = hands.get((Object)bk);
        if (nq2 == null || nq2.revision != no2) {
            nq2 = new nq(no2, d4);
            hands.put(bk, nq2);
        }
        float f2 = (float)Math.max(0.0, Math.min(0.1, (d4 - nq2.clock) / 1000.0));
        nq2.clock = d4;
        double d5 = ni.visualSongTimeMs(bk, f);
        boolean bl = bk.isPlayerPart() || bk.isGuitarPart();
        Bg bg = bk.song().notes();
        double d6 = no2.length * 1000.0 / (double)bg.beatMs;
        double d7 = bg.beatAt(d5) - bg.beatAt(bg.startMs);
        double d8 = (d7 % d6 + d6) % d6 / d6 * no2.length;
        float f3 = bk.song().rebuiltChoreography() ? ns.smooth(ns.drive(bk, d5)) : 1.0f;
        float f4 = bk.song() == GuitarSong.NEVER_LEAVE ? Br.closedEyes((int)d5) : 0.0f;
        float f5 = bk.song() == GuitarSong.NEVER_LEAVE ? 15.0f : 17.0f;
        float f6 = bk.song() == GuitarSong.NEVER_LEAVE ? 440.0f : 480.0f;
        Bi bi2 = bi = bl ? ni.playerPerformance(bk, d5) : Bj.note(bk.song(), d5);
        if (bl && !ni.ownsScene(bk) && bk.noteLane() >= 0 && (d3 = (double)bk.girlNoteTimeMs(f)) >= 0.0 && d3 < 550.0) {
            int n = (int)(d5 - d3);
            bi = new Bi(-1, bk.noteLane(), 1 << bk.noteLane(), n, n);
        }
        String string = bl ? "player_" : "girl_";
        String string2 = bi == null ? null : (String)((Object)callSite) + string + LANES[bi.lane()];
        no no5 = string2 == null ? null : clips.get(string2);
        double d9 = d2 = bi == null ? -1.0 : bi.clipTime(d5);
        if (d2 < 0.0 || no5 == null || d2 >= no5.length) {
            no5 = null;
        }
        if (no5 != null && nq2.noteTick != (long)bi.index()) {
            nq2.noteTick = bi.index();
            nq2.noteStart.clear();
            Iterator<Map.Entry<String, float[]>> it = nq2.channels.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, float[]> en = it.next();
                nq2.noteStart.put(en.getKey(), en.getValue().clone());
            }
        }
        object = (object2 = Bj.combo(bk.song(), d5)) == null ? null : clips.get(("animation.guitar." + ((String)(bl ? bk.song().playerComboTriggerName(((Bh)object2).kind()) : bk.song().comboTriggerName(((Bh)object2).kind())))));
        double d10 = d = object2 == null ? 0.0 : ((Bh)object2).elapsedMs() / 1000.0;
        if (object2 != null && bg.hasBeatMap()) {
            d = (bg.beatAt(d5) - bg.beatAt(((Bh)object2).startMs())) * (double)bg.beatMs / 1000.0;
        }
        float f7 = object == null ? 0.0f : Math.min(ns.smooth((float)(d / 0.22)), ns.smooth((float)((((no)object).length - d) / 0.25)));
        for (Map.Entry<String, Map<String, nn>> entry : no2.bones.entrySet()) {
            CoreGeoBone coreGeoBone;
            String string3 = entry.getKey();
            if (bl != PLAYER.contains(string3) || (coreGeoBone = geoModel.getAnimationProcessor().getBone(string3)) == null) continue;
            boolean bl2 = RHYTHM.contains(string3) || string3.equals("Left Leg") || string3.equals("Right Leg");
            boolean bl3 = bl ? PLAYER_PLAYING.contains(string3) : PLAYING.contains(string3);
            for (Map.Entry<String, nn> entry2 : entry.getValue().entrySet()) {
                String string4 = entry2.getKey();
                nn nn2 = no3.bones.getOrDefault(string3, entry.getValue()).getOrDefault(string4, entry2.getValue());
                nn nn3 = no4.bones.getOrDefault(string3, entry.getValue()).getOrDefault(string4, entry2.getValue());
                float[] fArray = ns.mix(nn2.at(d8), entry2.getValue().at(d8), f3, string4.equals("rotation"));
                fArray = ns.mix(fArray, nn3.at(d8), f4, string4.equals("rotation"));
                if (bl3) {
                    fArray = entry2.getValue().at(0.0);
                }
                if (no5 != null && no5.bones.containsKey(string3) && no5.bones.get(string3).containsKey(string4)) {
                    nn nn4 = no5.bones.get(string3).get(string4);
                    float[] fArray2 = nn4.at(0.0);
                    float[] fArray3 = nn4.at(d2);
                    if (!bl2 && Integer.bitCount(bi.laneMask()) > 1) {
                        fArray3 = (float[])fArray3.clone();
                        int n = 1;
                        for (int i = 0; i < 4; ++i) {
                            no no6;
                            if (i == bi.lane() || (bi.laneMask() & 1 << i) == 0 || (no6 = clips.get((String)((Object)callSite) + string + LANES[i])) == null || !no6.bones.containsKey(string3) || !no6.bones.get(string3).containsKey(string4)) continue;
                            fArray3 = ns.mix(fArray3, no6.bones.get(string3).get(string4).at(d2), 1.0f / (float)(++n), string4.equals("rotation"));
                        }
                    }
                    float[] fArray4 = ns.mix(fArray2, fArray3, 0.45f + 0.55f * f3, string4.equals("rotation"));
                    if (!bl2) {
                        float[] fArray5 = nq2.noteStart.getOrDefault((((String)string3) + "/" + (string4)), fArray2);
                        float f8 = 1.0f - ns.smooth((float)(d2 / 0.25));
                        int n = 0;
                        while (n < 3) {
                            float f9 = fArray5[n] - fArray2[n];
                            if (string4.equals("rotation")) {
                                f9 = (float)Math.IEEEremainder(f9, 360.0);
                            }
                            int n2 = n++;
                            fArray4[n2] = fArray4[n2] + f9 * f8;
                        }
                        fArray = fArray4;
                    } else {
                        float f10 = ns.smooth((float)(d2 / 0.1));
                        fArray = ns.mix(fArray, fArray4, f10, string4.equals("rotation"));
                        if (string3.equals("ALL") && string4.equals("position")) {
                            fArray = (float[])fArray.clone();
                            fArray[1] = fArray[1] + 1.5f * f10 * (1.0f - f10);
                        }
                    }
                }
                if (object != null && ((no)object).bones.containsKey(string3) && ((no)object).bones.get(string3).containsKey(string4)) {
                    boolean bl4;
                    float f11 = f7;
                    if (!bl2 && no5 != null) {
                        f11 *= 1.0f - (bl3 ? 0.95f : 0.75f) * bi.accent(d5);
                    }
                    boolean bl5 = bl4 = bk.song() == GuitarSong.MY_HEART || bk.song() == GuitarSong.NEVER_LEAVE || bk.song() == GuitarSong.BUNNY_BLAST;
                    if (!bl && (string3.equals("Guitar") || no5 == null && bl3 && (!bl4 || string3.equals("LeftArm") || string3.equals("bone18") || string3.equals("bone19")))) {
                        f11 = 0.0f;
                    }
                    fArray = ns.mix(fArray, ((no)object).bones.get(string3).get(string4).at(d), f11, string4.equals("rotation"));
                }
                if (string3.equals("ALL") && string4.equals("position")) {
                    fArray = (float[])fArray.clone();
                    fArray[1] = fArray[1] + (1.1f * f3 * (1.0f - f3) + 0.5f * f4 * (1.0f - f4) + 1.5f * f7 * (1.0f - f7));
                }
                if (!bl2) {
                    fArray = nq2.follow((String)((Object)(((String)string3) + "/" + (string4))), fArray, entry2.getValue().at(0.0), f2, string4.equals("rotation"), f5, f6);
                }
                ns.write(coreGeoBone, string4, fArray);
            }
        }
        if (!bl) {
            ns.applySecondary(geoModel, nq2, f2);
        }
    }

   static float[] current(CoreGeoBone bone, String kind) {
      BoneSnapshot var2 = bone.getInitialSnapshot();

      return switch (kind) {
         case "rotation" -> new float[]{
            (float)(-Math.toDegrees(bone.getRotX() - var2.getRotX())),
            (float)(-Math.toDegrees(bone.getRotY() - var2.getRotY())),
            (float)Math.toDegrees(bone.getRotZ() - var2.getRotZ())
         };
         case "position" -> new float[]{bone.getPosX(), bone.getPosY(), bone.getPosZ()};
         default -> new float[]{bone.getScaleX(), bone.getScaleY(), bone.getScaleZ()};
      };
   }

   static float[] vector(JsonElement value) {
      JsonArray var1 = value.getAsJsonArray();
      return new float[]{var1.get(0).getAsFloat(), var1.get(1).getAsFloat(), var1.get(2).getAsFloat()};
   }
}
