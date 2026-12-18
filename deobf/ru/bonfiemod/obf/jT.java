package ru.bonfiemod.obf;

import net.minecraft.class_2561;

enum jT {
   CALCULATOR("calculator", "bonfie.system.app.calculator", kL.GRID),
   CALENDAR("calendar", "bonfie.system.app.calendar", kL.CLOCK),
   FARMS("farms", "bonfie.system.app.farms", kL.BOLT),
   TRASH("trash", "bonfie.system.app.trash", kL.BAG),
   CONTACTS("contacts", "bonfie.system.app.contacts", kL.HEART),
   CHARACTERISTICS("characteristics", "bonfie.system.app.characteristics", kL.PERSON),
   BROWSER("browser", "bonfie.system.app.browser", kL.MAP),
   ACHIEVEMENTS("achievements", "bonfie.system.app.achievements", kL.STAR),
   ANTIVIRUS("antivirus", "bonfie.system.app.antivirus", kL.SHIELD),
   STATS("stats", "bonfie.system.app.stats", kL.COMPASS),
   MAIL("mail", "bonfie.system.app.mail", kL.CHAT),
   REMINDERS("reminders", "bonfie.system.app.reminders", kL.CLOCK),
   SETTINGS("settings", "bonfie.system.app.settings", kL.SETTINGS),
   NOTES("notes", "bonfie.system.app.notes", kL.BOOK),
   WORLD("world", "bonfie.system.app.world", kL.HOME),
   COMPUTER("computer", "bonfie.system.app.computer", kL.WINDOW),
   PLAYER("player", "bonfie.system.app.player", kL.MUSIC),
   PAINT("paint", "bonfie.system.app.paint", kL.OUTFIT),
   TERMINAL("terminal", "bonfie.system.app.terminal", kL.ROBOT),
   SNAKE("snake", "bonfie.system.app.snake", kL.LINK),
   SCREENSHOTS("screenshots", "bonfie.system.app.screenshots", kL.EYE);
   final String titleKey;
   // $VF: synthetic field
   private static final jT[] $VALUES = $values();
   final kL glyph;
   final String id;

   private jT(String var3, String var4, kL var5) {
      this.id = var3;
      this.titleKey = var4;
      this.glyph = var5;
   }

   class_2561 title() {
      return class_2561.method_43471(this.titleKey);
   }
}
