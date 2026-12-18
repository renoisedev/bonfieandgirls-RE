package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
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

public final class ns implements SimpleSynchronousResourceReloadListener {
   private static final Set<String> RHYTHM = Set.of("ALL", "LeftLeg", "RightLeg", "r_lowerleg2", "r_lowerleg3");
   private static final Map<Bk, nq> hands = new WeakHashMap<>();
   private static final String[] LANES = new String[]{"left", "down", "up", "right"};
   private static final Set<String> PLAYER_PLAYING = Set.of("Left Arm", "Right Arm", "Guitar2");
   private static final Set<String> PLAYING = Set.of("RightArm", "bone4", "bone5", "LeftArm", "bone18", "bone19", "Guitar");
   private static final Set<String> GIRL = Set.of(
      "ALL", "Body", "Head", "RightArm", "bone4", "bone5", "LeftArm", "bone18", "bone19", "LeftLeg", "RightLeg", "r_lowerleg2", "r_lowerleg3", "Guitar"
   );
   private static volatile Map<String, np> dynamics = Map.of();
   private static volatile Map<String, no> clips = Map.of();
   private static final Set<String> PLAYER = Set.of("Body2", "Head2", "Left Arm", "Right Arm", "Left Leg", "Right Leg", "Guitar2");

   private static void secondary(GeoModel<Bk> model, String name, float angle, boolean pitch) {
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

   private static JsonObject read(class_3300 resources, String path) {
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
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Не удалось загрузить ритм Бонфи: ">(path), var7
         );
      }
   }

   public static void register() {
      ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new ns());
   }

   public void method_14491(class_3300 resources) {
      HashMap var2 = new HashMap();
      JsonObject var3 = read(resources, "animations/bonfie_fnf.animation.json").getAsJsonObject("animations");
      read(resources, "animations/guitar_stage_v5.animation.json")
         .getAsJsonObject("animations")
         .entrySet()
         .forEach(entry -> var3.add((String)entry.getKey(), (JsonElement)entry.getValue()));

      for (Entry var5 : var3.entrySet()) {
         if (((String)var5.getKey()).startsWith("animation.guitar.")) {
            JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
            HashMap var7 = new HashMap();

            for (Entry var9 : var6.getAsJsonObject("bones").entrySet()) {
               if (GIRL.contains(var9.getKey()) || PLAYER.contains(var9.getKey())) {
                  HashMap var10 = new HashMap();

                  for (Entry var12 : ((JsonElement)var9.getValue()).getAsJsonObject().entrySet()) {
                     if (Set.of("rotation", "position", "scale").contains(var12.getKey())) {
                        TreeMap var13 = new TreeMap();
                        JsonObject var14 = ((JsonElement)var12.getValue()).getAsJsonObject();
                        if (var14.has("vector")) {
                           var13.put(0.0, vector(var14.get("vector")));
                        } else {
                           for (Entry var16 : var14.entrySet()) {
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

   private static float smooth(float value) {
      value = Math.max(0.0F, Math.min(1.0F, value));
      return value * value * (3.0F - 2.0F * value);
   }

   private static float[] mix(float[] a, float[] b, float amount, boolean rotation) {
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

   private static void write(CoreGeoBone bone, String kind, float[] value) {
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

   private static void applySecondary(GeoModel<Bk> model, nq motion, float seconds) {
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

   public static void apply(GeoModel<Bk> model, Bk scene, float partialTick) {
      if (scene.song().rebuiltChoreography() || ni.ownsScene(scene)) {
         String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.guitar.">(scene.song().animationPrefix());
         no var4 = clips.get(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","idle">(var3));
         no var5 = clips.get(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","calm">(var3));
         no var6 = clips.get(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","feel">(var3));
         if (var4 == null) {
            var4 = clips.get("animation.guitar.idle");
         }

         if (var5 == null) {
            var5 = var4;
         }

         if (var6 == null) {
            var6 = var4;
         }

         if (var4 != null) {
            double var7 = System.nanoTime() / 1000000.0;
            nq var9 = hands.get(scene);
            if (var9 == null || var9.revision != var4) {
               var9 = new nq(var4, var7);
               hands.put(scene, var9);
            }

            float var10 = (float)Math.max(0.0, Math.min(0.1, (var7 - var9.clock) / 1000.0));
            var9.clock = var7;
            double var11 = ni.visualSongTimeMs(scene, partialTick);
            boolean var13 = scene.isPlayerPart() || scene.isGuitarPart();
            Bg var14 = scene.song().notes();
            double var15 = var4.length * 1000.0 / var14.beatMs;
            double var17 = var14.beatAt(var11) - var14.beatAt(var14.startMs);
            double var19 = (var17 % var15 + var15) % var15 / var15 * var4.length;
            float var21 = scene.song().rebuiltChoreography() ? smooth(drive(scene, var11)) : 1.0F;
            float var22 = scene.song() == GuitarSong.NEVER_LEAVE ? Br.closedEyes((int)var11) : 0.0F;
            float var23 = scene.song() == GuitarSong.NEVER_LEAVE ? 15.0F : 17.0F;
            float var24 = scene.song() == GuitarSong.NEVER_LEAVE ? 440.0F : 480.0F;
            Bi var25 = var13 ? ni.playerPerformance(scene, var11) : Bj.note(scene.song(), var11);
            if (var13 && !ni.ownsScene(scene) && scene.noteLane() >= 0) {
               double var26 = scene.girlNoteTimeMs(partialTick);
               if (var26 >= 0.0 && var26 < 550.0) {
                  int var28 = (int)(var11 - var26);
                  var25 = new Bi(-1, scene.noteLane(), 1 << scene.noteLane(), var28, var28);
               }
            }

            String var56 = var13 ? "player_" : "girl_";
            String var27 = var25 == null ? null : var3 + var56 + LANES[var25.lane()];
            no var57 = var27 == null ? null : clips.get(var27);
            double var29 = var25 == null ? -1.0 : var25.clipTime(var11);
            if (var29 < 0.0 || var57 == null || var29 >= var57.length) {
               var57 = null;
            }

            if (var57 != null && var9.noteTick != var25.index()) {
               var9.noteTick = var25.index();
               var9.noteStart.clear();

               for (Entry var32 : var9.channels.entrySet()) {
                  var9.noteStart.put((String)var32.getKey(), (float[])((float[])var32.getValue()).clone());
               }
            }

            Bh var58 = Bj.combo(scene.song(), var11);
            no var59 = var58 == null
               ? null
               : clips.get(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.guitar.">(
                     var13 ? scene.song().playerComboTriggerName(var58.kind()) : scene.song().comboTriggerName(var58.kind())
                  )
               );
            double var33 = var58 == null ? 0.0 : var58.elapsedMs() / 1000.0;
            if (var58 != null && var14.hasBeatMap()) {
               var33 = (var14.beatAt(var11) - var14.beatAt(var58.startMs())) * var14.beatMs / 1000.0;
            }

            float var35 = var59 == null ? 0.0F : Math.min(smooth((float)(var33 / 0.22)), smooth((float)((var59.length - var33) / 0.25)));

            for (Entry var37 : var4.bones.entrySet()) {
               String var38 = (String)var37.getKey();
               if (var13 == PLAYER.contains(var38)) {
                  CoreGeoBone var39 = model.getAnimationProcessor().getBone(var38);
                  if (var39 != null) {
                     boolean var40 = RHYTHM.contains(var38) || var38.equals("Left Leg") || var38.equals("Right Leg");
                     boolean var41 = var13 ? PLAYER_PLAYING.contains(var38) : PLAYING.contains(var38);

                     for (Entry var43 : ((Map)var37.getValue()).entrySet()) {
                        String var44 = (String)var43.getKey();
                        nn var45 = var5.bones.getOrDefault(var38, (Map<String, nn>)var37.getValue()).getOrDefault(var44, (nn)var43.getValue());
                        nn var46 = var6.bones.getOrDefault(var38, (Map<String, nn>)var37.getValue()).getOrDefault(var44, (nn)var43.getValue());
                        float[] var47 = mix(var45.at(var19), ((nn)var43.getValue()).at(var19), var21, var44.equals("rotation"));
                        var47 = mix(var47, var46.at(var19), var22, var44.equals("rotation"));
                        if (var41) {
                           var47 = ((nn)var43.getValue()).at(0.0);
                        }

                        if (var57 != null && var57.bones.containsKey(var38) && var57.bones.get(var38).containsKey(var44)) {
                           nn var48 = var57.bones.get(var38).get(var44);
                           float[] var49 = var48.at(0.0);
                           float[] var50 = var48.at(var29);
                           if (!var40 && Integer.bitCount(var25.laneMask()) > 1) {
                              var50 = (float[])var50.clone();
                              int var51 = 1;

                              for (int var52 = 0; var52 < 4; var52++) {
                                 if (var52 != var25.lane() && (var25.laneMask() & 1 << var52) != 0) {
                                    no var53 = clips.get(var3 + var56 + LANES[var52]);
                                    if (var53 != null && var53.bones.containsKey(var38) && var53.bones.get(var38).containsKey(var44)) {
                                       float[] var10001 = var53.bones.get(var38).get(var44).at(var29);
                                       var51++;
                                       var50 = mix(var50, var10001, 1.0F / var51, var44.equals("rotation"));
                                    }
                                 }
                              }
                           }

                           float[] var63 = mix(var49, var50, 0.45F + 0.55F * var21, var44.equals("rotation"));
                           if (var40) {
                              float var65 = smooth((float)(var29 / 0.1));
                              var47 = mix(var47, var63, var65, var44.equals("rotation"));
                              if (var38.equals("ALL") && var44.equals("position")) {
                                 var47 = (float[])var47.clone();
                                 var47[1] += 1.5F * var65 * (1.0F - var65);
                              }
                           } else {
                              float[] var64 = var9.noteStart.getOrDefault(var38 + var44, var49);
                              float var66 = 1.0F - smooth((float)(var29 / 0.25));

                              for (int var54 = 0; var54 < 3; var54++) {
                                 float var55 = var64[var54] - var49[var54];
                                 if (var44.equals("rotation")) {
                                    var55 = (float)Math.IEEEremainder(var55, 360.0);
                                 }

                                 var63[var54] += var55 * var66;
                              }

                              var47 = var63;
                           }
                        }

                        if (var59 != null && var59.bones.containsKey(var38) && var59.bones.get(var38).containsKey(var44)) {
                           float var61 = var35;
                           if (!var40 && var57 != null) {
                              var61 = var35 * (1.0F - (var41 ? 0.95F : 0.75F) * var25.accent(var11));
                           }

                           boolean var62 = scene.song() == GuitarSong.MY_HEART
                              || scene.song() == GuitarSong.NEVER_LEAVE
                              || scene.song() == GuitarSong.BUNNY_BLAST;
                           if (!var13
                              && (
                                 var38.equals("Guitar")
                                    || var57 == null && var41 && (!var62 || var38.equals("LeftArm") || var38.equals("bone18") || var38.equals("bone19"))
                              )) {
                              var61 = 0.0F;
                           }

                           var47 = mix(var47, var59.bones.get(var38).get(var44).at(var33), var61, var44.equals("rotation"));
                        }

                        if (var38.equals("ALL") && var44.equals("position")) {
                           var47 = (float[])var47.clone();
                           var47[1] += 1.1F * var21 * (1.0F - var21) + 0.5F * var22 * (1.0F - var22) + 1.5F * var35 * (1.0F - var35);
                        }

                        if (!var40) {
                           var47 = var9.follow(var38 + var44, var47, ((nn)var43.getValue()).at(0.0), var10, var44.equals("rotation"), var23, var24);
                        }

                        write(var39, var44, var47);
                     }
                  }
               }
            }

            if (!var13) {
               applySecondary(model, var9, var10);
            }
         }
      }
   }

   private static float[] current(CoreGeoBone bone, String kind) {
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

   private static float[] vector(JsonElement value) {
      JsonArray var1 = value.getAsJsonArray();
      return new float[]{var1.get(0).getAsFloat(), var1.get(1).getAsFloat(), var1.get(2).getAsFloat()};
   }
}
