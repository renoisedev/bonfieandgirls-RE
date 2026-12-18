package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public final class rZ {
   private static Map<String, List<String>> categories = new HashMap<>();
   private static final String[] DIALOGUE_FILES = new String[]{
      "assets/bonfie/dialogue/dialogue_ru.json",
      "assets/bonfie/dialogue/dialogue_chiku_ru.json",
      "assets/bonfie/dialogue/dialogue_fexa_ru.json",
      "assets/bonfie/dialogue/dialogue_frenni_ru.json",
      "assets/bonfie/dialogue/dialogue_marie_ru.json",
      "assets/bonfie/dialogue/dialogue_elora_ru.json",
      "assets/bonfie/dialogue/dialogue_lucia_ru.json",
      "assets/bonfie/dialogue/dialogue_rubie_ru.json",
      "assets/bonfie/dialogue/dialogue_goldie_ru.json",
      "assets/bonfie/dialogue/dialogue_malo_ru.json",
      "assets/bonfie/dialogue/dialogue_renamon_ru.json",
      "assets/bonfie/dialogue/dialogue_roxy_ru.json",
      "assets/bonfie/dialogue/dialogue_miko_ru.json",
      "assets/bonfie/dialogue/dialogue_nile_ru.json",
      "assets/bonfie/dialogue/dialogue_sammy_ru.json",
      "assets/bonfie/dialogue/dialogue_poppi_ru.json",
      "assets/bonfie/dialogue/dialogue_celestia_ru.json",
      "assets/bonfie/dialogue/dialogue_nyx_ru.json",
      "assets/bonfie/dialogue/dialogue_skelliga_ru.json",
      "assets/bonfie/dialogue/dialogue_kaboom_ru.json",
      "assets/bonfie/dialogue/dialogue_ballora_ru.json",
      "assets/bonfie/dialogue/dialogue_ffreddy_ru.json",
      "assets/bonfie/dialogue/dialogue_ffoxy_ru.json",
      "assets/bonfie/dialogue/dialogue_lolbit_ru.json",
      "assets/bonfie/dialogue/dialogue_tangle_ru.json",
      "assets/bonfie/dialogue/dialogue_ankha_ru.json",
      "assets/bonfie/dialogue/dialogue_vilma_ru.json",
      "assets/bonfie/dialogue/dialogue_eliza_ru.json",
      "assets/bonfie/dialogue/dialogue_enni_ru.json",
      "assets/bonfie/dialogue/dialogue_fluttershy_ru.json",
      "assets/bonfie/dialogue/dialogue_rorre_ru.json",
      "assets/bonfie/dialogue/dialogue_tsira_ru.json",
      "assets/bonfie/dialogue/dialogue_ari_ru.json",
      "assets/bonfie/dialogue/dialogue_siera_ru.json",
      "assets/bonfie/dialogue/dialogue_makima_ru.json",
      "assets/bonfie/dialogue/dialogue_femmi_ru.json",
      "assets/bonfie/dialogue/dialogue_bonfie_extra_ru.json"
   };
   private static Map<String, sc> nodesById = new HashMap<>();
   private static final Gson GSON = new GsonBuilder().create();
   private static final Random RANDOM = new Random();
   private static final Map<GirlEntity, Map<String, String>> LAST_START = new WeakHashMap<>();

   private rZ() {
   }

   public static sc getRandomStartNode(String category, GirlEntity speaker) {
      if (!hasPersonalDialogue(speaker)) {
         return getRandomStartNode(category);
      } else if (category != null
         && category.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(speaker.girlAssetId()))) {
         List var2 = categories.get(category);
         if (var2 != null && !var2.isEmpty()) {
            Map var3 = LAST_START.computeIfAbsent(speaker, key -> new HashMap<>());
            int var4 = var2.indexOf(var3.get(category));
            int var5;
            if (var4 >= 0 && var2.size() > 1) {
               var5 = RANDOM.nextInt(var2.size() - 1);
               if (var5 >= var4) {
                  var5++;
               }
            } else {
               var5 = RANDOM.nextInt(var2.size());
            }

            String var6 = (String)var2.get(var5);
            if (!var6.startsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(speaker.girlAssetId()))) {
               return null;
            } else {
               var3.put(category, var6);
               return nodesById.get(var6);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static sc applyOptionAndGetNext(GirlEntity bonfie, String currentNodeId, int optionIndex) {
      sc var3 = nodesById.get(currentNodeId);
      if (var3 != null && var3.options != null && optionIndex >= 0 && optionIndex < var3.options.size()) {
         sb var4 = var3.options.get(optionIndex);
         if (hasPersonalDialogue(bonfie)) {
            String var5 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_">(bonfie.girlAssetId());
            if (!currentNodeId.startsWith(var5) || var4.next != null && !var4.next.startsWith(var5)) {
               return null;
            }
         }

         if (var4.affection != 0.0F) {
            float var8 = bonfie.getRelationship().routineAffection("talk", var4.affection, 12000);
            Ed.onAffectionateInteraction(bonfie, var8, var4.mood);
         } else if (var4.mood != 0.0F) {
            Ed.onPositiveInteraction(bonfie, var4.mood);
         }

         int var9 = zV.forMoodDelta(var4.mood);
         if (var9 > 0) {
            bonfie.triggerPupilLine(var9, 70);
         }

         if (var4.action != null) {
            bonfie.requestAction(var4.action);
         }

         if (var4.task != null) {
            String var6 = var4.task;
            switch (var6) {
               case "hunt":
                  bonfie.setMode(BonfieMode.GATHER);
                  bonfie.setGatherTask(BonfieGatherTask.HUNT);
                  bonfie.clearWorkState();
                  bonfie.speakToOwner("bonfie.dialogue_manager.1", 0);
                  break;
               case "chop":
                  bonfie.setMode(BonfieMode.GATHER);
                  bonfie.setGatherTask(BonfieGatherTask.CHOP);
                  bonfie.clearWorkState();
                  bonfie.speakToOwner("bonfie.dialogue_manager.2", 0);
            }
         }

         return var4.next != null ? nodesById.get(var4.next) : null;
      } else {
         return null;
      }
   }

   public static sc getRandomStartNode(String category) {
      List var1 = categories.get(category);
      if (var1 != null && !var1.isEmpty()) {
         String var2 = (String)var1.get(RANDOM.nextInt(var1.size()));
         return nodesById.get(var2);
      } else {
         return null;
      }
   }

   private static boolean hasPersonalDialogue(GirlEntity speaker) {
      return speaker != null
         && (
            "ari".equals(speaker.girlAssetId())
               || "siera".equals(speaker.girlAssetId())
               || "femmi".equals(speaker.girlAssetId())
               || "makima".equals(speaker.girlAssetId())
               || "nyx".equals(speaker.girlAssetId())
               || "skelliga".equals(speaker.girlAssetId())
               || "kaboom".equals(speaker.girlAssetId())
         );
   }

   private static InputStream openDialogue(String path) {
      InputStream var1 = rZ.class.getClassLoader().getResourceAsStream(path);
      if (var1 != null) {
         return var1;
      } else {
         for (sE var3 : DlcManager.enabledPacks()) {
            String var4 = var3.readText(path);
            if (var4 != null) {
               return new ByteArrayInputStream(var4.getBytes(StandardCharsets.UTF_8));
            }
         }

         return null;
      }
   }

   public static sc getNode(String id) {
      return nodesById.get(id);
   }

   public static void load() {
      nodesById = new HashMap<>();
      categories = new HashMap<>();
      LAST_START.clear();

      for (String var3 : DIALOGUE_FILES) {
         try (InputStream var4 = openDialogue(var3)) {
            if (var4 != null) {
               sa var5 = (sa)GSON.fromJson(new InputStreamReader(var4, StandardCharsets.UTF_8), sa.class);
               if (var5.nodes != null) {
                  for (sc var7 : var5.nodes) {
                     nodesById.put(var7.id, var7);
                  }
               }

               if (var5.categories != null) {
                  var5.categories.forEach((cat, ids) -> categories.computeIfAbsent(cat, k -> new ArrayList<>()).addAll(ids));
               }
            } else {
               System.err
                  .println(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","[Bonfie] Файл диалогов не найден: ">(var3));
            }
         } catch (Exception var10) {
            System.err.println(var3 + var10.getMessage());
         }
      }

      System.out.println("" + nodesById.size() + categories.size());
   }
}
