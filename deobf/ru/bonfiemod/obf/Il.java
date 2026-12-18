package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1266;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1315;
import net.minecraft.class_1347;
import net.minecraft.class_1361;
import net.minecraft.class_1376;
import net.minecraft.class_1391;
import net.minecraft.class_1394;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3730;
import net.minecraft.class_5134;
import net.minecraft.class_5425;
import net.minecraft.class_5132.class_5133;
import org.joml.Vector3f;

public final class Il extends class_1314 {
   private boolean wasOnGround;
   private int petCooldown;
   private int petHold;
   private boolean colorGiven;
   private int jumpDelay;
   public float lastStretch;
   private class_1657 petter;
   private static final int[] DUST = new int[]{5232836, 14698316, 10181590};
   private static final class_2940<Byte> COLOR = class_2945.method_12791(Il.class, class_2943.field_13319);
   public static final String[] COLORS = new String[]{"turquoise", "red", "purple"};
   public float stretch;
   public float targetStretch;

   public void method_5773() {
      super.method_5773();
      this.lastStretch = this.stretch;
      this.stretch = this.stretch + (this.targetStretch - this.stretch) * 0.5F;
      boolean var1 = this.method_24828();
      if (var1 && !this.wasOnGround) {
         this.targetStretch = -0.5F;
         if (this.method_37908().field_9236) {
            int var2 = DUST[this.color()];
            class_2390 var3 = new class_2390(new Vector3f((var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F), 0.9F);

            for (int var4 = 0; var4 < 6; var4++) {
               float var5 = this.field_5974.method_43057() * (float) (Math.PI * 2);
               float var6 = this.field_5974.method_43057() * 0.3F + 0.25F;
               this.method_37908()
                  .method_8406(
                     var3,
                     this.method_23317() + class_3532.method_15374(var5) * var6,
                     this.method_23318(),
                     this.method_23321() + class_3532.method_15362(var5) * var6,
                     0.0,
                     0.0,
                     0.0
                  );
            }
         } else {
            this.method_5783(class_3417.field_15148, 0.35F, 1.1F + this.field_5974.method_43057() * 0.3F);
         }
      } else if (!var1 && this.wasOnGround) {
         this.targetStretch = 1.0F;
      }

      this.wasOnGround = var1;
      this.targetStretch *= 0.6F;
   }

   public static class_5133 attributes() {
      return method_26828().method_26868(class_5134.field_23716, 4.0).method_26868(class_5134.field_23719, 0.3).method_26868(class_5134.field_23717, 16.0);
   }

   protected float method_6107() {
      return 0.4F;
   }

   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_10545("SlimeColor")) {
         this.setColor(nbt.method_10550("SlimeColor"));
         this.colorGiven = true;
      }
   }

   public Il(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world);
      this.field_6194 = 1;
   }

   protected class_3414 method_5994() {
      return class_3417.field_15148;
   }

   protected class_3414 method_6002() {
      return class_3417.field_14849;
   }

   public void setColor(int color) {
      this.field_6011.method_12778(COLOR, (byte)class_3532.method_15340(color, 0, COLORS.length - 1));
   }

   public int method_5970() {
      return 200;
   }

   protected class_3414 method_6011(class_1282 source) {
      return class_3417.field_14620;
   }

   protected class_2561 method_23315() {
      String var1 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.virtual_slime.">(COLORS[this.color()]);
      return class_2561.method_43471(var1);
   }

   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      if (Jb.wants(player, hand)) {
         if (!this.method_37908().field_9236 && this.petCooldown == 0) {
            this.petCooldown = 20;
            this.petHold = 30;
            this.petter = player;
            Jb.pet(this, player, class_3417.field_15148, 1.5F);
         }

         return class_1269.method_29236(this.method_37908().field_9236);
      } else {
         return super.method_5992(player, hand);
      }
   }

   public boolean method_5974(double distanceSquared) {
      return !this.method_16914() && distanceSquared > 16384.0;
   }

   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      nbt.method_10569("SlimeColor", this.color());
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(COLOR, (byte)0);
   }

   public int color() {
      return class_3532.method_15340((Byte)this.field_6011.method_12789(COLOR), 0, COLORS.length - 1);
   }

   protected void method_5958() {
      super.method_5958();
      if (this.jumpDelay > 0) {
         this.jumpDelay--;
      }

      if (this.petCooldown > 0) {
         this.petCooldown--;
      }

      if (this.petHold > 0) {
         this.petHold--;
         if (this.petter != null && this.petter.method_5805() && this.method_5858(this.petter) < 36.0) {
            this.method_5942().method_6340();
            this.method_5988().method_6226(this.petter, 30.0F, 30.0F);
            this.method_18799(this.method_18798().method_18805(0.1, 1.0, 0.1));
            return;
         }

         this.petHold = 0;
      }

      if (!this.method_5942().method_6357() && !this.method_5799()) {
         if (this.method_24828()) {
            if (this.jumpDelay == 0) {
               this.method_6043();
               float var1 = this.method_36454() * (float) (Math.PI / 180.0);
               this.method_18799(this.method_18798().method_1031(-class_3532.method_15374(var1) * 0.22, 0.0, class_3532.method_15362(var1) * 0.22));
               this.jumpDelay = 10 + this.field_5974.method_43048(14);
               this.method_5783(class_3417.field_14694, 0.3F, 1.1F + this.field_5974.method_43057() * 0.3F);
            } else {
               this.method_18799(this.method_18798().method_18805(0.1, 1.0, 0.1));
            }
         }
      }
   }

   public void method_5711(byte status) {
      if (status != 7) {
         super.method_5711(status);
      } else {
         this.targetStretch = -0.7F;

         for (int var2 = 0; var2 < 4; var2++) {
            this.method_37908()
               .method_8406(
                  class_2398.field_11201, this.method_23322(0.5), this.method_23318() + this.method_17682() + 0.15, this.method_23325(0.5), 0.0, 0.02, 0.0
               );
         }
      }
   }

   public class_1315 method_5943(class_5425 world, class_1266 difficulty, class_3730 reason, class_1315 data, class_2487 nbt) {
      if (!this.colorGiven) {
         this.setColor(this.field_5974.method_43048(COLORS.length));
      }

      return super.method_5943(world, difficulty, reason, data, nbt);
   }

   protected void method_5959() {
      this.field_6201.method_6277(0, new class_1347(this));
      this.field_6201.method_6277(3, new class_1391(this, 1.0, class_1856.method_8091(new class_1935[]{class_1802.field_8777, class_1802.field_8479}), false));
      this.field_6201.method_6277(5, new class_1394(this, 0.8, 0.02F));
      this.field_6201.method_6277(6, new class_1361(this, class_1657.class, 8.0F));
      this.field_6201.method_6277(7, new class_1376(this));
   }
}
