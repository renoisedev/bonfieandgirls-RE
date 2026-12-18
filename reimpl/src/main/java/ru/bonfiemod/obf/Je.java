package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1352;
import net.minecraft.class_2394;
import net.minecraft.class_2941;
import net.minecraft.class_5819;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Ix;
import ru.bonfiemod.obf.Ja;
import ru.bonfiemod.obf.Jc;
import ru.bonfiemod.obf.Jd;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1347;
import net.minecraft.class_1361;
import net.minecraft.class_1374;
import net.minecraft.class_1376;
import net.minecraft.class_1391;
import net.minecraft.class_1394;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class Je extends IY {
   int peltCooldown;
   int jumpCooldown;
   class_2338 home;
   static final int PELT_COOLDOWN = 6000;
   static final int TAME_CHANCE = 3;
   static final class_2940<Optional<UUID>> OWNER = class_2945.method_12791(Je.class, class_2943.field_13313);
   static final int HOME_RADIUS = 6;
   int sniffTicks;

   void tame(class_1657 player) {
      this.field_6011.method_12778(OWNER, Optional.of(player.method_5667()));
      this.home = null;
      this.method_18408(class_2338.field_10980, -1);
      this.method_5971();
      this.method_37908().method_8421(this, (byte)7);
      player.method_7353(class_2561.method_43471("bonfie.fauna.rabbit.tamed"), true);
      if (player instanceof class_3222 var2) {
         Ix.rabbitCared(var2, this, "tamed");
      }
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.jumpCooldown > 0) {
            this.jumpCooldown--;
         }

         if (this.sniffTicks > 0) {
            this.sniffTicks--;
         }

         if (this.peltCooldown > 0) {
            this.peltCooldown--;
         }

         if (!this.method_5942().method_6357() && this.method_24828() && !this.method_5799()) {
            if (this.jumpCooldown == 0) {
               this.method_6043();
               this.jumpCooldown = this.method_6065() == null ? 13 : 8;
               this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.1F, 0.95F + this.field_5974.method_43057() * 0.15F);
            } else {
               this.method_18799(this.method_18798().method_18805(0.35, 1.0, 0.35));
            }
         }

         if (this.method_5942().method_6357() && this.field_5974.method_43048(260) == 0) {
            this.sniffTicks = 40;
         }

         this.setMotion(!this.method_24828() && !this.method_5799() ? 1 : (this.sniffTicks > 0 ? 10 : 0));
      }
   }

   public boolean isHome() {
      return this.home != null;
   }

   @Override
   protected void onPetted() {
      this.sniffTicks = 30;
   }

   UUID ownerUuid() {
      return (UUID)((Optional)this.field_6011.method_12789(OWNER)).orElse(null);
   }

   @Override
   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(OWNER, Optional.empty());
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.isTamed()) {
         nbt.method_25927("FaunaOwner", this.ownerUuid());
      }

      if (this.home != null) {
         nbt.method_10544("FaunaHome", this.home.method_10063());
      }

      if (this.peltCooldown > 0) {
         nbt.method_10569("FaunaPelt", this.peltCooldown);
      }
   }

   boolean shedPelt(class_1657 player) {
      if (this.peltCooldown > 0) {
         return false;
      } else {
         this.peltCooldown = 6000;
         class_1542 var2 = new class_1542(
            this.method_37908(), this.method_23317(), this.method_23318() + 0.3, this.method_23321(), new class_1799(VirtualFauna.ROSE_RABBIT_PELT)
         );
         class_243 var3 = player.method_19538().method_1020(this.method_19538()).method_1029().method_1021(0.18);
         var2.method_18800(var3.field_1352, 0.22, var3.field_1350);
         var2.method_6988();
         this.method_37908().method_8649(var2);
         this.method_5783(class_3417.field_14975, 0.35F, 1.6F);
         player.method_7353(class_2561.method_43471("bonfie.fauna.rabbit.pelt"), true);
         return true;
      }
   }

   @Override
   public boolean method_5974(double distanceSquared) {
      return !this.isTamed() && super.method_5974(distanceSquared);
   }

   @Override
   public void method_5711(byte status) {
      if (status != 7 && status != 6) {
         super.method_5711(status);
      } else {
         class_2400 var2 = status == 7 ? class_2398.field_11201 : class_2398.field_11251;

         for (int var3 = 0; var3 < 5; var3++) {
            this.method_37908()
               .method_8406(
                  var2,
                  this.method_23322(0.6),
                  this.method_23319() + 0.3,
                  this.method_23325(0.6),
                  this.field_5974.method_43059() * 0.02,
                  this.field_5974.method_43059() * 0.02,
                  this.field_5974.method_43059() * 0.02
               );
         }
      }
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      this.peltCooldown = nbt.method_10550("FaunaPelt");
      if (nbt.method_25928("FaunaOwner")) {
         this.field_6011.method_12778(OWNER, Optional.of(nbt.method_25926("FaunaOwner")));
      }

      if (nbt.method_10545("FaunaHome")) {
         this.home = class_2338.method_10092(nbt.method_10537("FaunaHome"));
         this.method_18408(this.home, 6);
      }
   }

   public boolean isTamed() {
      return this.ownerUuid() != null;
   }

   @Override
   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      class_1799 var3 = player.method_5998(hand);
      if (!this.isTamed() && var3.method_31574(class_1802.field_8179)) {
         if (!this.method_37908().field_9236) {
            if (!player.method_7337()) {
               var3.method_7934(1);
            }

            this.method_5942().method_6340();
            this.sniffTicks = 40;
            this.method_5783(VirtualFauna.sound(this.kind, "ambient"), 0.5F, 1.2F);
            boolean var7 = this.shedPelt(player);
            if (this.field_5974.method_43048(3) == 0) {
               this.tame(player);
            } else {
               this.method_37908().method_8421(this, (byte)6);
               if (player instanceof class_3222 var8) {
                  Ix.rabbitCared(var8, this, var7 ? "pelt" : "fed");
               }
            }
         }

         return class_1269.method_29236(this.method_37908().field_9236);
      } else {
         boolean var4 = this.isTamed() && player.method_5667().equals(this.ownerUuid());
         if (!var4) {
            return super.method_5992(player, hand);
         } else if (hand != class_1268.field_5808) {
            return class_1269.field_5811;
         } else if (!var3.method_31574(class_1802.field_8179) || !(this.method_6032() < this.method_6063()) && this.peltCooldown != 0) {
            if (player.method_5715()) {
               if (!this.method_37908().field_9236) {
                  this.petBy(player);
               }

               return class_1269.method_29236(this.method_37908().field_9236);
            } else {
               if (!this.method_37908().field_9236) {
                  if (this.home == null) {
                     this.home = this.method_24515();
                     this.method_18408(this.home, 6);
                  } else {
                     this.home = null;
                     this.method_18408(class_2338.field_10980, -1);
                  }

                  this.method_5942().method_6340();
                  player.method_7353(class_2561.method_43471(this.home != null ? "bonfie.fauna.rabbit.home" : "bonfie.fauna.rabbit.follow"), true);
               }

               return class_1269.method_29236(this.method_37908().field_9236);
            }
         } else {
            if (!this.method_37908().field_9236) {
               if (!player.method_7337()) {
                  var3.method_7934(1);
               }

               this.method_6025(3.0F);
               this.sniffTicks = 40;
               this.method_5783(VirtualFauna.sound(this.kind, "ambient"), 0.5F, 1.2F);
               this.method_37908().method_8421(this, (byte)7);
               boolean var5 = this.shedPelt(player);
               if (player instanceof class_3222 var6) {
                  Ix.rabbitCared(var6, this, var5 ? "pelt" : "fed");
               }
            }

            return class_1269.method_29236(this.method_37908().field_9236);
         }
      }
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(0, new class_1347(this));
      this.field_6201.method_6277(1, new class_1374(this, 1.6));
      this.field_6201.method_6277(2, new Jd(this));
      this.field_6201.method_6277(3, new class_1391(this, 0.85, class_1856.method_8091(new class_1935[]{class_1802.field_8179, class_1802.field_8491}), false));
      this.field_6201.method_6277(4, new Jc(this, this, class_1657.class, 6.0F, 1.15, 1.6));
      this.field_6201.method_6277(5, new class_1394(this, 0.7, 0.02F));
      this.field_6201.method_6277(7, new class_1361(this, class_1657.class, 7.0F));
      this.field_6201.method_6277(8, new class_1376(this));
   }

   public void method_6078(class_1282 source) {
      super.method_6078(source);
      if (!this.method_37908().field_9236 && source.method_5529() instanceof class_3222 var2) {
         Ix.rabbitKilled(var2, this);
      }
   }

   public Je(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.ROSE_RABBIT);
      this.method_49477(0.6F);
   }

   public class_1657 owner() {
      UUID var1 = this.ownerUuid();
      return var1 == null ? null : this.method_37908().method_18470(var1);
   }

    static /* synthetic */ class_5819 access$100(Je je) {
        return je.field_5974;
    }

    static /* synthetic */ class_5819 access$200(Je je) {
        return je.field_5974;
    }

    static /* synthetic */ class_5819 access$000(Je je) {
        return je.field_5974;
    }

}
