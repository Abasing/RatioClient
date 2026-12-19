import com.mojang.authlib.GameProfile;

public abstract class bet extends wn {
   private bdc a;

   public bet(adm var1, GameProfile var2) {
      super(☃, ☃);
   }

   @Override
   public boolean v() {
      bdc ☃ = ave.A().u().a(this.cd().getId());
      return ☃ != null && ☃.b() == adp.a.e;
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
      bdc ☃ = this.b();
      return ☃ != null && ☃.e();
   }

   public jy i() {
      bdc ☃ = this.b();
      return ☃ == null ? bmz.a(this.aK()) : ☃.g();
   }

   public jy k() {
      bdc ☃ = this.b();
      return ☃ == null ? null : ☃.h();
   }

   public static bma a(jy var0, String var1) {
      bmj ☃ = ave.A().P();
      bmk ☃x = ☃.b(☃);
      if (☃x == null) {
         ☃x = new bma(null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", nx.a(☃)), bmz.a(b(☃)), new bfs());
         ☃.a(☃, ☃x);
      }

      return (bma)☃x;
   }

   public static jy c(String var0) {
      return new jy("skins/" + nx.a(☃));
   }

   public String l() {
      bdc ☃ = this.b();
      return ☃ == null ? bmz.b(this.aK()) : ☃.f();
   }

   public float o() {
      float ☃ = 1.0F;
      if (this.bA.b) {
         ☃ *= 1.1F;
      }

      qc ☃x = this.a(vy.d);
      ☃ = (float)(☃ * ((☃x.e() / this.bA.b() + 1.0) / 2.0));
      if (this.bA.b() == 0.0F || Float.isNaN(☃) || Float.isInfinite(☃)) {
         ☃ = 1.0F;
      }

      if (this.bS() && this.bQ().b() == zy.f) {
         int ☃xx = this.bT();
         float ☃xxx = ☃xx / 20.0F;
         if (☃xxx > 1.0F) {
            ☃xxx = 1.0F;
         } else {
            ☃xxx *= ☃xxx;
         }

         ☃ *= 1.0F - ☃xxx * 0.15F;
      }

      return ☃;
   }
}
