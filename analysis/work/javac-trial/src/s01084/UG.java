package net.badlion.a;

public enum UG {
   MAIN_HAND,
   OFF_HAND;

   public static UG fromMinecraftEnum(Enum<?> var0) {
      return var0.ordinal() == 0 ? MAIN_HAND : OFF_HAND;
   }
}
