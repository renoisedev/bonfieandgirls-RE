package ru.bonfiemod.obf;

import java.util.function.Consumer;

public interface fv {
   void fetch(String var1, Consumer<ft> var2, Consumer<sl> var3);

   void list(String var1, int var2, boolean var3, Consumer<fs> var4);

   void unpublish(String var1, Consumer<ft> var2);

   void publish(sl var1, String var2, Consumer<ft> var3);
}
