package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_5321;

record HU(UUID player, UUID girl, class_5321<class_1937> world, class_1923 chunk, boolean summon, int[] ticks) {
}
