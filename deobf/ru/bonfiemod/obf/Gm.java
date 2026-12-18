package ru.bonfiemod.obf;

import net.minecraft.class_243;

public record Gm(int playerId, Ge kind, byte phase, byte action, long started, long nonce, String rig, class_243 origin, float yaw, boolean interrupted) {
}
