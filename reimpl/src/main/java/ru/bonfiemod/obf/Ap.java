package ru.bonfiemod.obf;

import java.util.function.Predicate;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2589;
import net.minecraft.class_2595;
import net.minecraft.class_2601;
import net.minecraft.class_2609;
import net.minecraft.class_2614;
import net.minecraft.class_2621;
import net.minecraft.class_2627;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_3719;

public final class Ap {
   public static boolean isConfigurable(class_1937 world, class_2338 pos) {
      if (!world.method_22340(pos)) {
         return false;
      } else {
         class_2586 var2 = world.method_8321(pos);
         return var2 != null && isWorkstation(var2) ? false : storage(world, pos) != null;
      }
   }

   public static Storage<ItemVariant> storage(class_1937 world, class_2338 pos) {
      if (world.field_9236) {
         return null;
      } else if (!world.method_22340(pos)) {
         return null;
      } else {
         try {
            return (Storage<ItemVariant>)ItemStorage.SIDED.find(world, pos, null);
         } catch (RuntimeException var3) {
            return null;
         }
      }
   }

   public static boolean hasRoomFor(Storage<ItemVariant> storage, ItemVariant item) {
      if (storage != null && storage.supportsInsertion()) {
         Transaction var2 = Transaction.openOuter();

         boolean var3;
         try {
            var3 = storage.insert(item, 1L, var2) > 0L;
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }

         return var3;
      } else {
         return false;
      }
   }

   public static class_1799 firstStack(Storage<ItemVariant> storage) {
      if (storage == null) {
         return class_1799.field_8037;
      } else {
         for (StorageView<net.fabricmc.fabric.api.transfer.v1.item.ItemVariant> var2 : storage) {
            if (!var2.isResourceBlank() && var2.getAmount() > 0L) {
               return ((ItemVariant)var2.getResource()).toStack((int)Math.min(var2.getAmount(), 64L));
            }
         }

         return class_1799.field_8037;
      }
   }

   Ap() {
   }

   public static class_2338 canonical(class_1937 world, class_2338 pos) {
      class_2680 var2 = world.method_8320(pos);
      if (var2.method_26204() instanceof class_2281
         && var2.method_28498(class_2281.field_10770)
         && var2.method_11654(class_2281.field_10770) != class_2745.field_12569) {
         class_2338 var3 = pos.method_10093(class_2281.method_9758(var2));
         class_2680 var4 = world.method_8320(var3);
         if (var4.method_26204() == var2.method_26204()) {
            return var3.method_10063() < pos.method_10063() ? var3.method_10062() : pos.method_10062();
         }
      }

      return pos.method_10062();
   }

   public static boolean isPlainStorage(class_2586 be) {
      if (be instanceof class_2595 || be instanceof class_3719) {
         return true;
      } else {
         return !(be instanceof class_2621) ? false : !(be instanceof class_2614) && !(be instanceof class_2601) && !(be instanceof class_2627);
      }
   }

   public static long move(Storage<ItemVariant> from, Storage<ItemVariant> to, Predicate<ItemVariant> filter, long max) {
      if (from != null && to != null) {
         Transaction var5 = Transaction.openOuter();

         long var8;
         try {
            long var6 = StorageUtil.move(from, to, filter, max, var5);
            var5.commit();
            var8 = var6;
         } catch (Throwable var11) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var5 != null) {
            var5.close();
         }

         return var8;
      } else {
         return 0L;
      }
   }

   static boolean isWorkstation(class_2586 be) {
      return be instanceof class_2609 || be instanceof class_2589;
   }

   public static int insert(Storage<ItemVariant> storage, class_1799 stack) {
      if (storage != null && !stack.method_7960()) {
         Transaction var2 = Transaction.openOuter();

         int var5;
         try {
            long var3 = storage.insert(ItemVariant.of(stack), stack.method_7947(), var2);
            var2.commit();
            var5 = stack.method_7947() - (int)var3;
         } catch (Throwable var7) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var2 != null) {
            var2.close();
         }

         return var5;
      } else {
         return stack.method_7947();
      }
   }
}
