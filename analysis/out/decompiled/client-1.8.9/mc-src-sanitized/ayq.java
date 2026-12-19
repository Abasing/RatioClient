import io.netty.buffer.Unpooled;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class ayq extends axu {
   private static final Logger a = LogManager.getLogger();
   private avw f;
   private avw g;
   private final adc h;
   private avs i;
   private avs r;
   private avs s;
   private boolean t;

   public ayq(adc var1) {
      this.h = snowman;
   }

   @Override
   public void e() {
      this.f.a();
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.n.clear();
      this.n.add(this.i = new avs(0, this.l / 2 - 4 - 150, this.m / 4 + 120 + 12, 150, 20, bnq.a("gui.done")));
      this.n.add(this.r = new avs(1, this.l / 2 + 4, this.m / 4 + 120 + 12, 150, 20, bnq.a("gui.cancel")));
      this.n.add(this.s = new avs(4, this.l / 2 + 150 - 20, 150, 20, 20, "O"));
      this.f = new avw(2, this.q, this.l / 2 - 150, 50, 300, 20);
      this.f.f(32767);
      this.f.b(true);
      this.f.a(this.h.l());
      this.g = new avw(3, this.q, this.l / 2 - 150, 150, 276, 20);
      this.g.f(32767);
      this.g.c(false);
      this.g.a("-");
      this.t = this.h.m();
      this.a();
      this.i.l = this.f.b().trim().length() > 0;
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 1) {
            this.h.a(this.t);
            this.j.a(null);
         } else if (snowman.k == 0) {
            em snowman = new em(Unpooled.buffer());
            snowman.writeByte(this.h.i());
            this.h.a(snowman);
            snowman.a(this.f.b());
            snowman.writeBoolean(this.h.m());
            this.j.u().a(new im("MC|AdvCdm", snowman));
            if (!this.h.m()) {
               this.h.b(null);
            }

            this.j.a(null);
         } else if (snowman.k == 4) {
            this.h.a(!this.h.m());
            this.a();
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      this.f.a(snowman, snowman);
      this.g.a(snowman, snowman);
      this.i.l = this.f.b().trim().length() > 0;
      if (snowman == 28 || snowman == 156) {
         this.a(this.i);
      } else if (snowman == 1) {
         this.a(this.r);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      this.f.a(snowman, snowman, snowman);
      this.g.a(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("advMode.setCommand"), this.l / 2, 20, 16777215);
      this.c(this.q, bnq.a("advMode.command"), this.l / 2 - 150, 37, 10526880);
      this.f.g();
      int snowman = 75;
      int snowmanx = 0;
      this.c(this.q, bnq.a("advMode.nearestPlayer"), this.l / 2 - 150, snowman + snowmanx++ * this.q.a, 10526880);
      this.c(this.q, bnq.a("advMode.randomPlayer"), this.l / 2 - 150, snowman + snowmanx++ * this.q.a, 10526880);
      this.c(this.q, bnq.a("advMode.allPlayers"), this.l / 2 - 150, snowman + snowmanx++ * this.q.a, 10526880);
      this.c(this.q, bnq.a("advMode.allEntities"), this.l / 2 - 150, snowman + snowmanx++ * this.q.a, 10526880);
      this.c(this.q, "", this.l / 2 - 150, snowman + snowmanx++ * this.q.a, 10526880);
      if (this.g.b().length() > 0) {
         snowman += snowmanx * this.q.a + 16;
         this.c(this.q, bnq.a("advMode.previousOutput"), this.l / 2 - 150, snowman, 10526880);
         this.g.g();
      }

      super.a(snowman, snowman, snowman);
   }

   private void a() {
      if (this.h.m()) {
         this.s.j = "O";
         if (this.h.k() != null) {
            this.g.a(this.h.k().c());
         }
      } else {
         this.s.j = "X";
         this.g.a("-");
      }
   }
}
