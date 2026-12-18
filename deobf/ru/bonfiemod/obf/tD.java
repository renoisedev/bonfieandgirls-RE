package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_5321;

public record tD(UUID uuid, UUID owner, String nameKey, class_5321<class_1937> world, class_2338 pos, byte mode, boolean frozen) {
}
