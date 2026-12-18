package ru.bonfiemod.obf;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1109;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_342;
import net.minecraft.class_3468;
import net.minecraft.class_407;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import org.lwjgl.glfw.GLFW;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.sound.BonfieSong;
import ru.bonfiemod.world.BodyFactory;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.util.Objects;
import net.minecraft.class_1044;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1935;
import net.minecraft.class_364;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Ep;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.cw;
import ru.bonfiemod.obf.cx;
import ru.bonfiemod.obf.cy;
import ru.bonfiemod.obf.dd;
import ru.bonfiemod.obf.di;
import ru.bonfiemod.obf.dj;
import ru.bonfiemod.obf.dv;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.ir;
import ru.bonfiemod.obf.jS;
import ru.bonfiemod.obf.jT;
import ru.bonfiemod.obf.jU;
import ru.bonfiemod.obf.jV;
import ru.bonfiemod.obf.jW;
import ru.bonfiemod.obf.jX;
import ru.bonfiemod.obf.jY;
import ru.bonfiemod.obf.jZ;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;
import ru.bonfiemod.obf.ka;
import ru.bonfiemod.obf.lk;
import ru.bonfiemod.obf.ma;
import ru.bonfiemod.obf.mu;
import ru.bonfiemod.obf.pY;
import ru.bonfiemod.obf.pZ;
import ru.bonfiemod.obf.pc;
import ru.bonfiemod.obf.pu;
import ru.bonfiemod.obf.qa;
import ru.bonfiemod.obf.qb;
import ru.bonfiemod.obf.qc;
import ru.bonfiemod.obf.qe;
import ru.bonfiemod.obf.qg;
import ru.bonfiemod.obf.qh;
import ru.bonfiemod.obf.qi;

public final class kb extends class_437 {
   static final int ICON_W = 66;
   boolean calculatorFresh;
   qh draggedScreenshot;
   qb profile;
   jY selectedPaintTool;
   int bootTicks;
   int mailSelected;
   int nextSystemEventTick;
   int antivirusProgress;
   jU browserTemper;
   class_342 terminalField;
   int draggedAppY;
   int snakeDy;
   double calculatorStored;
   double screenshotPressY;
   int pendingSnakeDx;
   static final int ICON_GAP_X = 5;
   iV palette;
   int lastSystemEvent;
   boolean draggingTrackScrollbar;
   int farmRefresh;
   final Set<Path> failedScreenshotTextures;
   boolean antivirusScanning;
   double appPressY;
   class_342 reminderTime;
   boolean draggingMusicVolume;
   int listOffset;
   boolean paintEditing;
   String calculator;
   static final int[] PAINT_COLORS = new int[]{-15394782, -725515, -1548902, -6659112, -10172455, -1000103, -10107005, -2007979};
   int ticks;
   final Random snakeRandom;
   static final int ICON_GAP_Y = 4;
   boolean appDragMoved;
   jV paintAnchor;
   final Deque<jV> snake;
   jV snakeFood;
   boolean cursorHidden;
   static final int ICON_H = 45;
   int snakeTick;
   String toast = "";
   qh viewedScreenshot;
   boolean browserLinkHold;
   jU browserLook;
   boolean requestedStats;
   double screenshotPressX;
   class_342 mailBody;
   final Deque<String> paintUndo;
   int snakeDx;
   static final DateTimeFormatter FILE_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
   List<qh> screenshots;
   class_342 reminderText;
   final Deque<String> paintRedo;
   int knownUnread;
   int draggedAppX;
   class_342 notesField;
   jT app;
   class_342 reminderDate;
   int shutdownTicks;
   static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
   int appGrabX;
   int appGrabY;
   class_342 mailSubject;
   boolean paintGallery;
   boolean screenshotDragMoved;
   int mailRecipient;
   final int entityId;
   int pendingSnakeDy;
   static final String[] SYSTEM_EVENT_KEYS = new String[]{
      "bonfie.system.event.cache",
      "bonfie.system.event.drivers",
      "bonfie.system.event.memory",
      "bonfie.system.event.backup",
      "bonfie.system.event.network",
      "bonfie.system.event.antivirus",
      "bonfie.system.event.index",
      "bonfie.system.event.calibration"
   };
   int toastTicks;
   int appPage;
   jV paintLast;
   GirlEntity girl;
   String paintBeforeEdit;
   int screenshotTextureSerial;
   boolean mailOutbox;
   int focusHeartbeat;
   final List<String> terminalLines;
   static final int SHUTDOWN_TICKS = 140;
   int snakeScore;
   char calculatorOperation;
   static final int TASKBAR_H = 24;
   int selectedPaintColor;
   double appPressX;
   mu browser;
   boolean opened;
   static final int BOOT_TICKS = 72;
   jT pressedApp;
   static final DateTimeFormatter REMINDER_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
   final Map<Path, jZ> screenshotTextures;
   static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
   boolean snakeAlive;

   static int farmColor(BodyFactory factory) {
      return switch (factory) {
         case IRON -> -7416088;
         case GOLD -> -14257;
         case DIAMOND -> -10097187;
         case COAL -> -6577750;
         case CRYPTO -> -10099314;
      };
   }

   int windowY() {
      return Math.max(5, (this.field_22790 - 24 - this.windowH()) / 2);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      if (this.shutdownTicks >= 0) {
         this.renderShutdown(ctx);
         this.drawCursor(ctx, mouseX, mouseY);
      } else if (this.bootTicks < 72) {
         this.renderBoot(ctx, mouseX, mouseY);
         this.drawCursor(ctx, mouseX, mouseY);
      } else {
         this.renderWallpaper(ctx);
         if (this.app == null) {
            this.renderDesktop(ctx, mouseX, mouseY);
         } else {
            this.renderWindow(ctx, mouseX, mouseY);
         }

         this.renderNowPlaying(ctx, mouseX, mouseY);
         this.renderTaskbar(ctx, mouseX, mouseY);
         super.method_25394(ctx, mouseX, mouseY, delta);
         this.renderToast(ctx);
         if (this.draggedScreenshot != null && this.screenshotDragMoved) {
            this.renderDraggedScreenshot(ctx, mouseX, mouseY);
         }

         this.drawCursor(ctx, mouseX, mouseY);
      }
   }

