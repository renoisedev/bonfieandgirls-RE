package ru.bonfiemod.obf;

import ru.bonfiemod.profile.PlayerAction;

public record Fk(PlayerAction action, PlayerAction.Context context, long day) {
}
