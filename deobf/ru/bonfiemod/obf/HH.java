package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;

public record HH(String id, int days, int lines, int recalls, boolean prophecy) {
   public static final int CHOICES = 3;

   public String choiceKey(int choice) {
      return this.id + choice;
   }

   public String titleKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.survival.",".title">(this.id);
   }

   public String questionKey() {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.survival.",".question">(this.id);
   }

   public String resultKey(int choice) {
      return this.id + choice;
   }

   public String reactionKey(String girlId) {
      return this.id + girlId;
   }

   public String lineKey(int index) {
      return this.id + index;
   }
}
