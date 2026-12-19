public class bqf extends bqh {
   public bqf(pr var1, pr var2) {
      super("player_combat");
      this.a("player", ☃.e_());
      if (☃ != null) {
         this.a("primary_opponent", ☃.e_());
      }

      if (☃ != null) {
         this.a("Combat between " + ☃.e_() + " and " + ☃.e_());
      } else {
         this.a("Combat between " + ☃.e_() + " and others");
      }
   }
}
