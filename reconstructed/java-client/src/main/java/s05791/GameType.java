package net.hypixel.data.type;
import mc.*;


import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.aBN;

@aBN
public enum GameType implements ServerType {
   QUAKECRAFT("Quakecraft", "Quake", 2),
   WALLS("Walls", "Walls", 3),
   PAINTBALL("Paintball", "Paintball", 4),
   SURVIVAL_GAMES("Blitz Survival Games", "HungerGames", 5),
   TNTGAMES("The TNT Games", "TNTGames", 6),
   VAMPIREZ("VampireZ", "VampireZ", 7),
   WALLS3("Mega Walls", "Walls3", 13),
   ARCADE("Arcade", "Arcade", 14),
   ARENA("Arena Brawl", "Arena", 17),
   MCGO("Cops and Crims", "MCGO", 21),
   UHC("UHC Champions", "UHC", 20),
   BATTLEGROUND("Warlords", "Battleground", 23),
   SUPER_SMASH("Smash Heroes", "SuperSmash", 24),
   GINGERBREAD("Turbo Kart Racers", "GingerBread", 25),
   HOUSING("Housing", "Housing", 26),
   SKYWARS("SkyWars", "SkyWars", 51),
   TRUE_COMBAT("Crazy Walls", "TrueCombat", 52),
   SPEED_UHC("Speed UHC", "SpeedUHC", 54),
   SKYCLASH("SkyClash", "SkyClash", 55),
   LEGACY("Classic Games", "Legacy", 56),
   PROTOTYPE("Prototype", "Prototype", 57),
   BEDWARS("Bed Wars", "Bedwars", 58),
   MURDER_MYSTERY("Murder Mystery", "MurderMystery", 59),
   BUILD_BATTLE("Build Battle", "BuildBattle", 60),
   DUELS("Duels", "Duels", 61),
   SKYBLOCK("SkyBlock", "SkyBlock", 63),
   PIT("Pit", "Pit", 64),
   REPLAY("Replay", "Replay", 65),
   SMP("SMP", "SMP", 67),
   WOOL_GAMES("Wool Wars", "WoolGames", 68);

   private static final Collection<GameType> VALUES = Arrays.asList(values());
   private static final Map<Integer, GameType> BY_ID = VALUES.stream().collect(Collectors.toMap(GameType::getId, Function.identity()));
   private static final Map<String, GameType> BY_DATABASE_NAME = VALUES.stream().collect(Collectors.toMap(GameType::getDatabaseName, Function.identity()));
   private final String name;
   private final String databaseName;
   private final int id;

   public static Collection<GameType> getValues() {
      return VALUES;
   }

   public static Optional<GameType> getById(int var0) {
      return Optional.ofNullable(BY_ID.get(var0));
   }

   public static Optional<GameType> getByDatabaseName(String var0) {
      return Optional.ofNullable(BY_DATABASE_NAME.get(var0));
   }

   private GameType(String var3, String var4, int var5) {
      this.name = var3;
      this.databaseName = var4;
      this.id = var5;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public int getId() {
      return this.id;
   }

   public String getDatabaseName() {
      return this.databaseName;
   }
}
