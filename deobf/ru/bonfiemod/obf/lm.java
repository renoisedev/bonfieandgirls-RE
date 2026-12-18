package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public record lm(BodyFactory factory, int copy, boolean repaired, int level, int stored) {
}
