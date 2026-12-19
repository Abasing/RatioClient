/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInboundHandlerAdapter
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetSocketAddress;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lj
extends ChannelInboundHandlerAdapter {
    private static final Logger a = LogManager.getLogger();
    private ll b;

    public lj(ll ll2) {
        this.b = ll2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        ByteBuf byteBuf = (ByteBuf)object;
        byteBuf.markReaderIndex();
        boolean cfr_renamed_0 = true;
        try {
            if (byteBuf.readUnsignedByte() != 254) {
                return;
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress)channelHandlerContext.channel().remoteAddress();
            MinecraftServer cfr_renamed_2 = this.b.d();
            int cfr_renamed_4 = byteBuf.readableBytes();
            switch (cfr_renamed_4) {
                case 0: {
                    a.debug("Ping: (<1.3.x) from {}:{}", new Object[]{inetSocketAddress.getAddress(), inetSocketAddress.getPort()});
                    String string = String.format("%s\u00a7%d\u00a7%d", cfr_renamed_2.am(), cfr_renamed_2.I(), cfr_renamed_2.J());
                    this.a(channelHandlerContext, this.a(string));
                    break;
                }
                case 1: {
                    if (byteBuf.readUnsignedByte() != 1) {
                        return;
                    }
                    a.debug("Ping: (1.4-1.5.x) from {}:{}", new Object[]{inetSocketAddress.getAddress(), inetSocketAddress.getPort()});
                    String cfr_renamed_5 = String.format("\u00a71\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", 127, cfr_renamed_2.H(), cfr_renamed_2.am(), cfr_renamed_2.I(), cfr_renamed_2.J());
                    this.a(channelHandlerContext, this.a(cfr_renamed_5));
                    break;
                }
                default: {
                    boolean cfr_renamed_6 = byteBuf.readUnsignedByte() == 1;
                    cfr_renamed_6 &= byteBuf.readUnsignedByte() == 250;
                    cfr_renamed_6 &= "MC|PingHost".equals(new String(byteBuf.readBytes(byteBuf.readShort() * 2).array(), Charsets.UTF_16BE));
                    int cfr_renamed_7 = byteBuf.readUnsignedShort();
                    cfr_renamed_6 &= byteBuf.readUnsignedByte() >= 73;
                    cfr_renamed_6 &= 3 + byteBuf.readBytes(byteBuf.readShort() * 2).array().length + 4 == cfr_renamed_7;
                    cfr_renamed_6 &= byteBuf.readInt() <= 65535;
                    if (!(cfr_renamed_6 &= byteBuf.readableBytes() == 0)) {
                        return;
                    }
                    a.debug("Ping: (1.6) from {}:{}", new Object[]{inetSocketAddress.getAddress(), inetSocketAddress.getPort()});
                    String cfr_renamed_8 = String.format("\u00a71\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d", 127, cfr_renamed_2.H(), cfr_renamed_2.am(), cfr_renamed_2.I(), cfr_renamed_2.J());
                    cfr_renamed_1 = this.a(cfr_renamed_8);
                    try {
                        this.a(channelHandlerContext, cfr_renamed_1);
                        break;
                    }
                    finally {
                        cfr_renamed_1.release();
                    }
                }
            }
            byteBuf.release();
            cfr_renamed_0 = false;
        }
        catch (RuntimeException runtimeException) {
        }
        finally {
            if (cfr_renamed_0) {
                byteBuf.resetReaderIndex();
                channelHandlerContext.channel().pipeline().remove("legacy_query");
                channelHandlerContext.fireChannelRead(object);
            }
        }
    }

    private void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        channelHandlerContext.pipeline().firstContext().writeAndFlush((Object)byteBuf).addListener((GenericFutureListener)ChannelFutureListener.CLOSE);
    }

    private ByteBuf a(String string) {
        ByteBuf byteBuf = Unpooled.buffer();
        byteBuf.writeByte(255);
        char[] cfr_renamed_0 = string.toCharArray();
        byteBuf.writeShort(cfr_renamed_0.length);
        for (char c2 : cfr_renamed_0) {
            byteBuf.writeChar((int)c2);
        }
        return byteBuf;
    }
}

