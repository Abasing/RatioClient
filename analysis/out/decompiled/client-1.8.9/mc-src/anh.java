import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class anh {
   private static final byte[] a = new byte[4096];
   private final File b;
   private RandomAccessFile c;
   private final int[] d = new int[1024];
   private final int[] e = new int[1024];
   private List<Boolean> f;
   private int g;
   private long h;

   public anh(File var1) {
      this.b = ☃;
      this.g = 0;

      try {
         if (☃.exists()) {
            this.h = ☃.lastModified();
         }

         this.c = new RandomAccessFile(☃, "rw");
         if (this.c.length() < 4096L) {
            for (int ☃ = 0; ☃ < 1024; ☃++) {
               this.c.writeInt(0);
            }

            for (int ☃ = 0; ☃ < 1024; ☃++) {
               this.c.writeInt(0);
            }

            this.g += 8192;
         }

         if ((this.c.length() & 4095L) != 0L) {
            for (int ☃ = 0; ☃ < (this.c.length() & 4095L); ☃++) {
               this.c.write(0);
            }
         }

         int ☃ = (int)this.c.length() / 4096;
         this.f = Lists.newArrayListWithCapacity(☃);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            this.f.add(true);
         }

         this.f.set(0, false);
         this.f.set(1, false);
         this.c.seek(0L);

         for (int ☃x = 0; ☃x < 1024; ☃x++) {
            int ☃xx = this.c.readInt();
            this.d[☃x] = ☃xx;
            if (☃xx != 0 && (☃xx >> 8) + (☃xx & 0xFF) <= this.f.size()) {
               for (int ☃xxx = 0; ☃xxx < (☃xx & 0xFF); ☃xxx++) {
                  this.f.set((☃xx >> 8) + ☃xxx, false);
               }
            }
         }

         for (int ☃xx = 0; ☃xx < 1024; ☃xx++) {
            int ☃xxx = this.c.readInt();
            this.e[☃xx] = ☃xxx;
         }
      } catch (IOException var6) {
         var6.printStackTrace();
      }
   }

   public synchronized DataInputStream a(int var1, int var2) {
      if (this.d(☃, ☃)) {
         return null;
      } else {
         try {
            int ☃ = this.e(☃, ☃);
            if (☃ == 0) {
               return null;
            } else {
               int ☃x = ☃ >> 8;
               int ☃xx = ☃ & 0xFF;
               if (☃x + ☃xx > this.f.size()) {
                  return null;
               } else {
                  this.c.seek(☃x * 4096);
                  int ☃xxx = this.c.readInt();
                  if (☃xxx > 4096 * ☃xx) {
                     return null;
                  } else if (☃xxx <= 0) {
                     return null;
                  } else {
                     byte ☃xxxx = this.c.readByte();
                     if (☃xxxx == 1) {
                        byte[] ☃xxxxx = new byte[☃xxx - 1];
                        this.c.read(☃xxxxx);
                        return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(☃xxxxx))));
                     } else if (☃xxxx == 2) {
                        byte[] ☃xxxxx = new byte[☃xxx - 1];
                        this.c.read(☃xxxxx);
                        return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(☃xxxxx))));
                     } else {
                        return null;
                     }
                  }
               }
            }
         } catch (IOException var9) {
            return null;
         }
      }
   }

   public DataOutputStream b(int var1, int var2) {
      return this.d(☃, ☃) ? null : new DataOutputStream(new DeflaterOutputStream(new anh.a(☃, ☃)));
   }

   protected synchronized void a(int var1, int var2, byte[] var3, int var4) {
      try {
         int ☃ = this.e(☃, ☃);
         int ☃x = ☃ >> 8;
         int ☃xx = ☃ & 0xFF;
         int ☃xxx = (☃ + 5) / 4096 + 1;
         if (☃xxx >= 256) {
            return;
         }

         if (☃x != 0 && ☃xx == ☃xxx) {
            this.a(☃x, ☃, ☃);
         } else {
            for (int ☃xxxx = 0; ☃xxxx < ☃xx; ☃xxxx++) {
               this.f.set(☃x + ☃xxxx, true);
            }

            int ☃xxxx = this.f.indexOf(true);
            int ☃xxxxx = 0;
            if (☃xxxx != -1) {
               for (int ☃xxxxxx = ☃xxxx; ☃xxxxxx < this.f.size(); ☃xxxxxx++) {
                  if (☃xxxxx != 0) {
                     if (this.f.get(☃xxxxxx)) {
                        ☃xxxxx++;
                     } else {
                        ☃xxxxx = 0;
                     }
                  } else if (this.f.get(☃xxxxxx)) {
                     ☃xxxx = ☃xxxxxx;
                     ☃xxxxx = 1;
                  }

                  if (☃xxxxx >= ☃xxx) {
                     break;
                  }
               }
            }

            if (☃xxxxx >= ☃xxx) {
               ☃x = ☃xxxx;
               this.a(☃, ☃, ☃xxxx << 8 | ☃xxx);

               for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxx; ☃xxxxxx++) {
                  this.f.set(☃x + ☃xxxxxx, false);
               }

               this.a(☃x, ☃, ☃);
            } else {
               this.c.seek(this.c.length());
               ☃x = this.f.size();

               for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxx; ☃xxxxxx++) {
                  this.c.write(a);
                  this.f.add(false);
               }

               this.g += 4096 * ☃xxx;
               this.a(☃x, ☃, ☃);
               this.a(☃, ☃, ☃x << 8 | ☃xxx);
            }
         }

         this.b(☃, ☃, (int)(MinecraftServer.az() / 1000L));
      } catch (IOException var12) {
         var12.printStackTrace();
      }
   }

   private void a(int var1, byte[] var2, int var3) throws IOException {
      this.c.seek(☃ * 4096);
      this.c.writeInt(☃ + 1);
      this.c.writeByte(2);
      this.c.write(☃, 0, ☃);
   }

   private boolean d(int var1, int var2) {
      return ☃ < 0 || ☃ >= 32 || ☃ < 0 || ☃ >= 32;
   }

   private int e(int var1, int var2) {
      return this.d[☃ + ☃ * 32];
   }

   public boolean c(int var1, int var2) {
      return this.e(☃, ☃) != 0;
   }

   private void a(int var1, int var2, int var3) throws IOException {
      this.d[☃ + ☃ * 32] = ☃;
      this.c.seek((☃ + ☃ * 32) * 4);
      this.c.writeInt(☃);
   }

   private void b(int var1, int var2, int var3) throws IOException {
      this.e[☃ + ☃ * 32] = ☃;
      this.c.seek(4096 + (☃ + ☃ * 32) * 4);
      this.c.writeInt(☃);
   }

   public void c() throws IOException {
      if (this.c != null) {
         this.c.close();
      }
   }

   class a extends ByteArrayOutputStream {
      private int b;
      private int c;

      public a(int var2, int var3) {
         super(8096);
         this.b = ☃;
         this.c = ☃;
      }

      @Override
      public void close() {
         anh.this.a(this.b, this.c, this.buf, this.count);
      }
   }
}
