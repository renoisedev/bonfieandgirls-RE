package ru.bonfiemod.obf;

import net.minecraft.class_1308;
import net.minecraft.class_1352;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2941;
import net.minecraft.class_5819;
import ru.bonfiemod.obf.IP;
import ru.bonfiemod.obf.IQ;
import ru.bonfiemod.obf.IR;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Ja;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1314;
import net.minecraft.class_1347;
import net.minecraft.class_1361;
import net.minecraft.class_1374;
import net.minecraft.class_1376;
import net.minecraft.class_1391;
import net.minecraft.class_1394;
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
import net.minecraft.class_3532;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class IS extends IY {
   float previousVisualRest;
   float visualRest;
   static final int TAME_CHANCE = 3;
   static final float RIDE_SPEED = 0.3F;
   static final class_2940<Optional<UUID>> OWNER = class_2945.method_12791(IS.class, class_2943.field_13313);
   class_2338 den;
   int fedTicks;
   boolean sitting;
   int movingTicks;
   static final double SEAT = 1.42;
   int homeSearch;
   int restTicks;

   void tame(class_1657 player) {
      this.field_6011.method_12778(OWNER, Optional.of(player.method_5667()));
      this.sitting = false;
      this.method_5971();
      this.method_18408(class_2338.field_10980, -1);
      this.method_37908().method_8421(this, (byte)7);
      player.method_7353(class_2561.method_43471("bonfie.fauna.bear.tamed"), true);
   }

   public class_243 method_24829(class_1309 passenger) {
      float var2 = this.method_36454() * (float) (Math.PI / 180.0);
      class_243 var3 = this.method_19538().method_1031(class_3532.method_15362(var2) * 1.5, 0.0, class_3532.method_15374(var2) * 1.5);
      return this.method_37908().method_8587(passenger, passenger.method_5829().method_997(var3.method_1020(passenger.method_19538())))
         ? var3
         : super.method_24829(passenger);
   }

   public class_2338 den() {
      return this.den;
   }

   public void setDen(class_2338 pos) {
      this.den = pos.method_10062();
      this.method_18408(this.den, 18);
   }

   public boolean isTamed() {
      return this.ownerUuid() != null;
   }

   public float restBlend(float partialTick) {
      return this.previousVisualRest + (this.visualRest - this.previousVisualRest) * partialTick;
   }

   protected float method_49485(class_1657 rider) {
      return 0.3F;
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_25928("FaunaOwner")) {
         this.field_6011.method_12778(OWNER, Optional.of(nbt.method_25926("FaunaOwner")));
      }

      this.sitting = nbt.method_10577("FaunaSitting");
      if (nbt.method_10545("FaunaDen") && !this.isTamed()) {
         this.setDen(class_2338.method_10092(nbt.method_10537("FaunaDen")));
      }
   }

   static boolean isSalmon(class_1799 stack) {
      return stack.method_31574(class_1802.field_8209)
         || stack.method_31574(class_1802.field_8509)
         || stack.method_31574(VirtualFauna.RAW_SHIMMER_SALMON)
         || stack.method_31574(VirtualFauna.COOKED_SHIMMER_SALMON);
   }

   @Override
   public boolean method_5974(double distanceSquared) {
      return !this.isTamed() && super.method_5974(distanceSquared);
   }

   protected class_243 method_49482(class_1657 rider, class_243 input) {
      float var3 = rider.field_6250;
      if (var3 <= 0.0F) {
         var3 *= 0.25F;
      }

      return new class_243(rider.field_6212 * 0.5F, 0.0, var3);
   }

   @Override
   public void method_5773() {
      super.method_5773();
      if (this.method_37908().field_9236) {
         this.previousVisualRest = this.visualRest;
         float var1 = this.motion() == 8 ? 1.0F : 0.0F;
         this.visualRest = this.visualRest + (var1 - this.visualRest) * 0.18F;
         if (Math.abs(this.visualRest - var1) < 0.001F) {
            this.visualRest = var1;
         }
      }
   }

   UUID ownerUuid() {
      return (UUID)((Optional)this.field_6011.method_12789(OWNER)).orElse(null);
   }

   @Override
   public void method_5711(byte status) {
      if (status != 7 && status != 6) {
         super.method_5711(status);
      } else {
         class_2400 var2 = status == 7 ? class_2398.field_11201 : class_2398.field_11251;

         for (int var3 = 0; var3 < 7; var3++) {
            this.method_37908()
               .method_8406(
                  var2,
                  this.method_23322(1.0),
                  this.method_23319() + 0.5,
                  this.method_23325(1.0),
                  this.field_5974.method_43059() * 0.02,
                  this.field_5974.method_43059() * 0.02,
                  this.field_5974.method_43059() * 0.02
               );
         }
      }
   }

   protected void method_49481(class_1657 rider, class_243 input) {
      super.method_49481(rider, input);
      this.method_5710(rider.method_36454(), rider.method_36455() * 0.5F);
      this.field_5982 = this.field_6283 = this.field_6241 = this.method_36454();
   }

   public double method_5621() {
      return 1.42;
   }

   public class_1309 method_5642() {
      return this.method_31483() instanceof class_1657 var1 ? var1 : null;
   }

   protected boolean method_5818(class_1297 passenger) {
      return this.method_5685().isEmpty() && passenger instanceof class_1657;
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.den != null) {
         nbt.method_10544("FaunaDen", this.den.method_10063());
      }

      if (this.isTamed()) {
         nbt.method_25927("FaunaOwner", this.ownerUuid());
      }

      nbt.method_10556("FaunaSitting", this.sitting);
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.method_5782()) {
            this.method_5942().method_6340();
            this.restTicks = 0;
            this.sitting = false;
         }

         if (this.fedTicks > 0) {
            this.fedTicks--;
         }

         if (this.restTicks > 0) {
            this.restTicks--;
            if (this.method_6065() != null || this.method_5799()) {
               this.restTicks = 0;
            }
         } else if (this.fedTicks == 0 && this.method_5942().method_6357() && this.field_5974.method_43048(650) == 0) {
            this.restTicks = 160 + this.field_5974.method_43048(240);
         }

         if (this.den != null && !this.isTamed() && this.restTicks == 0 && this.homeSearch-- <= 0) {
            this.homeSearch = 180;
            if (this.method_5707(class_243.method_24953(this.den)) > 324.0) {
               this.method_5942().method_6337(this.den.method_10263() + 0.5, this.den.method_10264(), this.den.method_10260() + 0.5, 0.8);
            }
         }

         double var1 = this.method_18798().method_37268();
         if (!(var1 > 1.5E-4) && (this.method_5942().method_6357() || !(var1 > 2.0E-5))) {
            if (this.movingTicks > 0) {
               this.movingTicks--;
            }
         } else {
            this.movingTicks = 6;
         }

         this.setMotion(this.sitting ? 8 : (this.fedTicks > 0 ? 10 : (this.restTicks > 0 ? 8 : (this.movingTicks > 0 ? 1 : 0))));
      }
   }

   @Override
   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(OWNER, Optional.empty());
   }

   public IS(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.BROWN_BEAR);
      this.method_49477(1.0F);
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(0, new class_1347(this));
      this.field_6201.method_6277(1, new IR(this));
      this.field_6201.method_6277(1, new class_1374(this, 1.2));
      this.field_6201.method_6277(2, new IP(this));
      this.field_6201.method_6277(3, new IQ(this));
      this.field_6201
         .method_6277(
            4,
            new class_1391(
               this,
               0.8,
               class_1856.method_8091(
                  new class_1935[]{
                     class_1802.field_16998,
                     class_1802.field_20414,
                     class_1802.field_8209,
                     class_1802.field_8509,
                     VirtualFauna.RAW_SHIMMER_SALMON,
                     VirtualFauna.COOKED_SHIMMER_SALMON
                  }
               ),
               false
            )
         );
      this.field_6201.method_6277(6, new class_1394(this, 0.65, 0.02F));
      this.field_6201.method_6277(7, new class_1361(this, class_1657.class, 9.0F));
      this.field_6201.method_6277(8, new class_1376(this));
   }

   public class_1657 owner() {
      UUID var1 = this.ownerUuid();
      return var1 == null ? null : this.method_37908().method_18470(var1);
   }

   public boolean isSitting() {
      return this.sitting;
   }

   @Override
   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      class_1799 var3 = player.method_5998(hand);
      if (!this.isTamed() && isSalmon(var3)) {
         if (!this.method_37908().field_9236) {
            if (!player.method_7337()) {
               var3.method_7934(1);
            }

            this.fedTicks = 50;
            this.method_5942().method_6340();
            this.method_5783(VirtualFauna.sound(this.kind, "ambient"), 0.5F, 1.08F);
            if (this.field_5974.method_43048(3) == 0) {
               this.tame(player);
            } else {
               this.method_37908().method_8421(this, (byte)6);
            }
         }

         return class_1269.method_29236(this.method_37908().field_9236);
      } else {
         boolean var4 = this.isTamed() && player.method_5667().equals(this.ownerUuid());
         if (var4 && player.method_5715()) {
            if (hand != class_1268.field_5808) {
               return class_1269.field_5811;
            } else {
               if (!this.method_37908().field_9236) {
                  this.sitting = !this.sitting;
                  this.method_5942().method_6340();
                  this.restTicks = 0;
                  player.method_7353(class_2561.method_43471(this.sitting ? "bonfie.fauna.bear.sit" : "bonfie.fauna.bear.follow"), true);
               }

               return class_1269.method_29236(this.method_37908().field_9236);
            }
         } else if (var3.method_31574(class_1802.field_16998)
            || var3.method_31574(class_1802.field_20414)
            || var4 && isSalmon(var3) && this.method_6032() < this.method_6063()) {
            if (!this.method_37908().field_9236) {
               if (!player.method_7337()) {
                  var3.method_7934(1);
               }

               this.method_6025(4.0F);
               this.restTicks = 0;
               this.fedTicks = 70;
               this.method_5942().method_6340();
               this.method_5783(VirtualFauna.sound(this.kind, "ambient"), 0.5F, 1.08F);
            }

            return class_1269.method_29236(this.method_37908().field_9236);
         } else if (var4 && this.sitting && hand == class_1268.field_5808 && var3.method_7960()) {
            if (!this.method_37908().field_9236) {
               this.petBy(player);
            }

            return class_1269.method_29236(this.method_37908().field_9236);
         } else if (var4 && !this.method_5782() && !player.method_5765()) {
            if (!this.method_37908().field_9236) {
               this.sitting = false;
               this.restTicks = 0;
               this.fedTicks = 0;
               this.method_5942().method_6340();
               player.method_36456(this.method_36454());
               player.method_36457(this.method_36455());
               player.method_5804(this);
            }

            return class_1269.method_29236(this.method_37908().field_9236);
         } else {
            return super.method_5992(player, hand);
         }
      }
   }

    static /* synthetic */ class_5819 access$200(IS iS) {
        return iS.field_5974;
    }

    static /* synthetic */ class_5819 access$100(IS iS) {
        return iS.field_5974;
    }

    static /* synthetic */ class_5819 access$000(IS iS) {
        return iS.field_5974;
    }

}
