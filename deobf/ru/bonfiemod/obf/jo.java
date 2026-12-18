package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class jo extends iX {
   private static final Object[] CARRY_REQUEST = new Object[]{"carry", "bonfie.request.carry", class_1802.field_8175, false};
   private static final Object[] KISS_REQUEST = new Object[]{"kiss", "bonfie.request.kiss_me", class_1802.field_42696, false};
   private static final Object[] FACE_REQUEST = new Object[]{"face_hold", "bonfie.request.face_open", class_1802.field_8241, false};
   private static final Object[] TONGUE_REQUEST = new Object[]{"show_tongue", "bonfie.request.show_tongue", class_1802.field_8330, false};
   private static final Object[] SQUISH_REQUEST = new Object[]{"squish", "bonfie.request.squish", class_1802.field_19050, false};
   private static final boolean SHOW_FEXA_LIE = false;
   private static final Object[][] REQUESTS = new Object[][]{{"pat_me", "bonfie.request.pat_me", class_1802.field_42696, true}};
   private static final Object[] FEXA_LIE_REQUEST = new Object[]{"fexa_lie", "bonfie.request.fexa_lie", class_1802.field_8789, false};
   private static final Object[] POSE_REQUEST = new Object[]{"pose", "bonfie.request.pose", class_1802.field_8694, false};
   private static final Object[] BALLORA_DANCE_REQUEST = new Object[]{"ballora_dance", "bonfie.request.ballora_dance_me", class_1802.field_8806, false};

   public jo(int entityId) {
      super("bonfie.request.title", speakerName(entityId), "bonfie.request.sub", entityId);
   }

   private boolean balloraDancing() {
      return this.field_22787 != null
         && this.field_22787.field_1687 != null
         && this.field_22787.field_1687.method_8469(this.entityId) instanceof xY var1
         && var1.isLoopDancing();
   }

   protected void method_25426() {
      Object[][] var1 = this.requestsForGirl();
      boolean var2 = this.segmentedFace() != null;
      Object[][] var3 = Arrays.copyOf(var1, var1.length + (var2 ? 2 : 1));
      if (var2) {
         var3[var1.length] = FACE_REQUEST;
      }

      var3[var3.length - 1] = CARRY_REQUEST;
      this.beginPanel(var3.length + 1, 160);

      for (Object[] var7 : var3) {
         String var8 = (String)var7[0];
         boolean var9 = (Boolean)var7[3];
         class_2561 var10 = this.requestLabel(var7);
         this.row(
            var10,
            this.requestIcon(var7),
            b -> {
               if (FACE_REQUEST[0].equals(var8)) {
                  xY var4 = this.segmentedFace();
                  if (var4 != null) {
                     this.sendString(
                        Ev.REQUEST_ACTION,
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_face_hold">(var4.getVariant().getId())
                     );
                  }
               } else if (CARRY_REQUEST[0].equals(var8)) {
                  this.sendEmpty(Ev.START_CARRY);
                  this.method_25419();
               } else if (SQUISH_REQUEST[0].equals(var8)) {
                  this.sendEmpty(Ev.START_SQUISH);
                  this.method_25419();
               } else if (var9) {
                  this.sendString(Ev.PHYSICAL_CONTACT, var8);
                  this.method_25419();
               } else {
                  this.sendString(Ev.REQUEST_ACTION, var8);
               }
            }
         );
      }

      this.row("bonfie.physical_screen.12", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ih(this.entityId)));
   }

   private class_1799 requestIcon(Object[] request) {
      return BALLORA_DANCE_REQUEST[0].equals(request[0]) && this.balloraDancing()
         ? new class_1799(class_1802.field_16315)
         : new class_1799((class_1792)request[2]);
   }

   private Object[][] requestsForGirl() {
      if (companionVariant(this.entityId) == null) {
         return new Object[][]{REQUESTS[0], POSE_REQUEST, TONGUE_REQUEST, KISS_REQUEST, SQUISH_REQUEST};
      } else if (companionVariant(this.entityId) == CompanionVariant.RUBIE) {
         return new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST};
      } else if (companionVariant(this.entityId) == CompanionVariant.MARIE) {
         return new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST};
      } else if (companionVariant(this.entityId) == CompanionVariant.ELORA) {
         return new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST};
      } else if (companionVariant(this.entityId) == CompanionVariant.FRENNI) {
         return new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST};
      } else {
         return companionVariant(this.entityId) == CompanionVariant.BALLORA
            ? new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST, BALLORA_DANCE_REQUEST}
            : new Object[][]{REQUESTS[0], TONGUE_REQUEST, KISS_REQUEST};
      }
   }

   @Override
   protected int trackedSignature() {
      xY var1 = this.segmentedFace();
      return (this.balloraDancing() ? 8 : 0) + (var1 != null && var1.isFaceHeldOpen() ? 16 : 0);
   }

   private class_2561 requestLabel(Object[] request) {
      String var2 = (String)request[0];
      if (!FACE_REQUEST[0].equals(var2)) {
         return BALLORA_DANCE_REQUEST[0].equals(var2) && this.balloraDancing()
            ? class_2561.method_43471("bonfie.request.ballora_dance_stop")
            : class_2561.method_43471((String)request[1]);
      } else {
         xY var3 = this.segmentedFace();
         return class_2561.method_43471(var3 != null && var3.isFaceHeldOpen() ? "bonfie.request.face_close" : "bonfie.request.face_open");
      }
   }

   private xY segmentedFace() {
      return this.field_22787 != null
            && this.field_22787.field_1687 != null
            && this.field_22787.field_1687.method_8469(this.entityId) instanceof xY var1
            && zs.has(var1)
         ? var1
         : null;
   }
}
