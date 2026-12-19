import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;

public class hr implements ff<fj> {
   private String a = "";
   private String b = "";
   private String c = "";
   private String d = "";
   private String e;
   private int f;
   private Collection<String> g;
   private int h;
   private int i;

   public hr() {
      this.e = auq.a.a.e;
      this.f = -1;
      this.g = Lists.newArrayList();
   }

   public hr(aul var1, int var2) {
      this.e = auq.a.a.e;
      this.f = -1;
      this.g = Lists.newArrayList();
      this.a = snowman.b();
      this.h = snowman;
      if (snowman == 0 || snowman == 2) {
         this.b = snowman.c();
         this.c = snowman.e();
         this.d = snowman.f();
         this.i = snowman.k();
         this.e = snowman.i().e;
         this.f = snowman.l().b();
      }

      if (snowman == 0) {
         this.g.addAll(snowman.d());
      }
   }

   public hr(aul var1, Collection<String> var2, int var3) {
      this.e = auq.a.a.e;
      this.f = -1;
      this.g = Lists.newArrayList();
      if (snowman != 3 && snowman != 4) {
         throw new IllegalArgumentException("Method must be join or leave for player constructor");
      } else if (snowman != null && !snowman.isEmpty()) {
         this.h = snowman;
         this.a = snowman.b();
         this.g.addAll(snowman);
      } else {
         throw new IllegalArgumentException("Players cannot be null/empty");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(16);
      this.h = snowman.readByte();
      if (this.h == 0 || this.h == 2) {
         this.b = snowman.c(32);
         this.c = snowman.c(16);
         this.d = snowman.c(16);
         this.i = snowman.readByte();
         this.e = snowman.c(32);
         this.f = snowman.readByte();
      }

      if (this.h == 0 || this.h == 3 || this.h == 4) {
         int snowman = snowman.e();

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            this.g.add(snowman.c(40));
         }
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte(this.h);
      if (this.h == 0 || this.h == 2) {
         snowman.a(this.b);
         snowman.a(this.c);
         snowman.a(this.d);
         snowman.writeByte(this.i);
         snowman.a(this.e);
         snowman.writeByte(this.f);
      }

      if (this.h == 0 || this.h == 3 || this.h == 4) {
         snowman.b(this.g.size());

         for (String snowman : this.g) {
            snowman.a(snowman);
         }
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }

   public String d() {
      return this.d;
   }

   public Collection<String> e() {
      return this.g;
   }

   public int f() {
      return this.h;
   }

   public int g() {
      return this.i;
   }

   public int h() {
      return this.f;
   }

   public String i() {
      return this.e;
   }
}
