import com.google.common.collect.Lists;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;

public class axy extends axu {
   private final axu a;
   private final avh f;
   private final List<String> g = Lists.newArrayList();
   private final List<String> h = Lists.newArrayList();
   private String i;
   private String[] r;
   private axy.a s;
   private avs t;

   public axy(axu var1, avh var2) {
      this.a = snowman;
      this.f = snowman;
   }

   @Override
   public void b() {
      this.i = bnq.a("options.snooper.title");
      String snowman = bnq.a("options.snooper.desc");
      List<String> snowmanx = Lists.newArrayList();

      for (String snowmanxx : this.q.c(snowman, this.l - 30)) {
         snowmanx.add(snowmanxx);
      }

      this.r = snowmanx.toArray(new String[snowmanx.size()]);
      this.g.clear();
      this.h.clear();
      this.n.add(this.t = new avs(1, this.l / 2 - 152, this.m - 30, 150, 20, this.f.c(avh.a.u)));
      this.n.add(new avs(2, this.l / 2 + 2, this.m - 30, 150, 20, bnq.a("gui.done")));
      boolean snowmanxx = this.j.G() != null && this.j.G().av() != null;

      for (Entry<String, String> snowmanxxx : new TreeMap<>(this.j.I().c()).entrySet()) {
         this.g.add((snowmanxx ? "C " : "") + snowmanxxx.getKey());
         this.h.add(this.q.a(snowmanxxx.getValue(), this.l - 220));
      }

      if (snowmanxx) {
         for (Entry<String, String> snowmanxxx : new TreeMap<>(this.j.G().av().c()).entrySet()) {
            this.g.add("S " + snowmanxxx.getKey());
            this.h.add(this.q.a(snowmanxxx.getValue(), this.l - 220));
         }
      }

      this.s = new axy.a();
   }

   @Override
   public void k() {
      super.k();
      this.s.p();
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 2) {
            this.f.b();
            this.f.b();
            this.j.a(this.a);
         }

         if (snowman.k == 1) {
            this.f.a(avh.a.u, 1);
            this.t.j = this.f.c(avh.a.u);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.s.a(snowman, snowman, snowman);
      this.a(this.q, this.i, this.l / 2, 8, 16777215);
      int snowman = 22;

      for (String snowmanx : this.r) {
         this.a(this.q, snowmanx, this.l / 2, snowman, 8421504);
         snowman += this.q.a;
      }

      super.a(snowman, snowman, snowman);
   }

   class a extends awi {
      public a() {
         super(axy.this.j, axy.this.l, axy.this.m, 80, axy.this.m - 40, axy.this.q.a + 1);
      }

      @Override
      protected int b() {
         return axy.this.g.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         axy.this.q.a(axy.this.g.get(snowman), 10, snowman, 16777215);
         axy.this.q.a(axy.this.h.get(snowman), 230, snowman, 16777215);
      }

      @Override
      protected int d() {
         return this.b - 10;
      }
   }
}
