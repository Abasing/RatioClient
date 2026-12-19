package net.hypixel.data.type;
import mc.*;


import java.util.Optional;

public interface ServerType {
   String name();

   String getName();

   static Optional<ServerType> valueOf(String var0) {
      try {
         return Optional.of(GameType.valueOf(var0));
      } catch (IllegalArgumentException var3) {
         try {
            return Optional.of(LobbyType.valueOf(var0));
         } catch (IllegalArgumentException var2) {
            return Optional.empty();
         }
      }
   }
}
