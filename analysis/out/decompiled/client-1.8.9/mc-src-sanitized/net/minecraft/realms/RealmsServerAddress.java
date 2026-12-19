package net.minecraft.realms;

public class RealmsServerAddress {
   private final String host;
   private final int port;

   protected RealmsServerAddress(String var1, int var2) {
      this.host = snowman;
      this.port = snowman;
   }

   public String getHost() {
      return this.host;
   }

   public int getPort() {
      return this.port;
   }

   public static RealmsServerAddress parseString(String var0) {
      bdd snowman = bdd.a(snowman);
      return new RealmsServerAddress(snowman.a(), snowman.b());
   }
}
