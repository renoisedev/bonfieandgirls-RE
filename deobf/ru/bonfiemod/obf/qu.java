package ru.bonfiemod.obf;

import java.util.List;
import java.util.Map;
import software.bernie.geckolib.cache.object.GeoBone;

record qu(Map<GeoBone, qv> bones, List<qv> features) {
}
