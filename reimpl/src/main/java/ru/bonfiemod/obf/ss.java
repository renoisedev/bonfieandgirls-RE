package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;

public final class ss {
   public String name;
   public int bytes;
   public String authorUuid;
   public long created;
   public float length;
   public String modVersion;
   public int downloads;
   public boolean loop;
   public int format;
   public long updated;
   public List<String> cast;
   public String author;
   public boolean camera;
   public String id = "";

   public ss() {
      this.name = "";
      this.author = "";
      this.authorUuid = "";
      this.cast = new ArrayList<>();
      this.format = 1;
      this.modVersion = "";
   }
}
