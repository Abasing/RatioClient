import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class axl extends axu {
   protected axu a;
   private axl.a f;
   private final avh g;
   private final bns h;
   private awe i;
   private awe r;

   public axl(axu var1, avh var2, bns var3) {
      this.a = snowman;
      this.g = snowman;
      this.h = snowman;
   }

   @Override
   public void b() {
      this.n.add(this.i = new awe(100, this.l / 2 - 155, this.m - 38, avh.a.E, this.g.c(avh.a.E)));
      this.n.add(this.r = new awe(6, this.l / 2 - 155 + 160, this.m - 38, bnq.a("gui.done")));
      this.f = new axl.a(this.j);
      this.f.d(7, 8);
   }

   @Override
   public void k() {
      super.k();
      this.f.p();
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         switch (snowman.k) {
            case 5:
               break;
            case 6:
               this.j.a(this.a);
               break;
            case 100:
               if (snowman instanceof awe) {
                  this.g.a(((awe)snowman).c(), 1);
                  snowman.j = this.g.c(avh.a.E);
                  avr snowman = new avr(this.j);
                  int snowmanx = snowman.a();
                  int snowmanxx = snowman.b();
                  this.a(this.j, snowmanx, snowmanxx);
               }
               break;
            default:
               this.f.a(snowman);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.f.a(snowman, snowman, snowman);
      this.a(this.q, bnq.a("options.language"), this.l / 2, 16, 16777215);
      this.a(this.q, "(" + bnq.a("options.languageWarning") + ")", this.l / 2, this.m - 56, 8421504);
      super.a(snowman, snowman, snowman);
   }

   class a extends awi {
      private final List<String> v = Lists.newArrayList();
      private final Map<String, bnr> w = Maps.newHashMap();

      public a(ave var2) {
         super(snowman, axl.this.l, axl.this.m, 32, axl.this.m - 65 + 4, 18);

         for (bnr snowman : axl.this.h.d()) {
            this.w.put(snowman.a(), snowman);
            this.v.add(snowman.a());
         }
      }

      @Override
      protected int b() {
         return this.v.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         bnr snowman = this.w.get(this.v.get(snowman));
         axl.this.h.a(snowman);
         axl.this.g.aN = snowman.a();
         this.a.e();
         axl.this.q.a(axl.this.h.a() || axl.this.g.aO);
         axl.this.q.b(axl.this.h.b());
         axl.this.r.j = bnq.a("gui.done");
         axl.this.i.j = axl.this.g.c(avh.a.E);
         axl.this.g.b();
      }

      @Override
      protected boolean a(int var1) {
         return this.v.get(snowman).equals(axl.this.h.c().a());
      }

      @Override
      protected int k() {
         return this.b() * 18;
      }

      @Override
      protected void a() {
         axl.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         axl.this.q.b(true);
         axl.this.a(axl.this.q, this.w.get(this.v.get(snowman)).toString(), this.b / 2, snowman + 1, 16777215);
         axl.this.q.b(axl.this.h.c().b());
      }
   }
}
