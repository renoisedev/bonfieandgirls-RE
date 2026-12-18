package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import ru.bonfiemod.ai.AiProvider;

public class gF extends iX {
   private final class_437 parent;

   protected void method_25426() {
      this.beginPanel(AiProvider.values().length + 1, 236);

      for (AiProvider var4 : AiProvider.values()) {
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_provider_row",
               new Object[]{
                  var4.getId(),
                  class_2561.method_43471(
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.ai.provider.">(var4.getId())
                  )
               }
            ),
            iconFor(var4),
            b -> {
               gI.send(this.entityId, (byte)0, var4.getId());
               this.method_25419();
            }
         );
      }

      this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(this.parent));
   }

   public gF(int entityId, class_437 parent) {
      super("bonfie.ui.ai_provider_title", speakerName(entityId), "bonfie.ui.ai_provider_sub", entityId);
      this.parent = parentx;
   }

   private static class_1799 iconFor(AiProvider provider) {
      return switch (provider) {
         case OPENROUTER -> new class_1799(class_1802.field_8449);
         case GEMINI -> new class_1799(class_1802.field_27063);
         case GROQ -> new class_1799(class_1802.field_8183);
         case NVIDIA -> new class_1799(class_1802.field_8687);
         case HUGGINGFACE -> new class_1799(class_1802.field_8529);
         case AION -> new class_1799(class_1802.field_38746);
         case DEEPSEEK -> new class_1799(class_1802.field_8759);
         case OLLAMA -> new class_1799(class_1802.field_8530);
         case CUSTOM_ENDPOINT -> new class_1799(class_1802.field_8251);
      };
   }
}
