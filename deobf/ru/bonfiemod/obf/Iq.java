package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class Iq {
   public long weatherUntil;
   public long forcedUntil;
   public Io girlOrigin;
   public final List<Ip> regrowth;
   public UUID girlUuid;
   public Iz weather;
   public long seed;
   public final String girl;
   public int generation;
   public final Map<Long, Long> chests;
   public int girlMode;
   public UUID owner;
   public final Ik settings = new Ik();

   Iq(String girl) {
      this.weather = Iz.CLEAR;
      this.girlMode = -1;
      this.regrowth = new ArrayList<>();
      this.chests = new HashMap<>();
      this.girl = girlx;
   }
}
