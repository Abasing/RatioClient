package net.badlion.a;

public enum aLr {
   BLOCK("block"),
   TILE("tile"),
   MATERIAL("material"),
   STATE("state");

   final String key;

   private aLr(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }
}
