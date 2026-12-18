package ru.bonfiemod.obf;

import java.util.List;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import ru.bonfiemod.obf.mx;

public class my {
   public final String id;
   public final String titleRu;
   public final String titleEn;
   public final String channelRu;
   public final String channelEn;
   public final int subscribers;
   public final int likes;
   public final List<mx> comments;
   public my(String id, String titleRu, String titleEn, String channelRu, String channelEn, int subscribers, int likes, List<mx> comments) { this.id = id; this.titleRu = titleRu; this.titleEn = titleEn; this.channelRu = channelRu; this.channelEn = channelEn; this.subscribers = subscribers; this.likes = likes; this.comments = comments; }
   public String id() { return this.id; }
   public String titleRu() { return this.titleRu; }
   public String titleEn() { return this.titleEn; }
   public String channelRu() { return this.channelRu; }
   public String channelEn() { return this.channelEn; }
   public int subscribers() { return this.subscribers; }
   public int likes() { return this.likes; }
   public List<mx> comments() { return this.comments; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof my)) return false; my o = (my) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(titleRu, o.titleRu) && java.util.Objects.equals(titleEn, o.titleEn) && java.util.Objects.equals(channelRu, o.channelRu) && java.util.Objects.equals(channelEn, o.channelEn) && subscribers == o.subscribers && likes == o.likes && java.util.Objects.equals(comments, o.comments); }
   @Override public int hashCode() { return java.util.Objects.hash(id, titleRu, titleEn, channelRu, channelEn, subscribers, likes, comments); }
   @Override public String toString() { return "my[" + "id=" + id + ", " + "titleRu=" + titleRu + ", " + "titleEn=" + titleEn + ", " + "channelRu=" + channelRu + ", " + "channelEn=" + channelEn + ", " + "subscribers=" + subscribers + ", " + "likes=" + likes + ", " + "comments=" + comments + "]"; }

   public String thumbnail() {
        if (this.id.equals("bonfie")) {
            return "thumb_bonfie_v3.png";
        }
        return ("thumb_" + ((String)this.id) + (this.id.equals("intro") ? "_v1.png" : "_v2.png"));
    }
}
