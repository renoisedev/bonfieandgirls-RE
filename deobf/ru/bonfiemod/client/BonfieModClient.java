package ru.bonfiemod.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1792;
import net.minecraft.class_1921;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_326;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_3929;
import net.minecraft.class_407;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_5616;
import ru.bonfiemod.client.gui.Tutorials;
import ru.bonfiemod.client.model.PolyMeshModelFactory;
import ru.bonfiemod.client.render.AuthoredRestPlayer;
import ru.bonfiemod.client.render.BonfieRenderer;
import ru.bonfiemod.client.render.CompanionGirlRenderer;
import ru.bonfiemod.client.render.ElectricSurgeRenderer;
import ru.bonfiemod.client.render.EyeSurface;
import ru.bonfiemod.client.render.FigurineItemRenderers;
import ru.bonfiemod.client.render.ForceShieldRenderer;
import ru.bonfiemod.client.render.FrenniNoseClient;
import ru.bonfiemod.client.render.GirlPlushBlockRenderer;
import ru.bonfiemod.client.render.GirlSweepDust;
import ru.bonfiemod.client.render.GroundNanoBotModel;
import ru.bonfiemod.client.render.GroundNanoBotRenderer;
import ru.bonfiemod.client.render.HandHoldingPlayerArm;
import ru.bonfiemod.client.render.HeldItem3D;
import ru.bonfiemod.client.render.HologramRenderer;
import ru.bonfiemod.client.render.HomingMissileRenderer;
import ru.bonfiemod.client.render.InnerFog;
import ru.bonfiemod.client.render.LapPlayerRig;
import ru.bonfiemod.client.render.LegendaryGlint;
import ru.bonfiemod.client.render.NanoBotModel;
import ru.bonfiemod.client.render.NanoBotRenderer;
import ru.bonfiemod.client.render.PlayerContactAnimation;
import ru.bonfiemod.client.render.PlayerSweepRig;
import ru.bonfiemod.client.render.SniperLaserRenderer;
import ru.bonfiemod.config.ChatVerbosity;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.BonfieWanderRange;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.software.GirlSoftware;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.home.HomeFocus;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.Cv;
import ru.bonfiemod.obf.Cx;
import ru.bonfiemod.obf.Cz;
import ru.bonfiemod.obf.EN;
import ru.bonfiemod.obf.Ej;
import ru.bonfiemod.obf.Em;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hf;
import ru.bonfiemod.obf.KK;
import ru.bonfiemod.obf.Kk;
import ru.bonfiemod.obf.LicenseManager;
import ru.bonfiemod.obf.LicenseScreen;
import ru.bonfiemod.obf.Lw;
import ru.bonfiemod.obf.bP;
import ru.bonfiemod.obf.bV;
import ru.bonfiemod.obf.bk;
import ru.bonfiemod.obf.bs;
import ru.bonfiemod.obf.cA;
import ru.bonfiemod.obf.cC;
import ru.bonfiemod.obf.cH;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.cL;
import ru.bonfiemod.obf.cN;
import ru.bonfiemod.obf.cP;
import ru.bonfiemod.obf.cR;
import ru.bonfiemod.obf.cT;
import ru.bonfiemod.obf.cU;
import ru.bonfiemod.obf.cV;
import ru.bonfiemod.obf.cW;
import ru.bonfiemod.obf.cZ;
import ru.bonfiemod.obf.cs;
import ru.bonfiemod.obf.cv;
import ru.bonfiemod.obf.cy;
import ru.bonfiemod.obf.cz;
import ru.bonfiemod.obf.dA;
import ru.bonfiemod.obf.dC;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.dO;
import ru.bonfiemod.obf.dP;
import ru.bonfiemod.obf.dQ;
import ru.bonfiemod.obf.dU;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.da;
import ru.bonfiemod.obf.db;
import ru.bonfiemod.obf.dc;
import ru.bonfiemod.obf.dd;
import ru.bonfiemod.obf.dg;
import ru.bonfiemod.obf.dh;
import ru.bonfiemod.obf.di;
import ru.bonfiemod.obf.dj;
import ru.bonfiemod.obf.dm;
import ru.bonfiemod.obf.dn;
import ru.bonfiemod.obf.do;
import ru.bonfiemod.obf.dp;
import ru.bonfiemod.obf.dr;
import ru.bonfiemod.obf.du;
import ru.bonfiemod.obf.dw;
import ru.bonfiemod.obf.dx;
import ru.bonfiemod.obf.dy;
import ru.bonfiemod.obf.dz;
import ru.bonfiemod.obf.eJ;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.ex;
import ru.bonfiemod.obf.fL;
import ru.bonfiemod.obf.fY;
import ru.bonfiemod.obf.gZ;
import ru.bonfiemod.obf.ga;
import ru.bonfiemod.obf.gc;
import ru.bonfiemod.obf.gd;
import ru.bonfiemod.obf.gg;
import ru.bonfiemod.obf.gh;
import ru.bonfiemod.obf.gj;
import ru.bonfiemod.obf.gk;
import ru.bonfiemod.obf.gz;
import ru.bonfiemod.obf.hA;
import ru.bonfiemod.obf.hB;
import ru.bonfiemod.obf.hV;
import ru.bonfiemod.obf.ho;
import ru.bonfiemod.obf.hs;
import ru.bonfiemod.obf.hw;
import ru.bonfiemod.obf.iI;
import ru.bonfiemod.obf.iO;
import ru.bonfiemod.obf.iP;
import ru.bonfiemod.obf.iQ;
import ru.bonfiemod.obf.iR;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.ir;
import ru.bonfiemod.obf.jm;
import ru.bonfiemod.obf.jn;
import ru.bonfiemod.obf.kE;
import ru.bonfiemod.obf.kH;
import ru.bonfiemod.obf.kp;
import ru.bonfiemod.obf.lP;
import ru.bonfiemod.obf.lY;
import ru.bonfiemod.obf.lZ;
import ru.bonfiemod.obf.lh;
import ru.bonfiemod.obf.lj;
import ru.bonfiemod.obf.lq;
import ru.bonfiemod.obf.ml;
import ru.bonfiemod.obf.mu;
import ru.bonfiemod.obf.nA;
import ru.bonfiemod.obf.nB;
import ru.bonfiemod.obf.nD;
import ru.bonfiemod.obf.nE;
import ru.bonfiemod.obf.nH;
import ru.bonfiemod.obf.nL;
import ru.bonfiemod.obf.nN;
import ru.bonfiemod.obf.nP;
import ru.bonfiemod.obf.nR;
import ru.bonfiemod.obf.nX;
import ru.bonfiemod.obf.nZ;
import ru.bonfiemod.obf.ni;
import ru.bonfiemod.obf.ns;
import ru.bonfiemod.obf.nv;
import ru.bonfiemod.obf.nz;
import ru.bonfiemod.obf.oA;
import ru.bonfiemod.obf.oG;
import ru.bonfiemod.obf.oM;
import ru.bonfiemod.obf.oO;
import ru.bonfiemod.obf.oP;
import ru.bonfiemod.obf.ob;
import ru.bonfiemod.obf.oe;
import ru.bonfiemod.obf.og;
import ru.bonfiemod.obf.ok;
import ru.bonfiemod.obf.ou;
import ru.bonfiemod.obf.ov;
import ru.bonfiemod.obf.pV;
import ru.bonfiemod.obf.pX;
import ru.bonfiemod.obf.pb;
import ru.bonfiemod.obf.pc;
import ru.bonfiemod.obf.ph;
import ru.bonfiemod.obf.pk;
import ru.bonfiemod.obf.px;
import ru.bonfiemod.obf.qW;
import ru.bonfiemod.obf.qe;
import ru.bonfiemod.obf.qj;
import ru.bonfiemod.obf.rb;
import ru.bonfiemod.obf.rf;
import ru.bonfiemod.obf.rk;
import ru.bonfiemod.obf.rs;
import ru.bonfiemod.obf.rt;
import ru.bonfiemod.obf.tU;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.relationship.RelationshipStage;
import ru.bonfiemod.sound.BonfieSong;
import software.bernie.geckolib.util.GeckoLibUtil;

