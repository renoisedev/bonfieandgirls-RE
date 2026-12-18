package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class sl {
   public static final List<String> EASINGS = List.of(
      "linear",
      "easeinoutsine",
      "easeinsine",
      "easeoutsine",
      "step",
      "easeinoutquad",
      "easeinoutcubic",
      "easeoutback",
      "easeinback",
      "easeoutbounce",
      "easeoutelastic"
   );
   public static final float MAX_OFFSET = 640.0F;
   public int format = 1;
   public boolean loop;
   public static final long MAX_INFLATED_BYTES = 4194304L;
   public String name = "";
   public static final float MAX_LENGTH = 600.0F;
   public static final int MAX_SHARED = 16;
   public static final int MAX_BONES = 160;
   public static final int MAX_KEYS = 2000;
   private static final Gson GSON_WIRE = new GsonBuilder().disableHtmlEscaping().create();
   public static final float MAX_SCALE = 8.0F;
   public static final int MAX_ACTORS = 6;
   public static final Set<String> CORE_BONES = Set.of(
      "ALL",
      "Body",
      "Head",
      "booba",
      "RightArm",
      "bone4",
      "bone5",
      "LeftArm",
      "bone18",
      "bone19",
      "RightLeg",
      "r_lowerleg3",
      "bone3",
      "LeftLeg",
      "r_lowerleg2",
      "bone2",
      "Body_tail"
   );
   public static final float MAX_CAMERA_OFFSET = 48.0F;
   public static final float MAX_ANGLE = 1080.0F;
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public sg camera;
   public static final float MIN_LENGTH = 0.1F;
   public static final int FORMAT = 1;
   public List<se> actors;
   public String author;
   public static final int MAX_WIRE_BYTES = 262144;
   public String origin;
   public static final String DEFAULT_EASE = "easeinoutsine";
   public float length = 2.0F;
   public Map<String, String> shared;

   public byte[] toWire() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try (OutputStreamWriter var2 = new OutputStreamWriter(new GZIPOutputStream(var1), StandardCharsets.UTF_8)) {
         GSON_WIRE.toJson(this, var2);
      } catch (IOException var7) {
         throw new IllegalStateException(var7);
      }

      return var1.toByteArray();
   }

   public sl sanitize() {
      if (this.name == null) {
         this.name = "";
      }

      this.name = this.name.strip();
      if (this.name.length() > 64) {
         this.name = this.name.substring(0, 64);
      }

      if (!Float.isFinite(this.length)) {
         this.length = 2.0F;
      }

      this.length = clamp(this.length, 0.1F, 600.0F);
      if (this.actors == null) {
         this.actors = new ArrayList<>();
      }

      this.actors.removeIf(a -> a == null);

      while (this.actors.size() > 6) {
         this.actors.remove(this.actors.size() - 1);
      }

      int var1 = 0;
      Iterator var2 = this.actors.iterator();

      while (var2.hasNext()) {
         se var3 = (se)var2.next();
         if (!"player".equals(var3.kind)) {
            var3.kind = "girl";
         }

         if (var3.isPlayer()) {
            if (++var1 > 1) {
               var2.remove();
               continue;
            }
         }

         var3.type = safeId(var3.type);
         var3.rig = safeId(var3.rig);
         if (var3.offset == null || var3.offset.length != 3) {
            var3.offset = new double[]{0.0, 0.0, 0.0};
         }

         for (int var4 = 0; var4 < 3; var4++) {
            if (!Double.isFinite(var3.offset[var4])) {
               var3.offset[var4] = 0.0;
            }

            var3.offset[var4] = Math.max(-32.0, Math.min(32.0, var3.offset[var4]));
         }

         if (!Float.isFinite(var3.yaw)) {
            var3.yaw = 0.0F;
         }

         var3.yaw = wrapDegrees(var3.yaw);
         if (var3.bones == null) {
            var3.bones = new LinkedHashMap<>();
         }

         LinkedHashMap var13 = new LinkedHashMap();

         for (Entry var6 : var3.bones.entrySet()) {
            if (var13.size() >= 160) {
               break;
            }

            String var7 = (String)var6.getKey();
            sf var8 = (sf)var6.getValue();
            if (var7 != null && var8 != null && var7.matches("[A-Za-z0-9_.\\-]{1,48}")) {
               var8.rotation = this.sanitizeKeys(var8.rotation, 1080.0F, -1080.0F);
               var8.position = this.sanitizeKeys(var8.position, 640.0F, -640.0F);
               var8.scale = this.sanitizeKeys(var8.scale, 8.0F, 0.0F);
               if (!var8.isEmpty()) {
                  var13.put(var7, var8);
               }
            }
         }

         var3.bones = var13;
         if (var3.face == null) {
            var3.face = new ArrayList<>();
         }

         var3.face.removeIf(k -> k == null || !Float.isFinite(k.t));

         while (var3.face.size() > 2000) {
            var3.face.remove(var3.face.size() - 1);
         }

         for (si var17 : var3.face) {
            var17.t = clamp(var17.t, 0.0F, this.length);
            var17.blush = Math.max(0, Math.min(100, var17.blush));
            if (var17.emotion == null || !var17.emotion.matches("[A-Z_]{1,24}")) {
               var17.emotion = "NEUTRAL";
            }
         }

         var3.face.sort(Comparator.comparingDouble(k -> k.t));
      }

      if (this.actors.isEmpty()) {
         throw new JsonParseException("в сцене нет ни одного участника");
      } else {
         if (this.camera != null) {
            this.camera.position = this.sanitizeKeys(this.camera.position, 48.0F, -48.0F);
            this.camera.rotation = this.sanitizeKeys(this.camera.rotation, 1080.0F, -1080.0F);

            for (sj var11 : this.camera.rotation) {
               var11.v[0] = clamp(var11.v[0], -90.0F, 90.0F);
               var11.v[2] = 0.0F;
            }

            if (this.camera.isEmpty()) {
               this.camera = null;
            }
         }

         this.author = this.author == null ? "" : this.author.strip();
         if (this.author.length() > 32) {
            this.author = this.author.substring(0, 32);
         }

         this.origin = safeLibraryId(this.origin);
         if (this.shared != null) {
            LinkedHashMap var10 = new LinkedHashMap();

            for (Entry var14 : this.shared.entrySet()) {
               if (var10.size() >= 16) {
                  break;
               }

               String var16 = (String)var14.getKey();
               String var18 = safeLibraryId((String)var14.getValue());
               if (var16 != null && !var16.isBlank() && var16.length() <= 128 && !var18.isEmpty()) {
                  var10.put(var16, var18);
               }
            }

            this.shared = var10.isEmpty() ? null : var10;
         }

         return this;
      }
   }

   public sl() {
      this.loop = false;
      this.actors = new ArrayList<>();
      this.author = "";
      this.origin = "";
   }

   public static String safeLibraryId(String s) {
      if (s == null) {
         return "";
      } else {
         s = s.strip();
         return s.matches("[a-z0-9]{1,16}") ? s : "";
      }
   }

   static float clamp(float v, float lo, float hi) {
      return v < lo ? lo : (v > hi ? hi : v);
   }

   public sl deepCopy() {
      return (sl)GSON_WIRE.fromJson(GSON_WIRE.toJson(this), sl.class);
   }

   public static sl fromJson(Reader reader) {
      sl var1 = (sl)GSON.fromJson(reader, sl.class);
      if (var1 == null) {
         throw new JsonParseException("пустой файл");
      } else {
         return var1.sanitize();
      }
   }

   public static String normalizeEase(String ease) {
      if (ease == null) {
         return "easeinoutsine";
      } else {
         String var1 = ease.toLowerCase(Locale.ROOT);
         return EASINGS.contains(var1) ? var1 : "easeinoutsine";
      }
   }

   public static float wrapDegrees(float deg) {
      float var1 = deg % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public sl forSharing() {
      sl var1 = this.deepCopy();
      var1.shared = null;
      return var1;
   }

   private List<sj> sanitizeKeys(List<sj> keys, float max, float min) {
      ArrayList var4 = new ArrayList();
      if (keys == null) {
         return var4;
      } else {
         for (sj var6 : keys) {
            if (var4.size() >= 2000) {
               break;
            }

            if (var6 != null && var6.v != null && var6.v.length == 3 && Float.isFinite(var6.t)) {
               boolean var7 = true;

               for (int var8 = 0; var8 < 3; var8++) {
                  if (!Float.isFinite(var6.v[var8])) {
                     var7 = false;
                  } else {
                     var6.v[var8] = clamp(var6.v[var8], min, max);
                  }
               }

               if (var7) {
                  var6.t = clamp(var6.t, 0.0F, this.length);
                  var6.ease = normalizeEase(var6.ease);
                  var4.add(var6);
               }
            }
         }

         var4.sort(Comparator.comparingDouble(k -> k.t));

         for (int var9 = var4.size() - 1; var9 > 0; var9--) {
            if (Math.abs(((sj)var4.get(var9)).t - ((sj)var4.get(var9 - 1)).t) < 1.0E-4F) {
               var4.remove(var9 - 1);
            }
         }

         return var4;
      }
   }

   public static sl fromWire(byte[] data) throws IOException {
      if (data.length > 262144) {
         throw new IOException("слишком большая анимация");
      } else {
         try {
            sl var2;
            try (InputStreamReader var1 = new InputStreamReader(new sk(new GZIPInputStream(new ByteArrayInputStream(data)), 4194304L), StandardCharsets.UTF_8)) {
               var2 = fromJson(var1);
            }

            return var2;
         } catch (IllegalStateException | JsonParseException var6) {
            throw new IOException(var6.getMessage(), var6);
         }
      }
   }

   public static sl fromJson(String json) {
      return fromJson(new StringReader(json));
   }

   private static String safeId(String s) {
      if (s == null) {
         return "";
      } else {
         s = s.strip().toLowerCase(Locale.ROOT);
         return s.matches("[a-z0-9_.:/\\-]{0,64}") ? s : "";
      }
   }

   public boolean hasCamera() {
      return this.camera != null && !this.camera.isEmpty();
   }

   public String toJson() {
      return GSON.toJson(this);
   }

   public int keyCount() {
      int var1 = 0;

      for (se var3 : this.actors) {
         for (sf var5 : var3.bones.values()) {
            var1 += var5.rotation.size() + var5.position.size() + var5.scale.size();
         }

         var1 += var3.face.size();
      }

      if (this.camera != null) {
         var1 += this.camera.position.size() + this.camera.rotation.size();
      }

      return var1;
   }
}