   void renderNowPlaying(class_332 ctx, int mouseX, int mouseY) {
      if (pu.isActive() && this.profile != null) {
         jW var4 = this.musicPanelBounds();
         int var5 = var4.x();
         int var6 = var4.y();
         int var7 = var4.w();
         int var8 = var4.h();
         ctx.method_25296(var5, var6, var5 + var7, var6 + var8, kN.alpha(this.palette.accentDim(), 232), -250999532);
         kN.outline(ctx, var5, var6, var7, var8, kN.alpha(this.palette.accent(), 175));
         kN.glyph(ctx, kL.MUSIC, var5 + 8, var6 + 7, 10, this.palette.accent());
         List<ka> var9 = this.tracks();
         Object var10 = var9.isEmpty()
            ? class_2561.method_43471("bonfie.system.app.player")
            : ((ka)var9.get(Math.floorMod(this.profile.selectedTrack, var9.size()))).title();
         kN.text(ctx, this.field_22793, (class_2561)var10, var5 + 24, var6 + 6, var7 - 31, this.palette.title());
         boolean var11 = inside(mouseX, mouseY, var5 + 7, var6 + 24, 20, 18);
         boolean var12 = inside(mouseX, mouseY, var5 + 31, var6 + 24, 20, 18);
         this.smallButton(
            ctx,
            var5 + 7,
            var6 + 24,
            20,
            18,
            pu.isPaused() ? kL.PLAY : kL.MINUS,
            var11,
            class_2561.method_43471(pu.isPaused() ? "bonfie.system.music.resume" : "bonfie.system.music.pause")
         );
         this.smallButton(ctx, var5 + 31, var6 + 24, 20, 18, kL.CLOSE, var12, class_2561.method_43471("bonfie.system.stop"));
         int var13 = var5 + 61;
         int var14 = Math.max(45, var7 - 70);
         int var15 = var6 + 34;
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43469("bonfie.system.music.volume", new Object[]{this.profile.musicVolume}),
            var13,
            var6 + 20,
            var14,
            this.palette.subtitle()
         );
         ctx.method_25294(var13, var15, var13 + var14, var15 + 5, -786751446);
         int var16 = Math.round(var14 * this.profile.musicVolume / 100.0F);
         ctx.method_25294(var13, var15, var13 + var16, var15 + 5, this.palette.accent());
         int var17 = var13 + var16;
         ctx.method_25294(
            var17 - 2,
            var15 - 2,
            var17 + 3,
            var15 + 7,
            inside(mouseX, mouseY, var13 - 3, var15 - 4, var14 + 6, 13) ? this.palette.title() : this.palette.accent()
         );
      }
   }

   int iconRows() {
      return 6;
   }

   void closeApp() {
      if (this.browser != null) {
         this.browser.silence();
      }

      this.finishPaintEdit();
      this.paintGallery = false;
      this.commitCurrentFields();
      this.app = null;
      this.appPage = 0;
      this.listOffset = 0;
      this.draggedScreenshot = null;
      this.viewedScreenshot = null;
      this.draggingTrackScrollbar = false;
      this.method_41843();
   }

   void renderListPager(class_332 class_3322, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = Math.max(1, (n4 + n5 - 1) / n5);
        int n9 = Math.min(n8 - 1, this.listOffset / Math.max(1, n5));
        this.smallButton(class_3322, n, n2, 24, 18, kL.BACK, kb.inside(n6, n7, n, n2, 24, 18), (class_2561)class_2561.method_43471((String)"bonfie.system.previous"));
        this.smallButton(class_3322, n + Math.max(28, n3 - 24), n2, 24, 18, kL.NEXT, kb.inside(n6, n7, n + Math.max(28, n3 - 24), n2, 24, 18), (class_2561)class_2561.method_43471((String)"bonfie.system.next"));
        if (n3 > 64) {
            class_3322.method_25300(this.field_22793, (String)((Object)(((int)(n9 + 1)) + "/" + ((int)n8))), n + n3 / 2, n2 + 5, this.palette.subtitle());
        }
    }

   void renderTaskbar(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.field_22790 - 24;
      ctx.method_25296(0, var4, this.field_22789, this.field_22790, -267710955, kN.mix(-99543776, this.palette.panelBot(), 0.28F));
      ctx.method_25294(0, var4, this.field_22789, var4 + 1, kN.alpha(this.palette.accent(), 90));
      boolean var5 = inside(mouseX, mouseY, 4, var4 + 3, 82, 18);
      ctx.method_25294(4, var4 + 3, 86, this.field_22790 - 3, var5 ? kN.alpha(this.palette.accentDim(), 160) : 1780820533);
      kN.outline(ctx, 4, var4 + 3, 82, 18, kN.alpha(this.palette.accent(), var5 ? 180 : 80));
      kN.glyph(ctx, this.girl == null ? kL.ROBOT : kN.specialtyGlyph(this.girl), 10, var4 + 7, 10, this.palette.accent());
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.start"), 25, var4 + 7, 57, this.palette.title());
      if (this.app != null) {
         int var6 = Math.min(150, Math.max(72, this.field_22793.method_27525(this.app.title()) + 27));
         ctx.method_25294(92, var4 + 3, 92 + var6, this.field_22790 - 3, kN.alpha(this.palette.accentDim(), 80));
         kN.glyph(ctx, this.app.glyph, 98, var4 + 7, 10, this.palette.accent());
         kN.text(ctx, this.field_22793, this.app.title(), 114, var4 + 7, var6 - 20, this.palette.label());
      }

      LocalDateTime var8 = LocalDateTime.now();
      byte var7 = 82;
      kN.text(ctx, this.field_22793, class_2561.method_43470(CLOCK.format(var8)), this.field_22789 - var7 + 6, var4 + 3, var7 - 10, this.palette.title());
      kN.text(ctx, this.field_22793, class_2561.method_43470(DATE.format(var8)), this.field_22789 - var7 + 6, var4 + 13, var7 - 10, this.palette.subtitle());
   }

   int clampDesktopX(int x) {
      return Math.max(4, Math.min(Math.max(4, this.field_22789 - this.desktopIconW() - 4), x));
   }

   void floodPaint(int startX, int startY, int color) {
      int var4 = this.paintIndex(startX, startY);
      int var5 = Math.floorMod(color, PAINT_COLORS.length);
      if (var4 != var5) {
         boolean[] var6 = new boolean[160];
         ArrayDeque<jV> var7 = new ArrayDeque();
         var7.addLast(new jV(startX, startY));

         while (!var7.isEmpty()) {
            jV var8 = (jV)var7.removeFirst();
            int var9 = var8.x();
            int var10 = var8.y();
            if (var9 >= 0 && var9 < 16 && var10 >= 0 && var10 < 10) {
               int var11 = var10 * 16 + var9;
               if (!var6[var11] && this.paintIndex(var9, var10) == var4) {
                  var6[var11] = true;
                  this.setPaintRaw(var9, var10, var5);
                  var7.addLast(new jV(var9 - 1, var10));
                  var7.addLast(new jV(var9 + 1, var10));
                  var7.addLast(new jV(var9, var10 - 1));
                  var7.addLast(new jV(var9, var10 + 1));
               }
            }
         }
      }
   }

   jU browserField(int x, int y, int w, String value, String placeholder) {
      class_5250 var6 = class_2561.method_43470(placeholder);
      jU var7 = new jU(this.field_22793, x, y, Math.max(40, w), 16, var6);
      var7.method_1880(80);
      var7.method_1852(value == null ? "" : value);
      var7.method_47404(var6);
      var7.method_1858(false);
      var7.method_1868(-3626);
      var7.method_1860(-7695448);
      return (jU)this.method_37063(var7);
   }

   qa savePaintCanvas(boolean notify) {
      this.finishPaintEdit();
      this.ensurePaintData();
      qa var2 = this.currentPainting();
      if (var2 == null) {
         var2 = new qa(this.profile.nextPaintingId++, this.profile.nextPaintingNumber++, this.profile.paint, System.currentTimeMillis());
         this.profile.paintings.add(var2);
         this.profile.activePaintingId = var2.id;
      } else {
         var2.data = this.profile.paint;
         var2.modifiedAt = System.currentTimeMillis();
      }

      qe.changed();
      qe.save();
      if (notify) {
         this.showToast(
            class_2561.method_43469("bonfie.system.paint.saved", new Object[]{class_2561.method_43469("bonfie.system.paint.canvas", new Object[]{var2.number})})
               .getString()
         );
      }

      return var2;
   }

   jZ screenshotTexture(qh qh2) {
        Path path = qh2.path().toAbsolutePath().normalize();
        jZ jZ2 = this.screenshotTextures.get(path);
        if (jZ2 != null) {
            return jZ2;
        }
        if (this.failedScreenshotTextures.contains(path) || !Files.isRegularFile(path, new LinkOption[0])) {
            return null;
        }
        class_1011 class_10112 = null;
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            jZ jZ3;
            block20: {
                class_1011 class_10113 = class_1011.method_4309((InputStream)inputStream);
                try {
                    class_2960 class_29602;
                    int n = class_10113.method_4307();
                    int n2 = class_10113.method_4323();
                    float f = Math.min(1.0f, 512.0f / (float)Math.max(n, n2));
                    int n3 = Math.max(1, Math.round((float)n * f));
                    int n4 = Math.max(1, Math.round((float)n2 * f));
                    class_10112 = new class_1011(class_10113.method_4318(), n3, n4, false);
                    if (n3 == n && n4 == n2) {
                        class_10112.method_4317(class_10113);
                    } else {
                        class_10113.method_4300(0, 0, n, n2, class_10112);
                    }
                    if (this.screenshotTextures.size() >= 24) {
                        Map.Entry<Path, jZ> oldEntry = this.screenshotTextures.entrySet().iterator().next();
                        this.field_22787.method_1531().method_4615(oldEntry.getValue().id());
                        this.screenshotTextures.remove(oldEntry.getKey());
                    }
                    class_29602 = new class_2960("bonfie", (String)((Object)("system_screenshot/" + ((String)Integer.toUnsignedString(path.toString().hashCode())) + "_" + ((int)this.screenshotTextureSerial++))));
                    this.field_22787.method_1531().method_4616(class_29602, (class_1044)new class_1043(class_10112));
                    class_10112 = null;
                    jZ jZ4 = new jZ(class_29602, n3, n4);
                    this.screenshotTextures.put(path, jZ4);
                    jZ3 = jZ4;
                    if (class_10113 == null) break block20;
                }
                catch (Throwable throwable) {
                    if (class_10113 != null) {
                        try {
                            class_10113.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                class_10113.close();
            }
            return jZ3;
        }
        catch (Exception exception) {
            if (class_10112 != null) {
                class_10112.close();
            }
            this.failedScreenshotTextures.add(path);
            System.err.println((String)((Object)("[Bonfie] Снимок не читается: " + ((Path)path) + " — " + ((Exception)exception))));
            return null;
        }
    }

   void clearPaintHistory() {
      this.paintUndo.clear();
      this.paintRedo.clear();
      this.paintEditing = false;
      this.paintBeforeEdit = null;
      this.paintAnchor = null;
      this.paintLast = null;
   }

   void renderReminders(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      this.actionButton(
         ctx,
         var4 + 8,
         var5 + 77,
         Math.max(92, var6 - 112),
         20,
         this.profile.reminderSound ? kL.VOICE : kL.MINUS,
         class_2561.method_43471(this.profile.reminderSound ? "bonfie.system.reminders.sound_on" : "bonfie.system.reminders.sound_off"),
         inside(mouseX, mouseY, var4 + 8, var5 + 77, Math.max(92, var6 - 112), 20),
         true
      );
      this.actionButton(
         ctx,
         var4 + var6 - 96,
         var5 + 77,
         88,
         20,
         kL.PLUS,
         class_2561.method_43471("bonfie.system.reminders.create"),
         inside(mouseX, mouseY, var4 + var6 - 96, var5 + 77, 88, 20),
         true
      );
      ctx.method_25294(var4 + 8, var5 + 104, var4 + var6 - 8, var5 + 105, kN.alpha(this.palette.accent(), 55));
      List<qc> var8 = this.profile.upcoming();
      int var9 = var5 + 112;
      int var10 = Math.max(1, (var7 - 120) / 24);

      for (int var11 = 0; var11 < Math.min(var10, var8.size()); var11++) {
         qc var12 = (qc)var8.get(var11);
         kN.surface(ctx, var4 + 8, var9, var6 - 16, 21, this.palette, 0.08F, false);
         kN.glyph(ctx, kL.CLOCK, var4 + 14, var9 + 6, 9, this.palette.accent());
         String var13 = REMINDER_FORMAT.format(Instant.ofEpochMilli(var12.atMillis).atZone(ZoneId.systemDefault()).toLocalDateTime());
         kN.text(ctx, this.field_22793, class_2561.method_43470(var13), var4 + 29, var9 + 5, 89, this.palette.subtitle());
         kN.text(ctx, this.field_22793, class_2561.method_43470(var12.text), var4 + 121, var9 + 5, var6 - 137, this.palette.label());
         var9 += 24;
      }

      if (var8.isEmpty()) {
         kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.reminders.empty"), var4 + 10, var5 + 119, var6 - 20, this.palette.subtitle());
      }
   }

   void ensurePaintData() {
      if (this.profile.paint == null || this.profile.paint.length() != 160) {
         this.profile.paint = "0".repeat(160);
      }
   }

   public kb(int entityId) {
      super(class_2561.method_43471("bonfie.system.title"));
      this.lastSystemEvent = -1;
      this.shutdownTicks = -1;
      this.screenshots = List.of();
      this.screenshotTextures = new HashMap<>();
      this.failedScreenshotTextures = new HashSet<>();
      this.mailSelected = -1;
      this.selectedPaintColor = 2;
      this.selectedPaintTool = jY.PENCIL;
      this.paintUndo = new ArrayDeque<>();
      this.paintRedo = new ArrayDeque<>();
      this.calculator = "0";
      this.calculatorFresh = true;
      this.snake = new ArrayDeque<>();
      this.snakeRandom = new Random();
      this.snakeFood = new jV(12, 7);
      this.snakeDx = 1;
      this.pendingSnakeDx = 1;
      this.terminalLines = new ArrayList<>();
      this.entityId = entityId;
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (this.app == jT.BROWSER && button == 0 && this.browser().drag(mouseX, mouseY)) {
         return true;
      } else if (this.app == jT.PAINT && this.paintEditing && button == 0) {
         jV var10 = this.paintCellAt(mouseX, mouseY, true);
         if (var10 != null) {
            this.updatePaintGesture(var10);
         }

         return true;
      } else if (this.pressedApp != null && button == 0) {
         if (!this.appDragMoved && Math.hypot(mouseX - this.appPressX, mouseY - this.appPressY) >= 3.0) {
            this.appDragMoved = true;
         }

         if (this.appDragMoved) {
            this.draggedAppX = this.clampDesktopX((int)Math.round(mouseX) - this.appGrabX);
            this.draggedAppY = this.clampDesktopY((int)Math.round(mouseY) - this.appGrabY);
         }

         return true;
      } else if (this.draggingMusicVolume && button == 0) {
         this.updateMusicVolume(mouseX);
         return true;
      } else if (this.draggingTrackScrollbar && button == 0 && this.app == jT.PLAYER) {
         this.updateTrackScroll(mouseY, this.tracks().size(), this.playerVisibleRows(this.contentH()));
         return true;
      } else if (this.draggedScreenshot != null && button == 0) {
         if (!this.screenshotDragMoved && Math.hypot(mouseX - this.screenshotPressX, mouseY - this.screenshotPressY) >= 3.0) {
            this.screenshotDragMoved = true;
         }

         return true;
      } else {
         return super.method_25403(mouseX, mouseY, button, deltaX, deltaY);
      }
   }

   List<ka> tracks() {
      ArrayList<ka> var1 = new ArrayList();

      for (BonfieSong var5 : BonfieSong.values()) {
         var1.add(new ka(class_2561.method_43471(var5.getNameKey()), var5.getSound()));
      }

      for (GuitarSong var9 : GuitarSong.values()) {
         var1.add(new ka(class_2561.method_43471(var9.titleKey()), var9.sound()));
      }

      var1.add(new ka(class_2561.method_43471("bonfie.system.track.tank"), Hn.GAME_TANK_THEME));
      var1.add(new ka(class_2561.method_43471("bonfie.system.track.runner_menu"), Hn.GAME_RUNNER_MAIN));
      var1.add(new ka(class_2561.method_43471("bonfie.system.track.runner"), Hn.GAME_RUNNER_THEME));
      var1.add(new ka(class_2561.method_43471("bonfie.system.track.touch"), Hn.TOUCH_MODE_MUSIC));
      var1.add(new ka(class_2561.method_43471("bonfie.system.track.touch_2"), Hn.TOUCH_MODE_MUSIC_2));
      return var1;
   }

   static String relativeTime(long millis) {
      long var2 = Math.max(0L, (System.currentTimeMillis() - millis) / 1000L);
      if (var2 < 60L) {
         return class_2561.method_43471("bonfie.system.time.now").getString();
      } else if (var2 < 3600L) {
         return class_2561.method_43469("bonfie.system.time.minutes", new Object[]{var2 / 60L}).getString();
      } else {
         return var2 < 86400L
            ? class_2561.method_43469("bonfie.system.time.hours", new Object[]{var2 / 3600L}).getString()
            : class_2561.method_43469("bonfie.system.time.days", new Object[]{var2 / 86400L}).getString();
      }
   }

   void saveNotes() {
      if (this.notesField != null) {
         this.profile.notes = this.notesField.method_1882();
         qe.changed();
         qe.save();
         this.showToast(class_2561.method_43471("bonfie.system.notes.saved").getString());
      }
   }

   void renderDraggedScreenshot(class_332 ctx, int mouseX, int mouseY) {
      String var4 = this.draggedScreenshot.name();
      int var5 = Math.min(180, Math.max(90, this.field_22793.method_1727(var4) + 24));
      ctx.method_25294(mouseX + 8, mouseY + 8, mouseX + 8 + var5, mouseY + 29, -451273433);
      kN.outline(ctx, mouseX + 8, mouseY + 8, var5, 21, this.palette.accent());
      kN.glyph(ctx, kL.EYE, mouseX + 14, mouseY + 14, 9, this.palette.accent());
      kN.text(ctx, this.field_22793, class_2561.method_43470(var4), mouseX + 29, mouseY + 12, var5 - 25, this.palette.label());
   }

   int paintIndex(String data, int x, int y) {
      int var4 = y * 16 + x;
      if (data != null && var4 >= 0 && var4 < data.length()) {
         int var5 = Character.digit(data.charAt(var4), 16);
         return var5 < 0 ? 0 : Math.floorMod(var5, PAINT_COLORS.length);
      } else {
         return 0;
      }
   }

   int unreadMail() {
      return (int)this.profile.inbox.stream().filter(mail -> !mail.read).count();
   }

   String calculatorKeyAt(double mouseX, double mouseY) {
      int var5 = this.contentX();
      int var6 = this.contentY();
      int var7 = this.contentW();
      int var8 = this.contentH();
      int var9 = Math.min(246, var7 - 18);
      int var10 = var5 + (var7 - var9) / 2;
      byte var11 = 3;
      int var12 = (var9 - var11 * 3) / 4;
      int var13 = Math.max(18, Math.min(27, (var8 - 49 - var11 * 4) / 5));
      int var14 = var6 + 42;
      String[][] var15 = new String[][]{{"C", "⌫", "÷", "×"}, {"7", "8", "9", "−"}, {"4", "5", "6", "+"}, {"1", "2", "3", "="}, {"0", ".", "±", "="}};

      for (int var16 = 0; var16 < var15.length; var16++) {
         for (int var17 = 0; var17 < 4; var17++) {
            if (var16 != 4 || var17 != 3) {
               int var18 = var15[var16][var17].equals("=") && var16 == 3 ? var13 * 2 + var11 : var13;
               int var19 = var10 + var17 * (var12 + var11);
               int var20 = var14 + var16 * (var13 + var11);
               if (inside(mouseX, mouseY, var19, var20, var12, var18)) {
                  return var15[var16][var17];
               }
            }
         }
      }

      return null;
   }

   void syncBrowserFields(mu page) {
      if (!page.formLive()) {
         this.dropBrowserFields();
      } else {
         if (this.browserTemper == null || this.browserLook == null) {
            this.dropBrowserFields();
            this.browserTemper = this.browserField(page.temperX(), page.temperY(), page.temperW(), page.temperDraft(), page.english() ? "temper" : "нрав");
            this.browserLook = this.browserField(page.lookX(), page.lookY(), page.lookW(), page.lookDraft(), page.english() ? "look" : "облик");
         }

         this.placeBrowserField(this.browserTemper, page.temperX(), page.temperY(), page.temperW(), page);
         this.placeBrowserField(this.browserLook, page.lookX(), page.lookY(), page.lookW(), page);
         page.rememberDraft(this.browserTemper.method_1882(), this.browserLook.method_1882());
      }
   }

   void createAppFields() {
      int var1 = this.contentX();
      int var2 = this.contentY();
      int var3 = this.contentW();
      int var4 = this.contentH();
      if (this.app == jT.NOTES) {
         this.notesField = this.field(var1 + 8, var2 + 27, var3 - 78, 20, this.profile.notes, 2048, class_2561.method_43471("bonfie.system.notes.placeholder"));
      } else if (this.app == jT.REMINDERS) {
         LocalDateTime var5 = LocalDateTime.now().plusHours(1L).withSecond(0).withNano(0);
         this.reminderText = this.field(var1 + 8, var2 + 27, var3 - 16, 20, "", 160, class_2561.method_43471("bonfie.system.reminders.text"));
         this.reminderDate = this.field(
            var1 + 8, var2 + 52, Math.max(90, (var3 - 24) / 2), 20, DATE.format(var5), 10, class_2561.method_43471("bonfie.system.reminders.date")
         );
         this.reminderTime = this.field(
            var1 + 16 + Math.max(90, (var3 - 24) / 2),
            var2 + 52,
            Math.max(56, var3 - 24 - Math.max(90, (var3 - 24) / 2)),
            20,
            CLOCK.format(var5),
            5,
            class_2561.method_43471("bonfie.system.reminders.time")
         );
      } else if (this.app == jT.TERMINAL) {
         this.terminalField = this.field(var1 + 8, var2 + var4 - 26, var3 - 16, 18, "", 120, class_2561.method_43471("bonfie.system.terminal.command"));
         this.method_48265(this.terminalField);
      } else if (this.app == jT.MAIL) {
         this.mailSubject = this.field(var1 + 8, var2 + var4 - 51, var3 - 104, 18, "", 80, class_2561.method_43471("bonfie.system.mail.subject"));
         this.mailBody = this.field(var1 + 8, var2 + var4 - 27, var3 - 104, 18, "", 320, class_2561.method_43471("bonfie.system.mail.body"));
      }
   }

   int desktopIconH() {
      return Math.max(25, Math.min(45, (this.field_22790 - 24 - 39 - 20) / 6));
   }

   void renderMail(class_332 class_3322, int n, int n2) {
        Object object;
        boolean bl;
        int n3 = this.contentX();
        int n4 = this.contentY();
        int n5 = this.contentW();
        int n6 = this.contentH();
        int n7 = Math.max(60, Math.min(115, n5 / 3));
        this.tabButton(class_3322, n3 + 8, n4 + 6, n7 - 6, (class_2561)class_2561.method_43471((String)"bonfie.system.mail.inbox"), !this.mailOutbox, this.unreadMail());
        this.tabButton(class_3322, n3 + n7 + 4, n4 + 6, n7 - 6, (class_2561)class_2561.method_43471((String)"bonfie.system.mail.outbox"), this.mailOutbox, 0);
        List<pZ> list = this.mailOutbox ? this.profile.outbox : this.profile.inbox;
        int n8 = n4 + 31;
        int n9 = n4 + n6 - 80;
        int n10 = Math.max(22, n9 - n8 - 42);
        int n11 = Math.max(1, n10 / 22);
        int n12 = Math.min(list.size(), this.listOffset + n11);
        boolean bl2 = bl = this.mailSelected >= 0 && this.mailSelected < list.size();
        if (list.isEmpty()) {
            kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.system.mail.empty"), n3 + 10, n8 + 10, n5 - 20, this.palette.subtitle());
        } else if (bl) {
            object = list.get(this.mailSelected);
            int n13 = Math.max(34, n9 - n8 - 5);
            kN.surface(class_3322, n3 + 8, n8, n5 - 16, n13, this.palette, 0.16f, false);
            kN.glyph(class_3322, kL.CHAT, n3 + 15, n8 + 9, 11, this.palette.accent());
            kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43470((String)((Object)(((String)(this.mailOutbox ? "\u2192 " : "\u2190 ")) + (((pZ)object).from) + ": " + (((pZ)object).subject)))), n3 + 33, n8 + 6, n5 - 78, this.palette.title());
            String string = FILE_DATE.format(Instant.ofEpochMilli(((pZ)object).sentAt).atZone(ZoneId.systemDefault()));
            kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43470((String)string), n3 + 33, n8 + 18, n5 - 78, this.palette.subtitle());
            boolean bl3 = kb.inside(n, n2, n3 + n5 - 35, n8 + 5, 23, 18);
            this.smallButton(class_3322, n3 + n5 - 35, n8 + 5, 23, 18, kL.BACK, bl3, (class_2561)class_2561.method_43471((String)"bonfie.system.mail.back"));
            class_3322.method_25294(n3 + 14, n8 + 33, n3 + n5 - 14, n8 + 34, kN.alpha(this.palette.accent(), 45));
            this.drawWrapped(class_3322, (class_2561)class_2561.method_43470((String)qg.resolveLegacyText(((pZ)object).body)), n3 + 15, n8 + 41, n5 - 30, Math.max(18, n13 - 48), this.palette.label());
        } else {
            for (int i = this.listOffset; i < n12; ++i) {
                pZ pZ2 = list.get(i);
                int n14 = n8 + (i - this.listOffset) * 22;
                kN.surface(class_3322, n3 + 8, n14, n5 - 16, 19, this.palette, 0.1f, false);
                kN.glyph(class_3322, pZ2.read || this.mailOutbox ? kL.CHAT : kL.ALERT, n3 + 14, n14 + 5, 9, pZ2.read || this.mailOutbox ? this.palette.accent() : -998306);
                class_5250 class_52502 = class_2561.method_43470((String)((Object)(((String)(this.mailOutbox ? "\u2192 " : "\u2190 ")) + (pZ2.from) + ": " + (pZ2.subject))));
                kN.text(class_3322, this.field_22793, (class_2561)class_52502, n3 + 29, n14 + 5, n5 - 45, this.palette.label());
            }
        }
        class_3322.method_25294(n3 + 8, n9, n3 + n5 - 8, n9 + 1, kN.alpha(this.palette.accent(), 60));
        List<qb> contacts = this.contacts();
        class_5250 class_52503 = contacts.isEmpty() ? class_2561.method_43471((String)"bonfie.system.mail.no_recipient") : class_2561.method_43469((String)"bonfie.system.mail.to", (Object[])new Object[]{contacts.get((int)Math.floorMod((int)this.mailRecipient, (int)contacts.size())).name});
        this.actionButton(class_3322, n3 + 8, n9 + 5, Math.max(92, n5 - 112), 18, kL.PERSON, (class_2561)class_52503, kb.inside(n, n2, n3 + 8, n9 + 5, Math.max(92, n5 - 112), 18), !contacts.isEmpty());
        this.actionButton(class_3322, n3 + n5 - 96, n4 + n6 - 51, 88, 42, kL.NEXT, (class_2561)class_2561.method_43471((String)"bonfie.system.send"), kb.inside(n, n2, n3 + n5 - 96, n4 + n6 - 51, 88, 42), !contacts.isEmpty());
    }

   int contentX() {
      return this.windowX() + 2;
   }

   void setPaintRaw(int x, int y, int color) {
      if (x >= 0 && x < 16 && y >= 0 && y < 10) {
         this.ensurePaintData();
         int var4 = y * 16 + x;
         char var5 = Character.forDigit(Math.floorMod(color, PAINT_COLORS.length), 16);
         if (this.profile.paint.charAt(var4) != var5) {
            StringBuilder var6 = new StringBuilder(this.profile.paint);
            var6.setCharAt(var4, var5);
            this.profile.paint = var6.toString();
         }
      }
   }

   void openBrowserLink(String url) {
      this.browserLinkHold = true;
      if (this.browser != null) {
         this.browser.silence();
      }

      pc.holdForExternalLink();
      this.field_22787.method_1507(new class_407(ok -> {
         if (ok) {
            class_156.method_668().method_670(url);
         }

         this.field_22787.method_1507(this);
      }, url, true));
   }

   int screenshotTileHeight(int contentHeight) {
      return Math.max(62, Math.min(104, (contentHeight - 61) / 2));
   }

   void commitCurrentFields() {
      if (this.notesField != null) {
         this.profile.notes = this.notesField.method_1882();
         qe.changed();
      }
   }

   void renderWorld(class_332 class_3322) {
        int n = this.contentX();
        int n2 = this.contentY();
        int n3 = this.contentW();
        if (this.field_22787.field_1724 == null || this.field_22787.field_1687 == null) {
            this.emptyState(class_3322, kL.ALERT, "bonfie.system.world.unavailable");
            return;
        }
        class_2338 class_23382 = this.field_22787.field_1724.method_24515();
        String string = this.field_22787.field_1687.method_27983().method_29177().toString();
        String string2 = this.field_22787.field_1687.method_23753(class_23382).method_40230().map(class_53212 -> class_53212.method_29177().toString()).orElse("unknown");
        long l = this.field_22787.field_1687.method_8532();
        long l2 = Math.floorDiv(l, 24000L) + 1L;
        long l3 = Math.floorMod(l, 24000L);
        int n4 = (int)((l3 / 1000L + 6L) % 24L);
        int n5 = (int)(l3 % 1000L * 60L / 1000L);
        this.sectionTitle(class_3322, n + 8, n2 + 8, kL.MAP, (class_2561)class_2561.method_43471((String)"bonfie.system.world.location"));
        int n6 = n2 + 29;
        this.worldCard(class_3322, n + 8, n6, n3 - 16, kL.COMPASS, (class_2561)class_2561.method_43471((String)"bonfie.system.world.coords"), (class_2561)class_2561.method_43470((String)((Object)(((int)class_23382.method_10263()) + "  /  " + ((int)class_23382.method_10264()) + "  /  " + (class_23382.method_10260())))));
        this.worldCard(class_3322, n + 8, n6 += 34, n3 - 16, kL.LINK, (class_2561)class_2561.method_43471((String)"bonfie.system.world.dimension"), (class_2561)class_2561.method_43470((String)string));
        this.worldCard(class_3322, n + 8, n6 += 34, n3 - 16, kL.TREE, (class_2561)class_2561.method_43471((String)"bonfie.system.world.biome"), (class_2561)class_2561.method_43470((String)string2));
        this.sectionTitle(class_3322, n + 8, n6 += 39, kL.CLOCK, (class_2561)class_2561.method_43471((String)"bonfie.system.world.time"));
        this.infoLine(class_3322, n + 10, n6 + 20, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.world.day_time", (Object[])new Object[]{l2, String.format(Locale.ROOT, "%02d:%02d", n4, n5)}));
        class_5250 class_52502 = this.field_22787.field_1687.method_8546() ? class_2561.method_43471((String)"bonfie.system.world.weather.storm") : (this.field_22787.field_1687.method_8419() ? class_2561.method_43471((String)"bonfie.system.world.weather.rain") : class_2561.method_43471((String)"bonfie.system.world.weather.clear"));
        this.infoLine(class_3322, n + 10, n6 + 35, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.world.weather", (Object[])new Object[]{class_52502}));
    }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      if (this.app == jT.BROWSER && button == 0 && this.browser().releaseScroll()) {
         return true;
      } else if (this.app == jT.PAINT && this.paintEditing && button == 0) {
         jV var13 = this.paintCellAt(mouseX, mouseY, true);
         if (var13 != null) {
            this.updatePaintGesture(var13);
         }

         this.finishPaintEdit();
         return true;
      } else if (this.draggingMusicVolume && button == 0) {
         this.updateMusicVolume(mouseX);
         this.draggingMusicVolume = false;
         qe.save();
         return true;
      } else if (this.draggingTrackScrollbar && button == 0) {
         this.draggingTrackScrollbar = false;
         return true;
      } else if (this.pressedApp != null && button == 0) {
         jT var12 = this.pressedApp;
         this.pressedApp = null;
         if (this.appDragMoved) {
            this.storeDesktopIcon(var12, this.draggedAppX, this.draggedAppY);
            this.appDragMoved = false;
            this.playClick();
         } else {
            this.playClick();
            this.openApp(var12);
         }

         return true;
      } else if (this.draggedScreenshot != null && button == 0) {
         int var6 = this.contentX();
         int var7 = this.contentY();
         int var8 = this.contentW();
         int var9 = this.contentH();
         boolean var10 = this.screenshotDragMoved && inside(mouseX, mouseY, var6 + var8 - 87, var7 + var9 - 27, 78, 20);
         if (var10 && this.app == jT.SCREENSHOTS) {
            this.forgetScreenshot(this.draggedScreenshot);
            boolean var11 = qi.moveToTrash(this.draggedScreenshot);
            this.screenshots = qi.list(false);
            this.showToast(class_2561.method_43471(var11 ? "bonfie.system.trash.moved" : "bonfie.system.file_error").getString());
            this.playClick();
         } else if (!this.screenshotDragMoved) {
            this.viewedScreenshot = this.draggedScreenshot;
            this.playClick();
         }

         this.draggedScreenshot = null;
         this.screenshotDragMoved = false;
         return true;
      } else {
         return super.method_25406(mouseX, mouseY, button);
      }
   }

   void showToast(String message) {
      this.toast = message == null ? "" : message;
      this.toastTicks = 80;
   }

   void renderScreenshotViewer(class_332 class_3322, int n, int n2) {
        int n3 = this.contentX();
        int n4 = this.contentY();
        int n5 = this.contentW();
        int n6 = this.contentH();
        class_3322.method_25294(n3 + 4, n4 + 4, n3 + n5 - 4, n4 + n6 - 4, -217774325);
        kN.outline(class_3322, n3 + 4, n4 + 4, n5 - 8, n6 - 8, kN.alpha(this.palette.accent(), 120));
        kN.glyph(class_3322, kL.EYE, n3 + 12, n4 + 12, 10, this.palette.accent());
        kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43470((String)this.viewedScreenshot.name()), n3 + 29, n4 + 10, n5 - 70, this.palette.title());
        boolean bl = kb.inside(n, n2, n3 + n5 - 31, n4 + 7, 20, 18);
        this.smallButton(class_3322, n3 + n5 - 31, n4 + 7, 20, 18, kL.CLOSE, bl, (class_2561)class_2561.method_43471((String)"bonfie.system.screenshots.close"));
        jZ jZ2 = this.screenshotTexture(this.viewedScreenshot);
        int n7 = n3 + 12;
        int n8 = n4 + 31;
        int n9 = n5 - 24;
        int n10 = n6 - 55;
        class_3322.method_25294(n7 - 2, n8 - 2, n7 + n9 + 2, n8 + n10 + 2, -16777216);
        if (jZ2 == null) {
            class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.system.file_error"), n3 + n5 / 2, n4 + n6 / 2, this.palette.subtitle());
        } else {
            this.drawScreenshotTexture(class_3322, jZ2, n7, n8, n9, n10);
        }
        String callSite = (((String)kb.readableBytes(this.viewedScreenshot.bytes())) + " · " + (FILE_DATE.format(Instant.ofEpochMilli(this.viewedScreenshot.modified()).atZone(ZoneId.systemDefault()))));
        kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43470((String)((Object)callSite)), n3 + 12, n4 + n6 - 17, n5 - 24, this.palette.subtitle());
    }

   void drawCursor(class_332 ctx, int mouseX, int mouseY) {
      if (this.profile != null && this.cursorHidden) {
         int var4 = this.palette.title();
         if (this.profile.cursor == 1) {
            ctx.method_25294(mouseX - 5, mouseY, mouseX + 6, mouseY + 1, -587202560);
            ctx.method_25294(mouseX, mouseY - 5, mouseX + 1, mouseY + 6, -587202560);
            ctx.method_25294(mouseX - 4, mouseY, mouseX + 5, mouseY + 1, var4);
            ctx.method_25294(mouseX, mouseY - 4, mouseX + 1, mouseY + 5, var4);
         } else if (this.profile.cursor == 2) {
            kN.glyph(ctx, kL.HEART, mouseX - 4, mouseY - 4, 10, var4);
         } else {
            for (int var5 = 0; var5 < 9; var5++) {
               int var6 = Math.max(1, 6 - var5 / 2);
               ctx.method_25294(mouseX + 1, mouseY + var5 + 1, mouseX + 1 + var6, mouseY + var5 + 2, -587202560);
               ctx.method_25294(mouseX, mouseY + var5, mouseX + var6, mouseY + var5 + 1, var4);
            }

            ctx.method_25294(mouseX + 4, mouseY + 6, mouseX + 7, mouseY + 10, -587202560);
            ctx.method_25294(mouseX + 4, mouseY + 6, mouseX + 6, mouseY + 9, var4);
         }
      }
   }

   class_342 field(int x, int y, int w, int h, String value, int max, class_2561 placeholder) {
      class_342 var8 = new class_342(this.field_22793, x, y, Math.max(24, w), h, placeholder);
      var8.method_1880(max);
      var8.method_1852(value == null ? "" : value);
      var8.method_47404(placeholder);
      var8.method_1858(true);
      return (class_342)this.method_37063(var8);
   }

   void renderComputer(class_332 class_3322) {
        int n = this.contentX();
        int n2 = this.contentY();
        int n3 = this.contentW();
        Runtime runtime = Runtime.getRuntime();
        long l = runtime.totalMemory() - runtime.freeMemory();
        long l2 = runtime.maxMemory();
        this.sectionTitle(class_3322, n + 8, n2 + 8, kL.ROBOT, (class_2561)class_2561.method_43471((String)"bonfie.system.computer.memory"));
        this.meter(class_3322, n + 8, n2 + 26, n3 - 16, (float)l / (float)Math.max(1L, l2), (class_2561)class_2561.method_43469((String)"bonfie.system.computer.memory_value", (Object[])new Object[]{kb.readableBytes(l), kb.readableBytes(l2)}), this.palette.accent());
        this.sectionTitle(class_3322, n + 8, n2 + 49, kL.BAG, (class_2561)class_2561.method_43471((String)"bonfie.system.computer.disks"));
        int n4 = n2 + 67;
        File[] fileArray = File.listRoots();
        if (fileArray != null) {
            for (int i = 0; i < Math.min(4, fileArray.length); ++i) {
                File file = fileArray[i];
                long l3 = file.getTotalSpace();
                long l4 = Math.max(0L, l3 - file.getFreeSpace());
                this.meter(class_3322, n + 8, n4, n3 - 16, (float)l4 / (float)Math.max(1L, l3), (class_2561)class_2561.method_43470((String)((Object)(((File)file) + "  " + (kb.readableBytes(file.getFreeSpace())) + " " + (class_2561.method_43471((String)"bonfie.system.computer.free").getString())))), kN.mix(this.palette.accent(), -9782319, (float)i * 0.18f));
                n4 += 23;
            }
        }
        this.sectionTitle(class_3322, n + 8, n4 + 3, kL.WINDOW, (class_2561)class_2561.method_43471((String)"bonfie.system.computer.system"));
        this.infoLine(class_3322, n + 10, n4 + 21, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.computer.java", (Object[])new Object[]{System.getProperty("java.version")}));
        this.infoLine(class_3322, n + 10, n4 + 34, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.computer.os", (Object[])new Object[]{System.getProperty("os.name"), System.getProperty("os.arch")}));
        this.infoLine(class_3322, n + 10, n4 + 47, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.computer.files", (Object[])new Object[]{qi.list(false).size()}));
    }

   void runTerminalCommand() {
      String var1 = this.terminalField.method_1882().trim();
      if (!var1.isEmpty()) {
         this.terminalLines.add("> " + (var1));
         String var2 = var1.toLowerCase(Locale.ROOT);
         switch (var2) {
            case "help":
            case "помощь":
               this.terminalLines.add(class_2561.method_43471("bonfie.system.terminal.commands").getString());
               break;
            case "status":
            case "статус":
               this.terminalLines
                  .add(
                     this.girl == null
                        ? class_2561.method_43471("bonfie.system.girl_missing").getString()
                        : class_2561.method_43469(
                              "bonfie.system.terminal.status",
                              new Object[]{this.girl.displayedEnergy(), this.girl.displayedDurability(), Integer.bitCount(this.girl.getTechFaults())}
                           )
                           .getString()
                  );
               break;
            case "date":
            case "дата":
               this.terminalLines.add(REMINDER_FORMAT.format(LocalDateTime.now()));
               break;
            case "girl":
            case "девушка":
               this.terminalLines
                  .add(
                     class_2561.method_43469("bonfie.system.terminal.girl", new Object[]{this.girlName(), this.profile.girl, dd.getSoftware().display()})
                        .getString()
                  );
               break;
            case "memory":
            case "память":
               this.terminalLines
                  .add(class_2561.method_43469("bonfie.system.terminal.memory", new Object[]{dd.getMemoryEvents(), dd.getMemoryKinds()}).getString());
               break;
            case "apps":
            case "приложения":
               this.terminalLines
                  .add(class_2561.method_43469("bonfie.system.terminal.apps", new Object[]{this.profile.usedApps.size(), jT.values().length}).getString());
               break;
            case "clear":
            case "очистить":
               this.terminalLines.clear();
               break;
            default:
               this.terminalLines.add(class_2561.method_43469("bonfie.system.terminal.unknown", new Object[]{var1}).getString());
         }

         while (this.terminalLines.size() > 80) {
            this.terminalLines.remove(0);
         }

         this.terminalField.method_1852("");
      }
   }

   boolean handleAppClick(double mouseX, double mouseY) {
      int var5 = this.contentX();
      int var6 = this.contentY();
      int var7 = this.contentW();
      int var8 = this.contentH();
      switch (this.app) {
         case SCREENSHOTS:
            if (this.viewedScreenshot != null) {
               if (inside(mouseX, mouseY, var5 + var7 - 31, var6 + 7, 20, 18)) {
                  this.viewedScreenshot = null;
                  this.playClick();
               }

               return true;
            }

            int var21 = this.screenshotVisibleCount(var7, var8);
            int var25 = this.screenshotIndexAt(mouseX, mouseY);
            if (var25 >= 0) {
               this.draggedScreenshot = this.screenshots.get(var25);
               this.screenshotPressX = mouseX;
               this.screenshotPressY = mouseY;
               this.screenshotDragMoved = false;
               return true;
            }

            if (this.handlePagerClick(mouseX, mouseY, var5 + 8, var6 + var8 - 25, var7 - 104, this.screenshots.size(), var21)) {
               return true;
            }
            break;
         case TRASH:
            if (this.viewedScreenshot != null) {
               if (inside(mouseX, mouseY, var5 + var7 - 31, var6 + 7, 20, 18)) {
                  this.viewedScreenshot = null;
                  this.playClick();
               }

               return true;
            }

            int var20 = this.screenshotVisibleCount(var7, var8);
            int var24 = this.screenshotIndexAt(mouseX, mouseY);
            if (var24 >= 0) {
               jW var28 = this.screenshotTileBounds(var24 - this.listOffset, var7, var8);
               qh var30 = this.screenshots.get(var24);
               if (inside(mouseX, mouseY, var28.x() + var28.w() - 26, var28.y() + 4, 21, 16)) {
                  this.forgetScreenshot(var30);
                  boolean var33 = qi.restore(var30);
                  this.viewedScreenshot = null;
                  this.screenshots = qi.list(true);
                  this.showToast(class_2561.method_43471(var33 ? "bonfie.system.trash.restored" : "bonfie.system.file_error").getString());
               } else {
                  this.viewedScreenshot = var30;
               }

               this.playClick();
               return true;
            }

            if (this.handlePagerClick(mouseX, mouseY, var5 + 8, var6 + var8 - 25, var7 - 104, this.screenshots.size(), var20)) {
               return true;
            }
            break;
         case CALENDAR:
            if (inside(mouseX, mouseY, var5 + 8, var6 + 5, 24, 17)) {
               this.appPage--;
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + var7 - 32, var6 + 5, 24, 17)) {
               this.appPage++;
               this.playClick();
               return true;
            }
         case COMPUTER:
         case STATS:
         case FARMS:
         case ACHIEVEMENTS:
         case CHARACTERISTICS:
         case TERMINAL:
         case WORLD:
         default:
            break;
         case ANTIVIRUS:
            int var19 = Math.min(150, var7 - 32);
            int var23 = var5 + var7 / 2 - var19 / 2;
            int var27 = var6 + var8 - 31;
            if (!this.antivirusScanning && inside(mouseX, mouseY, var23, var27, var19, 21)) {
               this.antivirusProgress = 0;
               this.antivirusScanning = true;
               this.playClick();
               return true;
            }
            break;
         case NOTES:
            if (inside(mouseX, mouseY, var5 + var7 - 62, var6 + 27, 54, 20)) {
               this.saveNotes();
               this.playClick();
               return true;
            }
            break;
         case PLAYER:
            List var18 = this.tracks();
            int var22 = this.playerVisibleRows(var8);
            int var26 = var5 + var7 - 18;
            int var29 = Math.max(18, var22 * 23 - 3);
            if (inside(mouseX, mouseY, var26, var6 + 7, 8, var29) && var18.size() > var22) {
               this.draggingTrackScrollbar = true;
               this.updateTrackScroll(mouseY, var18.size(), var22);
               this.playClick();
               return true;
            }

            int var32 = ((int)mouseY - (var6 + 7)) / 23;
            int var34 = this.listOffset + var32;
            if (var32 >= 0 && var32 < var22 && var34 < var18.size() && inside(mouseX, mouseY, var5 + 8, var6 + 7 + var32 * 23, var7 - 31, 20)) {
               this.profile.selectedTrack = var34;
               qe.changed();
               pu.play(this.field_22787, ((ka)var18.get(var34)).sound(), this.profile.musicVolume / 100.0F);
               this.playClick();
               return true;
            }

            int var15 = var6 + var8 - 28;
            int var16 = var5 + var7 - 92;
            if (inside(mouseX, mouseY, var16, var15, 84, 20) && !var18.isEmpty()) {
               if (pu.isActive()) {
                  pu.stop(this.field_22787);
               } else {
                  this.profile.selectedTrack = Math.floorMod(this.profile.selectedTrack, var18.size());
                  pu.play(this.field_22787, ((ka)var18.get(this.profile.selectedTrack)).sound(), this.profile.musicVolume / 100.0F);
               }

               this.playClick();
               return true;
            }
            break;
         case CALCULATOR:
            String var17 = this.calculatorKeyAt(mouseX, mouseY);
            if (var17 != null) {
               this.calculatorPress(var17);
               this.playClick();
               return true;
            }
            break;
         case SNAKE:
            if (!this.snakeAlive) {
               this.startSnake();
               this.playClick();
               return true;
            }
            break;
         case MAIL:
            int var9 = Math.max(60, Math.min(115, var7 / 3));
            if (inside(mouseX, mouseY, var5 + 8, var6 + 6, var9 - 6, 20)) {
               this.mailOutbox = false;
               this.mailSelected = -1;
               this.listOffset = 0;
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + var9 + 4, var6 + 6, var9 - 6, 20)) {
               this.mailOutbox = true;
               this.mailSelected = -1;
               this.listOffset = 0;
               this.playClick();
               return true;
            }

            int var10 = var6 + var8 - 80;
            List var11 = this.mailOutbox ? this.profile.outbox : this.profile.inbox;
            int var12 = Math.max(1, Math.max(22, var10 - (var6 + 31) - 42) / 22);
            if (this.mailSelected >= 0 && this.mailSelected < var11.size()) {
               if (inside(mouseX, mouseY, var5 + var7 - 35, var6 + 36, 23, 18)) {
                  this.mailSelected = -1;
                  this.playClick();
                  return true;
               }
            } else {
               int var13 = ((int)mouseY - (var6 + 31)) / 22;
               int var14 = this.listOffset + var13;
               if (var13 >= 0 && var13 < var12 && var14 < var11.size() && inside(mouseX, mouseY, var5 + 8, var6 + 31 + var13 * 22, var7 - 16, 19)) {
                  this.mailSelected = var14;
                  ((pZ)var11.get(var14)).read = true;
                  qe.changed();
                  this.playClick();
                  return true;
               }
            }

            List var31 = this.contacts();
            if (!var31.isEmpty() && inside(mouseX, mouseY, var5 + 8, var10 + 5, Math.max(92, var7 - 112), 18)) {
               this.mailRecipient = Math.floorMod(this.mailRecipient + 1, var31.size());
               this.playClick();
               return true;
            }

            if (!var31.isEmpty() && inside(mouseX, mouseY, var5 + var7 - 96, var6 + var8 - 51, 88, 42)) {
               this.sendMail((qb)var31.get(Math.floorMod(this.mailRecipient, var31.size())));
               this.playClick();
               return true;
            }
            break;
         case SETTINGS:
            if (inside(mouseX, mouseY, var5 + 8, var6 + 29, var7 - 16, 24)) {
               this.profile.cursor = (this.profile.cursor + 1) % 3;
               this.savePreference();
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + 8, var6 + 57, var7 - 16, 24)) {
               this.profile.clickSound = (this.profile.clickSound + 1) % 4;
               this.savePreference();
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + 8, var6 + 85, var7 - 16, 24)) {
               this.profile.effects = (this.profile.effects + 1) % 4;
               this.savePreference();
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + 8, var6 + 113, var7 - 16, 24)) {
               this.profile.wallpaper = (this.profile.wallpaper + 1) % 6;
               this.savePreference();
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + 8, var6 + 141, var7 - 16, 24)) {
               this.profile.desktopIcons.clear();
               this.savePreference();
               this.showToast(class_2561.method_43471("bonfie.system.settings.reset_layout_done").getString());
               this.playClick();
               return true;
            }
            break;
         case BROWSER:
            if (this.browserTemper != null && this.browserLook != null) {
               this.browser().rememberDraft(this.browserTemper.method_1882(), this.browserLook.method_1882());
            }

            if (this.browser().click(mouseX, mouseY)) {
               this.playClick();
               return true;
            }
            break;
         case REMINDERS:
            if (inside(mouseX, mouseY, var5 + 8, var6 + 77, Math.max(92, var7 - 112), 20)) {
               this.profile.reminderSound = !this.profile.reminderSound;
               this.savePreference();
               this.playClick();
               return true;
            }

            if (inside(mouseX, mouseY, var5 + var7 - 96, var6 + 77, 88, 20)) {
               this.createReminder();
               this.playClick();
               return true;
            }
            break;
         case PAINT:
            if (this.paintClick(mouseX, mouseY)) {
               this.playClick();
               return true;
            }
      }

      return false;
   }

   void renderScreenshots(class_332 ctx, boolean trash, int mouseX, int mouseY) {
      int var5 = this.contentX();
      int var6 = this.contentY();
      int var7 = this.contentW();
      int var8 = this.contentH();
      if (this.viewedScreenshot != null) {
         this.renderScreenshotViewer(ctx, mouseX, mouseY);
      } else {
         class_5250 var9 = trash ? class_2561.method_43471("bonfie.system.trash.hint") : class_2561.method_43471("bonfie.system.screenshots.hint");
         kN.text(ctx, this.field_22793, var9, var5 + 8, var6 + 7, var7 - 16, this.palette.subtitle());
         int var10 = this.screenshotColumns(var7);
         int var11 = this.screenshotTileHeight(var8);
         byte var12 = 6;
         int var13 = Math.max(54, (var7 - 16 - var12 * (var10 - 1)) / var10);
         int var14 = Math.max(1, (var8 - 55) / (var11 + var12));
         int var15 = var10 * var14;
         this.listOffset = Math.max(0, Math.min(Math.max(0, this.screenshots.size() - var15), this.listOffset));
         int var16 = Math.min(this.screenshots.size(), this.listOffset + var15);
         if (this.screenshots.isEmpty()) {
            this.emptyState(ctx, trash ? kL.BAG : kL.EYE, trash ? "bonfie.system.trash.empty" : "bonfie.system.screenshots.empty");
         }

         for (int var17 = this.listOffset; var17 < var16; var17++) {
            qh var18 = this.screenshots.get(var17);
            int var19 = var17 - this.listOffset;
            int var20 = var5 + 8 + var19 % var10 * (var13 + var12);
            int var21 = var6 + 23 + var19 / var10 * (var11 + var12);
            boolean var22 = inside(mouseX, mouseY, var20, var21, var13, var11);
            kN.surface(ctx, var20, var21, var13, var11, this.palette, var22 ? 0.72F : 0.12F, false);
            jZ var23 = this.screenshotTexture(var18);
            int var24 = Math.max(25, var11 - 23);
            if (var23 == null) {
               kN.glyph(ctx, kL.EYE, var20 + var13 / 2 - 9, var21 + var24 / 2 - 8, 18, kN.alpha(this.palette.accent(), 145));
            } else {
               this.drawScreenshotTexture(ctx, var23, var20 + 3, var21 + 3, var13 - 6, var24 - 5);
            }

            ctx.method_25294(var20 + 2, var21 + var24, var20 + var13 - 2, var21 + var11 - 2, -1022751469);
            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43470(var18.name()),
               var20 + 5,
               var21 + var24 + 4,
               Math.max(20, var13 - 45),
               var22 ? this.palette.title() : this.palette.label()
            );
            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43470(readableBytes(var18.bytes())),
               var20 + Math.max(20, var13 - 40),
               var21 + var24 + 4,
               34,
               this.palette.subtitle()
            );
            if (trash) {
               boolean var25 = inside(mouseX, mouseY, var20 + var13 - 26, var21 + 4, 21, 16);
               this.smallButton(ctx, var20 + var13 - 26, var21 + 4, 21, 16, kL.BACK, var25, class_2561.method_43471("bonfie.system.restore"));
            }
         }

         if (!trash) {
            int var26 = var5 + var7 - 87;
            int var27 = var6 + var8 - 27;
            boolean var28 = inside(mouseX, mouseY, var26, var27, 78, 20);
            ctx.method_25296(var26, var27, var26 + 78, var27 + 20, var28 ? -1435621325 : -2144330972, -1122954470);
            kN.outline(ctx, var26, var27, 78, 20, var28 ? -1743758 : kN.alpha(this.palette.accent(), 90));
            kN.glyph(ctx, kL.BAG, var26 + 7, var27 + 6, 9, var28 ? -10276 : this.palette.accent());
            kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.trash.drop"), var26 + 22, var27 + 6, 51, var28 ? -1 : this.palette.label());
         }

         this.renderListPager(ctx, var5 + 8, var6 + var8 - 25, var7 - 104, this.screenshots.size(), var15, mouseX, mouseY);
      }
   }

   int windowW() {
      return Math.max(250, Math.min(680, this.field_22789 - 18));
   }

   void farmMetric(class_332 ctx, int x, int y, int w, class_2561 label, String value) {
      ctx.method_25294(x, y, x + w, y + 30, -1474879447);
      kN.outline(ctx, x, y, w, 30, kN.alpha(this.palette.accent(), 70));
      kN.text(ctx, this.field_22793, label, x + 5, y + 4, w - 10, this.palette.subtitle());
      kN.text(ctx, this.field_22793, class_2561.method_43470(value), x + 5, y + 17, w - 10, this.palette.title());
   }

   void renderCalendar(class_332 class_3322, int n, int n2) {
        Object object;
        int n3;
        int n4 = this.contentX();
        int n5 = this.contentY();
        int n6 = this.contentW();
        int n7 = this.contentH();
        YearMonth yearMonth = YearMonth.now().plusMonths(this.appPage);
        class_5250 class_52502 = class_2561.method_43470((String)((Object)(((String)yearMonth.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault())) + " " + ((int)yearMonth.getYear()))));
        class_3322.method_27534(this.field_22793, (class_2561)class_52502, n4 + n6 / 2, n5 + 9, this.palette.title());
        this.smallButton(class_3322, n4 + 8, n5 + 5, 24, 17, kL.BACK, kb.inside(n, n2, n4 + 8, n5 + 5, 24, 17), (class_2561)class_2561.method_43471((String)"bonfie.system.previous"));
        this.smallButton(class_3322, n4 + n6 - 32, n5 + 5, 24, 17, kL.NEXT, kb.inside(n, n2, n4 + n6 - 32, n5 + 5, 24, 17), (class_2561)class_2561.method_43471((String)"bonfie.system.next"));
        String[] stringArray = class_2561.method_43471((String)"bonfie.system.calendar.weekdays").getString().split(";");
        int n8 = n4 + 8;
        int n9 = n5 + 31;
        int n10 = Math.max(24, (n6 - 16) / 7);
        int n11 = Math.max(15, Math.min(25, (n7 - 44) / 7));
        for (n3 = 0; n3 < 7; ++n3) {
            object = n3 < stringArray.length ? stringArray[n3] : "";
            class_3322.method_25300(this.field_22793, (String)object, n8 + n3 * n10 + n10 / 2, n9, this.palette.subtitle());
        }
        n3 = yearMonth.atDay(1).getDayOfWeek().getValue() - 1;
        object = LocalDate.now();
        for (int i = 1; i <= yearMonth.lengthOfMonth(); ++i) {
            boolean bl;
            int n12 = n3 + i - 1;
            int n13 = n12 % 7;
            int n14 = n12 / 7;
            int n15 = n8 + n13 * n10;
            int n16 = n9 + 12 + n14 * n11;
            boolean bl2 = bl = ((LocalDate)object).getYear() == yearMonth.getYear() && ((LocalDate)object).getMonthValue() == yearMonth.getMonthValue() && ((LocalDate)object).getDayOfMonth() == i;
            if (bl) {
                class_3322.method_25294(n15 + 2, n16 + 1, n15 + n10 - 2, n16 + n11 - 2, kN.alpha(this.palette.accentDim(), 150));
                kN.outline(class_3322, n15 + 2, n16 + 1, n10 - 4, n11 - 3, this.palette.accent());
            } else if (n13 >= 5) {
                class_3322.method_25294(n15 + 2, n16 + 1, n15 + n10 - 2, n16 + n11 - 2, 606020656);
            }
            String string = Integer.toString(i);
            int n17 = n15 + n10 / 2;
            Objects.requireNonNull(this.field_22793);
            class_3322.method_25300(this.field_22793, string, n17, n16 + Math.max(2, (n11 - 9) / 2), bl ? this.palette.title() : (n13 >= 5 ? -2712926 : this.palette.label()));
        }
    }

   public boolean method_25401(double mouseX, double mouseY, double amount) {
      if (this.bootTicks < 72 || this.shutdownTicks >= 0) {
         return true;
      } else if (this.app == jT.PAINT && this.paintGallery) {
         jX var12 = this.paintLayout();
         int var14 = this.paintGalleryVisibleCount(var12);
         int var15 = Math.max(0, this.paintCanvases().size() - var14);
         int var10 = this.paintGalleryColumns(this.contentW());
         this.listOffset = Math.max(0, Math.min(var15, this.listOffset + (amount < 0.0 ? var10 : -var10)));
         return true;
      } else if (this.app == jT.PLAYER) {
         int var11 = this.playerVisibleRows(this.contentH());
         int var13 = Math.max(0, this.tracks().size() - var11);
         int var9 = amount < 0.0 ? 2 : -2;
         this.listOffset = Math.max(0, Math.min(var13, this.listOffset + var9));
         return true;
      } else if (this.app == jT.SCREENSHOTS || this.app == jT.TRASH || this.app == jT.ACHIEVEMENTS || this.app == jT.MAIL) {
         int var7 = switch (this.app) {
            case SCREENSHOTS, TRASH -> Math.max(0, this.screenshots.size() - this.screenshotVisibleCount(this.contentW(), this.contentH()));
            case ACHIEVEMENTS -> Math.max(0, this.achievements().size() - 1);
            case MAIL -> Math.max(0, (this.mailOutbox ? this.profile.outbox : this.profile.inbox).size() - 1);
            default -> 0;
         };
         int var8 = this.app != jT.SCREENSHOTS && this.app != jT.TRASH ? 1 : this.screenshotColumns(this.contentW());
         this.listOffset = Math.max(0, Math.min(var7, this.listOffset + (amount < 0.0 ? var8 : -var8)));
         return true;
      } else if (this.app == jT.BROWSER) {
         this.browser().scroll(amount);
         return true;
      } else {
         return super.method_25401(mouseX, mouseY, amount);
      }
   }

   int screenshotColumns(int contentWidth) {
      return contentWidth >= 480 ? 3 : 2;
   }

   int screenshotVisibleCount(int contentWidth, int contentHeight) {
      int var3 = this.screenshotTileHeight(contentHeight);
      int var4 = Math.max(1, (contentHeight - 55) / (var3 + 6));
      return this.screenshotColumns(contentWidth) * var4;
   }

   jW screenshotTileBounds(int cell, int contentWidth, int contentHeight) {
      int var4 = this.screenshotColumns(contentWidth);
      byte var5 = 6;
      int var6 = Math.max(54, (contentWidth - 16 - var5 * (var4 - 1)) / var4);
      int var7 = this.screenshotTileHeight(contentHeight);
      return new jW(this.contentX() + 8 + cell % var4 * (var6 + var5), this.contentY() + 23 + cell / var4 * (var7 + var5), var6, var7);
   }

   void renderBoot(class_332 ctx, int mouseX, int mouseY) {
      ctx.method_25296(0, 0, this.field_22789, this.field_22790, -16447732, kN.mix(-16250352, this.palette.panelBot(), 0.45F));
      int var4 = this.field_22789 / 2;
      int var5 = this.field_22790 / 2 - 18;
      int var6 = 150 + (int)(80.0 * (Math.sin(this.ticks * 0.17) + 1.0) * 0.5);
      ctx.method_25294(var4 - 35, var5 - 35, var4 + 35, var5 + 35, 1996488704);
      kN.outline(ctx, var4 - 35, var5 - 35, 70, 70, kN.alpha(this.palette.accent(), var6));
      byte var7 = 16;
      byte var8 = 3;
      int var9 = var4 - var7 - var8 / 2;
      int var10 = var5 - var7 - var8 / 2;
      int var11 = Math.min(4, Math.max(1, this.bootTicks / 6 + 1));

      for (int var12 = 0; var12 < 4; var12++) {
         int var13 = var9 + var12 % 2 * (var7 + var8);
         int var14 = var10 + var12 / 2 * (var7 + var8);
         int var15 = kN.mix(this.palette.accentDim(), this.palette.title(), var12 * 0.18F);
         ctx.method_25294(var13, var14, var13 + var7, var14 + var7, kN.alpha(var15, var12 < var11 ? 185 : 55));
      }

      kN.glyph(ctx, this.girl == null ? kL.ROBOT : kN.specialtyGlyph(this.girl), var4 - 8, var5 - 9, 17, this.palette.title());
      class_5250 var19 = class_2561.method_43469("bonfie.system.boot.brand", new Object[]{this.girlName()});
      ctx.method_27534(this.field_22793, var19, var4, var5 + 43, this.palette.title());
      class_5250 var20 = this.bootTicks < 22
         ? class_2561.method_43471("bonfie.system.boot.starting")
         : (
            this.bootTicks < 53
               ? class_2561.method_43471("bonfie.system.boot.checking")
               : class_2561.method_43469("bonfie.system.boot.ready", new Object[]{this.field_22787.method_1548().method_1676()})
         );
      ctx.method_27534(this.field_22793, var20, var4, var5 + 57, this.palette.subtitle());
      int var21 = Math.min(260, this.field_22789 - 60);
      int var22 = var4 - var21 / 2;
      int var16 = var5 + 75;
      ctx.method_25294(var22, var16, var22 + var21, var16 + 7, -871032541);
      int var17 = Math.round(var21 * this.bootTicks / 72.0F);
      ctx.method_25296(var22, var16, var22 + var17, var16 + 7, this.palette.accentDim(), this.palette.accent());

      for (int var18 = 1; var18 < 16; var18++) {
         ctx.method_25294(var22 + var21 * var18 / 16, var16, var22 + var21 * var18 / 16 + 1, var16 + 7, 1426063360);
      }

      ctx.method_27534(
         this.field_22793,
         class_2561.method_43471("bonfie.system.boot.wait"),
         var4,
         Math.min(this.field_22790 - 16, var16 + 16),
         kN.alpha(this.palette.subtitle(), 155)
      );
   }

   void createReminder() {
        if (this.reminderText == null || this.reminderDate == null || this.reminderTime == null) {
            return;
        }
        String string = this.reminderText.method_1882().trim();
        if (string.isEmpty()) {
            this.showToast(class_2561.method_43471((String)"bonfie.system.reminders.need_text").getString());
            return;
        }
        try {
            LocalDateTime localDateTime = LocalDateTime.parse((CharSequence)((Object)(((String)this.reminderDate.method_1882().trim()) + " " + (this.reminderTime.method_1882().trim()))), REMINDER_FORMAT);
            long l = localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            if (l <= System.currentTimeMillis()) {
                this.showToast(class_2561.method_43471((String)"bonfie.system.reminders.future").getString());
                return;
            }
            this.profile.reminders.add(new qc(string, l, this.profile.reminderSound));
            this.reminderText.method_1852("");
            qe.changed();
            qe.save();
            this.showToast(class_2561.method_43471((String)"bonfie.system.reminders.created").getString());
        }
        catch (Exception exception) {
            this.showToast(class_2561.method_43471((String)"bonfie.system.reminders.bad_date").getString());
        }
    }

   void redoPaint() {
      this.finishPaintEdit();
      if (!this.paintRedo.isEmpty()) {
         this.ensurePaintData();
         this.paintUndo.addLast(this.profile.paint);

         while (this.paintUndo.size() > 32) {
            this.paintUndo.removeFirst();
         }

         this.profile.paint = this.paintRedo.removeLast();
         qe.changed();
      }
   }

   int screenshotIndexAt(double mouseX, double mouseY) {
      int var5 = this.screenshotVisibleCount(this.contentW(), this.contentH());

      for (int var6 = 0; var6 < var5; var6++) {
         int var7 = this.listOffset + var6;
         if (var7 >= this.screenshots.size()) {
            break;
         }

         jW var8 = this.screenshotTileBounds(var6, this.contentW(), this.contentH());
         if (inside(mouseX, mouseY, var8.x(), var8.y(), var8.w(), var8.h())) {
            return var7;
         }
      }

      return -1;
   }

   void renderTrackScrollbar(class_332 ctx, int mouseX, int mouseY, int total, int visible) {
      int var6 = this.contentX() + this.contentW() - 18;
      int var7 = this.contentY() + 7;
      int var8 = Math.max(18, visible * 23 - 3);
      ctx.method_25294(var6, var7, var6 + 8, var7 + var8, -1559622381);
      kN.outline(ctx, var6, var7, 8, var8, kN.alpha(this.palette.accent(), 55));
      if (total <= visible) {
         ctx.method_25294(var6 + 2, var7 + 2, var6 + 6, var7 + var8 - 2, kN.alpha(this.palette.accent(), 60));
      } else {
         int var9 = Math.max(16, Math.round((float)((var8 - 4) * visible) / total));
         int var10 = Math.max(1, var8 - 4 - var9);
         int var11 = Math.max(1, total - visible);
         int var12 = var7 + 2 + Math.round((float)(var10 * this.listOffset) / var11);
         boolean var13 = inside(mouseX, mouseY, var6, var12, 8, var9);
         ctx.method_25294(var6 + 2, var12, var6 + 6, var12 + var9, !var13 && !this.draggingTrackScrollbar ? this.palette.accent() : this.palette.title());
      }
   }

   int clampDesktopY(int y) {
      return Math.max(29, Math.min(Math.max(29, this.field_22790 - 24 - this.desktopIconH() - 4), y));
   }

   int windowX() {
      return (this.field_22789 - this.windowW()) / 2;
   }

   qa currentPainting() {
      if (this.profile != null && this.profile.paintings != null && this.profile.activePaintingId != 0L) {
         for (qa var2 : this.profile.paintings) {
            if (var2.id == this.profile.activePaintingId) {
               return var2;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   void renderPaintToolIcon(class_332 ctx, jY tool, int x, int y, int size, int color) {
      int var7 = x + 5;
      int var8 = y + 4;
      int var9 = x + size - 5;
      int var10 = y + size - 4;
      switch (tool) {
         case PENCIL:
            for (int var13 = 0; var13 < Math.max(7, size - 10); var13++) {
               ctx.method_25294(var7 + var13, var10 - var13 - 1, var7 + var13 + 2, var10 - var13 + 1, color);
            }

            ctx.method_25294(var7 - 1, var10, var7 + 2, var10 + 2, color);
            break;
         case ERASER:
            ctx.method_25294(var7, var8 + 4, var9, var10 - 1, color);
            ctx.method_25294(var7 + 2, var8 + 2, var9 - 2, var8 + 4, color);
            ctx.method_25294(var7 + 1, var10 - 3, var9 - 1, var10 - 2, -1441457885);
            break;
         case FILL:
            kN.outline(ctx, var7 + 1, var8 + 2, Math.max(5, var9 - var7 - 2), Math.max(5, var10 - var8 - 5), color);
            ctx.method_25294(var7 + 3, var8 + 4, var9 - 3, var10 - 4, color);
            ctx.method_25294(var9 - 1, var10 - 3, var9 + 1, var10, color);
            break;
         case LINE:
            this.drawPaintIconLine(ctx, var7, var10, var9, var8, color);
            break;
         case RECTANGLE:
            kN.outline(ctx, var7, var8 + 1, Math.max(5, var9 - var7), Math.max(5, var10 - var8 - 1), color);
            break;
         case FILLED_RECTANGLE:
            ctx.method_25294(var7, var8 + 1, var9, var10, color);
            break;
         case ELLIPSE:
            int var11 = (var7 + var9) / 2;
            int var12 = (var8 + var10) / 2;
            ctx.method_25294(var7 + 2, var8, var9 - 1, var8 + 1, color);
            ctx.method_25294(var7 + 2, var10 - 1, var9 - 1, var10, color);
            ctx.method_25294(var7, var8 + 2, var7 + 1, var10 - 1, color);
            ctx.method_25294(var9 - 1, var8 + 2, var9, var10 - 1, color);
            ctx.method_25294(var7 + 1, var8 + 1, var7 + 3, var8 + 2, color);
            ctx.method_25294(var9 - 3, var8 + 1, var9 - 1, var8 + 2, color);
            ctx.method_25294(var11, var12, var11 + 1, var12 + 1, kN.alpha(color, 100));
            break;
         case EYEDROPPER:
            this.drawPaintIconLine(ctx, var7 + 1, var10 - 1, var9 - 2, var8 + 2, color);
            ctx.method_25294(var9 - 3, var8, var9 + 1, var8 + 4, color);
            ctx.method_25294(var7 - 1, var10 - 1, var7 + 2, var10 + 2, color);
      }
   }

   static String formatPlayTime(int ticks) {
      long var1 = ticks / 20L;
      long var3 = var1 / 3600L;
      long var5 = var1 % 3600L / 60L;
      return String.format(Locale.ROOT, "%d ч %02d мин", var3, var5);
   }

   void tabButton(class_332 ctx, int x, int y, int w, class_2561 title, boolean active, int badge) {
      ctx.method_25296(x, y, x + w, y + 20, active ? kN.alpha(this.palette.accentDim(), 180) : 1998661168, -1525541604);
      kN.outline(ctx, x, y, w, 20, active ? this.palette.accent() : kN.alpha(this.palette.accent(), 50));
      kN.text(ctx, this.field_22793, title, x + 7, y + 6, w - 14, active ? this.palette.title() : this.palette.subtitle());
      if (badge > 0) {
         this.badge(ctx, x + w - 15, y + 2, badge);
      }
   }

   void renderFarms(class_332 class_3322) {
        int n;
        int n2;
        int n3 = this.contentX();
        int n4 = this.contentY();
        int n5 = this.contentW();
        int n6 = this.contentH();
        cx cx2 = cy.monitor(this.entityId);
        if (cx2 == null) {
            this.emptyState(class_3322, kL.BOLT, "bonfie.system.farms.loading");
            return;
        }
        if (!cx2.available()) {
            this.emptyState(class_3322, kL.ALERT, "bonfie.system.farms.unavailable");
            return;
        }
        double d = 0.0;
        double d2 = 0.0;
        for (cw cw2 : cx2.lines()) {
            if (cw2.repaired()) {
                d += BodyFactory.productionPerHour(cw2.level());
            }
            d2 += cw2.stored();
        }
        int n7 = Math.max(55, (n5 - 24) / 3);
        this.farmMetric(class_3322, n3 + 6, n4 + 5, n7, (class_2561)class_2561.method_43471((String)"bonfie.system.farms.rate"), class_2561.method_43469((String)"bonfie.system.farms.rate_value", (Object[])new Object[]{String.format(Locale.ROOT, "%.1f", d *= cx2.multiplier())}).getString());
        this.farmMetric(class_3322, n3 + 10 + n7, n4 + 5, n7, (class_2561)class_2561.method_43471((String)"bonfie.system.farms.stored"), Long.toString((long)Math.floor(d2)));
        this.farmMetric(class_3322, n3 + 14 + n7 * 2, n4 + 5, Math.max(55, n5 - 20 - n7 * 2), (class_2561)class_2561.method_43471((String)"bonfie.system.farms.efficiency"), (String)((Object)(((long)Math.round(cx2.multiplier() * 100.0)) + "%")));
        int n8 = !cx2.powered() || cx2.multiplier() <= 0.0 ? -1610633 : (cx2.boostRemaining() > 0L ? -10904 : -9249369);
        class_5250 class_52502 = !cx2.powered() ? class_2561.method_43471((String)"bonfie.system.farms.power_off") : (cx2.multiplier() <= 0.0 ? class_2561.method_43471((String)"bonfie.system.farms.mood_stop") : (cx2.boostRemaining() > 0L ? class_2561.method_43469((String)"bonfie.system.farms.boost", (Object[])new Object[]{Math.max(1L, (cx2.boostRemaining() + 59999L) / 60000L)}) : class_2561.method_43469((String)"bonfie.system.farms.status", (Object[])new Object[]{cx2.mood()})));
        kN.text(class_3322, this.field_22793, (class_2561)class_52502, n3 + 8, n4 + 38, n5 - 16, n8);
        boolean bl = n5 >= 430;
        int n9 = n4 + 51;
        int n10 = n4 + n6 - 13;
        int n11 = n3 + 6;
        int n12 = bl ? Math.max(210, n5 * 56 / 100) : n5 - 12;
        int n13 = bl ? n11 + n12 + 7 : n3 + 8;
        int n14 = bl ? n9 : n9;
        int n15 = bl ? n3 + n5 - 7 - n13 : n5 - 16;
        int n16 = n = bl ? Math.max(38, n10 - n9 - 4) : Math.max(30, Math.min(48, n6 / 4));
        if (!bl) {
            n9 += n + 5;
        }
        this.drawFarmGraph(class_3322, n13, n14, n15, n, cx2.history());
        int n17 = n10 - 3;
        int n18 = Math.max(14, Math.min(29, (n17 - n9) / BodyFactory.values().length));
        for (BodyFactory bodyFactory : BodyFactory.values()) {
            int n19 = 0;
            int n20 = 0;
            double d3 = 0.0;
            double d4 = 0.0;
            for (cw cw3 : cx2.lines()) {
                if (cw3.factory() != bodyFactory) continue;
                if (cw3.repaired()) {
                    ++n19;
                    n20 += cw3.level();
                    d4 += BodyFactory.productionPerHour(cw3.level()) * cx2.multiplier();
                }
                d3 += cw3.stored();
            }
            int n21 = n9 + bodyFactory.ordinal() * n18;
            class_3322.method_25294(n11, n21, n11 + n12, n21 + Math.max(12, n18 - 2), n19 > 0 ? -1978195415 : 2015500316);
            class_3322.method_25294(n11, n21, n11 + 3, n21 + Math.max(12, n18 - 2), kb.farmColor(bodyFactory));
            class_3322.method_51427(new class_1799((class_1935)bodyFactory.output()), n11 + 7, n21 + Math.max(0, (n18 - 18) / 2));
            int n22 = n11 + Math.max(90, n12 - 185);
            kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43471((String)bodyFactory.nameKey()), n11 + 28, n21 + 3, Math.max(45, n22 - n11 - 34), n19 > 0 ? this.palette.title() : -4818046);
            class_5250 class_52503 = class_2561.method_43469((String)"bonfie.system.farms.line", (Object[])new Object[]{n19, 2, n20, (int)Math.floor(d3), String.format(Locale.ROOT, "%.1f", d4)});
            kN.text(class_3322, this.field_22793, (class_2561)class_52503, n22, n21 + Math.max(3, (n18 - 9) / 2), Math.min(178, n11 + n12 - n22 - 5), this.palette.subtitle());
        }
        kN.text(class_3322, this.field_22793, (class_2561)class_2561.method_43471((String)"bonfie.system.farms.collect_hint"), n3 + 8, n10, n5 - 16, this.palette.subtitle());
    }

   void playClick() {
      if (this.field_22787 != null && this.profile != null && this.profile.clickSound != 3) {
         class_3414 var1;
         float var2;
         if (this.profile.clickSound == 1) {
            var1 = class_3417.field_26980;
            var2 = 1.45F;
         } else if (this.profile.clickSound == 2) {
            var1 = (class_3414)class_3417.field_15204.comp_349();
            var2 = 1.2F;
         } else {
            var1 = (class_3414)class_3417.field_15015.comp_349();
            var2 = 1.0F;
         }

         this.field_22787.method_1483().method_4873(class_1109.method_4757(var1, var2, 0.42F));
      }
   }

   List<qb> contacts() {
      return qe.profiles().stream().filter(value -> !value.id.equals(this.profile.id)).toList();
   }

   List<qa> paintCanvases() {
      return this.profile != null && this.profile.paintings != null
         ? this.profile
            .paintings
            .stream()
            .sorted(Comparator.<qa>comparingLong(value -> value.modifiedAt).reversed().thenComparingInt(value -> value.number))
            .toList()
         : List.of();
   }

   void storeDesktopIcon(jT app, int x, int y) {
      int var4 = Math.max(1, this.field_22789 - this.desktopIconW() - 8);
      int var5 = Math.max(1, this.field_22790 - 24 - this.desktopIconH() - 33);
      this.profile.desktopIcons.put(app.id, new pY((float)(this.clampDesktopX(x) - 4) / var4, (float)(this.clampDesktopY(y) - 29) / var5));
      qe.changed();
      qe.save();
   }

   void undoPaint() {
      this.finishPaintEdit();
      if (!this.paintUndo.isEmpty()) {
         this.ensurePaintData();
         this.paintRedo.addLast(this.profile.paint);

         while (this.paintRedo.size() > 32) {
            this.paintRedo.removeFirst();
         }

         this.profile.paint = this.paintUndo.removeLast();
         qe.changed();
      }
   }

   void clearPaint() {
      this.finishPaintEdit();
      this.ensurePaintData();
      if (!this.isPaintBlank()) {
         this.paintUndo.addLast(this.profile.paint);

         while (this.paintUndo.size() > 32) {
            this.paintUndo.removeFirst();
         }

         this.paintRedo.clear();
         this.profile.paint = "0".repeat(160);
         qe.changed();
      }
   }

   String girlName() {
      return this.girl == null ? class_2561.method_43471("bonfie.system.unknown_girl").getString() : this.girl.method_5476().getString();
   }

   void renderTerminal(class_332 ctx) {
      int var2 = this.contentX();
      int var3 = this.contentY();
      int var4 = this.contentW();
      int var5 = this.contentH();
      ctx.method_25294(var2 + 6, var3 + 5, var2 + var4 - 6, var3 + var5 - 32, -368900090);
      kN.outline(ctx, var2 + 6, var3 + 5, var4 - 12, var5 - 37, -13998008);
      byte var6 = 11;
      int var7 = Math.max(1, (var5 - 48) / var6);
      int var8 = Math.max(0, this.terminalLines.size() - var7);
      int var9 = var3 + 11;

      for (int var10 = var8; var10 < this.terminalLines.size(); var10++) {
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43470(this.terminalLines.get(var10)),
            var2 + 12,
            var9,
            var4 - 24,
            var10 == this.terminalLines.size() - 1 ? -7343950 : -9452145
         );
         var9 += var6;
      }
   }

   boolean handleMusicPanelClick(double mouseX, double mouseY) {
      if (!pu.isActive()) {
         return false;
      } else {
         jW var5 = this.musicPanelBounds();
         int var6 = var5.x();
         int var7 = var5.y();
         int var8 = var5.w();
         if (inside(mouseX, mouseY, var6 + 7, var7 + 24, 20, 18)) {
            pu.togglePause(this.field_22787);
            this.playClick();
            return true;
         } else if (inside(mouseX, mouseY, var6 + 31, var7 + 24, 20, 18)) {
            pu.stop(this.field_22787);
            this.playClick();
            return true;
         } else {
            int var9 = var6 + 61;
            int var10 = Math.max(45, var8 - 70);
            int var11 = var7 + 34;
            if (inside(mouseX, mouseY, var9 - 3, var11 - 5, var10 + 6, 15)) {
               this.draggingMusicVolume = true;
               this.updateMusicVolume(mouseX);
               this.playClick();
               return true;
            } else {
               return inside(mouseX, mouseY, var5.x(), var5.y(), var5.w(), var5.h());
            }
         }
      }
   }

   void renderCalculator(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      int var8 = Math.min(246, var6 - 18);
      int var9 = var4 + (var6 - var8) / 2;
      int var10 = var5 + 8;
      ctx.method_25294(var9, var10, var9 + var8, var10 + 28, -737736177);
      kN.outline(ctx, var9, var10, var8, 28, kN.alpha(this.palette.accent(), 100));
      class_5250 var11 = class_2561.method_43470(this.calculator);
      kN.text(ctx, this.field_22793, var11, var9 + 8, var10 + 9, var8 - 16, this.palette.title());
      String[][] var12 = new String[][]{{"C", "⌫", "÷", "×"}, {"7", "8", "9", "−"}, {"4", "5", "6", "+"}, {"1", "2", "3", "="}, {"0", ".", "±", "="}};
      byte var13 = 3;
      int var14 = (var8 - var13 * 3) / 4;
      int var15 = Math.max(18, Math.min(27, (var7 - 49 - var13 * 4) / 5));
      int var16 = var5 + 42;

      for (int var17 = 0; var17 < var12.length; var17++) {
         for (int var18 = 0; var18 < 4; var18++) {
            if (var17 != 4 || var18 != 3) {
               int var19 = var12[var17][var18].equals("=") && var17 == 3 ? var15 * 2 + var13 : var15;
               int var20 = var9 + var18 * (var14 + var13);
               int var21 = var16 + var17 * (var15 + var13);
               boolean var22 = inside(mouseX, mouseY, var20, var21, var14, var19);
               ctx.method_25296(var20, var21, var20 + var14, var21 + var19, var22 ? kN.alpha(this.palette.accentDim(), 185) : -1239078604, -1206708964);
               kN.outline(ctx, var20, var21, var14, var19, kN.alpha(this.palette.accent(), var22 ? 180 : 55));
               ctx.method_25300(
                  this.field_22793,
                  var12[var17][var18],
                  var20 + var14 / 2,
                  var21 + Math.max(4, (var19 - 9) / 2),
                  var22 ? this.palette.title() : this.palette.label()
               );
            }
         }
      }
   }

   void placeBrowserField(jU field, int x, int y, int w, mu page) {
      field.place(x, y, w);
      boolean var6 = y >= page.formTop() && y + 16 <= page.formBot();
      field.field_22764 = var6;
      field.field_22763 = var6;
   }

   void drawPaintShape(jV from, jV to, int color) {
      if (from != null && to != null) {
         int var4 = Math.min(from.x(), to.x());
         int var5 = Math.max(from.x(), to.x());
         int var6 = Math.min(from.y(), to.y());
         int var7 = Math.max(from.y(), to.y());
         switch (this.selectedPaintTool) {
            case LINE:
               this.drawPaintLine(from.x(), from.y(), to.x(), to.y(), color);
               break;
            case RECTANGLE:
               this.drawPaintLine(var4, var6, var5, var6, color);
               this.drawPaintLine(var5, var6, var5, var7, color);
               this.drawPaintLine(var5, var7, var4, var7, color);
               this.drawPaintLine(var4, var7, var4, var6, color);
               break;
            case FILLED_RECTANGLE:
               for (int var8 = var6; var8 <= var7; var8++) {
                  this.drawPaintLine(var4, var8, var5, var8, color);
               }
               break;
            case ELLIPSE:
               this.drawPaintEllipse(var4, var6, var5, var7, color);
               break;
            default:
               this.setPaintRaw(to.x(), to.y(), color);
         }
      }
   }

   void newPaintCanvas() {
      this.finishPaintEdit();
      if (this.isCurrentPaintDirty()) {
         this.savePaintCanvas(false);
      }

      qa var1 = new qa(this.profile.nextPaintingId++, this.profile.nextPaintingNumber++, "0".repeat(160), System.currentTimeMillis());
      this.profile.paintings.add(var1);
      this.profile.activePaintingId = var1.id;
      this.profile.paint = var1.data;
      this.paintGallery = false;
      this.clearPaintHistory();
      qe.changed();
      qe.save();
      this.showToast(
         class_2561.method_43469("bonfie.system.paint.created", new Object[]{class_2561.method_43469("bonfie.system.paint.canvas", new Object[]{var1.number})})
            .getString()
      );
   }

   static String readableBytes(long l) {
        if (l < 1024L) {
            return (((long)l) + " Б");
        }
        if (l < 0x100000L) {
            return String.format(Locale.ROOT, "%.1f \u041a\u0411", (double)l / 1024.0);
        }
        if (l < 0x40000000L) {
            return String.format(Locale.ROOT, "%.1f \u041c\u0411", (double)l / 1048576.0);
        }
        return String.format(Locale.ROOT, "%.1f \u0413\u0411", (double)l / 1.073741824E9);
    }

   void updateTrackScroll(double mouseY, int total, int visible) {
      int var5 = this.contentY() + 7;
      int var6 = Math.max(18, visible * 23 - 3);
      int var7 = Math.max(16, Math.round((float)((var6 - 4) * visible) / Math.max(1, total)));
      int var8 = Math.max(1, var6 - 4 - var7);
      float var9 = ((float)mouseY - (var5 + 2) - var7 / 2.0F) / var8;
      int var10 = Math.max(0, total - visible);
      this.listOffset = Math.max(0, Math.min(var10, Math.round(var9 * var10)));
   }

   void drawPaintIconLine(class_332 ctx, int x0, int y0, int x1, int y1, int color) {
      int var7 = Math.abs(x1 - x0);
      int var8 = x0 < x1 ? 1 : -1;
      int var9 = -Math.abs(y1 - y0);
      int var10 = y0 < y1 ? 1 : -1;
      int var11 = var7 + var9;

      while (true) {
         ctx.method_25294(x0, y0, x0 + 2, y0 + 2, color);
         if (x0 == x1 && y0 == y1) {
            return;
         }

         int var12 = var11 * 2;
         if (var12 >= var9) {
            var11 += var9;
            x0 += var8;
         }

         if (var12 <= var7) {
            var11 += var7;
            y0 += var10;
         }
      }
   }

   void selectPaintCanvas(qa selected) {
      this.finishPaintEdit();
      if (selected != null) {
         if (this.profile.activePaintingId == selected.id) {
            this.paintGallery = false;
            this.listOffset = 0;
         } else {
            if (this.isCurrentPaintDirty()) {
               this.savePaintCanvas(false);
            }

            this.profile.activePaintingId = selected.id;
            this.profile.paint = selected.data;
            this.paintGallery = false;
            this.listOffset = 0;
            this.clearPaintHistory();
            qe.changed();
            qe.save();
            this.showToast(
               class_2561.method_43469(
                     "bonfie.system.paint.opened", new Object[]{class_2561.method_43469("bonfie.system.paint.canvas", new Object[]{selected.number})}
                  )
                  .getString()
            );
         }
      }
   }

   jW desktopIconBounds(jT target, int index) {
      int var3 = this.desktopIconW();
      int var4 = this.desktopIconH();
      if (this.pressedApp == target && this.appDragMoved) {
         return new jW(this.draggedAppX, this.draggedAppY, var3, var4);
      } else {
         pY var5 = this.profile.desktopIcons.get(target.id);
         if (var5 != null) {
            int var10 = 4 + Math.round(var5.x * Math.max(0, this.field_22789 - var3 - 8));
            int var12 = 29 + Math.round(var5.y * Math.max(0, this.field_22790 - 24 - var4 - 33));
            return new jW(this.clampDesktopX(var10), this.clampDesktopY(var12), var3, var4);
         } else {
            int var6 = this.iconRows();
            if (index < jT.values().length / 2) {
               int var11 = index / var6;
               int var13 = index % var6;
               return new jW(9 + var11 * (var3 + 5), 32 + var13 * (var4 + 4), var3, var4);
            } else {
               int var7 = index - jT.values().length / 2;
               int var8 = var7 / var6;
               int var9 = var7 % var6;
               return new jW(this.field_22789 - 9 - var3 - var8 * (var3 + 5), 32 + var9 * (var4 + 4), var3, var4);
            }
         }
      }
   }

   void renderPaintLibraryBar(class_332 ctx, int mouseX, int mouseY, jX layout) {
      int var5 = this.contentX();
      int var6 = this.contentW();
      int var7 = layout.libraryY();
      this.renderPaintLibraryButton(
         ctx, var5 + 8, var7, 58, class_2561.method_43471("bonfie.system.paint.new"), inside(mouseX, mouseY, var5 + 8, var7, 58, 23), false
      );
      this.renderPaintLibraryButton(
         ctx, var5 + 69, var7, 68, class_2561.method_43471("bonfie.system.paint.save"), inside(mouseX, mouseY, var5 + 69, var7, 68, 23), false
      );
      this.renderPaintLibraryButton(
         ctx,
         var5 + 140,
         var7,
         86,
         class_2561.method_43469("bonfie.system.paint.library", new Object[]{this.profile.paintings.size()}),
         inside(mouseX, mouseY, var5 + 140, var7, 86, 23),
         this.paintGallery
      );
      qa var8 = this.currentPainting();
      class_5250 var9 = var8 == null
         ? class_2561.method_43471("bonfie.system.paint.untitled")
         : class_2561.method_43469("bonfie.system.paint.canvas", new Object[]{var8.number});
      if (this.isCurrentPaintDirty()) {
         var9 = class_2561.method_43469("bonfie.system.paint.dirty", new Object[]{var9});
      }

      int var10 = var5 + 235;
      ctx.method_25294(var10, var7, var5 + var6 - 8, var7 + 23, 1427446051);
      kN.outline(ctx, var10, var7, Math.max(1, var5 + var6 - 8 - var10), 23, kN.alpha(this.palette.accent(), 55));
      kN.text(
         ctx,
         this.field_22793,
         var9,
         var10 + 7,
         var7 + 7,
         Math.max(20, var5 + var6 - var10 - 22),
         this.isCurrentPaintDirty() ? this.palette.title() : this.palette.subtitle()
      );
   }

   void dropBrowserFields() {
      if (this.browser != null && this.browserTemper != null) {
         this.browser.rememberDraft(this.browserTemper.method_1882(), this.browserLook == null ? "" : this.browserLook.method_1882());
      }

      if (this.browserTemper != null) {
         this.method_37066(this.browserTemper);
         this.browserTemper = null;
      }

      if (this.browserLook != null) {
         this.method_37066(this.browserLook);
         this.browserLook = null;
      }
   }

   static String formatNumber(double value) {
      if (Math.abs(value - Math.rint(value)) < 1.0E-9) {
         return Long.toString(Math.round(value));
      } else {
         String var2 = String.format(Locale.ROOT, "%.8f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
         return var2.length() > 16 ? String.format(Locale.ROOT, "%.8g", value) : var2;
      }
   }

   void statCard(class_332 ctx, int x, int y, int w, class_2561 title, String value, kL glyph) {
      kN.surface(ctx, x, y, w, 34, this.palette, 0.1F, false);
      kN.glyph(ctx, glyph, x + 7, y + 10, 12, this.palette.accent());
      kN.text(ctx, this.field_22793, title, x + 25, y + 5, w - 31, this.palette.subtitle());
      kN.text(ctx, this.field_22793, class_2561.method_43470(value), x + 25, y + 18, w - 31, this.palette.title());
   }

   void renderWallpaper(class_332 ctx) {
      kL var2 = this.girl == null ? kL.ROBOT : kN.specialtyGlyph(this.girl);
      String var3 = this.profile == null ? "bonfie" : this.profile.girl;
      int var4 = this.profile == null ? 0 : this.profile.wallpaper;
      ma.render(ctx, this.field_22789, this.field_22790, 24, this.ticks, var3, var4, this.palette, var2);
      this.renderDesktopEffects(ctx);
   }

   void updateMusicVolume(double mouseX) {
      jW var3 = this.musicPanelBounds();
      int var4 = var3.x() + 61;
      int var5 = Math.max(45, var3.w() - 70);
      this.profile.musicVolume = Math.max(0, Math.min(100, Math.round(((float)mouseX - var4) * 100.0F / var5)));
      pu.setVolume(this.profile.musicVolume / 100.0F);
      qe.changed();
   }

   void startSnake() {
      this.snake.clear();
      this.snake.addFirst(new jV(8, 7));
      this.snake.addLast(new jV(7, 7));
      this.snake.addLast(new jV(6, 7));
      this.snakeDx = this.pendingSnakeDx = 1;
      this.snakeDy = this.pendingSnakeDy = 0;
      this.snakeScore = 0;
      this.snakeTick = 0;
      this.snakeAlive = true;
      this.placeSnakeFood();
   }

   void renderToast(class_332 ctx) {
      if (this.toastTicks > 0 && !this.toast.isBlank()) {
         int var2 = Math.min(this.field_22789 - 24, Math.max(150, this.field_22793.method_1727(this.toast) + 22));
         int var3 = this.field_22789 - var2 - 9;
         int var4 = this.field_22790 - 24 - 34 - (pu.isActive() ? this.musicPanelBounds().h() + 5 : 0);
         ctx.method_25296(var3, var4, var3 + var2, var4 + 25, kN.alpha(this.palette.accentDim(), 220), -317647844);
         kN.outline(ctx, var3, var4, var2, 25, this.palette.accent());
         kN.glyph(ctx, kL.CHECK, var3 + 7, var4 + 8, 9, this.palette.title());
         kN.text(ctx, this.field_22793, class_2561.method_43470(this.toast), var3 + 22, var4 + 8, var2 - 28, this.palette.label());
      }
   }

   void sendMail(qb recipient) {
      if (this.mailSubject != null && this.mailBody != null) {
         String var2 = this.mailSubject.method_1882().trim();
         String var3 = this.mailBody.method_1882().trim();
         if (var3.isEmpty()) {
            this.showToast(class_2561.method_43471("bonfie.system.mail.need_body").getString());
         } else {
            if (var2.isEmpty()) {
               var2 = class_2561.method_43471("bonfie.system.mail.no_subject").getString();
            }

            long var4 = System.currentTimeMillis();
            pZ var6 = new pZ(this.profile.name, var2, var3, var4);
            if (!qe.deliverMail(recipient.id, var6)) {
               this.showToast(class_2561.method_43471("bonfie.system.mail.failed").getString());
            } else {
               pZ var7 = new pZ(recipient.name, var2, var3, var4);
               var7.read = true;
               this.profile.outbox.add(var7);
               qe.changed();
               qe.save();
               this.mailSubject.method_1852("");
               this.mailBody.method_1852("");
               this.showToast(class_2561.method_43469("bonfie.system.mail.sent", new Object[]{recipient.name}).getString());
            }
         }
      }
   }

   int contentW() {
      return this.windowW() - 4;
   }

   void infoLine(class_332 ctx, int x, int y, int w, class_2561 line) {
      ctx.method_25294(x, y + 9, x + Math.min(28, w), y + 9 + 1, kN.alpha(this.palette.accent(), 60));
      kN.text(ctx, this.field_22793, line, x, y, w, this.palette.label());
   }

   int paintIndex(int x, int y) {
      return this.paintIndex(this.profile.paint, x, y);
   }

   void setSnakeDirection(int dx, int dy) {
      if (this.snakeAlive) {
         if (dx != -this.snakeDx || dy != -this.snakeDy) {
            this.pendingSnakeDx = dx;
            this.pendingSnakeDy = dy;
         }
      }
   }

   void drawWrapped(class_332 ctx, class_2561 text, int x, int y, int w, int h, int color) {
      byte var8 = 11;
      int var9 = Math.max(1, h / var8);
      List<net.minecraft.class_5481> var10 = this.field_22793.method_1728(text, Math.max(12, w));

      for (int var11 = 0; var11 < Math.min(var9, var10.size()); var11++) {
         ctx.method_51430(this.field_22793, (class_5481)var10.get(var11), x, y + var11 * var8, color, false);
      }
   }

   class_2561 effectsOption() {
      return switch (this.profile.effects) {
         case 1 -> class_2561.method_43471("bonfie.system.settings.effects.1");
         case 2 -> class_2561.method_43471("bonfie.system.settings.effects.2");
         case 3 -> class_2561.method_43471("bonfie.system.settings.effects.3");
         default -> class_2561.method_43471("bonfie.system.settings.effects.0");
      };
   }

   boolean isCurrentPaintDirty() {
      this.ensurePaintData();
      qa var1 = this.currentPainting();
      return var1 == null ? !this.isPaintBlank() : !this.profile.paint.equals(var1.data);
   }

   void drawPaintEllipse(int minX, int minY, int maxX, int maxY, int color) {
      if (minX != maxX && minY != maxY) {
         double var6 = (minX + maxX) * 0.5;
         double var8 = (minY + maxY) * 0.5;
         double var10 = (maxX - minX) * 0.5;
         double var12 = (maxY - minY) * 0.5;
         int var14 = Math.max(32, (maxX - minX + maxY - minY) * 12);
         int var15 = (int)Math.round(var6 + var10);
         int var16 = (int)Math.round(var8);

         for (int var17 = 1; var17 <= var14; var17++) {
            double var18 = (Math.PI * 2) * var17 / var14;
            int var20 = (int)Math.round(var6 + var10 * Math.cos(var18));
            int var21 = (int)Math.round(var8 + var12 * Math.sin(var18));
            this.drawPaintLine(var15, var16, var20, var21, color);
            var15 = var20;
            var16 = var21;
         }
      } else {
         this.drawPaintLine(minX, minY, maxX, maxY, color);
      }
   }

   void smallButton(class_332 ctx, int x, int y, int w, int h, kL glyph, boolean hover, class_2561 tooltip) {
      ctx.method_25294(x, y, x + w, y + h, hover ? kN.alpha(this.palette.accentDim(), 190) : -1725880785);
      kN.outline(ctx, x, y, w, h, kN.alpha(this.palette.accent(), hover ? 190 : 70));
      kN.glyph(ctx, glyph, x + (w - 9) / 2, y + (h - 9) / 2, 9, hover ? this.palette.title() : this.palette.accent());
   }

   int contentY() {
      return this.windowY() + 27;
   }

   void renderPaintAction(class_332 ctx, int x, int y, int w, int h, int action, boolean hover, boolean enabled) {
      int var9 = !enabled ? 1142233379 : (hover ? kN.alpha(this.palette.accentDim(), 145) : 2048203043);
      int var10 = !enabled ? kN.alpha(this.palette.subtitle(), 65) : (hover ? this.palette.title() : this.palette.subtitle());
      ctx.method_25294(x, y, x + w, y + h, var9);
      kN.outline(ctx, x, y, w, h, kN.alpha(this.palette.accent(), enabled ? (hover ? 170 : 70) : 35));
      if (action == 2) {
         kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.paint.clear"), x + 4, y + Math.max(4, (h - 8) / 2), w - 8, var10);
      } else {
         int var11 = y + h / 2;
         if (action == 0) {
            ctx.method_25294(x + 7, var11 - 1, x + w - 6, var11 + 1, var10);
            ctx.method_25294(x + 6, var11 - 1, x + 10, var11 - 5, var10);
            ctx.method_25294(x + 6, var11, x + 10, var11 + 4, var10);
         } else {
            ctx.method_25294(x + 6, var11 - 1, x + w - 7, var11 + 1, var10);
            ctx.method_25294(x + w - 10, var11 - 5, x + w - 6, var11 - 1, var10);
            ctx.method_25294(x + w - 10, var11, x + w - 6, var11 + 4, var10);
         }
      }
   }

   int desktopIconW() {
      return Math.max(38, Math.min(66, (this.field_22789 - 18 - 15) / 4));
   }

   int stat(class_2960 id) {
      return this.field_22787.field_1724 == null ? 0 : this.field_22787.field_1724.method_3143().method_15025(class_3468.field_15419.method_14956(id));
   }

   void drawFarmGraph(class_332 ctx, int x, int y, int w, int h, int[] history) {
      if (w > 4 && h > 4) {
         ctx.method_25294(x, y, x + w, y + h, -1274408938);
         kN.outline(ctx, x, y, w, h, kN.alpha(this.palette.accent(), 75));
         kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.farms.graph"), x + 5, y + 4, w - 10, this.palette.subtitle());
         if (history.length != 0) {
            int var7 = y + 16;
            int var8 = Math.max(3, h - 20);
            int var9 = Math.max(1, (w - 10) / history.length);

            for (int var10 = 0; var10 < history.length; var10++) {
               int var11 = Math.max(0, Math.min(130, history[var10]));
               int var12 = Math.round(var8 * var11 / 130.0F);
               int var13 = x + 5 + var10 * var9;
               ctx.method_25294(var13, var7 + var8 - var12, var13 + Math.max(1, var9 - 1), var7 + var8, var11 == 0 ? -9682872 : this.palette.accent());
            }
         }
      }
   }

   void calculateResult() {
      if (this.calculatorOperation != 0 && !this.calculator.equals("Ошибка")) {
         double var1 = this.calculatorValue();

         double var3 = switch (this.calculatorOperation) {
            case '+' -> this.calculatorStored + var1;
            case '×' -> this.calculatorStored * var1;
            case '÷' -> var1 == 0.0 ? Double.NaN : this.calculatorStored / var1;
            case '−' -> this.calculatorStored - var1;
            default -> var1;
         };
         this.calculator = Double.isFinite(var3) ? formatNumber(var3) : "Ошибка";
         this.calculatorOperation = 0;
         this.calculatorFresh = true;
      }
   }

   void renderPaint(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      jX var8 = this.paintLayout();
      this.renderPaintLibraryBar(ctx, mouseX, mouseY, var8);
      if (this.paintGallery) {
         this.renderPaintGallery(ctx, mouseX, mouseY, var8);
      } else {
         jY var9 = null;
         jY[] var10 = jY.values();

         for (int var11 = 0; var11 < var10.length; var11++) {
            int var12 = var8.toolbarX() + var11 * (var8.toolSize() + var8.toolGap());
            boolean var13 = inside(mouseX, mouseY, var12, var8.toolbarY(), var8.toolSize(), var8.toolSize());
            boolean var14 = this.selectedPaintTool == var10[var11];
            int var15 = var14 ? kN.alpha(this.palette.accentDim(), 205) : (var13 ? kN.alpha(this.palette.accentDim(), 125) : 2048203043);
            ctx.method_25294(var12, var8.toolbarY(), var12 + var8.toolSize(), var8.toolbarY() + var8.toolSize(), var15);
            kN.outline(
               ctx, var12, var8.toolbarY(), var8.toolSize(), var8.toolSize(), var14 ? this.palette.title() : kN.alpha(this.palette.accent(), var13 ? 170 : 70)
            );
            this.renderPaintToolIcon(
               ctx, var10[var11], var12, var8.toolbarY(), var8.toolSize(), !var14 && !var13 ? this.palette.subtitle() : this.palette.title()
            );
            if (var13) {
               var9 = var10[var11];
            }
         }

         int var24 = var8.actionsX();
         boolean var25 = inside(mouseX, mouseY, var24, var8.toolbarY(), 26, var8.toolSize());
         boolean var26 = inside(mouseX, mouseY, var24 + 29, var8.toolbarY(), 26, var8.toolSize());
         boolean var27 = inside(mouseX, mouseY, var24 + 58, var8.toolbarY(), 58, var8.toolSize());
         this.renderPaintAction(ctx, var24, var8.toolbarY(), 26, var8.toolSize(), 0, var25, !this.paintUndo.isEmpty());
         this.renderPaintAction(ctx, var24 + 29, var8.toolbarY(), 26, var8.toolSize(), 1, var26, !this.paintRedo.isEmpty());
         this.renderPaintAction(ctx, var24 + 58, var8.toolbarY(), 58, var8.toolSize(), 2, var27, !this.isPaintBlank());
         int var28 = var8.cell();
         int var16 = var8.canvasX();
         int var17 = var8.canvasY();

         for (int var18 = 0; var18 < 10; var18++) {
            for (int var19 = 0; var19 < 16; var19++) {
               int var20 = this.paintIndex(var19, var18);
               int var21 = PAINT_COLORS[Math.floorMod(var20, PAINT_COLORS.length)];
               int var22 = var16 + var19 * var28;
               int var23 = var17 + var18 * var28;
               ctx.method_25294(var22, var23, var22 + var28, var23 + var28, var21);
               kN.outline(ctx, var22, var23, var28, var28, 788529151);
            }
         }

         jV var29 = this.paintCellAt(mouseX, mouseY, false);
         if (var29 != null) {
            kN.outline(ctx, var16 + var29.x() * var28, var17 + var29.y() * var28, var28, var28, -1);
         }

         kN.outline(ctx, var16 - 2, var17 - 2, var8.canvasW() + 4, var8.canvasH() + 4, this.palette.accent());
         int var30 = var8.paletteY();
         int var31 = var8.swatch();
         int var32 = var8.paletteX();

         for (int var33 = 0; var33 < PAINT_COLORS.length; var33++) {
            int var35 = var32 + var33 * (var31 + 3);
            ctx.method_25294(var35, var30, var35 + var31, var30 + var31, PAINT_COLORS[var33]);
            kN.outline(ctx, var35, var30, var31, var31, var33 == this.selectedPaintColor ? -1 : kN.alpha(this.palette.accent(), 80));
         }

         class_5250 var34;
         if (var9 != null) {
            var34 = class_2561.method_43469("bonfie.system.paint.choose_tool", new Object[]{var9.title()});
         } else if (var25) {
            var34 = class_2561.method_43471("bonfie.system.paint.undo_hint");
         } else if (var26) {
            var34 = class_2561.method_43471("bonfie.system.paint.redo_hint");
         } else if (var27) {
            var34 = class_2561.method_43471("bonfie.system.paint.clear_hint");
         } else {
            var34 = class_2561.method_43469("bonfie.system.paint.status", new Object[]{this.selectedPaintTool.title()});
         }

         kN.text(ctx, this.field_22793, var34, var4 + 8, Math.min(var5 + var7 - 12, var30 + var31 + 5), var6 - 16, this.palette.subtitle());
      }
   }

   void updatePaintGesture(jV cell) {
      if (this.paintEditing && this.paintBeforeEdit != null) {
         int var2 = this.selectedPaintTool == jY.ERASER ? 0 : this.selectedPaintColor;
         if (this.selectedPaintTool.isShape()) {
            this.profile.paint = this.paintBeforeEdit;
            this.drawPaintShape(this.paintAnchor, cell, var2);
         } else {
            this.drawPaintLine(this.paintLast.x(), this.paintLast.y(), cell.x(), cell.y(), var2);
         }

         this.paintLast = cell;
      }
   }

   void fireSystemEvent() {
      int var1;
      do {
         var1 = this.snakeRandom.nextInt(SYSTEM_EVENT_KEYS.length);
      } while (var1 == this.lastSystemEvent && SYSTEM_EVENT_KEYS.length > 1);

      this.lastSystemEvent = var1;
      this.showToast(class_2561.method_43469(SYSTEM_EVENT_KEYS[var1], new Object[]{this.girlName()}).getString());
      this.playNotificationSound(var1);
      this.nextSystemEventTick = this.ticks + 20 * (45 + this.snakeRandom.nextInt(51));
   }

   void requestFarmSnapshot() {
      this.farmRefresh = 40;
      if (ClientPlayNetworking.canSend(Ep.MONITOR_REQUEST)) {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeInt(this.entityId);
         ClientPlayNetworking.send(Ep.MONITOR_REQUEST, var1);
      }
   }

   void characteristic(class_332 ctx, int x, int y, int w, kL glyph, class_2561 title, String value, float progress, int color) {
      this.characteristic(ctx, x, y, w, glyph, title, value, progress, color, false);
   }

   public void method_25432() {
      this.commitCurrentFields();
      qe.save();
      if (this.browser != null) {
         if (this.browserLinkHold) {
            this.browser.silence();
         } else {
            this.browser.dispose();
         }
      }

      this.browserLinkHold = false;
      if (this.field_22787 != null) {
         pu.stop(this.field_22787);
      }

      this.releaseScreenshotTextures();
      this.showNativeCursor();
      super.method_25432();
   }

   List<jS> achievements() {
      di var1 = dj.get(this.entityId);
      int var2 = qi.list(false).size();
      return List.of(
         new jS("bonfie.system.achievement.first_boot", (int)Math.min(1L, this.profile.opens), 1),
         new jS("bonfie.system.achievement.explorer", this.profile.usedApps.size(), 5),
         new jS("bonfie.system.achievement.all_apps", this.profile.usedApps.size(), jT.values().length),
         new jS("bonfie.system.achievement.notebook", this.profile.notes.isBlank() ? 0 : 1, 1),
         new jS("bonfie.system.achievement.reminder", this.profile.reminders.size(), 1),
         new jS("bonfie.system.achievement.mail", this.profile.inbox.size() + this.profile.outbox.size(), 1),
         new jS("bonfie.system.achievement.snake", this.profile.snakeBest, 10),
         new jS("bonfie.system.achievement.photographer", var2, 1),
         new jS("bonfie.system.achievement.memory", dd.getMemoryEvents(), 25),
         new jS("bonfie.system.achievement.together", (int)Math.min(2147483647L, var1.daysTogether()), 7),
         new jS("bonfie.system.achievement.mechanics", dd.getMechanicsTried(), 5),
         new jS("bonfie.system.achievement.uptime", (int)Math.min(2147483647L, this.profile.desktopTicks), 12000)
      );
   }

   void releaseScreenshotTextures() {
      if (this.field_22787 != null) {
         for (jZ var2 : this.screenshotTextures.values()) {
            this.field_22787.method_1531().method_4615(var2.id());
         }
      }

      this.screenshotTextures.clear();
      this.failedScreenshotTextures.clear();
   }

   void beginShutdown() {
      if (this.shutdownTicks < 0) {
         this.shutdownTicks = 0;
         if (this.browser != null) {
            this.browser.silence();
         }

         this.app = null;
         this.toast = "";
         this.method_37067();
         if (this.field_22787 != null) {
            pu.stop(this.field_22787);
         }
      }
   }

   public void method_25393() {
      super.method_25393();
      this.ticks++;
      if (this.shutdownTicks >= 0) {
         if (++this.shutdownTicks >= 140 && this.field_22787 != null) {
            this.field_22787.method_1507(null);
         }
      } else if (this.girl != null && this.girl.isPoweredOff()) {
         this.beginShutdown();
      } else {
         if (this.bootTicks < 72) {
            this.bootTicks++;
         }

         if (this.toastTicks > 0) {
            this.toastTicks--;
         }

         if (this.browser != null) {
            if (this.app == jT.BROWSER) {
               this.browser.tick();
            } else {
               this.browser.silence();
            }
         }

         if (--this.focusHeartbeat <= 0 && ClientPlayNetworking.canSend(Ev.MENU_FOCUS)) {
            this.focusHeartbeat = 20;
            class_2540 var1 = PacketByteBufs.create();
            var1.writeInt(this.entityId);
            ClientPlayNetworking.send(Ev.MENU_FOCUS, var1);
         }

         if (this.profile != null) {
            this.profile.desktopTicks++;
            if (this.ticks % 100 == 0) {
               qe.changed();
            }

            int var2 = this.unreadMail();
            if (var2 > this.knownUnread) {
               this.showToast(class_2561.method_43469("bonfie.system.mail.new", new Object[]{var2 - this.knownUnread}).getString());
               this.playNotificationSound(5);
            }

            this.knownUnread = var2;
         }

         if (this.antivirusScanning && this.antivirusProgress < 100 && this.ticks % 2 == 0) {
            this.antivirusProgress++;
            if (this.antivirusProgress >= 100) {
               this.antivirusScanning = false;
               this.showToast(class_2561.method_43471("bonfie.system.antivirus.clean").getString());
            }
         }

         if (this.app == jT.SNAKE && this.snakeAlive && ++this.snakeTick >= 4) {
            this.snakeTick = 0;
            this.advanceSnake();
         }

         if (this.app == jT.FARMS && --this.farmRefresh <= 0) {
            this.requestFarmSnapshot();
         }

         if (this.bootTicks >= 72 && this.ticks >= this.nextSystemEventTick) {
            this.fireSystemEvent();
         }

         pu.keepPlaying(this.field_22787);
      }
   }

   public boolean method_25400(char chr, int modifiers) {
      return this.bootTicks >= 72 && this.shutdownTicks < 0 ? super.method_25400(chr, modifiers) : true;
   }

   void renderAntivirus(class_332 class_3322, int n, int n2) {
        int n3 = this.contentX();
        int n4 = this.contentY();
        int n5 = this.contentW();
        int n6 = this.contentH();
        int n7 = n3 + n5 / 2;
        int n8 = Math.min(64, Math.max(36, n6 / 3));
        int n9 = this.antivirusScanning ? 100 + (int)(90.0 * (Math.sin((double)this.ticks * 0.25) + 1.0) * 0.5) : 160;
        kN.glyph(class_3322, kL.SHIELD, n7 - n8 / 2, n4 + 16, n8, kN.alpha(this.palette.accent(), n9));
        class_3322.method_27534(this.field_22793, (class_2561)class_2561.method_43469((String)"bonfie.system.antivirus.guardian", (Object[])new Object[]{this.guardianName()}), n7, n4 + 19 + n8, this.palette.title());
        class_5250 class_52502 = this.antivirusScanning ? class_2561.method_43469((String)"bonfie.system.antivirus.scanning", (Object[])new Object[]{this.antivirusProgress}) : (this.antivirusProgress >= 100 ? class_2561.method_43471((String)"bonfie.system.antivirus.clean") : class_2561.method_43471((String)"bonfie.system.antivirus.ready"));
        class_3322.method_27534(this.field_22793, (class_2561)class_52502, n7, n4 + 34 + n8, this.palette.label());
        this.meter(class_3322, n3 + Math.max(10, n5 / 6), n4 + 51 + n8, Math.max(80, n5 * 2 / 3), (float)this.antivirusProgress / 100.0f, (class_2561)class_2561.method_43470((String)((Object)(((int)this.antivirusProgress) + "%"))), this.antivirusProgress >= 100 ? -9907558 : this.palette.accent());
        int n10 = Math.min(150, n5 - 32);
        int n11 = n7 - n10 / 2;
        int n12 = n4 + n6 - 31;
        this.actionButton(class_3322, n11, n12, n10, 21, kL.SHIELD, (class_2561)class_2561.method_43471((String)(this.antivirusScanning ? "bonfie.system.antivirus.running" : "bonfie.system.antivirus.scan")), kb.inside(n, n2, n11, n12, n10, 21), !this.antivirusScanning);
    }

   void renderWindow(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.windowX();
      int var5 = this.windowY();
      int var6 = this.windowW();
      int var7 = this.windowH();
      ctx.method_25294(var4 + 5, var5 + 6, var4 + var6 + 5, var5 + var7 + 6, 1711276032);
      ctx.method_25296(var4, var5, var4 + var6, var5 + var7, kN.mix(-216852960, this.palette.panelTop(), 0.35F), -217379565);
      kN.outline(ctx, var4, var5, var6, var7, kN.mix(-11775136, this.palette.accent(), 0.55F));
      ctx.method_25296(var4 + 1, var5 + 1, var4 + var6 - 1, var5 + 25, kN.alpha(this.palette.accentDim(), 185), -703063259);
      kN.glyph(ctx, this.app.glyph, var4 + 8, var5 + 8, 9, this.palette.title());
      kN.text(ctx, this.field_22793, this.app.title(), var4 + 23, var5 + 8, var6 - 78, this.palette.title());
      boolean var8 = inside(mouseX, mouseY, var4 + var6 - 24, var5 + 3, 20, 19);
      ctx.method_25294(var4 + var6 - 24, var5 + 3, var4 + var6 - 4, var5 + 22, var8 ? -641120428 : 1428366897);
      kN.glyph(ctx, kL.CLOSE, var4 + var6 - 18, var5 + 8, 9, var8 ? -1 : this.palette.subtitle());
      ctx.method_44379(var4 + 2, var5 + 26, var4 + var6 - 2, var5 + var7 - 2);
      this.renderApp(ctx, mouseX, mouseY);
      ctx.method_44380();
   }

   void badge(class_332 ctx, int x, int y, int value) {
      String var5 = value > 99 ? "99+" : Integer.toString(value);
      int var6 = Math.max(13, this.field_22793.method_1727(var5) + 6);
      ctx.method_25294(x - var6 + 13, y, x + 13, y + 13, -1945753);
      kN.outline(ctx, x - var6 + 13, y, var6, 13, -22860);
      ctx.method_25300(this.field_22793, var5, x + 13 - var6 / 2, y + 3, -1);
   }

   void worldCard(class_332 ctx, int x, int y, int w, kL glyph, class_2561 title, class_2561 value) {
      kN.surface(ctx, x, y, w, 30, this.palette, 0.08F, false);
      kN.glyph(ctx, glyph, x + 8, y + 9, 12, this.palette.accent());
      kN.text(ctx, this.field_22793, title, x + 27, y + 5, w - 35, this.palette.subtitle());
      kN.text(ctx, this.field_22793, value, x + 27, y + 17, w - 35, this.palette.title());
   }

   void renderStats(class_332 ctx) {
      int var2 = this.contentX();
      int var3 = this.contentY();
      int var4 = this.contentW();
      di var5 = dj.get(this.entityId);
      int var6 = this.stat(class_3468.field_15417);
      int var7 = this.stat(class_3468.field_15377);
      this.sectionTitle(ctx, var2 + 8, var3 + 7, kL.COMPASS, class_2561.method_43471("bonfie.system.stats.game"));
      int var8 = var3 + 25;
      this.statCard(ctx, var2 + 8, var8, (var4 - 20) / 2, class_2561.method_43471("bonfie.system.stats.play_time"), formatPlayTime(var6), kL.CLOCK);
      this.statCard(
         ctx,
         var2 + 12 + (var4 - 20) / 2,
         var8,
         (var4 - 20) / 2,
         class_2561.method_43471("bonfie.system.stats.distance"),
         String.format(Locale.ROOT, "%.1f км", var7 / 100000.0F),
         kL.COMPASS
      );
      var8 += 38;
      this.statCard(
         ctx,
         var2 + 8,
         var8,
         (var4 - 20) / 2,
         class_2561.method_43471("bonfie.system.stats.deaths"),
         Integer.toString(this.stat(class_3468.field_15421)),
         kL.ALERT
      );
      this.statCard(
         ctx,
         var2 + 12 + (var4 - 20) / 2,
         var8,
         (var4 - 20) / 2,
         class_2561.method_43471("bonfie.system.stats.mob_kills"),
         Integer.toString(this.stat(class_3468.field_15414)),
         kL.SWORD
      );
      var8 += 43;
      this.sectionTitle(ctx, var2 + 8, var8, kL.HEART, class_2561.method_43469("bonfie.system.stats.life", new Object[]{this.girlName()}));
      var8 += 19;
      this.statCard(ctx, var2 + 8, var8, (var4 - 28) / 3, class_2561.method_43471("bonfie.system.stats.days"), Long.toString(var5.daysTogether()), kL.CLOCK);
      this.statCard(
         ctx,
         var2 + 12 + (var4 - 28) / 3,
         var8,
         (var4 - 28) / 3,
         class_2561.method_43471("bonfie.system.stats.memories"),
         Integer.toString(dd.getMemoryEvents()),
         kL.BOOK
      );
      this.statCard(
         ctx,
         var2 + 16 + (var4 - 28) / 3 * 2,
         var8,
         (var4 - 28) / 3,
         class_2561.method_43471("bonfie.system.stats.mechanics"),
         Integer.toString(dd.getMechanicsTried()),
         kL.TOOL
      );
      var8 += 38;
      this.statCard(ctx, var2 + 8, var8, (var4 - 20) / 2, class_2561.method_43471("bonfie.system.stats.messages"), Long.toString(var5.messages()), kL.CHAT);
      this.statCard(
         ctx,
         var2 + 12 + (var4 - 20) / 2,
         var8,
         (var4 - 20) / 2,
         class_2561.method_43471("bonfie.system.stats.adventures"),
         Integer.toString(var5.adventures()),
         kL.MAP
      );
   }

   static boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
      return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.shutdownTicks >= 0) {
         return true;
      } else if (this.bootTicks < 72) {
         return true;
      } else if (keyCode == 256) {
         if (this.app != jT.BROWSER
            || (this.browserTemper == null || !this.browserTemper.method_25370()) && (this.browserLook == null || !this.browserLook.method_25370())) {
            if (this.viewedScreenshot != null) {
               this.viewedScreenshot = null;
            } else if (this.app == jT.PAINT && this.paintGallery) {
               this.paintGallery = false;
            } else if (this.app == null) {
               this.method_25419();
            } else {
               this.closeApp();
            }

            return true;
         } else {
            if (this.browserTemper != null) {
               this.browserTemper.method_25365(false);
            }

            if (this.browserLook != null) {
               this.browserLook.method_25365(false);
            }

            return true;
         }
      } else {
         if (this.app == jT.PAINT) {
            boolean var4 = (modifiers & 2) != 0;
            if (var4 && keyCode == 83) {
               this.savePaintCanvas(true);
               this.playClick();
               return true;
            }

            if (var4 && keyCode == 78) {
               this.newPaintCanvas();
               this.playClick();
               return true;
            }

            if (var4 && keyCode == 90) {
               this.undoPaint();
               this.playClick();
               return true;
            }

            if (var4 && keyCode == 89) {
               this.redoPaint();
               this.playClick();
               return true;
            }

            if (!var4 && keyCode == 71) {
               this.finishPaintEdit();
               this.paintGallery = !this.paintGallery;
               this.listOffset = 0;
               this.playClick();
               return true;
            }

            if (keyCode >= 49 && keyCode <= 56) {
               this.selectedPaintTool = jY.values()[keyCode - 49];
               this.playClick();
               return true;
            }

            if (keyCode == 261) {
               this.clearPaint();
               this.playClick();
               return true;
            }
         }

         if (this.app == jT.SNAKE) {
            if (keyCode == 265 || keyCode == 87) {
               this.setSnakeDirection(0, -1);
            } else if (keyCode == 264 || keyCode == 83) {
               this.setSnakeDirection(0, 1);
            } else if (keyCode == 263 || keyCode == 65) {
               this.setSnakeDirection(-1, 0);
            } else if (keyCode != 262 && keyCode != 68) {
               if (keyCode != 257 && keyCode != 32 || this.snakeAlive) {
                  return super.method_25404(keyCode, scanCode, modifiers);
               }

               this.startSnake();
            } else {
               this.setSnakeDirection(1, 0);
            }

            return true;
         } else if (this.app != jT.TERMINAL || this.terminalField == null || !this.terminalField.method_25370() || keyCode != 257 && keyCode != 335) {
            return super.method_25404(keyCode, scanCode, modifiers);
         } else {
            this.runTerminalCommand();
            return true;
         }
      }
   }

   int paintGalleryVisibleCount(jX layout) {
      int var2 = this.contentY();
      int var3 = this.contentH();
      int var4 = Math.max(1, (var2 + var3 - (layout.libraryY() + 31) - 7 + 6) / 90);
      return var4 * this.paintGalleryColumns(this.contentW());
   }

   void renderPlayer(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      List<ka> var8 = this.tracks();
      int var9 = this.playerVisibleRows(var7);
      int var10 = Math.max(0, var8.size() - var9);
      this.listOffset = Math.max(0, Math.min(var10, this.listOffset));
      int var11 = this.listOffset;
      int var12 = Math.min(var8.size(), var11 + var9);

      for (int var13 = var11; var13 < var12; var13++) {
         int var14 = var5 + 7 + (var13 - var11) * 23;
         boolean var15 = this.profile.selectedTrack == var13;
         boolean var16 = inside(mouseX, mouseY, var4 + 8, var14, var6 - 31, 20);
         kN.surface(ctx, var4 + 8, var14, var6 - 31, 20, this.palette, var16 ? 0.85F : (var15 ? 0.5F : 0.08F), false);
         kN.glyph(ctx, var15 && pu.isActive() ? kL.PLAY : kL.MUSIC, var4 + 14, var14 + 6, 9, var15 ? this.palette.title() : this.palette.accent());
         kN.text(ctx, this.field_22793, ((ka)var8.get(var13)).title(), var4 + 30, var14 + 5, var6 - 64, var15 ? this.palette.title() : this.palette.label());
      }

      this.renderTrackScrollbar(ctx, mouseX, mouseY, var8.size(), var9);
      int var17 = var5 + var7 - 28;
      int var18 = var4 + var6 - 92;
      this.actionButton(
         ctx,
         var18,
         var17,
         84,
         20,
         pu.isActive() ? kL.CLOSE : kL.PLAY,
         class_2561.method_43471(pu.isActive() ? "bonfie.system.stop" : "bonfie.system.play"),
         inside(mouseX, mouseY, var18, var17, 84, 20),
         !var8.isEmpty()
      );
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469(
            "bonfie.system.player.position", new Object[]{var8.isEmpty() ? 0 : Math.floorMod(this.profile.selectedTrack, var8.size()) + 1, var8.size()}
         ),
         var4 + 8,
         var17 + 6,
         Math.max(60, var6 - 108),
         this.palette.subtitle()
      );
   }

   jW musicPanelBounds() {
      int var1 = Math.min(236, Math.max(172, this.field_22789 - 18));
      byte var2 = 49;
      return new jW(this.field_22789 - var1 - 8, this.field_22790 - 24 - var2 - 6, var1, var2);
   }

   int playerVisibleRows(int contentHeight) {
      return Math.max(2, (contentHeight - 42) / 23);
   }

   void playNotificationSound(int kind) {
      if (this.field_22787 != null) {
         class_3414 var2 = switch (Math.floorMod(kind, 6)) {
            case 1 -> class_3417.field_26980;
            case 2 -> class_3417.field_14627;
            case 3 -> class_3417.field_14703;
            case 4 -> (class_3414)class_3417.field_15204.comp_349();
            case 5 -> (class_3414)class_3417.field_15015.comp_349();
            default -> class_3417.field_15195;
         };
         float var3 = 0.88F + Math.floorMod(kind, 4) * 0.09F;
         this.field_22787.method_1483().method_4873(class_1109.method_4757(var2, var3, 0.62F));
      }
   }

   boolean isPaintBlank() {
      this.ensurePaintData();

      for (int var1 = 0; var1 < this.profile.paint.length(); var1++) {
         if (this.profile.paint.charAt(var1) != '0') {
            return false;
         }
      }

      return true;
   }

   void renderNotes(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.notes.hint"), var4 + 8, var5 + 8, var6 - 16, this.palette.subtitle());
      int var8 = var4 + var6 - 62;
      this.actionButton(
         ctx, var8, var5 + 27, 54, 20, kL.CHECK, class_2561.method_43471("bonfie.system.save"), inside(mouseX, mouseY, var8, var5 + 27, 54, 20), true
      );
      int var9 = var5 + 55;
      ctx.method_25294(var4 + 8, var9, var4 + var6 - 8, var5 + var7 - 8, 2048005405);
      kN.outline(ctx, var4 + 8, var9, var6 - 16, var7 - 63, kN.alpha(this.palette.accent(), 60));
      String var10 = this.notesField == null ? this.profile.notes : this.notesField.method_1882();
      this.drawWrapped(
         ctx,
         class_2561.method_43470(var10.isBlank() ? class_2561.method_43471("bonfie.system.notes.empty").getString() : var10),
         var4 + 14,
         var9 + 8,
         var6 - 28,
         var7 - 76,
         var10.isBlank() ? this.palette.subtitle() : this.palette.label()
      );
   }

   double calculatorValue() {
      try {
         return Double.parseDouble(this.calculator);
      } catch (NumberFormatException var2) {
         return 0.0;
      }
   }

   void renderSettings(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.settings.hint"), var4 + 8, var5 + 8, var6 - 16, this.palette.subtitle());
      this.settingRow(
         ctx, var4 + 8, var5 + 29, var6 - 16, kL.TARGET, class_2561.method_43471("bonfie.system.settings.cursor"), this.cursorOption(), mouseX, mouseY
      );
      this.settingRow(
         ctx, var4 + 8, var5 + 57, var6 - 16, kL.VOICE, class_2561.method_43471("bonfie.system.settings.click"), this.clickOption(), mouseX, mouseY
      );
      this.settingRow(
         ctx, var4 + 8, var5 + 85, var6 - 16, kL.STAR, class_2561.method_43471("bonfie.system.settings.effects"), this.effectsOption(), mouseX, mouseY
      );
      this.settingRow(
         ctx, var4 + 8, var5 + 113, var6 - 16, kL.MAP, class_2561.method_43471("bonfie.system.settings.wallpaper"), this.wallpaperOption(), mouseX, mouseY
      );
      this.actionButton(
         ctx,
         var4 + 8,
         var5 + 141,
         var6 - 16,
         24,
         kL.BACK,
         class_2561.method_43471("bonfie.system.settings.reset_layout"),
         inside(mouseX, mouseY, var4 + 8, var5 + 141, var6 - 16, 24),
         true
      );
      ctx.method_25294(var4 + 8, var5 + 174, var4 + var6 - 8, var5 + 175, kN.alpha(this.palette.accent(), 40));
      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.settings.saved"), var4 + 8, var5 + 183, var6 - 16, this.palette.subtitle());
   }

   void calculatorPress(String key) {
      if (key.length() == 1 && Character.isDigit(key.charAt(0))) {
         if (!this.calculatorFresh && !this.calculator.equals("0") && !this.calculator.equals("Ошибка")) {
            if (this.calculator.length() < 16) {
               this.calculator = this.calculator + key;
            }
         } else {
            this.calculator = key;
         }

         this.calculatorFresh = false;
      } else {
         switch (key) {
            case ".":
               if (this.calculatorFresh || this.calculator.equals("Ошибка")) {
                  this.calculator = "0";
               }

               if (!this.calculator.contains(".") && this.calculator.length() < 16) {
                  this.calculator = (this.calculator) + ".";
               }

               this.calculatorFresh = false;
               break;
            case "C":
               this.calculator = "0";
               this.calculatorStored = 0.0;
               this.calculatorOperation = 0;
               this.calculatorFresh = true;
               break;
            case "⌫":
               this.calculator = this.calculator.length() <= 1 ? "0" : this.calculator.substring(0, this.calculator.length() - 1);
               break;
            case "±":
               if (!this.calculator.equals("0") && !this.calculator.equals("Ошибка")) {
                  this.calculator = this.calculator.startsWith("-")
                     ? this.calculator.substring(1)
                     : "-" + (this.calculator);
               }
               break;
            case "+":
            case "−":
            case "×":
            case "÷":
               if (this.calculatorOperation != 0 && !this.calculatorFresh) {
                  this.calculateResult();
               }

               this.calculatorStored = this.calculatorValue();
               this.calculatorOperation = key.charAt(0);
               this.calculatorFresh = true;
               break;
            case "=":
               this.calculateResult();
         }
      }
   }

   mu browser() {
      if (this.browser == null) {
         this.browser = new mu(this.field_22787, this::openBrowserLink);
      }

      return this.browser;
   }

   class_2561 cursorOption() {
      return switch (this.profile.cursor) {
         case 1 -> class_2561.method_43471("bonfie.system.settings.cursor.1");
         case 2 -> class_2561.method_43471("bonfie.system.settings.cursor.2");
         default -> class_2561.method_43471("bonfie.system.settings.cursor.0");
      };
   }

   qa paintGalleryCanvasAt(double mouseX, double mouseY, jX layout) {
      int var6 = this.contentX();
      int var7 = this.contentY();
      int var8 = this.contentW();
      int var9 = this.contentH();
      int var10 = this.paintGalleryColumns(var8);
      byte var11 = 6;
      int var12 = layout.libraryY() + 31;
      int var13 = Math.max(66, (var8 - 16 - var11 * (var10 - 1)) / var10);
      byte var14 = 84;
      int var15 = Math.max(1, (var7 + var9 - var12 - 7 + var11) / (var14 + var11));

      for (int var16 = 0; var16 < var15 * var10; var16++) {
         int var17 = var16 % var10;
         int var18 = var16 / var10;
         int var19 = var6 + 8 + var17 * (var13 + var11);
         int var20 = var12 + var18 * (var14 + var11);
         if (inside(mouseX, mouseY, var19, var20, var13, var14)) {
            int var21 = this.listOffset + var16;
            List<qa> var22 = this.paintCanvases();
            return var21 >= 0 && var21 < var22.size() ? (qa)var22.get(var21) : null;
         }
      }

      return null;
   }

   void advanceSnake() {
      if (this.snake.isEmpty()) {
         this.snakeAlive = false;
      } else {
         this.snakeDx = this.pendingSnakeDx;
         this.snakeDy = this.pendingSnakeDy;
         jV var1 = this.snake.peekFirst();
         jV var2 = new jV(var1.x + this.snakeDx, var1.y + this.snakeDy);
         if (var2.x >= 0 && var2.x < 24 && var2.y >= 0 && var2.y < 14 && !this.snake.contains(var2)) {
            this.snake.addFirst(var2);
            if (var2.equals(this.snakeFood)) {
               this.snakeScore++;
               this.profile.snakeBest = Math.max(this.profile.snakeBest, this.snakeScore);
               qe.changed();
               this.placeSnakeFood();
            } else {
               this.snake.removeLast();
            }
         } else {
            this.snakeAlive = false;
            this.profile.snakeBest = Math.max(this.profile.snakeBest, this.snakeScore);
            qe.changed();
            qe.save();
         }
      }
   }

   void showNativeCursor() {
      if (this.field_22787 != null && this.cursorHidden) {
         GLFW.glfwSetInputMode(this.field_22787.method_22683().method_4490(), 208897, 212993);
         this.cursorHidden = false;
      }
   }

   boolean paintClick(double mouseX, double mouseY) {
      jX var5 = this.paintLayout();
      int var6 = this.contentX();
      if (inside(mouseX, mouseY, var6 + 8, var5.libraryY(), 58, 23)) {
         this.newPaintCanvas();
         return true;
      } else if (inside(mouseX, mouseY, var6 + 69, var5.libraryY(), 68, 23)) {
         this.savePaintCanvas(true);
         return true;
      } else if (inside(mouseX, mouseY, var6 + 140, var5.libraryY(), 86, 23)) {
         this.finishPaintEdit();
         this.paintGallery = !this.paintGallery;
         this.listOffset = 0;
         return true;
      } else if (this.paintGallery) {
         qa var13 = this.paintGalleryCanvasAt(mouseX, mouseY, var5);
         if (var13 != null) {
            this.selectPaintCanvas(var13);
            return true;
         } else {
            return false;
         }
      } else {
         jY[] var7 = jY.values();

         for (int var8 = 0; var8 < var7.length; var8++) {
            int var9 = var5.toolbarX() + var8 * (var5.toolSize() + var5.toolGap());
            if (inside(mouseX, mouseY, var9, var5.toolbarY(), var5.toolSize(), var5.toolSize())) {
               this.finishPaintEdit();
               this.selectedPaintTool = var7[var8];
               return true;
            }
         }

         int var14 = var5.actionsX();
         if (inside(mouseX, mouseY, var14, var5.toolbarY(), 26, var5.toolSize())) {
            this.undoPaint();
            return true;
         } else if (inside(mouseX, mouseY, var14 + 29, var5.toolbarY(), 26, var5.toolSize())) {
            this.redoPaint();
            return true;
         } else if (inside(mouseX, mouseY, var14 + 58, var5.toolbarY(), 58, var5.toolSize())) {
            this.clearPaint();
            return true;
         } else {
            int var15 = var5.paletteY();
            int var10 = var5.swatch();
            int var11 = var5.paletteX();

            for (int var12 = 0; var12 < PAINT_COLORS.length; var12++) {
               if (inside(mouseX, mouseY, var11 + var12 * (var10 + 3), var15, var10, var10)) {
                  this.selectedPaintColor = var12;
                  return true;
               }
            }

            jV var16 = this.paintCellAt(mouseX, mouseY, false);
            if (var16 == null) {
               return false;
            } else if (this.selectedPaintTool == jY.EYEDROPPER) {
               this.selectedPaintColor = this.paintIndex(var16.x(), var16.y());
               return true;
            } else {
               this.beginPaintEdit(var16);
               if (this.selectedPaintTool == jY.FILL) {
                  this.floodPaint(var16.x(), var16.y(), this.selectedPaintColor);
                  this.finishPaintEdit();
               } else {
                  this.updatePaintGesture(var16);
               }

               return true;
            }
         }
      }
   }

   String guardianName() {
      String var1 = this.profile != null && this.profile.girl != null ? this.profile.girl : "bonfie";

      String var2 = switch (var1) {
         case "chiku" -> "bonfie.system.guardian.chiku";
         case "fexa" -> "bonfie.system.guardian.fexa";
         case "frenni" -> "bonfie.system.guardian.frenni";
         case "marie" -> "bonfie.system.guardian.marie";
         case "elora" -> "bonfie.system.guardian.elora";
         case "lucia" -> "bonfie.system.guardian.lucia";
         case "rubie" -> "bonfie.system.guardian.rubie";
         case "goldie" -> "bonfie.system.guardian.goldie";
         case "malo" -> "bonfie.system.guardian.malo";
         case "renamon" -> "bonfie.system.guardian.renamon";
         case "roxy" -> "bonfie.system.guardian.roxy";
         case "miko" -> "bonfie.system.guardian.miko";
         case "nile" -> "bonfie.system.guardian.nile";
         case "sammy" -> "bonfie.system.guardian.sammy";
         case "poppi" -> "bonfie.system.guardian.poppi";
         case "celestia" -> "bonfie.system.guardian.celestia";
         case "nyx" -> "bonfie.system.guardian.nyx";
         case "skelliga" -> "bonfie.system.guardian.skelliga";
         case "kaboom" -> "bonfie.system.guardian.kaboom";
         case "ballora" -> "bonfie.system.guardian.ballora";
         case "ffreddy" -> "bonfie.system.guardian.ffreddy";
         case "ffoxy" -> "bonfie.system.guardian.ffoxy";
         case "lolbit" -> "bonfie.system.guardian.lolbit";
         case "ankha" -> "bonfie.system.guardian.ankha";
         case "vilma" -> "bonfie.system.guardian.vilma";
         case "eliza" -> "bonfie.system.guardian.eliza";
         case "enni" -> "bonfie.system.guardian.enni";
         case "fluttershy" -> "bonfie.system.guardian.fluttershy";
         case "rorre" -> "bonfie.system.guardian.rorre";
         case "tsira" -> "bonfie.system.guardian.tsira";
         case "ari" -> "bonfie.system.guardian.ari";
         case "siera" -> "bonfie.system.guardian.siera";
         case "tangle" -> "bonfie.system.guardian.tangle";
         default -> "bonfie.system.guardian.bonfie";
      };
      return class_2561.method_43471(var2).getString();
   }

   void renderSnake(class_332 ctx, int mouseX, int mouseY) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      int var8 = Math.max(5, Math.min(11, Math.min((var6 - 26) / 24, (var7 - 43) / 14)));
      int var9 = var8 * 24;
      int var10 = var8 * 14;
      int var11 = var4 + (var6 - var9) / 2;
      int var12 = var5 + 21;
      ctx.method_25294(var11 - 2, var12 - 2, var11 + var9 + 2, var12 + var10 + 2, -452523763);
      kN.outline(ctx, var11 - 2, var12 - 2, var9 + 4, var10 + 4, kN.alpha(this.palette.accent(), 120));

      for (int var13 = 0; var13 < 24; var13++) {
         for (int var14 = 0; var14 < 14; var14++) {
            if ((var13 + var14) % 2 == 0) {
               ctx.method_25294(var11 + var13 * var8, var12 + var14 * var8, var11 + (var13 + 1) * var8, var12 + (var14 + 1) * var8, 370810407);
            }
         }
      }

      ctx.method_25294(
         var11 + this.snakeFood.x * var8 + 1,
         var12 + this.snakeFood.y * var8 + 1,
         var11 + (this.snakeFood.x + 1) * var8 - 1,
         var12 + (this.snakeFood.y + 1) * var8 - 1,
         -1021059
      );
      int var17 = 0;

      for (jV var15 : this.snake) {
         int var16 = kN.mix(this.palette.title(), this.palette.accentDim(), Math.min(0.75F, (float)(var17++) / Math.max(1, this.snake.size())));
         ctx.method_25294(var11 + var15.x * var8 + 1, var12 + var15.y * var8 + 1, var11 + (var15.x + 1) * var8 - 1, var12 + (var15.y + 1) * var8 - 1, var16);
      }

      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.system.snake.score", new Object[]{this.snakeScore}),
         var4 + 8,
         var5 + 5,
         var6 / 2 - 10,
         this.palette.label()
      );
      kN.text(
         ctx,
         this.field_22793,
         class_2561.method_43469("bonfie.system.snake.best", new Object[]{this.profile.snakeBest}),
         var4 + var6 / 2,
         var5 + 5,
         var6 / 2 - 8,
         this.palette.subtitle()
      );
      if (!this.snakeAlive) {
         int var19 = Math.min(160, var9 - 18);
         int var20 = var11 + (var9 - var19) / 2;
         int var21 = var12 + var10 / 2 - 11;
         this.actionButton(
            ctx,
            var20,
            var21,
            var19,
            22,
            kL.PLAY,
            class_2561.method_43471(this.snake.isEmpty() ? "bonfie.system.snake.start" : "bonfie.system.snake.again"),
            inside(mouseX, mouseY, var20, var21, var19, 22),
            true
         );
      }

      kN.text(ctx, this.field_22793, class_2561.method_43471("bonfie.system.snake.controls"), var4 + 8, var5 + var7 - 13, var6 - 16, this.palette.subtitle());
   }

   void beginPaintEdit(jV cell) {
      this.finishPaintEdit();
      this.ensurePaintData();
      this.paintBeforeEdit = this.profile.paint;
      this.paintAnchor = cell;
      this.paintLast = cell;
      this.paintEditing = true;
   }

   void renderPaintLibraryButton(class_332 ctx, int x, int y, int w, class_2561 text, boolean hover, boolean active) {
      int var8 = active ? kN.alpha(this.palette.accentDim(), 195) : (hover ? kN.alpha(this.palette.accentDim(), 125) : 2048203043);
      ctx.method_25294(x, y, x + w, y + 23, var8);
      kN.outline(ctx, x, y, w, 23, active ? this.palette.title() : kN.alpha(this.palette.accent(), hover ? 165 : 65));
      kN.text(ctx, this.field_22793, text, x + 5, y + 8, w - 10, !active && !hover ? this.palette.subtitle() : this.palette.title());
   }

   boolean handlePagerClick(double mouseX, double mouseY, int x, int y, int w, int total, int visible) {
      if (inside(mouseX, mouseY, x, y, 24, 18)) {
         this.listOffset = Math.max(0, this.listOffset - visible);
         this.playClick();
         return true;
      } else if (inside(mouseX, mouseY, x + Math.max(28, w - 24), y, 24, 18)) {
         this.listOffset = Math.min(Math.max(0, total - visible), this.listOffset + visible);
         this.playClick();
         return true;
      } else {
         return false;
      }
   }

   void emptyState(class_332 ctx, kL glyph, String key) {
      int var4 = this.contentX();
      int var5 = this.contentY();
      int var6 = this.contentW();
      int var7 = this.contentH();
      int var8 = Math.min(48, Math.max(28, var7 / 3));
      kN.glyph(ctx, glyph, var4 + var6 / 2 - var8 / 2, var5 + var7 / 2 - var8, var8, kN.alpha(this.palette.accent(), 120));
      ctx.method_27534(this.field_22793, class_2561.method_43471(key), var4 + var6 / 2, var5 + var7 / 2 + 2, this.palette.subtitle());
   }

   void settingRow(class_332 ctx, int x, int y, int w, kL glyph, class_2561 title, class_2561 value, int mouseX, int mouseY) {
      boolean var10 = inside(mouseX, mouseY, x, y, w, 24);
      kN.surface(ctx, x, y, w, 24, this.palette, var10 ? 0.8F : 0.1F, false);
      kN.glyph(ctx, glyph, x + 7, y + 7, 10, var10 ? this.palette.title() : this.palette.accent());
      kN.text(ctx, this.field_22793, title, x + 24, y + 4, w / 2 - 27, this.palette.label());
      kN.text(ctx, this.field_22793, value, x + w / 2, y + 4, w / 2 - 24, var10 ? this.palette.title() : this.palette.subtitle());
      kN.glyph(ctx, kL.NEXT, x + w - 17, y + 8, 8, this.palette.accent());
   }

   void placeSnakeFood() {
      for (int var1 = 0; var1 < 100; var1++) {
         jV var2 = new jV(this.snakeRandom.nextInt(24), this.snakeRandom.nextInt(14));
         if (!this.snake.contains(var2)) {
            this.snakeFood = var2;
            return;
         }
      }
   }

   void drawScreenshotTexture(class_332 ctx, jZ texture, int x, int y, int maxW, int maxH) {
      if (maxW > 0 && maxH > 0) {
         float var7 = Math.min((float)maxW / texture.width(), (float)maxH / texture.height());
         int var8 = Math.max(1, Math.round(texture.width() * var7));
         int var9 = Math.max(1, Math.round(texture.height() * var7));
         int var10 = x + (maxW - var8) / 2;
         int var11 = y + (maxH - var9) / 2;
         ctx.method_25294(x, y, x + maxW, y + maxH, -16645372);
         ctx.method_25291(texture.id(), var10, var11, 0, 0.0F, 0.0F, var8, var9, texture.width(), texture.height());
      }
   }

   jX paintLayout() {
      int var1 = this.contentX();
      int var2 = this.contentY();
      int var3 = this.contentW();
      int var4 = this.contentH();
      byte var5 = 3;
      int var6 = Math.max(18, Math.min(24, (var3 - 146 - (jY.values().length - 1) * var5) / jY.values().length));
      int var7 = var2 + 5;
      int var8 = var1 + 8;
      int var9 = var2 + 33;
      int var10 = var1 + var3 - 124;
      int var11 = var9 + var6 + 10;
      int var12 = Math.max(40, var4 - (var11 - var2) - 43);
      int var13 = Math.max(4, Math.min(18, Math.min(Math.max(4, (var3 - 20) / 16), var12 / 10)));
      int var14 = var13 * 16;
      int var15 = var13 * 10;
      int var16 = var1 + (var3 - var14) / 2;
      int var17 = Math.max(12, Math.min(16, var13));
      int var18 = PAINT_COLORS.length * (var17 + 3) - 3;
      int var19 = var1 + (var3 - var18) / 2;
      int var20 = var11 + var15 + 9;
      return new jX(var7, var8, var9, var6, var5, var10, var16, var11, var13, var14, var15, var19, var20, var17);
   }

   void renderDesktop(class_332 ctx, int mouseX, int mouseY) {
      jT[] var4 = jT.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         jW var6 = this.desktopIconBounds(var4[var5], var5);
         int var7 = var6.x();
         int var8 = var6.y();
         int var9 = var6.w();
         int var10 = var6.h();
         boolean var11 = inside(mouseX, mouseY, var7, var8, var9, var10) || this.pressedApp == var4[var5] && this.appDragMoved;
         if (var11) {
            ctx.method_25294(var7, var8, var7 + var9, var8 + var10, kN.alpha(this.palette.accentDim(), 95));
            kN.outline(ctx, var7, var8, var9, var10, kN.alpha(this.palette.accent(), 135));
         }

         int var12 = Math.max(12, Math.min(18, var10 - 23));
         kN.glyph(ctx, var4[var5].glyph, var7 + var9 / 2 - var12 / 2, var8 + 3, var12, var11 ? this.palette.title() : this.palette.accent());
         ctx.method_25294(var7 + 1, var8 + var10 - 17, var7 + var9 - 1, var8 + var10 - 2, 1963264013);
         class_2561 var13 = var4[var5].title();
         kN.text(ctx, this.field_22793, var13, var7 + 3, var8 + var10 - 14, var9 - 6, var11 ? this.palette.title() : -1512463);
         if (var4[var5] == jT.MAIL && this.unreadMail() > 0) {
            this.badge(ctx, var7 + var9 - 15, var8 + 2, this.unreadMail());
         }

         if (var4[var5] == jT.REMINDERS && this.profile.upcoming().size() > 0) {
            this.badge(ctx, var7 + var9 - 15, var8 + 2, this.profile.upcoming().size());
         }
      }

      class_5250 var14 = class_2561.method_43469("bonfie.system.desktop.brand", new Object[]{this.girlName(), dd.getSoftware().display()});
      kN.text(ctx, this.field_22793, var14, 10, 8, Math.max(80, this.field_22789 - 170), this.palette.title());
      class_5250 var15 = class_2561.method_43471("bonfie.system.desktop.hint");
      kN.text(ctx, this.field_22793, var15, 10, 19, Math.max(80, this.field_22789 - 170), this.palette.subtitle());
   }

   int contentH() {
      return this.windowH() - 29;
   }

   void renderDesktopEffects(class_332 ctx) {
      if (this.profile != null && this.profile.effects != 0) {
         for (int var2 = 0; var2 < 18; var2++) {
            int var3 = Math.floorMod(var2 * 97 + this.ticks * (var2 % 3 + 1), Math.max(1, this.field_22789));
            int var4 = Math.floorMod(var2 * 53 - this.ticks * (var2 % 2 + 1), Math.max(1, this.field_22790 - 24));
            int var5 = 45 + Math.floorMod(var2 * 29 + this.ticks * 3, 90);
            if (this.profile.effects == 1) {
               ctx.method_25294(var3, var4, var3 + 2, var4 + 2, kN.alpha(this.palette.accent(), var5));
               if (var2 % 4 == 0) {
                  ctx.method_25294(var3 - 2, var4 + 1, var3 + 4, var4 + 2, kN.alpha(this.palette.title(), var5 / 2));
               }
            } else if (this.profile.effects == 2) {
               kN.glyph(ctx, kL.HEART, var3, var4, 5, kN.alpha(this.palette.accent(), var5));
            } else {
               kN.glyph(ctx, kL.SNOW, var3, var4, 5, kN.alpha(this.palette.title(), var5));
            }
         }
      }
   }

   int paintGalleryColumns(int width) {
      if (width >= 540) {
         return 4;
      } else {
         return width >= 360 ? 3 : 2;
      }
   }

   void renderPaintGallery(class_332 ctx, int mouseX, int mouseY, jX layout) {
      int var5 = this.contentX();
      int var6 = this.contentY();
      int var7 = this.contentW();
      int var8 = this.contentH();
      List<qa> var9 = this.paintCanvases();
      if (var9.isEmpty()) {
         ctx.method_27534(
            this.field_22793, class_2561.method_43471("bonfie.system.paint.library.empty"), var5 + var7 / 2, var6 + var8 / 2 - 5, this.palette.subtitle()
         );
      } else {
         int var10 = this.paintGalleryColumns(var7);
         byte var11 = 6;
         int var12 = layout.libraryY() + 31;
         int var13 = Math.max(66, (var7 - 16 - var11 * (var10 - 1)) / var10);
         byte var14 = 84;
         int var15 = Math.max(1, (var6 + var8 - var12 - 7 + var11) / (var14 + var11));
         int var16 = var15 * var10;
         int var17 = Math.max(0, var9.size() - var16);
         this.listOffset = Math.max(0, Math.min(var17, this.listOffset));

         for (int var18 = 0; var18 < Math.min(var16, var9.size() - this.listOffset); var18++) {
            qa var19 = (qa)var9.get(this.listOffset + var18);
            int var20 = var18 % var10;
            int var21 = var18 / var10;
            int var22 = var5 + 8 + var20 * (var13 + var11);
            int var23 = var12 + var21 * (var14 + var11);
            boolean var24 = this.profile.activePaintingId == var19.id;
            boolean var25 = inside(mouseX, mouseY, var22, var23, var13, var14);
            ctx.method_25294(var22, var23, var22 + var13, var23 + var14, var24 ? kN.alpha(this.palette.accentDim(), 145) : (var25 ? -1255658183 : -1525278429));
            kN.outline(ctx, var22, var23, var13, var14, var24 ? this.palette.title() : kN.alpha(this.palette.accent(), var25 ? 160 : 60));
            String var26 = var24 && this.isCurrentPaintDirty() ? this.profile.paint : var19.data;
            int var27 = Math.max(1, Math.min((var13 - 12) / 16, 5));
            int var28 = var27 * 16;
            int var29 = var27 * 10;
            int var30 = var22 + (var13 - var28) / 2;
            int var31 = var23 + 5;

            for (int var32 = 0; var32 < 10; var32++) {
               for (int var33 = 0; var33 < 16; var33++) {
                  int var34 = this.paintIndex(var26, var33, var32);
                  ctx.method_25294(var30 + var33 * var27, var31 + var32 * var27, var30 + (var33 + 1) * var27, var31 + (var32 + 1) * var27, PAINT_COLORS[var34]);
               }
            }

            kN.outline(ctx, var30 - 1, var31 - 1, var28 + 2, var29 + 2, kN.alpha(this.palette.accent(), 80));
            class_5250 var36 = class_2561.method_43469("bonfie.system.paint.canvas", new Object[]{var19.number});
            if (var24 && this.isCurrentPaintDirty()) {
               var36 = class_2561.method_43469("bonfie.system.paint.dirty", new Object[]{var36});
            }

            kN.text(ctx, this.field_22793, var36, var22 + 5, var23 + 60, var13 - 10, var24 ? this.palette.title() : this.palette.label());
            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43470(FILE_DATE.format(Instant.ofEpochMilli(var19.modifiedAt).atZone(ZoneId.systemDefault()))),
               var22 + 5,
               var23 + 71,
               var13 - 10,
               this.palette.subtitle()
            );
         }

         if (var9.size() > var16) {
            class_5250 var35 = class_2561.method_43469(
               "bonfie.system.paint.library.position",
               new Object[]{Math.min(var9.size(), this.listOffset + 1), Math.min(var9.size(), this.listOffset + var16), var9.size()}
            );
            kN.text(ctx, this.field_22793, var35, var5 + var7 - 145, var6 + var8 - 12, 137, this.palette.subtitle());
         }
      }
   }

   void openApp(jT selected) {
      this.commitCurrentFields();
      this.app = selected;
      this.appPage = 0;
      this.listOffset = 0;
      this.mailSelected = -1;
      this.viewedScreenshot = null;
      this.draggedScreenshot = null;
      this.draggingTrackScrollbar = false;
      qe.used(this.profile, selected.id);
      this.method_41843();
   }

   void finishPaintEdit() {
      if (this.paintEditing && this.paintBeforeEdit != null) {
         this.ensurePaintData();
         if (!this.paintBeforeEdit.equals(this.profile.paint)) {
            this.paintUndo.addLast(this.paintBeforeEdit);

            while (this.paintUndo.size() > 32) {
               this.paintUndo.removeFirst();
            }

            this.paintRedo.clear();
            qe.changed();
         }

         this.paintEditing = false;
         this.paintBeforeEdit = null;
         this.paintAnchor = null;
         this.paintLast = null;
      } else {
         this.paintEditing = false;
         this.paintBeforeEdit = null;
         this.paintAnchor = null;
         this.paintLast = null;
      }
   }

   void actionButton(class_332 ctx, int x, int y, int w, int h, kL glyph, class_2561 label, boolean hover, boolean active) {
      int var10 = !active ? 1429222719 : (hover ? kN.alpha(this.palette.accentDim(), 205) : kN.alpha(this.palette.accentDim(), 105));
      ctx.method_25296(x, y, x + w, y + h, var10, -1022159331);
      kN.outline(ctx, x, y, w, h, !active ? 1715817043 : kN.alpha(this.palette.accent(), hover ? 215 : 90));
      kN.glyph(ctx, glyph, x + 6, y + Math.max(4, (h - 9) / 2), 9, !active ? -10065294 : (hover ? this.palette.title() : this.palette.accent()));
      kN.text(
         ctx, this.field_22793, label, x + 21, y + Math.max(4, (h - 9) / 2), w - 26, !active ? -9209984 : (hover ? this.palette.title() : this.palette.label())
      );
   }

   void drawPaintLine(int x0, int y0, int x1, int y1, int color) {
      int var6 = Math.abs(x1 - x0);
      int var7 = x0 < x1 ? 1 : -1;
      int var8 = -Math.abs(y1 - y0);
      int var9 = y0 < y1 ? 1 : -1;
      int var10 = var6 + var8;

      while (true) {
         this.setPaintRaw(x0, y0, color);
         if (x0 == x1 && y0 == y1) {
            return;
         }

         int var11 = var10 * 2;
         if (var11 >= var8) {
            var10 += var8;
            x0 += var7;
         }

         if (var11 <= var6) {
            var10 += var6;
            y0 += var9;
         }
      }
   }

   void sectionTitle(class_332 ctx, int x, int y, kL glyph, class_2561 title) {
      kN.glyph(ctx, glyph, x, y + 1, 10, this.palette.accent());
      kN.text(ctx, this.field_22793, title.method_27661().method_27692(class_124.field_1067), x + 16, y + 1, this.contentW() - 32, this.palette.title());
   }

   void characteristic(class_332 ctx, int x, int y, int w, kL glyph, class_2561 title, String value, float progress, int color, boolean endless) {
      float var11 = 1.0F;
      if (endless) {
         x += lk.dx(1170L);
         y += lk.dy(1170L);
         var11 = lk.flicker(1170L);
         color = kN.mix(-13735086, kN.mix(color, -1, 0.3F), var11);
      }

      kN.surface(ctx, x, y, w, 22, this.palette, 0.08F, false);
      kN.glyph(ctx, glyph, x + 6, y + 6, 9, color);
      kN.text(ctx, this.field_22793, title, x + 21, y + 3, w - 67, this.palette.subtitle());
      kN.text(ctx, this.field_22793, class_2561.method_43470(value), x + w - 43, y + 3, 39, this.palette.title());
      int var12 = w - 27;
      ctx.method_25294(x + 21, y + 15, x + 21 + var12, y + 18, -14210252);
      ctx.method_25294(x + 21, y + 15, x + 21 + Math.round(var12 * Math.max(0.0F, Math.min(1.0F, progress))), y + 18, color);
      if (endless) {
         ctx.method_25294(x + 21 + var12, y + 14, x + 23 + var12, y + 19, kN.alpha(color, (int)(90.0F + var11 * 165.0F)));
      }
   }

   void forgetScreenshot(qh entry) {
      Path var2 = entry.path().toAbsolutePath().normalize();
      jZ var3 = this.screenshotTextures.remove(var2);
      if (var3 != null && this.field_22787 != null) {
         this.field_22787.method_1531().method_4615(var3.id());
      }

      this.failedScreenshotTextures.remove(var2);
   }

   jV paintCellAt(double mouseX, double mouseY, boolean clamp) {
      jX var6 = this.paintLayout();
      int var7 = (int)Math.floor(mouseX) - var6.canvasX();
      int var8 = (int)Math.floor(mouseY) - var6.canvasY();
      if (clamp || var7 >= 0 && var8 >= 0 && var7 < var6.canvasW() && var8 < var6.canvasH()) {
         int var9 = Math.max(0, Math.min(15, Math.floorDiv(var7, var6.cell())));
         int var10 = Math.max(0, Math.min(9, Math.floorDiv(var8, var6.cell())));
         return new jV(var9, var10);
      } else {
         return null;
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.shutdownTicks >= 0) {
         return true;
      } else if (this.bootTicks < 72) {
         return true;
      } else if (button != 0) {
         return super.method_25402(mouseX, mouseY, button);
      } else if (this.handleMusicPanelClick(mouseX, mouseY)) {
         return true;
      } else {
         int var6 = this.field_22790 - 24;
         if (inside(mouseX, mouseY, 4, var6 + 3, 82, 18)) {
            this.playClick();
            if (this.app == null) {
               this.method_25419();
            } else {
               this.closeApp();
            }

            return true;
         } else if (this.app == null) {
            jT[] var10 = jT.values();

            for (int var11 = 0; var11 < var10.length; var11++) {
               jW var12 = this.desktopIconBounds(var10[var11], var11);
               if (inside(mouseX, mouseY, var12.x(), var12.y(), var12.w(), var12.h())) {
                  this.pressedApp = var10[var11];
                  this.appPressX = mouseX;
                  this.appPressY = mouseY;
                  this.appGrabX = (int)mouseX - var12.x();
                  this.appGrabY = (int)mouseY - var12.y();
                  this.draggedAppX = var12.x();
                  this.draggedAppY = var12.y();
                  this.appDragMoved = false;
                  return true;
               }
            }

            return super.method_25402(mouseX, mouseY, button);
         } else {
            int var7 = this.windowX();
            int var8 = this.windowY();
            int var9 = this.windowW();
            if (inside(mouseX, mouseY, var7 + var9 - 24, var8 + 3, 20, 19)) {
               this.playClick();
               this.closeApp();
               return true;
            } else {
               return super.method_25402(mouseX, mouseY, button) ? true : this.handleAppClick(mouseX, mouseY);
            }
         }
      }
   }

   void hideNativeCursor() {
      if (this.field_22787 != null && !this.cursorHidden) {
         GLFW.glfwSetInputMode(this.field_22787.method_22683().method_4490(), 208897, 212994);
         this.cursorHidden = true;
      }
   }

   class_2561 wallpaperOption() {
      return switch (Math.floorMod(this.profile.wallpaper, 6)) {
         case 1 -> class_2561.method_43471("bonfie.system.settings.wallpaper.1");
         case 2 -> class_2561.method_43471("bonfie.system.settings.wallpaper.2");
         case 3 -> class_2561.method_43471("bonfie.system.settings.wallpaper.3");
         case 4 -> class_2561.method_43471("bonfie.system.settings.wallpaper.4");
         case 5 -> class_2561.method_43471("bonfie.system.settings.wallpaper.5");
         default -> class_2561.method_43471("bonfie.system.settings.wallpaper.0");
      };
   }

   void renderCharacteristics(class_332 class_3322) {
        int n = this.contentX();
        int n2 = this.contentY();
        int n3 = this.contentW();
        int n4 = this.contentH();
        if (this.girl == null) {
            this.emptyState(class_3322, kL.ALERT, "bonfie.system.girl_missing");
            return;
        }
        int n5 = 8;
        int n6 = (n3 - 24 - n5) / 2;
        int n7 = n + 8;
        int n8 = n7 + n6 + n5;
        int n9 = 22;
        int n10 = n2 + 8;
        this.characteristic(class_3322, n7, n10, n6, kL.HEART, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.health"), (String)((Object)(((String)dv.health(this.girl.method_6032())) + " / " + (dv.health(this.girl.method_6063())))), this.girl.method_6032() / Math.max(1.0f, this.girl.method_6063()), -1015660);
        this.characteristic(class_3322, n8, n10, n6, kL.BOLT, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.energy"), (String)((Object)(((int)this.girl.displayedEnergy()) + "%")), (float)this.girl.displayedEnergy() / 100.0f, -9252192, this.girl.hasEndlessCharge());
        this.characteristic(class_3322, n7, n10 += n9 + 4, n6, kL.REPAIR, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.durability"), (String)((Object)(((int)this.girl.displayedDurability()) + "%")), (float)this.girl.displayedDurability() / 100.0f, this.girl.displayedDurability() < 25 ? -1021838 : -1984410);
        this.characteristic(class_3322, n8, n10, n6, kL.SHIELD, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.protection"), (String)((Object)(((int)this.girl.getProtection()) + "%")), (float)this.girl.getProtection() / 100.0f, -9258278);
        this.characteristic(class_3322, n7, n10 += n9 + 4, n6, kL.MOOD, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.mood"), (String)((Object)(((int)Math.round(this.girl.getMood())) + "%")), this.girl.getMood() / 100.0f, -3696664);
        this.characteristic(class_3322, n8, n10, n6, kL.TOUCH, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.affection"), (String)((Object)(((int)Math.round(this.girl.getAffection())) + "%")), this.girl.getAffection() / 100.0f, -871558);
        this.sectionTitle(class_3322, n7, n10 += n9 + 11, kL.ROBOT, (class_2561)class_2561.method_43471((String)"bonfie.system.characteristics.system"));
        this.infoLine(class_3322, n7 + 2, n10 += 18, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.mode", (Object[])new Object[]{this.girl.getMode().getDisplayName()}));
        this.infoLine(class_3322, n7 + 2, n10 + 14, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.software", (Object[])new Object[]{this.girl.getSoftware().display()}));
        this.infoLine(class_3322, n7 + 2, n10 + 28, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.stage", (Object[])new Object[]{dd.getStage().getDisplayName()}));
        this.infoLine(class_3322, n7 + 2, n10 + 42, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.faults", (Object[])new Object[]{Integer.bitCount(this.girl.getTechFaults())}));
        this.infoLine(class_3322, n7 + 2, n10 + 56, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.memories", (Object[])new Object[]{dd.getMemoryEvents(), dd.getMemoryKinds()}));
        this.infoLine(class_3322, n7 + 2, n10 + 70, n3 - 20, (class_2561)class_2561.method_43469((String)"bonfie.system.characteristics.mechanics", (Object[])new Object[]{dd.getMechanicsTried()}));
    }

   void renderContacts(class_332 ctx) {
      int var2 = this.contentX();
      int var3 = this.contentY();
      int var4 = this.contentW();
      int var5 = this.contentH();
      ArrayList<qb> var6 = new ArrayList<>(qe.profiles());
      if (var6.isEmpty()) {
         this.emptyState(ctx, kL.PERSON, "bonfie.system.contacts.empty");
      } else {
         int var7 = Math.max(1, (var5 - 14) / 31);

         for (int var8 = 0; var8 < Math.min(var7, var6.size()); var8++) {
            qb var9 = (qb)var6.get(var8);
            int var10 = var3 + 7 + var8 * 31;
            boolean var11 = var9.id.equals(this.profile.id);
            kN.surface(ctx, var2 + 8, var10, var4 - 16, 28, this.palette, var11 ? 0.55F : 0.1F, false);
            kN.glyph(ctx, var11 ? kL.HEART : kL.PERSON, var2 + 14, var10 + 8, 11, var11 ? this.palette.title() : this.palette.accent());
            kN.text(
               ctx,
               this.field_22793,
               class_2561.method_43470(var9.name),
               var2 + 32,
               var10 + 4,
               Math.max(50, var4 - 168),
               var11 ? this.palette.title() : this.palette.label()
            );
            class_5250 var12 = var11
               ? class_2561.method_43471("bonfie.system.contacts.current")
               : class_2561.method_43469("bonfie.system.contacts.last_seen", new Object[]{relativeTime(var9.lastOpened)});
            kN.text(ctx, this.field_22793, var12, var2 + 32, var10 + 16, Math.max(50, var4 - 168), this.palette.subtitle());
            int var13 = (int)var9.inbox.stream().filter(mail -> !mail.read).count();
            if (var13 > 0) {
               this.badge(ctx, var2 + var4 - 30, var10 + 7, var13);
            }
         }
      }
   }

   void renderShutdown(class_332 ctx) {
      float var2 = Math.min(1.0F, this.shutdownTicks / 140.0F);
      int var3 = this.palette == null ? -1548902 : this.palette.accent();
      ctx.method_25296(0, 0, this.field_22789, this.field_22790, -16184303, -16711165);
      int var4 = Math.floorMod(this.shutdownTicks * 3, Math.max(1, this.field_22790));

      for (int var5 = var4; var5 < this.field_22790; var5 += 24) {
         ctx.method_25294(0, var5, this.field_22789, var5 + 1, 573344659);
      }

      int var12 = this.field_22789 / 2;
      int var6 = this.field_22790 / 2 - 14;
      int var7 = Math.max(35, 210 - Math.round(var2 * 155.0F));
      ctx.method_25294(var12 - 42, var6 - 38, var12 + 42, var6 + 38, -1543042289);
      kN.outline(ctx, var12 - 42, var6 - 38, 84, 76, kN.alpha(var3, var7));
      kN.glyph(ctx, kL.ROBOT, var12 - 10, var6 - 28, 20, kN.alpha(var3, var7));
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.system.shutdown.title"), var12, var6 + 1, -854539);
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.system.shutdown.charge"), var12, var6 + 15, -7360073);
      int var8 = Math.min(280, this.field_22789 - 48);
      int var9 = var12 - var8 / 2;
      int var10 = var6 + 50;
      ctx.method_25294(var9, var10, var9 + var8, var10 + 6, -15195865);
      ctx.method_25294(var9, var10, var9 + Math.round(var8 * var2), var10 + 6, var3);
      int var11 = Math.max(0, (140 - this.shutdownTicks + 19) / 20);
      ctx.method_27534(this.field_22793, class_2561.method_43469("bonfie.system.shutdown.seconds", new Object[]{var11}), var12, var10 + 13, -9336947);
   }

   class_2561 clickOption() {
      return switch (this.profile.clickSound) {
         case 1 -> class_2561.method_43471("bonfie.system.settings.click.1");
         case 2 -> class_2561.method_43471("bonfie.system.settings.click.2");
         case 3 -> class_2561.method_43471("bonfie.system.settings.click.3");
         default -> class_2561.method_43471("bonfie.system.settings.click.0");
      };
   }

   void renderAchievements(class_332 ctx) {
      int var2 = this.contentX();
      int var3 = this.contentY();
      int var4 = this.contentW();
      int var5 = this.contentH();
      List<jS> var6 = this.achievements();
      int var7 = Math.max(1, (var5 - 15) / 29);
      int var8 = Math.min(this.listOffset, Math.max(0, var6.size() - var7));
      int var9 = Math.min(var6.size(), var8 + var7);

      for (int var10 = var8; var10 < var9; var10++) {
         jS var11 = (jS)var6.get(var10);
         int var12 = var3 + 7 + (var10 - var8) * 29;
         kN.surface(ctx, var2 + 8, var12, var4 - 16, 26, this.palette, var11.done ? 0.5F : 0.06F, !var11.done);
         kN.glyph(ctx, var11.done ? kL.CHECK : kL.STAR, var2 + 14, var12 + 8, 10, var11.done ? -9710181 : this.palette.accentDim());
         kN.text(
            ctx,
            this.field_22793,
            class_2561.method_43471(var11.titleKey),
            var2 + 31,
            var12 + 4,
            var4 - 145,
            var11.done ? this.palette.title() : this.palette.label()
         );
         kN.text(
            ctx,
            this.field_22793,
            var11.done
               ? class_2561.method_43471("bonfie.system.achievement.done")
               : class_2561.method_43469("bonfie.system.achievement.progress", new Object[]{var11.progress, var11.goal}),
            var2 + var4 - 108,
            var12 + 9,
            94,
            var11.done ? -9185373 : this.palette.subtitle()
         );
         if (!var11.done) {
            int var13 = Math.max(20, var4 - 150);
            ctx.method_25294(var2 + 31, var12 + 18, var2 + 31 + var13, var12 + 21, -14013130);
            ctx.method_25294(
               var2 + 31, var12 + 18, var2 + 31 + Math.round((float)(var13 * var11.progress) / Math.max(1, var11.goal)), var12 + 21, this.palette.accent()
            );
         }
      }
   }

   void meter(class_332 ctx, int x, int y, int w, float progress, class_2561 label, int color) {
      progress = Math.max(0.0F, Math.min(1.0F, progress));
      ctx.method_25294(x, y, x + w, y + 16, -1374414815);
      kN.outline(ctx, x, y, w, 16, kN.alpha(color, 90));
      int var8 = Math.round((w - 4) * progress);
      ctx.method_25294(x + 2, y + 12, x + 2 + var8, y + 14, color);
      kN.text(ctx, this.field_22793, label, x + 6, y + 4, w - 12, this.palette.label());
   }

   protected void method_25426() {
      this.browserTemper = null;
      this.browserLook = null;
      this.girl = this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof GirlEntity var1
         ? var1
         : null;
      this.palette = this.girl == null ? iX.paletteFor(null) : iX.paletteForGirl(this.girl);
      if (this.profile == null) {
         this.profile = qe.profile(this.girl);
      }

      if (this.shutdownTicks < 0 && this.girl != null && this.girl.isPoweredOff()) {
         this.beginShutdown();
      }

      if (this.shutdownTicks >= 0) {
         this.hideNativeCursor();
      } else {
         if (!this.opened) {
            qe.opened(this.profile);
            this.opened = true;
            this.nextSystemEventTick = 20 * (35 + this.snakeRandom.nextInt(36));
            this.knownUnread = this.unreadMail();
         }

         if (!this.requestedStats && ClientPlayNetworking.canSend(Ev.REQUEST_NOVEL_SETTINGS)) {
            class_2540 var3 = PacketByteBufs.create();
            var3.writeInt(this.entityId);
            ClientPlayNetworking.send(Ev.REQUEST_NOVEL_SETTINGS, var3);
            this.requestedStats = true;
         }

         this.hideNativeCursor();
         this.createAppFields();
         if (this.app == jT.SCREENSHOTS) {
            this.screenshots = qi.list(false);
         }

         if (this.app == jT.TRASH) {
            this.screenshots = qi.list(true);
         }

         if (this.app == jT.FARMS) {
            this.requestFarmSnapshot();
         }

         if (this.terminalLines.isEmpty()) {
            this.terminalLines.add(class_2561.method_43469("bonfie.system.terminal.welcome", new Object[]{this.girlName()}).getString());
            this.terminalLines.add(class_2561.method_43471("bonfie.system.terminal.hint").getString());
         }
      }
   }

   int windowH() {
      return Math.max(150, Math.min(390, this.field_22790 - 24 - 14));
   }

   public void method_25419() {
      this.commitCurrentFields();
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new ir(this.entityId));
      }
   }

   public boolean method_25421() {
      return false;
   }

   void savePreference() {
      qe.changed();
      qe.save();
   }

   void renderBrowser(class_332 ctx, int mouseX, int mouseY) {
      mu var4 = this.browser();
      var4.render(ctx, this.contentX(), this.contentY(), this.contentW(), this.contentH(), mouseX, mouseY);
      this.syncBrowserFields(var4);
   }

   void renderApp(class_332 ctx, int mouseX, int mouseY) {
      switch (this.app) {
         case SCREENSHOTS:
            this.renderScreenshots(ctx, false, mouseX, mouseY);
            break;
         case TRASH:
            this.renderScreenshots(ctx, true, mouseX, mouseY);
            break;
         case CALENDAR:
            this.renderCalendar(ctx, mouseX, mouseY);
            break;
         case COMPUTER:
            this.renderComputer(ctx);
            break;
         case ANTIVIRUS:
            this.renderAntivirus(ctx, mouseX, mouseY);
            break;
         case NOTES:
            this.renderNotes(ctx, mouseX, mouseY);
            break;
         case PLAYER:
            this.renderPlayer(ctx, mouseX, mouseY);
            break;
         case CALCULATOR:
            this.renderCalculator(ctx, mouseX, mouseY);
            break;
         case SNAKE:
            this.renderSnake(ctx, mouseX, mouseY);
            break;
         case STATS:
            this.renderStats(ctx);
            break;
         case FARMS:
            this.renderFarms(ctx);
            break;
         case ACHIEVEMENTS:
            this.renderAchievements(ctx);
            break;
         case MAIL:
            this.renderMail(ctx, mouseX, mouseY);
            break;
         case SETTINGS:
            this.renderSettings(ctx, mouseX, mouseY);
            break;
         case BROWSER:
            this.renderBrowser(ctx, mouseX, mouseY);
            break;
         case CHARACTERISTICS:
            this.renderCharacteristics(ctx);
            break;
         case REMINDERS:
            this.renderReminders(ctx, mouseX, mouseY);
            break;
         case TERMINAL:
            this.renderTerminal(ctx);
            break;
         case WORLD:
            this.renderWorld(ctx);
            break;
         case PAINT:
            this.renderPaint(ctx, mouseX, mouseY);
            break;
         case CONTACTS:
            this.renderContacts(ctx);
      }
   }
}
