package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5250;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_2561.class_2562;

public final class La {
   public UUID girl;
   public int state;
   public int rideTicks;
   public boolean remoteDone;
   public String assetId;
   public class_2338 home;
   public int secondsLeft;
   public String wishId;
   public UUID owner;
   public String homeWorld;
   public String nameJson;

   class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      var1.method_25927("Girl", this.girl);
      var1.method_25927("Owner", this.owner);
      var1.method_10582("Asset", this.assetId);
      var1.method_10582("Name", this.nameJson == null ? "" : this.nameJson);
      var1.method_10582("Wish", this.wishId);
      var1.method_10569("State", this.state);
      var1.method_10569("Left", this.secondsLeft);
      if (this.home != null) {
         var1.method_10544("Home", this.home.method_10063());
      }

      if (this.homeWorld != null) {
         var1.method_10582("HomeWorld", this.homeWorld);
      }

      var1.method_10569("Ride", this.rideTicks);
      var1.method_10556("RemoteDone", this.remoteDone);
      return var1;
   }

   static La fromNbt(class_2487 n) {
      La var1 = new La();
      var1.girl = n.method_25926("Girl");
      var1.owner = n.method_25926("Owner");
      var1.assetId = n.method_10558("Asset");
      var1.nameJson = n.method_10558("Name");
      var1.wishId = n.method_10558("Wish");
      var1.state = n.method_10550("State");
      var1.secondsLeft = n.method_10550("Left");
      var1.home = n.method_10545("Home") ? class_2338.method_10092(n.method_10537("Home")) : null;
      var1.homeWorld = n.method_10545("HomeWorld") ? n.method_10558("HomeWorld") : null;
      var1.rideTicks = n.method_10550("Ride");
      var1.remoteDone = n.method_10577("RemoteDone");
      return var1;
   }

   public class_2561 name() {
      try {
         class_5250 var1 = class_2562.method_10877(this.nameJson);
         if (var1 != null) {
            return var1;
         }
      } catch (RuntimeException var2) {
      }

      String var3 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(this.assetId);
      return class_2561.method_43471(var3);
   }

   public class_5321<class_1937> homeWorldKey() {
      return this.homeWorld == null ? null : class_5321.method_29179(class_7924.field_41223, new class_2960(this.homeWorld));
   }
}
