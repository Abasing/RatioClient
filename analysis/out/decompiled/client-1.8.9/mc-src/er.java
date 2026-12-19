import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class er extends MessageToByteEncoder<ByteBuf> {
   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      int ☃ = ☃.readableBytes();
      int ☃x = em.a(☃);
      if (☃x > 3) {
         throw new IllegalArgumentException("unable to fit " + ☃ + " into " + 3);
      } else {
         em ☃xx = new em(☃);
         ☃xx.ensureWritable(☃x + ☃);
         ☃xx.b(☃);
         ☃xx.writeBytes(☃, ☃.readerIndex(), ☃);
      }
   }
}
