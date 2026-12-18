package ru.bonfiemod.obf;

import java.util.List;

public record my(String id, String titleRu, String titleEn, String channelRu, String channelEn, int subscribers, int likes, List<mx> comments) {
   public String thumbnail() {
      return this.id.equals("bonfie") ? "thumb_bonfie_v3.png" : this.id + (this.id.equals("intro") ? "_v1.png" : "_v2.png");
   }
}
