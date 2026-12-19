package net.hypixel.data.type;
import mc.*;


import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.aBN;

@aBN
public enum LobbyType implements ServerType {
   MAIN("Main Lobby"),
   TOURNAMENT("Tournament Hall");

   private static final Collection<LobbyType> VALUES = Arrays.asList(values());
   private final String name;

   public static Collection<LobbyType> getValues() {
      return VALUES;
   }

   private LobbyType(String var3) {
      this.name = var3;
   }

   @Override
   public String getName() {
      return this.name;
   }
}
