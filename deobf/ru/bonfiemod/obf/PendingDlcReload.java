package ru.bonfiemod.obf;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

record PendingDlcReload(Set<String> dlc, CompletableFuture<Void> reload) {
}
