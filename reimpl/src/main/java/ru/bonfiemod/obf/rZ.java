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
import java.io.Reader;
import ru.bonfiemod.obf.DlcManager;
import ru.bonfiemod.obf.Ed;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.sE;
import ru.bonfiemod.obf.sa;
import ru.bonfiemod.obf.sb;
import ru.bonfiemod.obf.sc;
import ru.bonfiemod.obf.zV;

public final class rZ {
   static Map<String, List<String>> categories = new HashMap<>();
   static final String[] DIALOGUE_FILES = new String[]{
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
   static Map<String, sc> nodesById = new HashMap<>();
   static final Gson GSON = new GsonBuilder().create();
   static final Random RANDOM = new Random();
   static final Map<GirlEntity, Map<String, String>> LAST_START = new WeakHashMap<>();

   rZ() {
   }

   public static sc getRandomStartNode(String category, GirlEntity speaker) {
      if (!hasPersonalDialogue(speaker)) {
         return getRandomStartNode(category);
      } else if (category != null
         && category.startsWith((speaker.girlAssetId()) + "_")) {
         List<java.lang.String> var2 = categories.get(category);
         if (var2 != null && !var2.isEmpty()) {
            Map<java.lang.String, java.lang.String> var3 = LAST_START.computeIfAbsent(speaker, key -> new HashMap<>());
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
            if (!var6.startsWith((speaker.girlAssetId()) + "_")) {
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
            String var5 = (bonfie.girlAssetId()) + "_";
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
      List<java.lang.String> var1 = categories.get(category);
      if (var1 != null && !var1.isEmpty()) {
         String var2 = (String)var1.get(RANDOM.nextInt(var1.size()));
         return nodesById.get(var2);
      } else {
         return null;
      }
   }

   static boolean hasPersonalDialogue(GirlEntity speaker) {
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

   static InputStream openDialogue(String path) {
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
        nodesById = new HashMap<String, sc>();
        categories = new HashMap<String, List<String>>();
        LAST_START.clear();
        for (String string : DIALOGUE_FILES) {
            try (InputStream inputStream = rZ.openDialogue(string);){
                if (inputStream == null) {
                    System.err.println((String)((Object)("[Bonfie] Файл диалогов не найден: " + ((String)string))));
                    continue;
                }
                sa sa2 = (sa)GSON.fromJson((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8), sa.class);
                if (sa2.nodes != null) {
                    for (sc sc2 : sa2.nodes) {
                        nodesById.put(sc2.id, sc2);
                    }
                }
                if (sa2.categories == null) continue;
                sa2.categories.forEach((string2, list) -> categories.computeIfAbsent((String)string2, k2 -> new ArrayList()).addAll(list));
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Ошибка загрузки диалогов " + ((String)string) + ": " + (exception.getMessage()))));
            }
        }
        System.out.println((String)((Object)("[Bonfie] Загружено диалоговых узлов: " + ((int)nodesById.size()) + ", категорий: " + ((int)categories.size()))));
    }
}
