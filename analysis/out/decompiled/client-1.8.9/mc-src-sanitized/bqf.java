public class bqf extends bqh {
   public bqf(pr var1, pr var2) {
      super("player_combat");
      this.a("player", snowman.e_());
      if (snowman != null) {
         this.a("primary_opponent", snowman.e_());
      }

      if (snowman != null) {
         this.a("Combat between " + snowman.e_() + " and " + snowman.e_());
      } else {
         this.a("Combat between " + snowman.e_() + " and others");
      }
   }
}
