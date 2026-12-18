package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;

public final class gh extends class_437 {
   private final int entityId;
   private gg snapshot;
   private aB mode;
   private static final int FIELD_PAD = 4;
   private int realMonth;
   private aA likesInGirl;
   private av favoriteColor;
   private final class_437 parent;
   private au favoriteBiome;
   private class_342 gameDayField;
   private at favoriteAnimal;
   private int dayOfMonth;
   private boolean preferencesPage;
   private int realDay;
   private int age;
   private class_342 nameField;
   private class_342 realMonthField;
   private aw favoriteFood;
   private ay gender;
   private static final int PANEL_H = 228;
   private static final int PANEL_W = 320;
   private class_342 realDayField;
   private String name;
   private ax fear;
   private class_342 ageField;

   public void refresh(gg value) {
      this.snapshot = value;
      this.applySnapshot(value);
      this.method_41843();
   }

   protected void method_25426() {
      if (this.preferencesPage) {
         this.initPreferences();
      } else {
         this.initMain();
      }
   }

   private <T> void cycle(int x, int y, String label, T selected, T[] values, Consumer<T> setValue) {
      AtomicReference var7 = new AtomicReference<>(selected);
      this.method_37063(lC.of(label(label, selected), button -> {
         int var5 = Arrays.asList(values).indexOf(var7.get());
         Object var6 = values[(var5 + 1) % values.length];
         var7.set(var6);
         setValue.accept(var6);
         button.method_25355(label(label, var6));
      }).dimensions(x, y, 300, 20).build());
   }

   private static int number(class_342 field, int fallback) {
      try {
         return Integer.parseInt(field.method_1882());
      } catch (NumberFormatException var3) {
         return fallback;
      }
   }

