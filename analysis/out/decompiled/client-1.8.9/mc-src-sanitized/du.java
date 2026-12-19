import com.google.common.collect.Lists;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class du extends eb {
   private static final Logger b = LogManager.getLogger();
   private List<eb> c = Lists.newArrayList();
   private byte d = 0;

   @Override
   void a(DataOutput var1) throws IOException {
      if (!this.c.isEmpty()) {
         this.d = this.c.get(0).a();
      } else {
         this.d = 0;
      }

      snowman.writeByte(this.d);
      snowman.writeInt(this.c.size());

      for (int snowman = 0; snowman < this.c.size(); snowman++) {
         this.c.get(snowman).a(snowman);
      }
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(296L);
      if (snowman > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.d = snowman.readByte();
         int snowman = snowman.readInt();
         if (this.d == 0 && snowman > 0) {
            throw new RuntimeException("Missing type on ListTag");
         } else {
            snowman.a(32L * snowman);
            this.c = Lists.newArrayListWithCapacity(snowman);

            for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
               eb snowmanxx = eb.a(this.d);
               snowmanxx.a(snowman, snowman + 1, snowman);
               this.c.add(snowmanxx);
            }
         }
      }
   }

   @Override
   public byte a() {
      return 9;
   }

   @Override
   public String toString() {
      StringBuilder snowman = new StringBuilder("[");

      for (int snowmanx = 0; snowmanx < this.c.size(); snowmanx++) {
         if (snowmanx != 0) {
            snowman.append(',');
         }

         snowman.append(snowmanx).append(':').append(this.c.get(snowmanx));
      }

      return snowman.append(']').toString();
   }

   public void a(eb var1) {
      if (snowman.a() == 0) {
         b.warn("Invalid TagEnd added to ListTag");
      } else {
         if (this.d == 0) {
            this.d = snowman.a();
         } else if (this.d != snowman.a()) {
            b.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.c.add(snowman);
      }
   }

   public void a(int var1, eb var2) {
      if (snowman.a() == 0) {
         b.warn("Invalid TagEnd added to ListTag");
      } else if (snowman >= 0 && snowman < this.c.size()) {
         if (this.d == 0) {
            this.d = snowman.a();
         } else if (this.d != snowman.a()) {
            b.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.c.set(snowman, snowman);
      } else {
         b.warn("index out of bounds to set tag in tag list");
      }
   }

   public eb a(int var1) {
      return this.c.remove(snowman);
   }

   @Override
   public boolean c_() {
      return this.c.isEmpty();
   }

   public dn b(int var1) {
      if (snowman >= 0 && snowman < this.c.size()) {
         eb snowman = this.c.get(snowman);
         return snowman.a() == 10 ? (dn)snowman : new dn();
      } else {
         return new dn();
      }
   }

   public int[] c(int var1) {
      if (snowman >= 0 && snowman < this.c.size()) {
         eb snowman = this.c.get(snowman);
         return snowman.a() == 11 ? ((ds)snowman).c() : new int[0];
      } else {
         return new int[0];
      }
   }

   public double d(int var1) {
      if (snowman >= 0 && snowman < this.c.size()) {
         eb snowman = this.c.get(snowman);
         return snowman.a() == 6 ? ((dp)snowman).g() : 0.0;
      } else {
         return 0.0;
      }
   }

   public float e(int var1) {
      if (snowman >= 0 && snowman < this.c.size()) {
         eb snowman = this.c.get(snowman);
         return snowman.a() == 5 ? ((dr)snowman).h() : 0.0F;
      } else {
         return 0.0F;
      }
   }

   public String f(int var1) {
      if (snowman >= 0 && snowman < this.c.size()) {
         eb snowman = this.c.get(snowman);
         return snowman.a() == 8 ? snowman.a_() : snowman.toString();
      } else {
         return "";
      }
   }

   public eb g(int var1) {
      return (eb)(snowman >= 0 && snowman < this.c.size() ? this.c.get(snowman) : new dq());
   }

   public int c() {
      return this.c.size();
   }

   @Override
   public eb b() {
      du snowman = new du();
      snowman.d = this.d;

      for (eb snowmanx : this.c) {
         eb snowmanxx = snowmanx.b();
         snowman.c.add(snowmanxx);
      }

      return snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(snowman)) {
         du snowman = (du)snowman;
         if (this.d == snowman.d) {
            return this.c.equals(snowman.c);
         }
      }

      return false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.c.hashCode();
   }

   public int f() {
      return this.d;
   }
}
