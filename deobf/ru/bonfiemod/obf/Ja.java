package ru.bonfiemod.obf;

public enum Ja {
   JADE_BEETLE("jade_beetle", 0.66F, 0.28F, 6.0, 0.16, 3766380, 14073208),
   AMETHYST_JAY("amethyst_jay", 0.55F, 0.62F, 10.0, 0.26, 7430290, 13153497),
   BROWN_BEAR("brown_bear", 1.7F, 1.75F, 40.0, 0.2, 7227442, 12821113),
   LAGOON_SHRIMP("lagoon_shrimp", 0.4F, 0.3F, 4.0, 0.2, 13933231, 8636878),
   LAGOON_DUCK("lagoon_duck", 0.68F, 0.7F, 10.0, 0.23, 4357496, 14998464),
   AZURE_SWALLOW("azure_swallow", 0.45F, 0.42F, 6.0, 0.28, 2645894, 11855079),
   AMBER_BEETLE("amber_beetle", 0.62F, 0.28F, 4.0, 0.18, 9659181, 15847291),
   VIRTUAL_BUTTERFLY("virtual_butterfly", 0.35F, 0.26F, 3.0, 0.16, 10650324, 15260393),
   GARDEN_SNAIL("garden_snail", 0.48F, 0.5F, 6.0, 0.09, 12044198, 14001019),
   VIRTUAL_WOODPECKER("virtual_woodpecker", 0.45F, 0.6F, 8.0, 0.25, 3492954, 13326945),
   ROSE_RABBIT("rose_rabbit", 0.52F, 0.65F, 8.0, 0.3, 15115450, 16770782),
   SHIMMER_SALMON("shimmer_salmon", 0.65F, 0.42F, 8.0, 0.24, 7122606, 14396617),
   PEARL_CRAB("pearl_crab", 1.05F, 0.43F, 10.0, 0.2, 14241828, 16758118),
   PEARL_FINCH("pearl_finch", 0.38F, 0.43F, 6.0, 0.24, 14076857, 6790557);
   public final int secondary;
   public final float height;
   public final String id;
   public final double speed;
   public final int primary;
   // $VF: synthetic field
   private static final Ja[] $VALUES = $values();
   public final double health;
   public final float width;

   public boolean aquatic() {
      return this == LAGOON_SHRIMP || this == SHIMMER_SALMON;
   }

   public boolean pettable() {
      return !this.bird() && this != LAGOON_DUCK;
   }

   public boolean flying() {
      return this.bird() || this == VIRTUAL_BUTTERFLY;
   }

   public boolean bird() {
      return this.ordinal() <= AMETHYST_JAY.ordinal() || this == VIRTUAL_WOODPECKER;
   }

   private Ja(String var3, float var4, float var5, double var6, double var8, int var10, int var11) {
      this.id = var3;
      this.width = var4;
      this.height = var5;
      this.health = var6;
      this.speed = var8;
      this.primary = var10;
      this.secondary = var11;
   }
}
