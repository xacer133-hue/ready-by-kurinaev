package dev.dimasik.client.system;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.codec.LengthFieldPrepender;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.concurrent.ScheduledFuture;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

public class IrcConnection implements AutoCloseable {
   private static volatile IrcConnection ircConnection;
   private final ManagerBundle managerBundle = new ManagerBundle();
   private final ConnectionHolder connectionHolder = new ConnectionHolder();
   private final EventLoopGroup eventLoopGroup = new NioEventLoopGroup(1, new DefaultThreadFactory("dimasik-irc", true));
   private final String text;
   private final int count;
   private volatile Channel channel;
   private volatile boolean enabled;
   private volatile boolean enabled2;
   private volatile boolean enabled3;
   private volatile String text2 = "";
   private boolean enabled4;
   private int count2;
   private ScheduledFuture<?> scheduledFuture2;

   public IrcConnection(String var1, int var2, String var3, String var4) {
      this(var1, var2, var3, var4, true);
   }

   public String getText2() {
      return this.text2;
   }

   public boolean isConnected() {
      return !this.enabled2 && !this.enabled3 && this.enabled && this.channel != null && this.channel.isActive();
   }

   private void scheduleReconnect() {
      if (!this.enabled2 && !this.enabled3 && !this.enabled4 && (this.channel == null || !this.channel.isActive())) {
         if (this.scheduledFuture2 != null) {
            this.scheduledFuture2.cancel(false);
         }

         this.scheduledFuture2 = null;
         this.enabled4 = true;
         this.enabled = false;
         ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(this.eventLoopGroup)).channel(NioSocketChannel.class))
                  .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000))
               .handler(
                  new ChannelInitializer<NioSocketChannel>() {
                     protected void initChannel(final NioSocketChannel var1) {
                        if (!IrcConnection.this.enabled2 && !IrcConnection.this.enabled3) {
                           IrcConnection.this.channel = var1;
                           IrcConnection.this.connectionHolder.setChannel(var1);
                           final ChannelPipeline var2 = var1.pipeline();
                           IrcConnection.this.connectionHolder.setChannelPipeline(var2);
                           var2.addLast("pause", new ChannelDuplexHandler() {
                              public void channelRead(ChannelHandlerContext var1, Object var2x) throws Exception {
                                 if (!IrcConnection.this.enabled3 && !IrcConnection.this.enabled2) {
                                    super.channelRead(var1, var2x);
                                 } else {
                                    ReferenceCountUtil.release(var2x);
                                 }
                              }

                              public void write(ChannelHandlerContext var1, Object var2x, ChannelPromise var3) throws Exception {
                                 if (!IrcConnection.this.enabled3 && !IrcConnection.this.enabled2) {
                                    super.write(var1, var2x, var3);
                                 } else {
                                    ReferenceCountUtil.release(var2x);
                                    var3.tryFailure(new ClosedChannelException());
                                 }
                              }
                           });
                           var2.addLast(new ChannelHandler[]{new LengthFieldBasedFrameDecoder(1048576, 0, 4, 0, 4)});
                           var2.addLast(new ChannelHandler[]{new LengthFieldPrepender(4)});
                           var2.addLast("inbound", new IrcFrameValidator());
                           var2.addLast(
                              "connection",
                              new ChannelInboundHandlerAdapter() {
                                 public ScheduledFuture<?> scheduledFuture;

                                 public void channelActive(ChannelHandlerContext var1x) throws Exception {
                                    if (!IrcConnection.this.enabled2 && !IrcConnection.this.enabled3) {
                                       this.scheduledFuture = var1x.executor().schedule(() -> {
                                          if (!IrcConnection.this.enabled) {
                                             IrcConnection.this.text2 = "IRC authorization timed out";
                                             var1x.close();
                                          }
                                       }, 15L, TimeUnit.SECONDS);
                                       super.channelActive(var1x);
                                    } else {
                                       var1x.close();
                                    }
                                 }

                                 public void channelInactive(ChannelHandlerContext var1x) throws Exception {
                                    if (this.scheduledFuture != null) {
                                       this.scheduledFuture.cancel(false);
                                    }

                                    if (IrcConnection.this.channel == var1) {
                                       IrcConnection.this.enabled = false;
                                       IrcConnection.this.enabled4 = false;
                                       IrcConnection.this.scheduleReconnect2();
                                    }

                                    super.channelInactive(var1x);
                                 }

                                 public void channelRead(ChannelHandlerContext var1x, Object var2x) throws Exception {
                                    if (!IrcConnection.this.enabled3 && !IrcConnection.this.enabled2) {
                                       super.channelRead(var1x, var2x);
                                       if (var2x instanceof EncryptionPacket
                                          && var2.get("encrypt") != null
                                          && var2.get("decrypt") != null
                                          && var1.isActive()
                                          && !IrcConnection.this.enabled3
                                          && !IrcConnection.this.enabled2) {
                                          IrcConnection.this.enabled = true;
                                          IrcConnection.this.text2 = "";
                                          IrcConnection.this.count2 = 0;
                                          if (this.scheduledFuture != null) {
                                             this.scheduledFuture.cancel(false);
                                          }
                                       }
                                    } else {
                                       ReferenceCountUtil.release(var2x);
                                    }
                                 }
                              }
                           );
                           var2.addLast("main", new MainPacketHandler());
                           var2.addLast("custom", new CustomPacketHandler());
                           var2.addLast("outbound", new OutboundWriteHandler());
                           var2.addLast("errors", new ChannelInboundHandlerAdapter() {
                              public void exceptionCaught(ChannelHandlerContext var1, Throwable var2x) {
                                 IrcConnection.this.text2 = var2x.getClass().getSimpleName() + ": " + var2x.getMessage();
                                 var1.close();
                              }
                           });
                        } else {
                           var1.close();
                        }
                     }
                  }
               ))
            .connect(this.text, this.count)
            .addListener(var1 -> {
               this.enabled4 = false;
               if (!var1.isSuccess()) {
                  this.text2 = String.valueOf(var1.cause());
                  this.scheduleReconnect2();
               }
            });
      }
   }

   public void setEnabled(boolean var1) {
      if (!this.enabled2 && this.enabled3 != var1) {
         this.enabled3 = var1;
         if (!var1) {
            this.startConnect();
         } else {
            this.enabled = false;

            try {
               this.eventLoopGroup.next().execute(() -> {
                  if (this.enabled3) {
                     if (this.scheduledFuture2 != null) {
                        this.scheduledFuture2.cancel(false);
                     }

                     this.scheduledFuture2 = null;
                     if (this.channel != null) {
                        this.channel.close();
                     }
                  }
               });
            } catch (RejectedExecutionException var3) {
               if (!this.enabled2) {
                  throw var3;
               }
            }
         }
      }
   }

   public boolean getEnabled3() {
      return this.enabled3;
   }

   public ManagerBundle getManagerBundle() {
      return this.managerBundle;
   }

   public static IrcConnection getIrcConnection() {
      return ircConnection;
   }

   public void startConnect() {
      if (!this.enabled2 && !this.enabled3) {
         try {
            this.eventLoopGroup.next().execute(this::scheduleReconnect);
         } catch (RejectedExecutionException var2) {
            if (!this.enabled2) {
               throw var2;
            }
         }
      }
   }

   public ConnectionHolder getConnectionHolder() {
      return this.connectionHolder;
   }

   public Channel getChannel() {
      return this.enabled3 ? null : this.channel;
   }

   private void scheduleReconnect2() {
      if (!this.enabled2 && !this.enabled3 && (this.scheduledFuture2 == null || this.scheduledFuture2.isDone())) {
         long var1 = Math.min(30L, 1L << Math.min(this.count2++, 5));
         this.scheduledFuture2 = this.eventLoopGroup.next().schedule(this::scheduleReconnect, var1, TimeUnit.SECONDS);
      }
   }

   @Override
   public void close() {
      this.enabled2 = true;
      this.enabled = false;
      if (this.channel != null) {
         this.channel.close();
      }

      this.eventLoopGroup.shutdownGracefully(0L, 2L, TimeUnit.SECONDS);
   }

   public IrcConnection(String var1, int var2, String var3, String var4, boolean var5) {
      this.text = var1;
      this.count = var2;
      this.connectionHolder.setText(var3);
      this.connectionHolder.setText2(var4);
      IrcConnection var6 = ircConnection;
      if (var6 != null) {
         var6.close();
      }

      ircConnection = this;
      if (var5) {
         this.startConnect();
      }
   }
}
