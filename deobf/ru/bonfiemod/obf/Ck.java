package ru.bonfiemod.obf;

import java.util.UUID;

record Ck(UUID uuid, String name, int distance, byte mode, boolean frozen, boolean here, boolean loaded) {
}
