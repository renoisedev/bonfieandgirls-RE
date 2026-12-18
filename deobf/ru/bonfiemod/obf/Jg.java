package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1394;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_3532;
import net.minecraft.class_8103;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class Jg extends IY {
   private int dangerScan;
   private float visualHide;
   private float previousHide;
   private int hiddenTicks;

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      nbt.method_10569("SnailHiddenTicks", this.hiddenTicks);
   }

   public void retreat() {
      if (!this.method_37908().field_9236) {
         if (this.hiddenTicks == 0) {
            this.method_5783(VirtualFauna.sound(this.kind, "alarm"), 0.25F, 1.0F);
         }

         this.hiddenTicks = 120 + this.field_5974.method_43048(60);
         this.method_5942().method_6340();
         this.setMotion(8);
      }
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(0, new Jf(this));
      this.field_6201.method_6277(5, new class_1394(this, 0.65, 0.01F));
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      this.hiddenTicks = class_3532.method_15340(nbt.method_10550("SnailHiddenTicks"), 0, 240);
      if (this.hiddenTicks > 0) {
         this.setMotion(8);
      }
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (--this.dangerScan <= 0) {
            this.dangerScan = 12;
            class_1657 var1 = this.method_37908().method_18460(this, 3.0);
            if (var1 != null && !var1.method_7325() && !var1.method_5715() && this.method_6057(var1)) {
               this.retreat();
            }
         }

         if (this.hiddenTicks > 0) {
            this.hiddenTicks--;
            this.method_18799(this.method_18798().method_18805(0.2, 1.0, 0.2));
            this.setMotion(8);
         } else {
            this.setMotion(this.method_18798().method_37268() > 3.0E-6 ? 1 : 0);
         }
      }
   }

   @Override
   public void method_5773() {
      super.method_5773();
      if (this.method_37908().field_9236) {
         this.previousHide = this.visualHide;
         this.visualHide = this.visualHide + ((this.motion() == 8 ? 1 : 0) - this.visualHide) * 0.25F;
      }
   }

   @Override
   protected void onPetted() {
      this.hiddenTicks = 0;
      this.setMotion(0);
   }

   public Jg(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.GARDEN_SNAIL);
      this.method_49477(0.5F);
   }

   public float hideBlend(float partial) {
      return this.previousHide + (this.visualHide - this.previousHide) * partial;
   }

   public boolean method_5643(class_1282 source, float amount) {
      boolean var3 = this.motion() == 8;
      if (!this.method_37908().field_9236) {
         this.retreat();
      }

      return super.method_5643(source, var3 && !source.method_48789(class_8103.field_42241) ? amount * 0.4F : amount);
   }
}
