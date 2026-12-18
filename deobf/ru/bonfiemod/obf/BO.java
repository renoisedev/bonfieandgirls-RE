package ru.bonfiemod.obf;

import net.minecraft.class_2487;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.home.RoomStatus;

public final class BO {
   private String name;
   private boolean work;
   public static final int MAX_NAME = 24;
   private int color;
   private BonfieCareTask task;
   private final int id;

   public RoomStatus asStatus() {
      return this.work ? RoomStatus.forTask(this.task) : null;
   }

   public static BO fromNbt(class_2487 nbt) {
      return !nbt.method_10545("Id")
         ? null
         : new BO(
            nbt.method_10550("Id"),
            nbt.method_10558("Name"),
            nbt.method_10550("Color"),
            nbt.method_10577("Work"),
            BonfieCareTask.byId(nbt.method_10571("Task"))
         );
   }

   public int id() {
      return this.id;
   }

   public static BO read(class_2540 buf) {
      int var1 = buf.method_10816();
      String var2 = buf.method_10800(24);
      int var3 = buf.readInt();
      boolean var4 = buf.readBoolean();
      return new BO(var1, var2, var3, var4, BonfieCareTask.byId(buf.readByte()));
   }

   public void setColor(int value) {
      this.color = value & 16777215;
   }

   public void write(class_2540 buf) {
      buf.method_10804(this.id);
      buf.method_10788(this.name, 24);
      buf.writeInt(this.color);
      buf.writeBoolean(this.work);
      buf.writeByte(this.task.getId());
   }

   private static String clip(String value) {
      if (value == null) {
         return "";
      } else {
         String var1 = value.trim();
         return var1.length() > 24 ? var1.substring(0, 24) : var1;
      }
   }

   public boolean isWork() {
      return this.work;
   }

   public void setWork(boolean value, BonfieCareTask newTask) {
      this.work = value;
      this.task = value ? (newTask == null ? BonfieCareTask.NONE : newTask) : BonfieCareTask.NONE;
   }

   public BonfieCareTask task() {
      return this.task;
   }

   public class_2561 displayName() {
      return this.name.isEmpty() ? class_2561.method_43469("bonfie.home.kind.unnamed", new Object[]{this.id}) : class_2561.method_43470(this.name);
   }

   public BO(int id, String name, int color, boolean work, BonfieCareTask task) {
      this.id = idx;
      this.name = clip(namex);
      this.color = colorx & 16777215;
      this.work = workx;
      this.task = workx ? (taskx == null ? BonfieCareTask.NONE : taskx) : BonfieCareTask.NONE;
   }

   public class_2487 toNbt() {
      class_2487 var1 = new class_2487();
      var1.method_10569("Id", this.id);
      var1.method_10582("Name", this.name);
      var1.method_10569("Color", this.color);
      var1.method_10556("Work", this.work);
      var1.method_10567("Task", (byte)this.task.getId());
      return var1;
   }

   public String name() {
      return this.name;
   }

   public int color() {
      return this.color;
   }

   public void setName(String value) {
      this.name = clip(value);
   }
}
