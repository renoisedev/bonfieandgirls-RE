package ru.bonfiemod.obf;

public record pU(
   boolean active,
   boolean scene,
   pE phase,
   float elapsedSeconds,
   float alpha,
   float progress,
   boolean audioReady,
   boolean audioStarted,
   int headFrames,
   int presentsFrames,
   int creditFrames,
   long readyAt,
   long startedAt
) {
}
