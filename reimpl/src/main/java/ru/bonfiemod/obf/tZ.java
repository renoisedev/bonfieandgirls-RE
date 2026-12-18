package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import ru.bonfiemod.obf.tY;

public final class tZ {
   public static final int[] UP_TICKS = new int[4];
   public static final int[] DOWN_TICKS = new int[4];
   static final Set<String> EARS = new HashSet<>();
   static final Map<String, byte[]> SPOTS = new HashMap<>();
   static final Map<String, tY> GIRLS = new HashMap<>();

   static {
      DOWN_TICKS[1] = 88;
      UP_TICKS[1] = 76;
      DOWN_TICKS[2] = 104;
      UP_TICKS[2] = 84;
      DOWN_TICKS[3] = 132;
      UP_TICKS[3] = 92;
      put(1, "bonfie", new float[]{11.641F, 3.0F}, new float[]{9.554F, 17.418F, 1.964F}, new float[]{1.133F, 18.987F, -0.831F});
      put(1, "bonfie_overhaul", new float[]{16.597F, 3.0F}, new float[]{9.609F, 15.818F, 1.964F}, new float[]{0.933F, 20.663F, -0.601F});
      put(1, "chiku", new float[]{14.671F, 3.0F}, new float[]{10.559F, 16.985F, 1.964F}, new float[]{1.841F, 18.317F, -0.23F});
      put(1, "elora", new float[]{15.832F, 3.0F}, new float[]{9.775F, 16.273F, 1.964F}, new float[]{2.809F, 19.314F, 0.462F});
      put(1, "fexa", new float[]{15.832F, 3.0F}, new float[]{9.775F, 16.273F, 1.964F}, new float[]{2.993F, 19.643F, 0.301F});
      put(1, "frenni", new float[]{16.7F, 3.0F}, new float[]{9.712F, 15.818F, 1.964F}, new float[]{0.921F, 18.847F, -1.968F});
      put(1, "goldie", new float[]{16.519F, 3.0F}, new float[]{10.462F, 16.273F, 1.964F}, new float[]{0.536F, 18.838F, -2.259F});
      put(1, "lucia", new float[]{15.313F, 3.0F}, new float[]{9.733F, 16.477F, 1.964F}, new float[]{2.404F, 18.905F, 1.364F});
      put(1, "malo", new float[]{11.616F, 3.0F}, new float[]{9.528F, 17.418F, 1.964F}, new float[]{1.8F, 17.439F, 1.413F});
      put(1, "marie", new float[]{13.338F, 3.0F}, new float[]{10.231F, 17.237F, 1.964F}, new float[]{2.638F, 19.887F, -1.349F});
      put(1, "miko", new float[]{15.718F, 3.0F}, new float[]{9.661F, 16.273F, 1.964F}, new float[]{3.018F, 20.335F, -0.418F});
      put(1, "nile", new float[]{14.699F, 3.0F}, new float[]{9.602F, 16.663F, 1.964F}, new float[]{2.669F, 20.38F, -3.181F});
      put(1, "poppi", new float[]{13.749F, 3.0F}, new float[]{9.141F, 16.832F, 1.964F}, new float[]{1.592F, 16.284F, -0.972F});
      put(1, "renamon", new float[]{11.379F, 3.0F}, new float[]{9.292F, 17.418F, 1.964F}, new float[]{2.348F, 19.319F, -1.589F});
      put(1, "roxy", new float[]{11.616F, 3.0F}, new float[]{9.528F, 17.418F, 1.964F}, new float[]{2.033F, 19.272F, 0.999F});
      put(1, "rubie", new float[]{11.917F, 3.0F}, new float[]{9.829F, 17.418F, 1.964F}, new float[]{2.458F, 18.922F, 0.702F});
      put(1, "sammy", new float[]{11.185F, 3.0F}, new float[]{9.097F, 17.418F, 1.964F}, new float[]{1.879F, 18.031F, 0.31F});
      put(2, "bonfie", new float[]{0.0F, -5.688F}, new float[]{-0.772F, 17.81F, -4.651F}, new float[]{4.694F, 18.254F, -0.508F});
      put(2, "bonfie_overhaul", new float[]{0.0F, -5.562F}, new float[]{-0.772F, 17.81F, -4.526F}, new float[]{4.951F, 19.459F, -0.619F});
      put(2, "chiku", new float[]{0.0F, -5.656F}, new float[]{-0.772F, 17.81F, -4.62F}, new float[]{4.027F, 17.501F, -0.478F});
      put(2, "elora", new float[]{0.0F, -4.562F}, new float[]{-0.772F, 17.81F, -3.526F}, new float[]{6.333F, 19.587F, 0.598F});
      put(2, "fexa", new float[]{0.0F, -4.562F}, new float[]{-0.772F, 17.81F, -3.526F}, new float[]{6.578F, 19.657F, 0.78F});
      put(2, "frenni", new float[]{0.0F, -6.281F}, new float[]{-0.772F, 17.81F, -5.245F}, new float[]{2.586F, 16.961F, -2.653F});
      put(2, "goldie", new float[]{0.0F, -6.0F}, new float[]{-0.772F, 17.81F, -4.963F}, new float[]{4.547F, 17.579F, -2.465F});
      put(2, "lucia", new float[]{0.0F, -3.938F}, new float[]{-0.772F, 17.81F, -2.901F}, new float[]{7.137F, 17.441F, 0.759F});
      put(2, "malo", new float[]{0.0F, -4.562F}, new float[]{-0.772F, 17.81F, -3.526F}, new float[]{5.092F, 17.488F, 0.656F});
      put(2, "marie", new float[]{0.0F, -4.75F}, new float[]{-0.772F, 17.81F, -3.713F}, new float[]{1.859F, 20.689F, -0.839F});
      put(2, "miko", new float[]{0.0F, -4.219F}, new float[]{-0.772F, 17.81F, -3.182F}, new float[]{2.872F, 21.035F, 1.126F});
      put(2, "nile", new float[]{0.0F, -8.125F}, new float[]{-0.772F, 17.81F, -7.088F}, new float[]{2.328F, 18.118F, -4.598F});
      put(2, "poppi", new float[]{0.0F, -5.812F}, new float[]{-0.772F, 17.81F, -4.776F}, new float[]{1.023F, 17.128F, -0.389F});
      put(2, "renamon", new float[]{0.0F, -4.188F}, new float[]{-0.772F, 17.81F, -3.151F}, new float[]{5.27F, 19.701F, -1.489F});
      put(2, "roxy", new float[]{0.0F, -4.562F}, new float[]{-0.772F, 17.81F, -3.526F}, new float[]{5.961F, 19.172F, 0.89F});
      put(2, "rubie", new float[]{0.0F, -3.781F}, new float[]{-0.772F, 17.81F, -2.745F}, new float[]{0.922F, 20.253F, 1.858F});
      put(2, "sammy", new float[]{0.0F, -5.875F}, new float[]{-0.772F, 17.81F, -4.838F}, new float[]{6.286F, 13.731F, -2.808F});
      put(3, "bonfie", new float[]{0.0F, 19.398F}, new float[]{0.0F, 17.352F, 23.995F}, new float[]{0.023F, 10.99F, 16.59F});
      put(3, "bonfie_overhaul", new float[]{0.0F, 16.966F}, new float[]{0.0F, 17.352F, 21.564F}, new float[]{0.021F, 10.217F, 14.215F});
      put(3, "chiku", new float[]{0.0F, 19.185F}, new float[]{0.0F, 17.352F, 23.783F}, new float[]{0.004F, 10.457F, 16.435F});
      put(3, "elora", new float[]{0.0F, 22.175F}, new float[]{0.0F, 17.352F, 26.773F}, new float[]{0.115F, 8.058F, 19.064F});
      put(3, "fexa", new float[]{0.0F, 22.175F}, new float[]{0.0F, 17.352F, 26.773F}, new float[]{0.14F, 7.983F, 19.466F});
      put(3, "frenni", new float[]{0.0F, 19.223F}, new float[]{0.0F, 17.352F, 23.82F}, new float[]{0.0F, 12.303F, 17.319F});
      put(3, "goldie", new float[]{0.0F, 19.744F}, new float[]{0.0F, 17.352F, 24.341F}, new float[]{-0.387F, 11.385F, 18.096F});
      put(3, "lucia", new float[]{0.0F, 20.448F}, new float[]{0.0F, 17.352F, 25.046F}, new float[]{0.004F, 9.884F, 17.382F});
      put(3, "malo", new float[]{0.0F, 20.105F}, new float[]{0.0F, 17.352F, 24.703F}, new float[]{0.011F, 10.212F, 15.671F});
      put(3, "marie", new float[]{0.0F, 19.595F}, new float[]{0.0F, 17.352F, 24.192F}, new float[]{0.0F, 11.785F, 18.02F});
      put(3, "miko", new float[]{0.0F, 20.107F}, new float[]{0.0F, 17.352F, 24.705F}, new float[]{0.0F, 7.985F, 18.316F});
      put(3, "nile", new float[]{0.0F, 21.659F}, new float[]{0.0F, 17.352F, 26.256F}, new float[]{0.0F, 10.715F, 19.756F});
      put(3, "poppi", new float[]{0.0F, 17.708F}, new float[]{0.0F, 17.352F, 22.306F}, new float[]{-0.154F, 9.271F, 14.87F});
      put(3, "renamon", new float[]{0.0F, 19.747F}, new float[]{0.0F, 17.352F, 24.345F}, new float[]{0.0F, 10.713F, 17.876F});
      put(3, "roxy", new float[]{0.0F, 20.321F}, new float[]{0.0F, 17.352F, 24.919F}, new float[]{0.004F, 10.266F, 17.755F});
      put(3, "rubie", new float[]{0.0F, 19.851F}, new float[]{0.0F, 17.352F, 24.449F}, new float[]{0.0F, 8.722F, 18.893F});
      put(3, "sammy", new float[]{0.0F, 17.673F}, new float[]{0.0F, 17.352F, 22.271F}, new float[]{0.006F, 10.495F, 16.46F});
      SPOTS.put("1:bonfie", new byte[]{0, 1});
      SPOTS.put("1:bonfie_overhaul", new byte[]{0, 1});
      SPOTS.put("1:chiku", new byte[]{0, 1});
      SPOTS.put("1:elora", new byte[]{0, 1});
      SPOTS.put("1:fexa", new byte[]{0, 1});
      SPOTS.put("1:frenni", new byte[]{0, 1});
      SPOTS.put("1:goldie", new byte[]{0, 1});
      SPOTS.put("1:lucia", new byte[]{0, 1});
      SPOTS.put("1:malo", new byte[]{0, 1});
      SPOTS.put("1:marie", new byte[]{0, 1});
      SPOTS.put("1:miko", new byte[]{0, 1});
      SPOTS.put("1:nile", new byte[]{0, 1});
      SPOTS.put("1:poppi", new byte[]{0, 1});
      SPOTS.put("1:renamon", new byte[]{0, 1});
      SPOTS.put("1:roxy", new byte[]{0, 1});
      SPOTS.put("1:rubie", new byte[]{0, 1});
      SPOTS.put("1:sammy", new byte[]{0, 1});
      SPOTS.put("3:bonfie", new byte[]{0, 1});
      SPOTS.put("3:bonfie_overhaul", new byte[]{0, 1});
      SPOTS.put("3:chiku", new byte[]{0, 1});
      SPOTS.put("3:elora", new byte[]{0, 1});
      SPOTS.put("3:fexa", new byte[]{0, 1});
      SPOTS.put("3:frenni", new byte[]{0, 1});
      SPOTS.put("3:goldie", new byte[]{0, 1});
      SPOTS.put("3:lucia", new byte[]{0, 1});
      SPOTS.put("3:malo", new byte[]{0, 1});
      SPOTS.put("3:marie", new byte[]{0, 1});
      SPOTS.put("3:miko", new byte[]{0, 1});
      SPOTS.put("3:nile", new byte[]{0, 1});
      SPOTS.put("3:poppi", new byte[]{0, 1});
      SPOTS.put("3:renamon", new byte[]{0, 1});
      SPOTS.put("3:roxy", new byte[]{0, 1});
      SPOTS.put("3:rubie", new byte[]{0, 1});
      SPOTS.put("3:sammy", new byte[]{0, 1});
      EARS.add("3:bonfie");
      EARS.add("3:bonfie_overhaul");
      put(1, "ari", new float[]{15.828F, 3.0F}, new float[]{9.771F, 16.296F, 1.964F}, new float[]{2.834F, 19.792F, -2.167F});
      put(1, "siera", new float[]{15.519F, 3.0F}, new float[]{9.462F, 16.278F, 1.964F}, new float[]{1.631F, 19.075F, 0.579F});
      put(2, "ari", new float[]{0.0F, -10.688F}, new float[]{-0.772F, 17.81F, -5.651F}, new float[]{1.643F, 18.496F, -2.898F});
      put(2, "siera", new float[]{0.0F, -7.822F}, new float[]{-0.772F, 17.815F, -2.588F}, new float[]{4.111F, 20.821F, 1.508F});
      put(3, "ari", new float[]{0.0F, 21.216F}, new float[]{0.0F, 18.363F, 25.814F}, new float[]{0.0F, 13.141F, 19.274F});
      put(3, "siera", new float[]{0.0F, 18.269F}, new float[]{0.0F, 18.338F, 22.867F}, new float[]{0.0F, 11.348F, 18.718F});
      SPOTS.put("1:ari", new byte[]{0});
      SPOTS.put("1:siera", new byte[]{0});
      SPOTS.put("3:ari", new byte[]{0, 1});
      SPOTS.put("3:siera", new byte[]{0, 1});
   }

   public static byte[] spots(int n, String string) {
        byte[] byArray = SPOTS.get((((int)n) + ":" + (string)));
        return byArray != null ? byArray : new byte[]{};
    }

   tZ() {
   }

   public static tY of(int n, String string) {
        tY tY2 = GIRLS.get((((int)n) + ":" + (string)));
        return tY2 != null ? tY2 : GIRLS.get((((int)n) + ":bonfie"));
    }

   static void put(int n, String string, float[] fArray, float[] fArray2, float[] fArray3) {
        GIRLS.put((String)((Object)(((int)n) + ":" + (string))), new tY(fArray, fArray2, fArray3));
    }

   public static boolean ears(int n, String string) {
        return EARS.contains((((int)n) + ":" + (string)));
    }
}
