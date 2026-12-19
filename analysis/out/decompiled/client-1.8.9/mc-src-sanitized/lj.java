import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.net.InetSocketAddress;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lj extends ChannelInboundHandlerAdapter {
   private static final Logger a = LogManager.getLogger();
   private ll b;

   public lj(ll var1) {
      this.b = snowman;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      ByteBuf snowman = (ByteBuf)snowman;
      snowman.markReaderIndex();
      boolean snowmanx = true;

      try {
         try {
            if (snowman.readUnsignedByte() != 254) {
               return;
            }

            InetSocketAddress snowmanxx = (InetSocketAddress)snowman.channel().remoteAddress();
            MinecraftServer snowmanxxx = this.b.d();
            int snowmanxxxx = snowman.readableBytes();
            switch (snowmanxxxx) {
               case 0:
                  a.debug("Ping: (<1.3.x) from {}:{}", new Object[]{snowmanxx.getAddress(), snowmanxx.getPort()});
                  String snowmanxxxxx = String.format("%s§%d§%d", snowmanxxx.am(), snowmanxxx.I(), snowmanxxx.J());
                  this.a(snowman, this.a(snowmanxxxxx));
                  break;
               case 1:
                  if (snowman.readUnsignedByte() != 1) {
                     return;
                  }

                  a.debug("Ping: (1.4-1.5.x) from {}:{}", new Object[]{snowmanxx.getAddress(), snowmanxx.getPort()});
                  String snowmanxxxxxx = String.format("§1\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", 127, snowmanxxx.H(), snowmanxxx.am(), snowmanxxx.I(), snowmanxxx.J());
                  this.a(snowman, this.a(snowmanxxxxxx));
                  break;
               default:
                  boolean snowmanxxxxxx = snowman.readUnsignedByte() == 1;
                  snowmanxxxxxx &= snowman.readUnsignedByte() == 250;
                  snowmanxxxxxx &= "MC|PingHost".equals(new String(snowman.readBytes(snowman.readShort() * 2).array(), Charsets.UTF_16BE));
                  int snowmanxxxxxxx = snowman.readUnsignedShort();
                  snowmanxxxxxx &= snowman.readUnsignedByte() >= 73;
                  snowmanxxxxxx &= 3 + snowman.readBytes(snowman.readShort() * 2).array().length + 4 == snowmanxxxxxxx;
                  snowmanxxxxxx &= snowman.readInt() <= 65535;
                  snowmanxxxxxx &= snowman.readableBytes() == 0;
                  if (!snowmanxxxxxx) {
                     return;
                  }

                  a.debug("Ping: (1.6) from {}:{}", new Object[]{snowmanxx.getAddress(), snowmanxx.getPort()});
                  String snowmanxxxxxxxx = String.format("§1\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", 127, snowmanxxx.H(), snowmanxxx.am(), snowmanxxx.I(), snowmanxxx.J());
                  ByteBuf snowmanxxxxxxxxx = this.a(snowmanxxxxxxxx);

                  try {
                     this.a(snowman, snowmanxxxxxxxxx);
                  } finally {
                     snowmanxxxxxxxxx.release();
                  }
            }

            snowman.release();
            snowmanx = false;
         } catch (RuntimeException var21) {
         }
      } finally {
         if (snowmanx) {
            snowman.resetReaderIndex();
            snowman.channel().pipeline().remove("legacy_query");
            snowman.fireChannelRead(snowman);
         }
      }
   }

   private void a(ChannelHandlerContext var1, ByteBuf var2) {
      snowman.pipeline().firstContext().writeAndFlush(snowman).addListener(ChannelFutureListener.CLOSE);
   }

   private ByteBuf a(String var1) {
      ByteBuf snowman = Unpooled.buffer();
      snowman.writeByte(255);
      char[] snowmanx = snowman.toCharArray();
      snowman.writeShort(snowmanx.length);

      for (char snowmanxx : snowmanx) {
         snowman.writeChar(snowmanxx);
      }

      return snowman;
   }
}
