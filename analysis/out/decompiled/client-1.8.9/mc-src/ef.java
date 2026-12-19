import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class ef {
   private final Cipher a;
   private byte[] b = new byte[0];
   private byte[] c = new byte[0];

   protected ef(Cipher var1) {
      this.a = ☃;
   }

   private byte[] a(ByteBuf var1) {
      int ☃ = ☃.readableBytes();
      if (this.b.length < ☃) {
         this.b = new byte[☃];
      }

      ☃.readBytes(this.b, 0, ☃);
      return this.b;
   }

   protected ByteBuf a(ChannelHandlerContext var1, ByteBuf var2) throws ShortBufferException {
      int ☃ = ☃.readableBytes();
      byte[] ☃x = this.a(☃);
      ByteBuf ☃xx = ☃.alloc().heapBuffer(this.a.getOutputSize(☃));
      ☃xx.writerIndex(this.a.update(☃x, 0, ☃, ☃xx.array(), ☃xx.arrayOffset()));
      return ☃xx;
   }

   protected void a(ByteBuf var1, ByteBuf var2) throws ShortBufferException {
      int ☃ = ☃.readableBytes();
      byte[] ☃x = this.a(☃);
      int ☃xx = this.a.getOutputSize(☃);
      if (this.c.length < ☃xx) {
         this.c = new byte[☃xx];
      }

      ☃.writeBytes(this.c, 0, this.a.update(☃x, 0, ☃, this.c));
   }
}
