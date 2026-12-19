public abstract class ka extends cn {
   @Override
   public zx b(ck var1, zx var2) {
      adm snowman = snowman.i();
      cz snowmanx = agg.a(snowman);
      cq snowmanxx = agg.b(snowman.f());
      wv snowmanxxx = this.a(snowman, snowmanx);
      snowmanxxx.c(snowmanxx.g(), snowmanxx.h() + 0.1F, snowmanxx.i(), this.b(), this.a());
      snowman.d((pk)snowmanxxx);
      snowman.a(1);
      return snowman;
   }

   @Override
   protected void a(ck var1) {
      snowman.i().b(1002, snowman.d(), 0);
   }

   protected abstract wv a(adm var1, cz var2);

   protected float a() {
      return 6.0F;
   }

   protected float b() {
      return 1.1F;
   }
}
