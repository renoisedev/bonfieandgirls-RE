package ru.bonfiemod.obf;

import java.io.ByteArrayOutputStream;
import javax.sound.sampled.TargetDataLine;

final class rm {
   volatile boolean live;
   volatile rl listener;
   volatile boolean full;
   final ByteArrayOutputStream buffer = new ByteArrayOutputStream(65536);
   volatile boolean active = true;
   final TargetDataLine line;

   rm(TargetDataLine line) {
      this.line = linex;
   }
}
