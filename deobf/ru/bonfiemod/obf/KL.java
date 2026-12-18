package ru.bonfiemod.obf;

import java.util.List;
import java.util.UUID;
import net.minecraft.class_2561;

record KL(int kind, UUID id, class_2561 girl, class_2561 phrase, class_2561 goal, int state, int left, boolean near, List<KV> conditions) {
}