   private void initPreferences() {
      int var1 = this.field_22789 / 2 - 160;
      int var2 = this.field_22790 / 2 - 114;
      this.cycle(var1 + 10, var2 + 42, "bonfie.birthday.profile.favorite_color", this.favoriteColor, av.values(), value -> this.favoriteColor = value);
      this.cycle(var1 + 10, var2 + 66, "bonfie.birthday.profile.favorite_animal", this.favoriteAnimal, at.values(), value -> this.favoriteAnimal = value);
      this.cycle(var1 + 10, var2 + 90, "bonfie.birthday.profile.likes_in_girl", this.likesInGirl, aA.values(), value -> this.likesInGirl = value);
      this.cycle(var1 + 10, var2 + 114, "bonfie.birthday.profile.fear", this.fear, ax.values(), value -> this.fear = value);
      this.cycle(var1 + 10, var2 + 138, "bonfie.birthday.profile.favorite_biome", this.favoriteBiome, au.values(), value -> this.favoriteBiome = value);
      this.cycle(var1 + 10, var2 + 162, "bonfie.birthday.profile.favorite_food", this.favoriteFood, aw.values(), value -> this.favoriteFood = value);
      this.method_37063(lC.of(class_2561.method_43471("bonfie.birthday.profile.previous"), b -> {
         this.preferencesPage = false;
         this.method_41843();
      }).dimensions(var1 + 10, var2 + 192, 96, 20).build());
      ((lC)this.method_37063(
            lC.of(class_2561.method_43471("bonfie.birthday.profile.save"), b -> this.save()).dimensions(var1 + 112, var2 + 192, 96, 20).build()
         ))
         .field_22763 = this.snapshot.canEdit();
      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.birthday.profile.back"), b -> this.method_25419()).dimensions(var1 + 214, var2 + 192, 96, 20).build()
      );
   }

   public int entityId() {
      return this.entityId;
   }

   public gh(gg snapshot, class_437 parent) {
      super(class_2561.method_43471("bonfie.birthday.profile.title"));
      this.snapshot = snapshotx;
      this.entityId = snapshotx.entityId();
      this.parent = parentx;
      this.applySnapshot(snapshotx);
   }

   private void drawField(class_332 context, class_342 field, class_2561 label, iV palette) {
      if (field != null) {
         int var5 = field.method_25370() ? palette.accent() : palette.accentDim();
         int var6 = field.method_46426() - 4;
         int var7 = field.method_46426() + field.method_25368() + 4;
         int var8 = field.method_46427();
         int var9 = field.method_46427() + field.method_25364();
         context.method_27535(this.field_22793, label, var6, var8 - 9, palette.label());
         context.method_25294(var6, var8, var7, var9, palette.rowBgHover());
         context.method_25294(var6, var8, var7, var8 + 1, var5);
         context.method_25294(var6, var9 - 1, var7, var9, var5);
         context.method_25294(var6, var8, var6 + 1, var9, var5);
         context.method_25294(var7 - 1, var8, var7, var9, var5);
      }
   }

   private void save() {
      this.captureFields();
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(this.entityId);
      var1.method_10788(this.name, 48);
      var1.method_10804(this.age);
      var1.method_10788(this.gender.getId(), 16);
      var1.method_10788(this.mode.getId(), 16);
      var1.method_10804(this.dayOfMonth);
      var1.method_10804(this.realDay);
      var1.method_10804(this.realMonth);
      var1.method_10788(this.favoriteColor.getId(), 20);
      var1.method_10788(this.favoriteAnimal.getId(), 20);
      var1.method_10788(this.likesInGirl.getId(), 20);
      var1.method_10788(this.fear.getId(), 20);
      var1.method_10788(this.favoriteBiome.getId(), 20);
      var1.method_10788(this.favoriteFood.getId(), 20);
      ClientPlayNetworking.send(Ev.SAVE_BIRTHDAY_PROFILE, var1);
   }

   private static String optionKey(Object value) {
      if (value instanceof ay var8) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var8.getId());
      } else if (value instanceof aB var7) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var7.getId());
      } else if (value instanceof av var6) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var6.getId());
      } else if (value instanceof at var5) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var5.getId());
      } else if (value instanceof aA var4) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var4.getId());
      } else if (value instanceof ax var3) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var3.getId());
      } else if (value instanceof au var2) {
         return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var2.getId());
      } else {
         return value instanceof aw var1
            ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.birthday.profile.option.">(var1.getId())
            : "bonfie.birthday.profile.option.unknown";
      }
   }

   private void applySnapshot(gg value) {
      this.name = value.name();
      this.age = value.age();
      this.gender = value.gender();
      this.mode = value.mode();
      this.dayOfMonth = value.dayOfMonth();
      this.realDay = value.realDay();
      this.realMonth = value.realMonth();
      this.favoriteColor = value.favoriteColor();
      this.favoriteAnimal = value.favoriteAnimal();
      this.likesInGirl = value.likesInGirl();
      this.fear = value.fear();
      this.favoriteBiome = value.favoriteBiome();
      this.favoriteFood = value.favoriteFood();
   }

   public boolean method_25421() {
      return false;
   }

   private void initMain() {
      int var1 = this.field_22789 / 2 - 160;
      int var2 = this.field_22790 / 2 - 114;
      this.nameField = this.textField(var1 + 10, var2 + 48, 300, this.name, "bonfie.birthday.profile.name", 48);
      this.ageField = this.textField(var1 + 10, var2 + 80, 48, Integer.toString(this.age), "bonfie.birthday.profile.age", 3);
      this.gameDayField = this.textField(var1 + 64, var2 + 80, 70, Integer.toString(this.dayOfMonth), "bonfie.birthday.profile.game_day", 2);
      this.realDayField = this.textField(var1 + 140, var2 + 80, 54, Integer.toString(this.realDay), "bonfie.birthday.profile.real_day", 2);
      this.realMonthField = this.textField(var1 + 200, var2 + 80, 110, Integer.toString(this.realMonth), "bonfie.birthday.profile.real_month", 2);
      this.cycle(var1 + 10, var2 + 112, "bonfie.birthday.profile.gender", this.gender, ay.values(), value -> this.gender = value);
      this.cycle(var1 + 10, var2 + 138, "bonfie.birthday.profile.mode", this.mode, aB.values(), value -> this.mode = value);
      this.method_37063(lC.of(class_2561.method_43471("bonfie.birthday.profile.preferences"), b -> {
         this.captureFields();
         this.preferencesPage = true;
         this.method_41843();
      }).dimensions(var1 + 10, var2 + 164, 178, 20).build());
      ((lC)this.method_37063(
            lC.of(class_2561.method_43471("bonfie.birthday.profile.save"), b -> this.save()).dimensions(var1 + 194, var2 + 164, 116, 20).build()
         ))
         .field_22763 = this.snapshot.canEdit();
      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.birthday.profile.back"), b -> this.method_25419()).dimensions(var1 + 110, var2 + 192, 100, 20).build()
      );
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      this.method_25420(context);
      int var5 = this.field_22789 / 2 - 160;
      int var6 = this.field_22790 / 2 - 114;
      iV var7 = iX.paletteFor(iX.companionVariant(this.entityId));
      iX.drawPanel(context, var5, var6, 320, 228, var7);
      context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, var6 + 8, var7.title());
      context.method_27534(
         this.field_22793,
         class_2561.method_43469(
            this.preferencesPage ? "bonfie.birthday.profile.page_preferences" : "bonfie.birthday.profile.page_main", new Object[]{this.snapshot.changesLeft()}
         ),
         this.field_22789 / 2,
         var6 + 22,
         var7.subtitle()
      );
      if (!this.preferencesPage) {
         this.drawMainFieldLabels(context, var7);
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }

   private void captureFields() {
      if (this.nameField != null) {
         this.name = this.nameField.method_1882();
         this.age = number(this.ageField, this.age);
         this.dayOfMonth = number(this.gameDayField, this.dayOfMonth);
         this.realDay = number(this.realDayField, this.realDay);
         this.realMonth = number(this.realMonthField, this.realMonth);
      }
   }

   private class_342 textField(int x, int y, int fieldWidth, String value, String placeholder, int maxLength) {
      class_342 var7 = new class_342(this.field_22793, x + 4, y, fieldWidth - 8, 20, class_2561.method_43471(placeholder));
      var7.method_1852(value);
      var7.method_47404(class_2561.method_43471(placeholder));
      var7.method_1880(maxLength);
      var7.method_1858(false);
      return (class_342)this.method_37063(var7);
   }

   private static class_2561 label(String key, Object value) {
      return class_2561.method_43469(key, new Object[]{class_2561.method_43471(optionKey(value))});
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   private void drawMainFieldLabels(class_332 context, iV palette) {
      this.drawField(context, this.nameField, class_2561.method_43471("bonfie.birthday.profile.name"), palette);
      this.drawField(context, this.ageField, class_2561.method_43471("bonfie.birthday.profile.age"), palette);
      this.drawField(context, this.gameDayField, class_2561.method_43471("bonfie.birthday.profile.game_day"), palette);
      this.drawField(context, this.realDayField, class_2561.method_43471("bonfie.birthday.profile.real_day"), palette);
      this.drawField(context, this.realMonthField, class_2561.method_43471("bonfie.birthday.profile.real_month"), palette);
   }
}
