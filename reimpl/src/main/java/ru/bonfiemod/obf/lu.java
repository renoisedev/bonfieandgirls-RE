package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1109;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_5481;
import net.minecraft.class_1113;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.GN;
import ru.bonfiemod.obf.db;
import ru.bonfiemod.obf.ls;
import ru.bonfiemod.obf.lt;
import ru.bonfiemod.obf.tU;
import ru.bonfiemod.obf.xY;

public class lu extends class_437 {
   static final int STORE_PRESS = 70;
   static final int BLACK = 40;
   final int finalStart;
   xY model;
   static final List<lt> SESSIONS = List.of(
      new lt(
         0.05F,
         false,
         List.of(
            new ls(true, "bonfie.malo_phone.s1.1"),
            new ls(false, "bonfie.malo_phone.s1.2"),
            new ls(true, "bonfie.malo_phone.s1.3"),
            new ls(false, "bonfie.malo_phone.s1.4"),
            new ls(true, "bonfie.malo_phone.s1.5")
         )
      ),
      new lt(
         0.28F,
         false,
         List.of(
            new ls(true, "bonfie.malo_phone.s2.1"),
            new ls(false, "bonfie.malo_phone.s2.2"),
            new ls(true, "bonfie.malo_phone.s2.3"),
            new ls(false, "bonfie.malo_phone.s2.4"),
            new ls(true, "bonfie.malo_phone.s2.5")
         )
      ),
      new lt(
         0.5F,
         false,
         List.of(
            new ls(true, "bonfie.malo_phone.s3.1"),
            new ls(false, "bonfie.malo_phone.s3.2"),
            new ls(true, "bonfie.malo_phone.s3.3"),
            new ls(false, "bonfie.malo_phone.s3.4"),
            new ls(true, "bonfie.malo_phone.s3.5")
         )
      ),
      new lt(
         0.72F,
         false,
         List.of(
            new ls(true, "bonfie.malo_phone.s4.1"),
            new ls(false, "bonfie.malo_phone.s4.2"),
            new ls(true, "bonfie.malo_phone.s4.3"),
            new ls(false, "bonfie.malo_phone.s4.4"),
            new ls(true, "bonfie.malo_phone.s4.5")
         )
      ),
      new lt(
         1.0F,
         true,
         List.of(
            new ls(true, "bonfie.malo_phone.s5.1"),
            new ls(true, "bonfie.malo_phone.s5.2"),
            new ls(true, "bonfie.malo_phone.s5.3"),
            new ls(false, "bonfie.malo_phone.s5.4"),
            new ls(true, "bonfie.malo_phone.s5.5"),
            new ls(true, "bonfie.malo_phone.s5.6")
         )
      )
   );
   static final int MSG_GAP = 50;
   static final int SPLASH = 30;
   static final int STORE_SEARCH = 30;
   static final int SESSION_TAIL = 45;
   static final int FINAL_BLACK = 60;
   static final int STORE_LOADED = 170;
   boolean sent;
   int t;
   static final int STORE_END = 200;
   final int[] sessionStart = new int[SESSIONS.size()];
   static final int TYPE_TICKS = 25;

   void typing(class_332 ctx, int x, int y, int w, ls msg, int since) {
      String var7 = class_2561.method_43471(msg.key()).getString();
      int var8 = Math.min(var7.length(), since * var7.length() / Math.max(1, 20));
      ctx.method_25294(x + 6, y, x + w - 6, y + 13, -14473165);
      String var9 = var7.substring(0, var8);

      while (var9.length() > 1 && this.field_22793.method_1727(var9) > w - 20) {
         var9 = var9.substring(1);
      }

      ctx.method_51439(
         this.field_22793,
         class_2561.method_43470((var9) + "_"),
         x + 9,
         y + 3,
         -2236963,
         false
      );
   }

   int bubble(class_332 ctx, int x, int y, int w, ls msg, boolean alarm) {
      List<net.minecraft.class_5481> var7 = this.field_22793.method_1728(class_2561.method_43471(msg.key()), w - 40);
      int var8 = 0;

      for (class_5481 var10 : var7) {
         var8 = Math.max(var8, this.field_22793.method_30880(var10));
      }

      int var13 = var7.size() * 9 + 4;
      int var14 = msg.her() ? x + 6 : x + w - 6 - var8 - 8;
      int var11 = msg.her() ? (alarm ? -10874864 : -14012612) : -4696058;
      ctx.method_25294(var14, y, var14 + var8 + 8, y + var13, var11);

      for (int var12 = 0; var12 < var7.size(); var12++) {
         ctx.method_51430(this.field_22793, (class_5481)var7.get(var12), var14 + 4, y + 2 + var12 * 9, -1, false);
      }

      return y + var13 + 3;
   }

