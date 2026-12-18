package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class if extends iX {
   private static final ie[] CHIKU = new ie[]{new ie(1, "bonfie.request.chiku_scene1", class_1802.field_8491)};
   private static final ie[] MARIE = new ie[]{
      new ie(1, "bonfie.request.marie_scene1", class_1802.field_8789),
      new ie(2, "bonfie.request.marie_scene2", class_1802.field_42696),
      new ie(3, "bonfie.request.marie_scene3", class_1802.field_8175)
   };
   private static final ie[] ELORA = new ie[]{
      new ie(1, "bonfie.request.elora_scene1", class_1802.field_42696),
      new ie(2, "bonfie.request.elora_scene2", class_1802.field_8789),
      new ie(3, "bonfie.request.elora_scene3", class_1802.field_8417)
   };
   private static final ie[] FRENNI = new ie[]{
      new ie(1, "bonfie.request.frenni_scene1", class_1802.field_8258),
      new ie(2, "bonfie.request.frenni_scene2", class_1802.field_8557),
      new ie(3, "bonfie.request.frenni_scene3", class_1802.field_8417),
      new ie(4, "bonfie.request.frenni_scene4", class_1802.field_20417)
   };
   private static final ie[] BONFIE = new ie[]{
      new ie(1, "bonfie.request.scene1.bonfie", class_1802.field_8175),
      new ie(2, "bonfie.request.scene2.bonfie", class_1802.field_8153),
      new ie(3, "bonfie.request.scene3.bonfie", class_1802.field_42696)
   };
   private static final ie[] RUBIE = new ie[]{
      new ie(1, "bonfie.request.rubie_scene1", class_1802.field_42696),
      new ie(2, "bonfie.request.rubie_scene2", class_1802.field_8789),
      new ie(3, "bonfie.request.rubie_scene3", class_1802.field_8789)
   };
   private static final ie[] CELESTIA = new ie[]{
      new ie(1, "bonfie.request.celestia_scene1", class_1802.field_8634),
      new ie(2, "bonfie.request.celestia_scene2", class_1802.field_8262),
      new ie(3, "bonfie.request.celestia_scene3", class_1802.field_8370)
   };
   private static final ie[] FEXA = new ie[]{new ie(1, "bonfie.request.fexa_scene1", class_1802.field_42696)};
   private static final int[] BONFIE_COLORS = new int[]{0, 16758484, 16724812, 16092603};
   private static final ie[] NONE = new ie[0];

   private ie[] scenesFor(GirlEntity g) {
      CompanionVariant var2 = companionVariant(this.entityId);
      if (var2 != null) {
         return switch (var2) {
            case RUBIE -> RUBIE;
            case MARIE -> MARIE;
            case ELORA -> ELORA;
            case FRENNI -> FRENNI;
            case CELESTIA -> CELESTIA;
            case FEXA -> FEXA;
            case CHIKU -> CHIKU;
            default -> NONE;
         };
      } else {
         return g != null && g.isBaseBonfie() ? BONFIE : NONE;
      }
   }

   @Override
   public boolean method_25402(double mouseX, double mouseY, int button) {
      return oT.darkening() ? true : super.method_25402(mouseX, mouseY, button);
   }

   private GirlEntity girl() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
   }

   protected void method_25426() {
      GirlEntity var1 = this.girl();
      ie[] var2 = this.scenesFor(var1);
      int var3 = var1 == null ? 0 : Math.min(var2.length, var1.sceneCount());
      this.beginPanel(var3 + 2, 200);
      boolean var4 = var2 == BONFIE;

      for (int var5 = 0; var5 < var3; var5++) {
         ie var6 = var2[var5];
         class_5250 var7 = var4
            ? class_2561.method_43471(var6.key()).method_27694(style -> style.method_27703(class_5251.method_27717(BONFIE_COLORS[var6.number()])))
            : class_2561.method_43471(var6.key());
         if (!var1.sceneUnlocked(var6.number())) {
            this.infoRow(
               class_2561.method_43469("bonfie.request.scene_locked", new Object[]{var7, var1.sceneAffectionNeeded(var6.number())}),
               new class_1799(class_1802.field_8077)
            );
         } else {
            String var8 = var6.number() + "";
            this.row(
               var7,
               new class_1799(var6.icon()),
               b -> {
                  String var3x = cI.isScenePreludeAlways()
                     ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","+intro">(var8)
                     : var8;
                  oT.request(() -> {
                     this.sendString(Ev.REQUEST_ACTION, var3x);
                     this.method_25419();
                  });
               }
            );
         }
      }

      this.row("bonfie.scenes.settings.open", new class_1799(class_1802.field_8857), b -> this.field_22787.method_1507(new ig(this.entityId)));
      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ih(this.entityId)));
   }

   @Override
   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      super.method_25394(context, mouseX, mouseY, delta);
      oT.drawOverScreen(context, this.field_22789, this.field_22790, delta);
   }

   static boolean hasScenes(class_310 client, int entityId) {
      return client != null && client.field_1687 != null && client.field_1687.method_8469(entityId) instanceof GirlEntity var2 && var2.sceneCount() > 0;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (!oT.darkening()) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         if (keyCode == 256) {
            this.method_25419();
         }

         return true;
      }
   }

   public if(int entityId) {
      super("bonfie.hot_scenes.title", speakerName(entityId), "bonfie.hot_scenes.sub", entityId);
   }

   @Override
   protected int trackedSignature() {
      GirlEntity var1 = this.girl();
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 1; var3 <= var1.sceneCount(); var3++) {
            if (var1.sceneUnlocked(var3)) {
               var2 |= 1 << var3;
            }
         }

         return var2;
      }
   }

   public void method_25432() {
      oT.cancelDarkening();
      super.method_25432();
   }
}
