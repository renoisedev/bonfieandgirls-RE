package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.uu;

public final class uv {
   public static final int DEPTH = 5;
   final List<uu> recent = new ArrayList<>();
   static final int FORGET_TICKS = 12000;
   final GirlEntity girl;

   public void note(String token) {
      this.forget();
      this.recent.removeIf(v -> v.token().equals(token));
      this.recent.add(new uu(token, this.girl.field_6012));

      while (this.recent.size() > 5) {
         this.recent.remove(0);
      }
   }

   public static String token(String kind, class_2338 pos) {
      return kind + "@" + pos.method_10063();
   }

   public boolean isFresh(String token) {
      this.forget();

      for (uu var3 : this.recent) {
         if (var3.token().equals(token)) {
            return false;
         }
      }

      return true;
   }

   void forget() {
      this.recent.removeIf(v -> this.girl.field_6012 - v.at() > 12000);
   }

   public uv(GirlEntity girl) {
      this.girl = girl;
   }

   public static String token(String kind, class_1297 entity) {
      return kind + "@" + entity.method_5845();
   }
}
