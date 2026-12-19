import com.mojang.authlib.GameProfile;

public abstract class bet extends wn {
   private bdc a;

   public bet(adm var1, GameProfile var2) {
      super(snowman, snowman);
   }

   @Override
   public boolean v() {
      bdc snowman = ave.A().u().a(this.cd().getId());
      return snowman != null && snowman.b() == adp.a.e;
   }

   public boolean a() {
      return this.b() != null;
   }

   protected bdc b() {
      if (this.a == null) {
         this.a = ave.A().u().a(this.aK());
      }

      return this.a;
   }

   public boolean g() {
      bdc snowman = this.b();
      return snowman != null && snowman.e();
   }

   public jy i() {
      bdc snowman = this.b();
      return snowman == null ? bmz.a(this.aK()) : snowman.g();
   }

   public jy k() {
      bdc snowman = this.b();
      return snowman == null ? null : snowman.h();
   }

   public static bma a(jy var0, String var1) {
      bmj snowman = ave.A().P();
      bmk snowmanx = snowman.b(snowman);
      if (snowmanx == null) {
         snowmanx = new bma(null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", nx.a(snowman)), bmz.a(b(snowman)), new bfs());
         snowman.a(snowman, snowmanx);
      }

      return (bma)snowmanx;
   }

   public static jy c(String var0) {
      return new jy("skins/" + nx.a(snowman));
   }

   public String l() {
      bdc snowman = this.b();
      return snowman == null ? bmz.b(this.aK()) : snowman.f();
   }

   public float o() {
      float snowman = 1.0F;
      if (this.bA.b) {
         snowman *= 1.1F;
      }

      qc snowmanx = this.a(vy.d);
      snowman = (float)(snowman * ((snowmanx.e() / this.bA.b() + 1.0) / 2.0));
      if (this.bA.b() == 0.0F || Float.isNaN(snowman) || Float.isInfinite(snowman)) {
         snowman = 1.0F;
      }

      if (this.bS() && this.bQ().b() == zy.f) {
         int snowmanxx = this.bT();
         float snowmanxxx = snowmanxx / 20.0F;
         if (snowmanxxx > 1.0F) {
            snowmanxxx = 1.0F;
         } else {
            snowmanxxx *= snowmanxxx;
         }

         snowman *= 1.0F - snowmanxxx * 0.15F;
      }

      return snowman;
   }
}
