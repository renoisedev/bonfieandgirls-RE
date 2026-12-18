package ru.bonfiemod.obf;

import java.lang.ref.WeakReference;

record ow(byte[] digest, WeakReference<Object> baked) {
}
