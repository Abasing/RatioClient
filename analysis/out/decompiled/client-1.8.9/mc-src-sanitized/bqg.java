public class bqg extends bqh {
   public bqg(pr var1, pr var2) {
      super("player_death");
      if (snowman != null) {
         this.a("player", snowman.e_());
      }

      if (snowman != null) {
         this.a("killer", snowman.e_());
      }
   }
}
