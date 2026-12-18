package ru.bonfiemod.obf;

import java.util.List;
import ru.bonfiemod.minigame.GameDifficulty;

record ol(int seed, GameDifficulty level, List<Fg> beats) {
}
