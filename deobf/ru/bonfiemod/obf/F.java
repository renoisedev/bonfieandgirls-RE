package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

public final class F {
   private static final int MAX_ERROR_CHARS = 220;
   private static final Map<C, E> STATS = new EnumMap<>(C.class);

   public static String describe(Throwable error) {
      Throwable var1 = root(error);
      String var2 = var1.getMessage();
      String var3 = var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
      var3 = var3.replace('\n', ' ').trim();
      return var3.length() <= 220 ? var3 : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var3.substring(0, 220));
   }

   static {
      for (C var3 : C.values()) {
         STATS.put(var3, new E());
      }
   }

   private static Throwable root(Throwable error) {
      Throwable var1 = error;

      while (var1.getCause() != null && (var1 instanceof CompletionException || var1 instanceof ExecutionException || var1.getMessage() == null)) {
         var1 = var1.getCause();
      }

      return var1;
   }

   private F() {
   }

   public static int totalRequests() {
      int var0 = 0;

      for (C var4 : C.values()) {
         var0 += STATS.get(var4).total.get();
      }

      return var0;
   }

   public static D report(C channel) {
      E var1 = STATS.get(channel);
      return new D(var1.total.get(), var1.failed.get(), var1.lastError, var1.lastErrorCode, var1.lastErrorAt, var1.lastOkAt);
   }

   private static void record(C channel, Throwable error) {
      E var2 = STATS.get(channel);
      var2.total.incrementAndGet();
      long var3 = System.currentTimeMillis();
      if (error == null) {
         var2.lastOkAt = var3;
      } else {
         var2.failed.incrementAndGet();
         var2.lastError = describe(error);
         var2.lastErrorCode = codeOf(error);
         var2.lastErrorAt = var3;
      }
   }

   public static <T> CompletableFuture<T> watch(C channel, CompletableFuture<T> future) {
      return future.whenComplete((value, error) -> record(channel, error));
   }

   private static int codeOf(Throwable error) {
      return root(error) instanceof r var2 ? var2.code() : 0;
   }
}
