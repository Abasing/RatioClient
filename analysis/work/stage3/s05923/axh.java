package mc;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.R;
import net.badlion.a.db;

public class axh extends axu {
   private String a;
   private eu f;
   private List<String> g;
   private final axu h;
   private int i;
   public final AtomicInteger reconnectCounter = new AtomicInteger();
   public boolean cancelled = false;
   public avs reconnectButton;

   public axh(axu var1, String var2, eu var3) {
      this.h = var1;
      this.a = bnq.a(var2, new Object[0]);
      this.f = var3;
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
      this.n.clear();
      this.g = this.q.c(this.f.d(), this.l - 50);
      this.i = this.g.size() * this.q.a;
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 2 + this.i / 2 + this.q.a * 5, bnq.a("gui.toMenu", new Object[0])));
      if (awz.lastServer != null) {
         boolean var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect();
         if (var1) {
            this.reconnectCounter.set(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAutoReconnectSeconds().intValue());
         }

         this.n.add(this.reconnectButton = new avs(1, this.l / 2 - 100, this.m / 2 + this.i / 2 + this.q.a * 2, this.getButtonText()));
         if (var1) {
            R.startAutoReconnectTask(this);
         }
      }
   }

   public void reconnect() {
      this.j.a(new awz(this.h, this.j, awz.lastServer));
   }

   public String getButtonText() {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect()) {
         return this.a.contains("disconnect") ? LC.b("Reconnect ({0}...)", this.reconnectCounter.get()) : LC.b("Retry ({0}...)", this.reconnectCounter.get());
      } else {
         return this.a.contains("disconnect") ? LC.b("Reconnect") : LC.b("Retry");
      }
   }

   @Override
   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(this.h);
      } else if (var1.k == 1 && awz.lastServer != null) {
         this.j.a(new awz(this.h, this.j, awz.lastServer));
      }

      this.cancelled = true;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      if (this.j.D() != null && this.j.D().b != null && this.j.D().b.contains("badlion.net")) {
         this.a(this.q, "Never forget <3", this.l / 2, this.m / 2 - this.i / 2 - this.q.a * 2, 11184810);
      } else {
         this.a(this.q, this.a, this.l / 2, this.m / 2 - this.i / 2 - this.q.a * 2, 11184810);
      }

      int var4 = this.m / 2 - this.i / 2;
      if (this.g != null) {
         for (String var6 : this.g) {
            this.a(this.q, var6, this.l / 2, var4, 16777215);
            var4 += this.q.a;
         }
      }

      super.a(var1, var2, var3);
   }
}
