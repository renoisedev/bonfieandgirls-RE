package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.BonfieMode;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.jk;
import ru.bonfiemod.obf.jm;

public class jn extends iX {
   final List<jm> girls;
   int pageCount = 1;
   int page;
   static final int PAGE_SIZE = 8;

   @Override
   public void method_25394(class_332 class_3322, int n, int n2, float f) {
        super.method_25394(class_3322, n, n2, f);
        class_5250 class_52502 = class_2561.method_43470((String)((Object)(((int)(this.page + 1)) + "/" + ((int)this.pageCount))));
        class_3322.method_27535(this.field_22793, (class_2561)class_52502, this.panelLeft + this.panelW - 8 - this.field_22793.method_27525((class_5348)class_52502), this.panelTop + 11, this.pal().subtitle());
    }

   protected void method_25426() {
      this.pageCount = Math.max(1, (this.girls.size() + 8 - 1) / 8);
      this.page = Math.max(0, Math.min(this.page, this.pageCount - 1));
      int var1 = this.page * 8;
      int var2 = Math.min(this.girls.size(), var1 + 8);
      boolean var3 = this.page < this.pageCount - 1;
      boolean var4 = this.page > 0;
      this.beginPanel(var2 - var1 + 1 + (var3 ? 1 : 0) + (var4 ? 1 : 0), 248);

      for (jm var6 : this.girls.subList(var1, var2)) {
         String var7 = var6.frozen() ? "bonfie.remote_screen.5" : modeName(var6.modeId());
         class_5250 var8 = var6.distance() < 0
            ? class_2561.method_43469("bonfie.ui.remote_row_other_world", new Object[]{class_2561.method_43471(var6.name()), class_2561.method_43471(var7)})
            : class_2561.method_43469(
               "bonfie.ui.remote_row", new Object[]{class_2561.method_43471(var6.name()), var6.distance(), class_2561.method_43471(var7)}
            );
         this.row(
            class_2561.method_43473().method_10852(emoji(var6)).method_10852(var8),
            new class_1799(class_1802.field_8448),
            b -> this.field_22787.method_1507(new jk(var6.uuid(), var6.name(), this))
         );
      }

      if (var3) {
         this.row(class_2561.method_43471("bonfie.ui.remote_next"), new class_1799(class_1802.field_8107), b -> {
            this.page++;
            this.method_41843();
         });
      }

      if (var4) {
         this.row(class_2561.method_43471("bonfie.ui.remote_prev"), new class_1799(class_1802.field_8107), b -> {
            this.page--;
            this.method_41843();
         });
      }

      this.row("bonfie.remote_screen.6", new class_1799(class_1802.field_8077), b -> this.method_25419());
   }

   public jn(List<jm> girls) {
      super("bonfie.remote_screen.1", "bonfie.remote_screen.2", girls.isEmpty() ? "bonfie.remote_screen.3" : "bonfie.remote_screen.4", -1);
      this.girls = girls;
   }

   static String modeName(byte id) {
      BonfieMode var1 = BonfieMode.byId(id);
      return var1 == null ? "bonfie.ui.unknown" : var1.getNameKey();
   }

   static class_2561 emoji(jm g) {
      String var1 = g.name().substring(g.name().lastIndexOf(46) + 1);
      return class_2561.method_43470((GirlEntity.chatEmojiFor(var1)) + " ")
         .method_27694(st -> st.method_27704(GirlEntity.CHAT_FONT_ID));
   }
}
