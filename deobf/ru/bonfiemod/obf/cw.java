package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public record cw(BodyFactory factory, int copy, boolean repaired, int level, double stored) {
}
