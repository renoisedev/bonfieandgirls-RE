package ru.bonfiemod.obf;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

record cE(DirectTouchPart part, Matrix4f inverse, Vector3f center, Vector3f radii) {
}
