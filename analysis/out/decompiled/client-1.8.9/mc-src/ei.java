import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;

public class ei extends ByteToMessageDecoder {
   private final Inflater a;
   private int b;

   public ei(int var1) {
      this.b = ☃;
      this.a = new Inflater();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (☃.readableBytes() != 0) {
         em ☃ = new em(☃);
         int ☃x = ☃.e();
         if (☃x == 0) {
            ☃.add(☃.readBytes(☃.readableBytes()));
         } else {
            if (☃x < this.b) {
               throw new DecoderException("Badly compressed packet - size of " + ☃x + " is below server threshold of " + this.b);
            }

            if (☃x > 2097152) {
               throw new DecoderException("Badly compressed packet - size of " + ☃x + " is larger than protocol maximum of " + 2097152);
            }

            byte[] ☃xx = new byte[☃.readableBytes()];
            ☃.readBytes(☃xx);
            this.a.setInput(☃xx);
            byte[] ☃xxx = new byte[☃x];
            this.a.inflate(☃xxx);
            ☃.add(Unpooled.wrappedBuffer(☃xxx));
            this.a.reset();
         }
      }
   }

   public void a(int var1) {
      this.b = ☃;
   }
}
