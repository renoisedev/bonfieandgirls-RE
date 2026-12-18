package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_327;
import ru.bonfiemod.obf.GQ;
import ru.bonfiemod.obf.GV;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.du;
import ru.bonfiemod.obf.lR;
import ru.bonfiemod.obf.lT;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_7919;
import ru.bonfiemod.client.render.RomanticPreviews;

public final class lS extends class_437 {
   final int girlId;
   int cardHeight;
   int top;
   int cardWidth;
   int page;
   boolean choosing;
   int left;
   int pageSize;
   int columns;
   List<GQ> activities = List.of();
   int rows;

   public int page() {
      return this.page;
   }

   void turn(int direction) {
      this.page += direction;
      this.method_41843();
   }

   public boolean method_25421() {
      return false;
   }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      if (amount < 0.0 && (this.page + 1) * this.pageSize < this.activities.size()) {
         this.turn(1);
         return true;
      } else if (amount > 0.0 && this.page > 0) {
         this.turn(-1);
         return true;
      } else {
         return super.method_25401(mouseX, mouseY, amount);
      }
   }

   protected void method_25426() {
      GirlEntity var1 = this.girl();
      this.activities = GQ.forGirl(var1);
      this.columns = this.field_22789 >= 660 ? 3 : 2;
      this.rows = this.field_22790 >= 300 ? 2 : 1;
      this.pageSize = this.columns * this.rows;
      int var2 = Math.min(this.field_22789 - 28, 930);
      this.left = (this.field_22789 - var2) / 2;
      this.top = Math.max(42, (this.field_22790 - Math.min(420, this.field_22790 - 72)) / 2);
      this.cardWidth = (var2 - (this.columns - 1) * 12) / this.columns;
      this.cardHeight = Math.max(54, Math.min(180, (this.field_22790 - this.top - 56) / this.rows - 6));
      this.page = Math.min(this.page, Math.max(0, (this.activities.size() - 1) / this.pageSize));

      for (int var3 = 0; var3 < this.pageSize; var3++) {
         int var4 = this.page * this.pageSize + var3;
         if (var4 >= this.activities.size()) {
            break;
         }

         GQ var5 = this.activities.get(var4);
         lR var6 = new lR(this, var5, this.left + var3 % this.columns * (this.cardWidth + 12), this.top + var3 / this.columns * (this.cardHeight + 12));
         var6.field_22763 = var5.unlocked(var1) && !this.choosing;
         this.method_37063(var6);
      }

      int var8 = Math.min(this.field_22790 - 25, this.top + this.rows * (this.cardHeight + 12) + 3);
      class_4185 var9 = (class_4185)this.method_37063(
         class_4185.method_46430(class_2561.method_43470("‹"), button -> this.turn(-1)).method_46434(this.left, var8, 36, 20).method_46431()
      );
      var9.field_22763 = this.page > 0 && !this.choosing;
      class_4185 var10 = (class_4185)this.method_37063(
         class_4185.method_46430(class_2561.method_43470("›"), button -> this.turn(1)).method_46434(this.left + var2 - 36, var8, 36, 20).method_46431()
      );
      var10.field_22763 = (this.page + 1) * this.pageSize < this.activities.size() && !this.choosing;
      int var11 = this.field_22789 >= 660 ? 134 : 20;
      class_4185 var7 = (class_4185)this.method_37063(
         class_4185.method_46430(this.field_22789 >= 660 ? class_2561.method_43471("bonfie.romantic.settings.open") : class_2561.method_43470("⚙"), button -> {
            GV var2x = du.state();
            if (var2x != null && du.configurationAlive(this.girlId, var2x.nonce())) {
               this.field_22787.method_1507(new lT(this.girlId, this, var2x.nonce()));
            }
         }).method_46434(this.left + var2 - var11, Math.max(1, this.top - 19), var11, 17).method_46431()
      );
      var7.method_47400(class_7919.method_47407(class_2561.method_43471("bonfie.romantic.settings.open")));
      this.method_37063(
         class_4185.method_46430(class_2561.method_43471("bonfie.romantic.back"), button -> this.method_25419())
            .method_46434(this.field_22789 / 2 - 72, var8, 144, 20)
            .method_46431()
      );
   }

   public int pageSize() {
      return this.pageSize;
   }

   public int girlId() {
      return this.girlId;
   }

   public void method_25393() {
      GV var1 = du.state();
      if (this.girl() != null && var1 != null && var1.girlId() == this.girlId && GW.menuAvailable(var1)) {
         for (class_364 var4 : this.method_25396()) {
            if (var4 instanceof lR var2) {
               var2.field_22763 = !this.choosing && var2.activity.unlocked(this.girl());
            }
         }
      } else {
         this.method_25419();
      }
   }

   public void select(GQ activity) {
      GirlEntity var2 = this.girl();
      if (!this.choosing && var2 != null && activity.unlocked(var2)) {
         GV var3 = du.state();
         if (var3 != null && var3.girlId() == this.girlId && GW.menuAvailable(var3)) {
            this.choosing = true;
            if (activity != GQ.SIT && activity != GQ.THIGHS) {
               du.choose(activity.id);
               this.field_22787.method_1507(null);
            } else {
               this.choosing = du.openConfiguration(this.girlId, var3.nonce(), activity);
            }
         }
      }
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(null);
      }
   }

   public lS(int girlId) {
      super(class_2561.method_43471("bonfie.romantic.title"));
      this.girlId = girlId;
   }

   GirlEntity girl() {
      return this.field_22787 != null && this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.girlId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   public List<GQ> activities() {
      return this.activities;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      RomanticPreviews.beginFrame();
      context.method_25296(0, 0, this.field_22789, this.field_22790, -737080038, -366471643);
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, Math.max(10, this.top - 32), -36724);
      context.method_27534(this.field_22793, class_2561.method_43471("bonfie.romantic.choose"), this.field_22789 / 2, Math.max(23, this.top - 18), -664603);
      super.method_25394(context, mouseX, mouseY, delta);
      context.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.romantic.page", new Object[]{this.page + 1, Math.max(1, (this.activities.size() + this.pageSize - 1) / this.pageSize)}),
         this.left + 44,
         Math.min(this.field_22790 - 20, this.top + this.rows * (this.cardHeight + 12) + 9),
         -2378041
      );
   }

    static /* synthetic */ class_327 access$400(lS lS2) {
        return lS2.field_22793;
    }

    static /* synthetic */ class_327 access$300(lS lS2) {
        return lS2.field_22793;
    }

    static /* synthetic */ class_310 access$100(lS lS2) {
        return lS2.field_22787;
    }

    static /* synthetic */ class_327 access$500(lS lS2) {
        return lS2.field_22793;
    }

    static /* synthetic */ class_327 access$200(lS lS2) {
        return lS2.field_22793;
    }

    static /* synthetic */ class_327 access$600(lS lS2) {
        return lS2.field_22793;
    }

    static /* synthetic */ class_310 access$000(lS lS2) {
        return lS2.field_22787;
    }

}
