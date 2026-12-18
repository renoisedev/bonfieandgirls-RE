package ru.bonfiemod.obf;

public final class tx {
   public static final int BOX = 3;
   public static final int LOW = 0;
   public static final int MID = 1;
   public static final int HIGH = 2;

   private tx() {
   }

   private static float[] row(String girl) {
      return switch (girl) {
         case "ari" -> new float[]{0.345F, 0.475F, 1.013F, 0.495F, 0.933F, 0.523F, 0.343F, 0.469F};
         case "siera" -> new float[]{0.329F, 0.429F, 1.053F, 0.553F, 0.948F, 0.547F, 0.317F, 0.408F};
         case "bonfie" -> new float[]{0.329F, 0.433F, 0.98F, 0.449F, 0.896F, 0.495F, 0.332F, 0.43F};
         case "chiku" -> new float[]{0.329F, 0.432F, 0.978F, 0.448F, 0.896F, 0.495F, 0.332F, 0.427F};
         case "fexa" -> new float[]{0.313F, 0.379F, 1.001F, 0.459F, 0.802F, 0.513F, 0.291F, 0.369F};
         case "frenni" -> new float[]{0.326F, 0.434F, 0.976F, 0.45F, 0.896F, 0.495F, 0.33F, 0.432F};
         case "marie" -> new float[]{0.332F, 0.43F, 0.991F, 0.451F, 0.897F, 0.498F, 0.337F, 0.429F};
         case "elora" -> new float[]{0.328F, 0.432F, 0.98F, 0.449F, 0.897F, 0.496F, 0.332F, 0.43F};
         case "lucia" -> new float[]{0.157F, 0.467F, 0.977F, 0.395F, 0.673F, 0.557F, 0.137F, 0.437F};
         case "rubie" -> new float[]{0.332F, 0.427F, 0.956F, 0.443F, 0.9F, 0.494F, 0.323F, 0.432F};
         case "goldie" -> new float[]{0.309F, 0.351F, 0.99F, 0.418F, 0.888F, 0.532F, 0.29F, 0.428F};
         case "malo" -> new float[]{0.297F, 0.438F, 0.964F, 0.407F, 0.891F, 0.529F, 0.369F, 0.34F};
         case "renamon" -> new float[]{0.331F, 0.431F, 0.987F, 0.449F, 0.899F, 0.497F, 0.332F, 0.431F};
         case "roxy" -> new float[]{0.328F, 0.432F, 0.98F, 0.449F, 0.897F, 0.496F, 0.332F, 0.43F};
         case "miko" -> new float[]{0.329F, 0.433F, 0.98F, 0.449F, 0.896F, 0.495F, 0.332F, 0.43F};
         case "nile" -> new float[]{0.328F, 0.432F, 0.987F, 0.458F, 0.893F, 0.499F, 0.335F, 0.432F};
         case "sammy" -> new float[]{0.324F, 0.432F, 0.943F, 0.455F, 0.865F, 0.505F, 0.33F, 0.432F};
         case "poppi" -> new float[]{0.324F, 0.433F, 0.905F, 0.461F, 0.839F, 0.511F, 0.326F, 0.431F};
         case "bonfie_overhaul" -> new float[]{0.333F, 0.431F, 0.957F, 0.455F, 0.874F, 0.498F, 0.363F, 0.427F};
         default -> row("bonfie");
      };
   }

   public static float face(String girl, int kind) {
      return row(girl)[kind * 2];
   }

   public static float left(String girl, int kind) {
      return row(girl)[kind * 2 + 1];
   }
}
