package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_2561;

public record iO(
   int entityId, String sceneId, class_2561 memoryCard, String line, List<String> choices, boolean waiting, float mood, float affection, float love, int trust
) {
}
