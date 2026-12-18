package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class se {
   public double[] offset;
   public String type;
   public boolean clean;
   public String kind = "girl";
   public String rig;
   public List<si> face;
   public float yaw;
   public Map<String, sf> bones;

   public boolean isPlayer() {
      return "player".equals(this.kind);
   }

   public sf track(String bone, boolean create) {
      sf var3 = this.bones.get(bone);
      if (var3 == null && create) {
         var3 = new sf();
         this.bones.put(bone, var3);
      }

      return var3;
   }

   public se() {
      this.type = "";
      this.rig = "";
      this.offset = new double[]{0.0, 0.0, 0.0};
      this.yaw = 0.0F;
      this.clean = true;
      this.bones = new LinkedHashMap<>();
      this.face = new ArrayList<>();
   }
}