   public boolean method_25421() {
      return false;
   }

   void app(class_332 class_3322, int n, int n2, int n3, int n4, int n5, float f) {
        int n6;
        int n7;
        int n8;
        int n9;
        lt lt2 = SESSIONS.get(n5);
        int n10 = this.t - this.sessionStart[n5];
        int n11 = n + n3 / 2;
        if (n10 < 30) {
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.malo_phone.store.app"), n11, n2 + n4 / 2 - 12, lt2.alarm() ? -44976 : -1);
            String string = ".".repeat(1 + n10 / 6 % 3);
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43469((String)"bonfie.malo_phone.app.loading", (Object[])new Object[]{string}), n11, n2 + n4 / 2 + 2, -6642763);
            return;
        }
        int n12 = (int)((float)n4 * 0.43f);
        int n13 = n2 + 2;
        class_3322.method_25294(n + 4, n13, n + n3 - 4, n13 + n12, lt2.alarm() ? -14546156 : -15391953);
        class_3322.method_25294(n + 5, n13 + 1, n + n3 - 5, n13 + 2, lt2.alarm() ? -4831144 : -10441035);
        if (this.model != null) {
            n9 = (int)(10.0f + lt2.near() * 44.0f);
            n8 = n13 + n12 - 4 + (int)((1.0f - lt2.near()) * -6.0f);
            if (lt2.near() >= 0.99f) {
                n8 = n13 + n12 + n9;
            }
            class_3322.method_44379(n + 4, n13, n + n3 - 4, n13 + n12);
            try {
                class_490.method_2486((class_332)class_3322, (int)n11, (int)n8, (int)n9, (float)0.0f, (float)0.0f, (class_1309)this.model);
            }
            finally {
                class_3322.method_44380();
            }
            n7 = (int)((1.0f - lt2.near()) * 160.0f);
            if (n7 > 0) {
                class_3322.method_25294(n + 4, n13, n + n3 - 4, n13 + n12, n7 << 24);
            }
        }
        if (lt2.alarm()) {
            this.glitch(class_3322, n + 4, n13, n3 - 8, n12, n10);
        }
        class_3322.method_25294(n + 10, n13 + 7, n + 13, n13 + 10, -42151);
        class_3322.method_51439(this.field_22793, (class_2561)class_2561.method_43470((String)"REC"), n + 17, n13 + 4, -35728, false);
        class_3322.method_51439(this.field_22793, (class_2561)class_2561.method_43470((String)((Object)("CAM 0" + ((int)(n5 + 1))))), n + n3 - 46, n13 + 4, -4731184, false);
        n9 = n13 + n12 + 4;
        n8 = n9 + 3;
        n7 = n10 - 30;
        List<ls> list = lt2.chat();
        ArrayList<ls> arrayList = new ArrayList<ls>();
        ls ls2 = null;
        int n14 = 0;
        for (n6 = 0; n6 < list.size(); ++n6) {
            ls ls3 = list.get(n6);
            int n15 = n6 * 50 + (ls3.her() ? 0 : 25);
            if (n7 < n15) {
                if (ls3.her() || n7 < n6 * 50) break;
                ls2 = ls3;
                n14 = n7 - n6 * 50;
                break;
            }
            arrayList.add(ls3);
        }
        n6 = 0;
        for (ls ls4 : arrayList) {
            n6 += this.field_22793.method_1728((class_5348)class_2561.method_43471((String)ls4.key()), n3 - 40).size() * 9 + 7;
        }
        int n16 = n2 + n4 - 19;
        n8 = Math.min(n8, n16 - n6);
        class_3322.method_44379(n + 3, n9, n + n3 - 3, n16);
        try {
            for (ls ls5 : arrayList) {
                n8 = this.bubble(class_3322, n, n8, n3, ls5, lt2.alarm());
            }
        }
        finally {
            class_3322.method_44380();
        }
        class_3322.method_25294(n + 4, n16, n + n3 - 4, n16 + 1, -11832194);
        class_3322.method_25294(n + 6, n16 + 3, n + n3 - 6, n16 + 15, -14601668);
        if (ls2 != null) {
            this.typing(class_3322, n, n16 + 3, n3, ls2, n14);
        }
    }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 256) {
         if (this.t < this.finalStart) {
            this.t = this.finalStart;
         }

         return true;
      } else {
         return super.method_25404(keyCode, scanCode, modifiers);
      }
   }

   public void method_25393() {
      this.t++;
      if (this.model != null) {
         this.model.field_6012++;
      }

      for (int var1 = 0; var1 < SESSIONS.size(); var1++) {
         int var2 = this.t - this.sessionStart[var1] - 30;
         List<ls> var3 = SESSIONS.get(var1).chat();

         for (int var4 = 0; var4 < var3.size(); var4++) {
            if (var2 == var4 * 50 + (((ls)var3.get(var4)).her() ? 0 : 25)) {
               this.sound(
                  ((ls)var3.get(var4)).her() ? (class_3414)class_3417.field_14793.comp_349() : (class_3414)class_3417.field_15015.comp_349(),
                  SESSIONS.get(var1).alarm() ? 0.5F : 1.4F
               );
            }
         }
      }

      if (this.t == 70 || this.t == 190) {
         this.sound((class_3414)class_3417.field_15015.comp_349(), 1.0F);
      }

      if (this.t == 170) {
         this.sound((class_3414)class_3417.field_14725.comp_349(), 1.2F);
      }

      if (this.t >= this.finalStart + 60) {
         this.finish();
      }
   }

   void button(class_332 ctx, int x, int y, int w, class_2561 label, boolean pressed) {
      ctx.method_25294(x, y, x + w, y + 16, pressed ? -4696058 : -493560);
      ctx.method_27534(this.field_22793, label, x + w / 2, y + 4, -1);
   }

   void statusBar(class_332 ctx, int x, int y, int w) {
      ctx.method_25294(x, y, x + w, y + 12, -15721433);
      ctx.method_51439(this.field_22793, class_2561.method_43470("14:71"), x + 6, y + 2, -1640971, false);
      ctx.method_25294(x + w - 36, y + 7, x + w - 34, y + 9, -8533554);
      ctx.method_25294(x + w - 32, y + 5, x + w - 30, y + 9, -8533554);
      ctx.method_25294(x + w - 28, y + 3, x + w - 26, y + 9, -8533554);
      ctx.method_25294(x + w - 21, y + 3, x + w - 8, y + 9, -6301537);
      ctx.method_25294(x + w - 7, y + 5, x + w - 6, y + 7, -6301537);
   }

   public lu() {
      super(class_2561.method_43471("bonfie.malo_phone.store.app"));
      int var1 = 200;

      for (int var2 = 0; var2 < SESSIONS.size(); var2++) {
         this.sessionStart[var2] = var1;
         var1 += sessionLength(SESSIONS.get(var2)) + 40;
      }

      this.finalStart = var1 - 40;
   }

   static int sessionLength(lt s) {
      return 30 + s.chat().size() * 50 + 45;
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -16777216);
      if (this.t < this.finalStart) {
         int var5 = -1;

         for (int var6 = 0; var6 < SESSIONS.size(); var6++) {
            int var7 = this.sessionStart[var6] + sessionLength(SESSIONS.get(var6));
            if (this.t >= this.sessionStart[var6] && this.t < var7) {
               var5 = var6;
            }

            if (this.t >= var7 && this.t < var7 + 40) {
               return;
            }
         }

         int var13 = Math.min(this.field_22790 - 20, 300);
         int var14 = (int)(var13 * 0.54F);
         int var8 = this.field_22789 / 2 - var14 / 2;
         int var9 = this.field_22790 / 2 - var13 / 2;
         boolean var10 = var5 >= 0 && SESSIONS.get(var5).alarm();
         if (var10 && this.field_22787 != null && this.field_22787.field_1687 != null) {
            int var11 = this.t - this.sessionStart[var5];
            int var12 = Math.min(3, var11 / 60);
            var8 += (int)((Math.random() - 0.5) * 2.0 * var12);
            var9 += (int)((Math.random() - 0.5) * 2.0 * var12);
         }

         ctx.method_25294(var8 - 8, var9 - 7, var8 + var14 + 8, var9 + var13 + 7, -16250352);
         ctx.method_25294(var8 - 6, var9 - 5, var8 + var14 + 6, var9 + var13 + 5, -3047093);
         ctx.method_25294(var8 - 4, var9 - 4, var8 + var14 + 4, var9 + var13 + 4, -14538955);
         ctx.method_25294(var8, var9, var8 + var14, var9 + var13, var10 ? -14873324 : -16115678);
         ctx.method_25294(var8 + var14 / 2 - 10, var9 - 3, var8 + var14 / 2 + 10, var9 - 1, -16381423);
         ctx.method_25294(var8 + var14 / 2 - 2, var9 - 3, var8 + var14 / 2 + 2, var9 - 2, -10695983);
         ctx.method_25294(var8 - 8, var9 + 39, var8 - 6, var9 + 61, -6592696);
         ctx.method_25294(var8 + var14 + 6, var9 + 53, var8 + var14 + 8, var9 + 70, -6592696);
         ctx.method_25294(var8 + var14 / 2 - 12, var9 + var13 + 1, var8 + var14 / 2 + 12, var9 + var13 + 3, -7431256);
         this.statusBar(ctx, var8, var9, var14);
         if (var5 < 0) {
            this.store(ctx, var8, var9 + 12, var14, var13 - 12);
         } else {
            this.app(ctx, var8, var9 + 12, var14, var13 - 12, var5, delta);
         }
      }
   }

   protected void method_25426() {
      if (this.model == null && this.field_22787 != null && this.field_22787.field_1687 != null) {
         this.model = (xY)tU.MALO.method_5883(this.field_22787.field_1687);
      }
   }

   void finish() {
      if (!this.sent) {
         this.sent = true;
         ClientPlayNetworking.send(GN.DONE, PacketByteBufs.create());
         db.startFade();
         if (this.field_22787 != null) {
            this.field_22787.method_1507(null);
         }
      }
   }

   public boolean method_25422() {
      return false;
   }

   void glitch(class_332 ctx, int x, int y, int w, int h, int local) {
      int var7 = Math.min(10, local / 25);

      for (int var8 = 0; var8 < var7; var8++) {
         int var9 = y + (int)(Math.random() * h);
         ctx.method_25294(x, var9, x + w, var9 + 1 + (int)(Math.random() * 3.0), (int)(Math.random() * 120.0) << 24 | 16719904);
      }

      if (local % 40 < 3) {
         ctx.method_25294(x, y, x + w, y + h, 1627324416);
      }
   }

   void store(class_332 ctx, int x, int y, int w, int h) {
      int var6 = x + w / 2;
      ctx.method_25294(x, y, x + w, y + 21, -15325389);
      ctx.method_25294(x, y + 20, x + w, y + 21, -11818577);
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.malo_phone.store.title"), var6, y + 6, -1);
      ctx.method_25294(x + 8, y + 27, x + w - 8, y + 43, -14404286);
      ctx.method_51439(this.field_22793, class_2561.method_43470("⌕"), x + 12, y + 30, -7943731, false);
      if (this.t >= 30) {
         String var7 = class_2561.method_43471("bonfie.malo_phone.store.search").getString();
         int var8 = Math.min(var7.length(), (this.t - 30) / 3 + 1);
         ctx.method_51439(this.field_22793, class_2561.method_43470(var7.substring(0, var8)), x + 23, y + 30, -2236963, false);
      }

      if (this.t >= 55) {
         int var11 = y + 52;
         ctx.method_25294(x + 8, var11, x + w - 8, var11 + 81, -14865867);
         ctx.method_25294(x + 8, var11, x + w - 8, var11 + 1, -11502714);
         ctx.method_25294(x + 14, var11 + 8, x + 43, var11 + 38, -14073782);
         ctx.method_25294(x + 18, var11 + 11, x + 39, var11 + 35, -2916533);
         ctx.method_25294(x + 21, var11 + 14, x + 36, var11 + 32, -1513240);
         ctx.method_25294(x + 24, var11 + 18, x + 27, var11 + 21, -15724528);
         ctx.method_25294(x + 29, var11 + 18, x + 32, var11 + 21, -15724528);
         ctx.method_51439(this.field_22793, class_2561.method_43471("bonfie.malo_phone.store.app"), x + 48, var11 + 10, -1, false);
         List var12 = this.field_22793.method_1728(class_2561.method_43471("bonfie.malo_phone.store.desc"), w - 60);

         for (int var9 = 0; var9 < Math.min(6, var12.size()); var9++) {
            ctx.method_51430(this.field_22793, (class_5481)var12.get(var9), x + 48, var11 + 22 + var9 * 9, -6642763, false);
         }

         int var13 = var11 + 87;
         if (this.t < 70) {
            this.button(ctx, x + 8, var13, w - 16, class_2561.method_43471("bonfie.malo_phone.store.install"), false);
         } else if (this.t < 170) {
            int var10 = Math.min(100, (this.t - 70) * 100 / 100);
            ctx.method_25294(x + 8, var13, x + w - 8, var13 + 16, -14473165);
            ctx.method_25294(x + 8, var13, x + 8 + (w - 16) * var10 / 100, var13 + 16, -493560);
            ctx.method_27534(this.field_22793, class_2561.method_43469("bonfie.malo_phone.store.installing", new Object[]{var10}), x + w / 2, var13 + 4, -1);
         } else {
            this.button(ctx, x + 8, var13, w - 16, class_2561.method_43471("bonfie.malo_phone.store.open"), this.t >= 190);
         }
      }
   }

   void sound(class_3414 event, float pitch) {
      if (this.field_22787 != null) {
         this.field_22787.method_1483().method_4873(class_1109.method_4758(event, pitch));
      }
   }
}
