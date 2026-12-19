import net.minecraft.server.MinecraftServer;

public class ex extends es {
   private final String b;
   private final String c;
   private String d = "";

   public ex(String var1, String var2) {
      this.b = snowman;
      this.c = snowman;
   }

   public String g() {
      return this.b;
   }

   public String h() {
      return this.c;
   }

   public void b(String var1) {
      this.d = snowman;
   }

   @Override
   public String e() {
      MinecraftServer snowman = MinecraftServer.N();
      if (snowman != null && snowman.O() && nx.b(this.d)) {
         auo snowmanx = snowman.a(0).Z();
         auk snowmanxx = snowmanx.b(this.c);
         if (snowmanx.b(this.b, snowmanxx)) {
            aum snowmanxxx = snowmanx.c(this.b, snowmanxx);
            this.b(String.format("%d", snowmanxxx.c()));
         } else {
            this.d = "";
         }
      }

      return this.d;
   }

   public ex i() {
      ex snowman = new ex(this.b, this.c);
      snowman.b(this.d);
      snowman.a(this.b().m());

      for (eu snowmanx : this.a()) {
         snowman.a(snowmanx.f());
      }

      return snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof ex)) {
         return false;
      } else {
         ex snowman = (ex)snowman;
         return this.b.equals(snowman.b) && this.c.equals(snowman.c) && super.equals(snowman);
      }
   }

   @Override
   public String toString() {
      return "ScoreComponent{name='" + this.b + '\'' + "objective='" + this.c + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
