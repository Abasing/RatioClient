import net.minecraft.server.MinecraftServer;

public class ex extends es {
   private final String b;
   private final String c;
   private String d = "";

   public ex(String var1, String var2) {
      this.b = ☃;
      this.c = ☃;
   }

   public String g() {
      return this.b;
   }

   public String h() {
      return this.c;
   }

   public void b(String var1) {
      this.d = ☃;
   }

   @Override
   public String e() {
      MinecraftServer ☃ = MinecraftServer.N();
      if (☃ != null && ☃.O() && nx.b(this.d)) {
         auo ☃x = ☃.a(0).Z();
         auk ☃xx = ☃x.b(this.c);
         if (☃x.b(this.b, ☃xx)) {
            aum ☃xxx = ☃x.c(this.b, ☃xx);
            this.b(String.format("%d", ☃xxx.c()));
         } else {
            this.d = "";
         }
      }

      return this.d;
   }

   public ex i() {
      ex ☃ = new ex(this.b, this.c);
      ☃.b(this.d);
      ☃.a(this.b().m());

      for (eu ☃x : this.a()) {
         ☃.a(☃x.f());
      }

      return ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof ex)) {
         return false;
      } else {
         ex ☃ = (ex)☃;
         return this.b.equals(☃.b) && this.c.equals(☃.c) && super.equals(☃);
      }
   }

   @Override
   public String toString() {
      return "ScoreComponent{name='" + this.b + '\'' + "objective='" + this.c + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
