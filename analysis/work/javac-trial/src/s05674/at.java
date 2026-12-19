package net.badlion.clientcommon.util;

public enum at {
   FLOOR("floor"),
   WALL("wall"),
   CEILING("ceiling");

   private final String name;

   private at(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public String getName() {
      return this.name;
   }
}