public class BonfieModClient implements ClientModInitializer {
   private static boolean ageConfirmed;
   private static boolean welcomeShown;

   public void onInitializeClient() {
      FigurineItemRenderers.register();
      pV.register();
      qj.registerShaders();
      cR.register();
      EN.init();
      LegendaryGlint.register();
      EyeSurface.register();
      HandHoldingPlayerArm.init();
      cT.init();
      LapPlayerRig.init();
      PlayerSweepRig.init();
      cZ.init();
      dC.init();
      dy.init();
      cv.init();
      du.init();
      dr.init();
      AuthoredRestPlayer.init();
      ok.init();
      ou.init();
      ns.register();
      GeckoLibUtil.addCustomBakedModelFactory("bonfie", new PolyMeshModelFactory());
      Em.initialize();
      cy.register();
      dP.register();
      dx.register();
      dO.register();
      dU.register();
      eJ.init();
      dm.register();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> dQ.tick());
      ClientTickEvents.END_CLIENT_TICK.register(lP::tick);
      ClientTickEvents.END_CLIENT_TICK.register(Tutorials::tick);
      ga.register();
      nz.register();
      fY.register();
      gc.register();
      nL.register();
      nX.register();
      oe.register();
      GirlSweepDust.register();
      nN.register();
      ob.register();
      nR.register();
      nP.register();
      nZ.register();
      og.register();
      SniperLaserRenderer.init();
      ForceShieldRenderer.init();
      ElectricSurgeRenderer.init();
      class_3929.method_17542(Hf.GIRL_MODULES, lj::new);
      class_3929.method_17542(Hf.GIRL_INVENTORY, lh::new);
      class_5616.method_32144(bP.HOLOGRAM, HologramRenderer::new);
      class_5616.method_32144(bP.GIRL_PLUSH, GirlPlushBlockRenderer::new);
      EntityRendererRegistry.register(tU.BONFIE, BonfieRenderer::new);
      EntityRendererRegistry.register(tU.CHIKU, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FEXA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FRENNI, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.MARIE, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ELORA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.LUCIA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.RUBIE, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.GOLDIE, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.MALO, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.RENAMON, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ROXY, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.MIKO, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.NILE, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.SAMMY, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.POPPI, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.CELESTIA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.BALLORA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FFREDDY, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FFOXY, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.LOLBIT, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ANKHA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.VILMA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ELIZA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ENNI, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FLUTTERSHY, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.RORRE, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.TSIRA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.ARI, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.SIERA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.MAKIMA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.FEMMI, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.NYX, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.SKELLIGA, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.KABOOM, CompanionGirlRenderer::new);
      EntityRendererRegistry.register(tU.TANGLE, CompanionGirlRenderer::new);
      cC.register();
      dn.register();
      EntityRendererRegistry.register(tU.HOMING_MISSILE, HomingMissileRenderer::new);
      EntityRendererRegistry.register(tU.NANO_BOT, NanoBotRenderer::new);
      EntityRendererRegistry.register(tU.GROUND_NANO_BOT, GroundNanoBotRenderer::new);
      EntityRendererRegistry.register(tU.GUITAR_SCENE, nv::new);
      EntityRendererRegistry.register(tU.RUBIE_SCENE, oO::new);
      EntityRendererRegistry.register(tU.RIDER, oG::new);
      ClientPlayNetworking.registerGlobalReceiver(bV.RESULT, (client, handler, buf, sender) -> {
         short var4x = buf.readUnsignedByte();
         client.execute(() -> mu.acceptResult(var4x));
      });
      ml.register();
      pX.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.STOP_SONG, (client, handler, buf, sender) -> client.execute(() -> {
         for (BonfieSong var4x : BonfieSong.values()) {
            client.method_1483().method_4875(var4x.getSound().method_14833(), class_3419.field_15247);
         }
      }));
      ClientPlayNetworking.registerGlobalReceiver(Ev.HACKED_APPEARANCE, (client, handler, buf, sender) -> {
         int var4x = buf.method_10816();
         client.execute(() -> gc.showHackedFace(var4x));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.SUPER_CHALLENGE, (client, handler, buf, sender) -> {
         buf.method_10810();
         client.execute(dz::begin);
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> dz.tick());
      ClientPlayNetworking.registerGlobalReceiver(Ev.INNER_SHAKE, (client, handler, buf, sender) -> client.execute(cV::begin));
      cV.register();
      cz.register();
      EntityModelLayerRegistry.registerModelLayer(NanoBotRenderer.LAYER, NanoBotModel::getTexturedModelData);
      EntityModelLayerRegistry.registerModelLayer(GroundNanoBotRenderer.LAYER, GroundNanoBotModel::getTexturedModelData);
      cU.register();
      cW.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.INNER_TITLE, (client, handler, buf, sender) -> {
         byte var4x = buf.readByte();
         String var5 = buf.method_10800(96);
         String var6 = buf.method_10800(96);
         client.execute(() -> cW.show(var4x, var5, var6));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.INNER_TASKS, (client, handler, buf, sender) -> {
         int[] var4x = buf.method_10787();
         int var5 = buf.readInt();
         client.execute(() -> nE.set(var4x, var5));
      });
      nE.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.INNER_PUZZLE, (client, handler, buf, sender) -> {
         byte var4x = buf.readByte();
         int[] var5 = buf.method_10787();
         client.execute(() -> {
            Lw var3 = Lw.values()[var4x];
            if (client.field_1755 instanceof lq var4xx) {
               var4xx.update(var3, var5);
            } else {
               client.method_1507(new lq(var3, var5));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.INNER_PUZZLE_DONE, (client, handler, buf, sender) -> client.execute(() -> {
         if (client.field_1755 instanceof lq) {
            client.method_1507(null);
         }
      }));
      ClientPlayNetworking.registerGlobalReceiver(Ev.PLAY_TRACK, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         class_2960 var5 = buf.method_10810();
         client.execute(() -> {
            if (client.field_1687 != null) {
               class_1297 var3 = client.field_1687.method_8469(var4x);
               if (var3 != null) {
                  client.method_1483().method_4873(new pb(var3, class_3414.method_47908(var5)));
               }
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(
         Ev.PLAY_LOCAL_TRACK,
         (client, handler, buf, sender) -> {
            class_2960 var4x = buf.method_10810();
            double var5 = buf.readDouble();
            double var7 = buf.readDouble();
            double var9 = buf.readDouble();
            float var11 = buf.readFloat();
            client.execute(
               () -> client.method_1483()
                  .method_4873(new class_1109(class_3414.method_47908(var4x), class_3419.field_15247, var11, 1.0F, class_1113.method_43221(), var5, var7, var9))
            );
         }
      );
      ClientPlayNetworking.registerGlobalReceiver(Ev.STOP_TRACK, (client, handler, buf, sender) -> {
         class_2960 var4x = buf.method_10810();
         client.execute(() -> client.method_1483().method_4875(var4x, class_3419.field_15247));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.REMOTE_OPEN, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         ArrayList var5 = new ArrayList(var4x);

         for (int var6 = 0; var6 < var4x; var6++) {
            var5.add(new jm(buf.method_10790(), buf.method_19772(), buf.readInt(), buf.readByte(), buf.readBoolean()));
         }

         client.execute(() -> client.method_1507(new jn(var5)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_CALENDAR, (client, handler, buf, sender) -> {
         boolean var4x = buf.readBoolean();
         class_2561 var5 = var4x ? buf.method_10808() : null;
         String var6 = var4x ? buf.method_10800(32) : "";
         boolean var7 = buf.readBoolean();
         boolean var8 = buf.readBoolean();
         int var9 = buf.method_10816();
         int var10x = buf.method_10816();
         int var11 = buf.method_10816();
         int var12 = buf.method_10816();
         client.execute(() -> client.method_1507(new gZ(var5, var6, var7, var8, var9, var10x, var11, var12)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.BIRTHDAY_PROFILE, (client, handler, buf, sender) -> {
         gg var4x = gg.read(buf);
         client.execute(() -> {
            if (client.field_1755 instanceof gh var2 && var2.entityId() == var4x.entityId()) {
               var2.refresh(var4x);
            } else {
               client.method_1507(new gh(var4x, new hA(var4x.entityId())));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.BIRTHDAY_FINALE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         boolean var5 = buf.readBoolean();
         client.execute(() -> dP.begin(var4x, var5));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.AWAKENING_CINEMA, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         client.execute(() -> dO.begin(var4x));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.BIRTHDAY_SCENE, (client, handler, buf, sender) -> {
         gj var4x = gj.read(buf);
         client.execute(() -> {
            if (client.field_1755 instanceof gk var2 && var2.entityId() == var4x.entityId()) {
               var2.receive(var4x);
            } else if (var4x.stage() != 3) {
               client.method_1507(new gk(var4x));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.SURVIVAL_SCENE, (client, handler, buf, sender) -> {
         lY var4x = lY.read(buf);
         client.execute(() -> {
            if (client.field_1755 instanceof lZ var2 && var2.entityId() == var4x.entityId()) {
               var2.receive(var4x);
            } else if (var4x.stage() != 3) {
               client.method_1507(new lZ(var4x));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.CHRONICLE, (client, handler, buf, sender) -> {
         List var4x = kH.readAll(buf);
         client.execute(() -> client.method_1507(new kH(var4x)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_GUIDEBOOK, (client, handler, buf, sender) -> client.execute(() -> client.method_1507(new hV())));
      ClientPlayNetworking.registerGlobalReceiver(
         Ev.AI_TASK_OFFER,
         (client, handler, buf, sender) -> {
            int var4x = buf.readInt();
            class_2561 var5 = buf.method_10808();
            client.execute(
               () -> {
                  if (!(client.field_1755 instanceof fL)) {
                     client.method_1507(
                        new ho(
                           class_2561.method_43471("bonfie.ai.task_offer_title"),
                           null,
                           List.of(class_2561.method_43469("bonfie.ai.task_offer_line", new Object[]{var5})),
                           () -> {
                              class_2540 var2 = PacketByteBufs.create();
                              var2.writeInt(var4x);
                              ClientPlayNetworking.send(Ev.AI_TASK_ACCEPT, var2);
                              client.method_1507(null);
                           }
                        )
                     );
                  }
               }
            );
         }
      );
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_MENU, (client, handler, buf, sender) -> {
         int var4x = readMenuPayload(buf);
         client.execute(() -> client.method_1507(new ir(var4x)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_CONSOLE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         GirlSoftware var5 = GirlSoftware.byVersion(buf.readByte());
         client.execute(() -> {
            if ((client.field_1687 == null ? null : client.field_1687.method_8469(var4x)) instanceof GirlEntity var4xx) {
               String var5x = var4xx instanceof xY var6 ? var6.getVariant().getId() : "bonfie";
               client.method_1507(new hs(var4x, var5x, var4xx.method_5476(), var5));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.OPEN_SOFTWARE_UPDATE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         GirlSoftware var5 = GirlSoftware.byVersion(buf.readByte());
         GirlSoftware var6 = GirlSoftware.byVersion(buf.readByte());
         client.execute(() -> {
            if ((client.field_1687 == null ? null : client.field_1687.method_8469(var4x)) instanceof GirlEntity var5x) {
               String var6x = var5x instanceof xY var7 ? var7.getVariant().getId() : "bonfie";
               client.method_1507(hs.softwareUpdate(var4x, var6x, var5x.method_5476(), var5, var6));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.NOVEL_STATE, (client, handler, buf, sender) -> {
         boolean var4x = buf.readBoolean();
         if (!var4x) {
            client.execute(() -> {
               if (client.field_1755 instanceof iP var1) {
                  var1.closeFromServer();
               }
            });
         } else {
            int var5 = buf.readInt();
            String var6 = buf.method_10800(48);
            class_2561 var7 = buf.method_10808();
            String var8 = buf.method_10800(800);
            int var9 = buf.readInt();
            ArrayList var10x = new ArrayList(Math.min(3, var9));

            for (int var11 = 0; var11 < var9; var11++) {
               String var12 = buf.method_10800(180);
               if (var11 < 3) {
                  var10x.add(var12);
               }
            }

            boolean var17 = buf.readBoolean();
            float var18 = buf.readFloat();
            float var13x = buf.readFloat();
            float var14x = buf.readFloat();
            int var15 = buf.readInt();
            iO var16 = new iO(var5, var6, var7, var8, List.copyOf(var10x), var17, var18, var13x, var14x, var15);
            client.execute(() -> {
               if (client.field_1755 instanceof iP var3 && var3.entityId() == var5) {
                  var3.update(var16);
               } else {
                  client.method_1507(new iP(var16));
               }
            });
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(
         Ev.NOVEL_SETTINGS,
         (client, handler, buf, sender) -> {
            int var4x = buf.readInt();
            di var5 = new di(
               buf.readByte(),
               buf.readByte(),
               buf.readByte(),
               buf.readByte(),
               buf.readFloat(),
               buf.readFloat(),
               buf.readFloat(),
               buf.readInt(),
               buf.readLong(),
               buf.readInt(),
               buf.readInt(),
               buf.readInt(),
               buf.readLong(),
               buf.readByte(),
               buf.readInt()
            );
            client.execute(() -> {
               dj.put(var4x, var5);
               if (client.field_1755 instanceof iQ var3 && var3.entityId() == var4x) {
                  var3.updateSettings();
               }

               if (client.field_1755 instanceof iR var5x && var5x.entityId() == var4x) {
                  var5x.updateStats();
               }

               if (client.field_1755 instanceof iI var6 && var6.entityId() == var4x) {
                  var6.updateDirector();
               }
            });
         }
      );
      ClientPlayNetworking.registerGlobalReceiver(Ev.MENU_STATE, (client, handler, buf, sender) -> {
         int var4x = readMenuPayload(buf);
         boolean var5 = dd.rowsChanged(rowExtras(var4x));
         client.execute(() -> {
            if (var5) {
               if (client.field_1755 instanceof iX var3 && var3.entityId() == var4x) {
                  var3.rebuild();
               }
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.DIALOGUE_LINE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         boolean var5 = buf.readBoolean();
         if (!var5) {
            client.execute(() -> {
               if (client.field_1755 instanceof hB var1) {
                  var1.leave();
               }
            });
         } else {
            String var6 = buf.method_19772();
            String var7 = buf.method_19772();
            int var8 = buf.readInt();
            ArrayList var9 = new ArrayList(var8);

            for (int var10x = 0; var10x < var8; var10x++) {
               var9.add(buf.method_19772());
            }

            client.execute(() -> {
               if (!(client.field_1755 instanceof fL)) {
                  String var5x = "entity.bonfie.bonfie";
                  if (client.field_1687 != null && client.field_1687.method_8469(var4x) instanceof xY var6x) {
                     var5x = var6x.getVariant().getNameKey();
                  }

                  boolean var9x = client.field_1755 instanceof hA || client.field_1755 instanceof hB var10xx && var10xx.fromMenu();
                  client.method_1507(new hB(var4x, var5x, var6, var7, var9, var9x));
               }
            });
         }
      });
      PlayerContactAnimation.init();
      ClientPlayNetworking.registerGlobalReceiver(Ev.PLAYER_CONTACT_ANIM, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         int var5 = buf.readInt();
         String var6 = buf.method_19772();
         client.execute(() -> PlayerContactAnimation.play(client, var4x, var5, var6));
      });
      cK.register();
      cL.register();
      cN.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.SLEEP_FADE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         boolean var5 = buf.readBoolean();
         client.execute(() -> cK.fade(var4x, var5));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.CUTSCENE_WALK, (client, handler, buf, sender) -> {
         double var4x = buf.readDouble();
         double var6 = buf.readDouble();
         double var8 = buf.readDouble();
         float var10x = buf.readFloat();
         client.execute(() -> cK.walkTo(new class_243(var4x, var6, var8), var10x));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.CONTACT_CUTSCENE, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         int var5 = buf.readInt();
         boolean var6 = buf.readBoolean();
         boolean var7 = buf.readBoolean();
         double var8 = var7 ? buf.readDouble() : 0.0;
         double var10x = var7 ? buf.readDouble() : 0.0;
         double var12 = var7 ? buf.readDouble() : 0.0;
         float var14x = var7 ? buf.readFloat() : Float.NaN;
         boolean var15 = buf.readBoolean();
         client.execute(() -> {
            if (var6) {
               cK.extend(var5);
            } else if (var5 <= 0) {
               cK.stop();
            } else if (var7) {
               cK.begin(var4x, var5, new class_243(var8, var10x, var12), var14x);
            } else {
               cK.begin(var4x, var5, var15);
            }
         });
      });
      ColorProviderRegistry.ITEM
         .register(
            (class_326)(stack, layer) -> stack.method_7909() instanceof Cz var2 && var2.isRoxy() ? 8388456 : 16777215,
            (class_1935[])Arrays.stream(GuitarSong.values()).map(CH::guitarDisc).toArray(class_1792[]::new)
         );
      ColorProviderRegistry.ITEM.register((class_326)(stack, tintIndex) -> 16777215, new class_1935[]{CH.RUBIE_SPAWN_EGG});
      ModelLoadingPlugin.register(
         ctx -> {
            for (Cx var4x : new Cx[]{
               CH.BONFIE_SPAWN_EGG,
               CH.CHIKU_SPAWN_EGG,
               CH.FEXA_SPAWN_EGG,
               CH.FRENNI_SPAWN_EGG,
               CH.MARIE_SPAWN_EGG,
               CH.ELORA_SPAWN_EGG,
               CH.LUCIA_SPAWN_EGG,
               CH.RUBIE_SPAWN_EGG,
               CH.GOLDIE_SPAWN_EGG,
               CH.MALO_SPAWN_EGG,
               CH.RENAMON_SPAWN_EGG,
               CH.ROXY_SPAWN_EGG,
               CH.MIKO_SPAWN_EGG,
               CH.NILE_SPAWN_EGG,
               CH.SAMMY_SPAWN_EGG,
               CH.POPPI_SPAWN_EGG,
               CH.CELESTIA_SPAWN_EGG,
               CH.BALLORA_SPAWN_EGG,
               CH.FFREDDY_SPAWN_EGG,
               CH.FFOXY_SPAWN_EGG,
               CH.LOLBIT_SPAWN_EGG,
               CH.TANGLE_SPAWN_EGG,
               CH.ANKHA_SPAWN_EGG,
               CH.VILMA_SPAWN_EGG,
               CH.ELIZA_SPAWN_EGG,
               CH.ENNI_SPAWN_EGG,
               CH.FLUTTERSHY_SPAWN_EGG,
               CH.RORRE_SPAWN_EGG,
               CH.TSIRA_SPAWN_EGG,
               CH.ARI_SPAWN_EGG,
               CH.SIERA_SPAWN_EGG,
               CH.MAKIMA_SPAWN_EGG,
               CH.FEMMI_SPAWN_EGG,
               CH.NYX_SPAWN_EGG,
               CH.SKELLIGA_SPAWN_EGG,
               CH.KABOOM_SPAWN_EGG
            }) {
               if (var4x.hasFlatIcon()) {
                  ctx.addModels(new class_2960[]{var4x.guiModelId()});
               }
            }

            for (Cv var8 : new Cv[]{
               CH.BONFIE_PLUSH,
               CH.CHIKU_PLUSH,
               CH.FEXA_PLUSH,
               CH.FRENNI_PLUSH,
               CH.MARIE_PLUSH,
               CH.ELORA_PLUSH,
               CH.LUCIA_PLUSH,
               CH.RUBIE_PLUSH,
               CH.GOLDIE_PLUSH,
               CH.MALO_PLUSH,
               CH.RENAMON_PLUSH,
               CH.ROXY_PLUSH,
               CH.MIKO_PLUSH,
               CH.NILE_PLUSH,
               CH.SAMMY_PLUSH,
               CH.POPPI_PLUSH,
               CH.CELESTIA_PLUSH,
               CH.BALLORA_PLUSH,
               CH.FFREDDY_PLUSH,
               CH.FFOXY_PLUSH,
               CH.LOLBIT_PLUSH,
               CH.TANGLE_PLUSH,
               CH.ANKHA_PLUSH,
               CH.VILMA_PLUSH,
               CH.ELIZA_PLUSH,
               CH.ENNI_PLUSH,
               CH.FLUTTERSHY_PLUSH,
               CH.RORRE_PLUSH,
               CH.TSIRA_PLUSH,
               CH.ARI_PLUSH,
               CH.SIERA_PLUSH,
               CH.MAKIMA_PLUSH,
               CH.FEMMI_PLUSH,
               CH.NYX_PLUSH,
               CH.SKELLIGA_PLUSH,
               CH.KABOOM_PLUSH
            }) {
               ctx.addModels(new class_2960[]{var8.guiModelId()});
            }

            ctx.addModels(HeldItem3D.modelIds());
         }
      );
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (!LicenseManager.isActive()) {
            class_437 var4x = client.field_1755;
            if (var4x != null && !(var4x instanceof LicenseScreen) && !(var4x instanceof class_407)) {
               client.method_1507(new LicenseScreen());
            }
         } else if (client.field_1755 instanceof class_442 && !cI.isVanillaTitle()) {
            client.method_1507(new kp());
         } else if (!ageConfirmed) {
            class_437 var3 = client.field_1755;
            if (var3 instanceof kp || var3 instanceof class_442) {
               Runnable var2 = () -> {
                  ageConfirmed = true;
                  welcomeShown = true;
                  Runnable var2x = () -> client.method_1507(new kE(var3));
                  if (cI.isStartupCreditsSkipped()) {
                     var2x.run();
                  } else {
                     client.method_1507(new hw(var3, var2x));
                  }
               };
               if (cI.isAgeConfirmationRemembered()) {
                  var2.run();
               } else {
                  client.method_1507(new gz(var3, var2));
               }
            }
         } else if (!welcomeShown) {
            class_437 var1 = client.field_1755;
            if (var1 instanceof kp || var1 instanceof class_442) {
               welcomeShown = true;
               client.method_1507(new kE(var1));
            }
         }
      });
      ScreenEvents.AFTER_INIT.register((AfterInit)(client, screen, width, height) -> {
         if (screen instanceof class_442) {
            if (cI.isVanillaTitle()) {
               Screens.getButtons(screen).add(kp.returnButton(height, () -> {
                  cI.setVanillaTitle(false);
                  client.method_1507(new kp());
               }));
            }
         }
      });
      InnerFog.register();
      qW.register();
      ov.register();

      for (class_2248 var4 : bs.MIND_PORTAL) {
         BlockRenderLayerMap.INSTANCE.putBlock(var4, class_1921.method_23583());
      }

      for (class_2248 var13 : bs.PLANTS) {
         BlockRenderLayerMap.INSTANCE.putBlock(var13, class_1921.method_23581());
      }

      KK.register();
      Kk.register();

      for (class_2248 var14 : bs.TALL_DOORS) {
         BlockRenderLayerMap.INSTANCE.putBlock(var14, class_1921.method_23581());
      }

      BlockRenderLayerMap.INSTANCE.putBlock(bs.BODY_PORTAL, class_1921.method_23583());

      for (class_2248 var10 : bk.TRANSLUCENT) {
         BlockRenderLayerMap.INSTANCE.putBlock(var10, class_1921.method_23583());
      }

      BlockRenderLayerMap.INSTANCE
         .putBlocks(
            class_1921.method_23581(),
            new class_2248[]{bs.GLOWING_WEB, bs.DUST_PILE, bs.TRANSISTOR, bs.CAPACITOR, bs.RAM_STICK, bs.GIRL_HOLOGRAM, bs.FESTIVE_CAKE}
         );
      HudRenderCallback.EVENT.register(new nD());
      HudRenderCallback.EVENT.register(nB.get());
      ClientPlayNetworking.registerGlobalReceiver(Ev.AI_REPLY_TEXT, (client, handler, buf, sender) -> {
         int var4x = buf.readInt();
         class_2561 var5 = buf.method_10808();
         class_2561 var6 = buf.method_10808();
         boolean var7 = buf.readBoolean();
         boolean var8 = buf.readBoolean();
         boolean var9 = buf.readBoolean();
         client.execute(() -> {
            if (!oM.active()) {
               if (var8) {
                  String var7x = var6.getString();
                  CompanionVariant var8x = variantOf(client, var4x);
                  if (!rs.speak(var7x, var8x)) {
                     rk.speak(var7x, var8x);
                  }
               }

               if (var7) {
                  nB.show(var4x, var5, var6, var9);
               }
            }
         });
      });
      dc.init();
      dp.init();
      dH.init();
      do.init();
      db.init();
      cs.init();
      cP.init();
      cA.init();
      nA.init();
      cI.load();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         pc.tick(client);
         ph.tick(client);
         px.tick(client);
         qW.tick(client);
         qe.tick(client);
         pk.tick(client);
         cI.flush();
      });
      rf.init();
      rb.init();
      rt.init();
      dw.init();
      FrenniNoseClient.register();
      oA.init();
      nH.register();
      Ej.init();
      da.rkblemqzyeujkdpw();
      dA.init();
      dh.init();
      dg.init();
      ni.register();
      ei.register();
      dX.register();
      ex.init();
      oM.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.PRELUDE_BEGIN, (client, handler, buf, sender) -> {
         int var4x = buf.method_10816();
         byte var5 = buf.readByte();
         int var6 = buf.method_10816();
         client.execute(() -> oM.begin(var4x, var5, var6));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.DISMANTLE_BEGIN, (client, handler, buf, sender) -> {
         int var4x = buf.method_10816();
         String var5 = buf.method_10800(32);
         int var6 = Math.min(3, buf.method_10816());
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var6; var8++) {
            var7.add(buf.method_10800(128));
         }

         client.execute(() -> oM.beginDismantle(var4x, var5, var7));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.PRELUDE_END, (client, handler, buf, sender) -> client.execute(oM::abort));
      oP.register();
      ClientPlayNetworking.registerGlobalReceiver(Ev.SCENE_BEGIN, (client, handler, buf, sender) -> {
         int var4x = buf.method_10816();
         boolean var5 = buf.isReadable() && buf.readBoolean();
         client.execute(() -> oP.begin(var4x, var5));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.SCENE_STAGE_FADE, (client, handler, buf, sender) -> client.execute(oP::stageFade));
      ClientPlayNetworking.registerGlobalReceiver(Ev.SCENE_END, (client, handler, buf, sender) -> client.execute(oP::finish));
      class_3929.method_17542(Hf.ACCESSORIES, gd::new);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> dA.forget());
   }

   private static int readMenuPayload(class_2540 buf) {
      int var1 = buf.readInt();
      float var2 = buf.readFloat();
      float var3 = buf.readFloat();
      float var4 = buf.readFloat();
      float var5 = buf.readFloat();
      BonfieMode var6 = BonfieMode.byId(buf.readByte());
      BonfieFollowPolicy var7 = BonfieFollowPolicy.byId(buf.readByte());
      boolean var8 = buf.readBoolean();
      buf.readBoolean();
      BonfieGatherTask var9 = BonfieGatherTask.byId(buf.readByte());
      BonfieCareTask var10 = BonfieCareTask.byId(buf.readByte());
      BonfieWanderRange var11 = BonfieWanderRange.byId(buf.readByte());
      boolean var12 = buf.readBoolean();
      boolean var13 = buf.readBoolean();
      boolean var14 = buf.readBoolean();
      byte var15 = buf.readByte();
      boolean var16 = buf.readBoolean();
      boolean var17 = buf.readBoolean();
      boolean var18 = buf.readBoolean();
      boolean var19 = buf.readBoolean();
      boolean var20 = buf.readBoolean();
      HomeFocus var21 = HomeFocus.byIndex(buf.readByte());
      GirlSoftware var22 = GirlSoftware.byVersion(buf.readByte());
      cH.setChatVerbosity(ChatVerbosity.byIndex(buf.readByte()));
      cH.setAutonomous(var1, buf.readBoolean());
      cH.setDailyRoutine(buf.readBoolean());
      cH.setFreeWill(buf.readBoolean());
      RelationshipStage var23 = RelationshipStage.values()[Math.floorMod(buf.readByte(), RelationshipStage.values().length)];
      cH.setAiState(buf.readByte());
      cH.setVoiceReply(buf.readBoolean());
      cH.setDeepTalk(buf.readBoolean());
      cH.setSpend(buf.readLong(), buf.readLong(), buf.readBoolean());
      int var24 = buf.method_10816();
      int var25 = buf.method_10816();
      int var26 = buf.method_10816();
      dd.setDrainFrozen(buf.readBoolean());
      dd.accept(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26
      );
      return var1;
   }

   private static int rowExtras(int entityId) {
      return Objects.hash(
         cH.getChatVerbosity(),
         cH.isVoiceReply(),
         cH.isDeepTalk(),
         cH.getAiState(),
         cH.hasFreeWill(entityId),
         cH.isAutonomous(entityId),
         cH.isOnDailyRoutine(entityId)
      );
   }

   private static CompanionVariant variantOf(class_310 client, int entityId) {
      return client.field_1687 != null && client.field_1687.method_8469(entityId) instanceof xY var2 ? var2.getVariant() : null;
   }
}
