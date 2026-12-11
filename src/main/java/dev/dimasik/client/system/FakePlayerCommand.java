package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class FakePlayerCommand extends CommandBase {
   private static final int TEXT_12 = 29999984;
   private final RouteWalker routeWalker;
   private final BlockPosResolver blockPosResolver;
   private final EventListener<GenericEvent> eventListener;
   private final EventListener<PlayerPositionEvent> eventListener2;
   private static final String TP = "tp";
   private static final String STOP = "stop";
   private static final String RW = "rw";
   private static final String NAME = "name";
   private static final String X = "x";
   private static final String Z = "z";
   private static final String NAME2 = "name";
   private static final String X2 = "x";
   private static final String Y = "y";
   private static final String Z2 = "z";
   private static final int TEXT_2 = -29999984;
   private static final int TEXT_3 = 29999984;
   private static final double amount = -2.9999984E7;
   private static final double amount2 = 2.9999984E7;
   private static final String X3 = "x";
   private static final String Y2 = "y";
   private static final String Z3 = "z";
   private static final String NAME3 = "name";
   private static final String X4 = "x";
   private static final String Z4 = "z";
   private static final String NAME4 = "name";

   private int clearFakePlayers() {
      this.routeWalker.toggle();
      return 1;
   }

   private int removeFakePlayer(String var1) {
      Player var2 = null;

      for (Player var4 : Minecraft.getInstance().level.players()) {
         if (var4.getGameProfile().name().equalsIgnoreCase(var1)) {
            var2 = var4;
         }
      }

      if (var2 != null) {
         for (int var5 = 0; var5 < 10; var5++) {
            PacketQueue.sendPacket2(
               new Pos(
                  Minecraft.getInstance().player.getX(),
                  Minecraft.getInstance().player.getY(),
                  Minecraft.getInstance().player.getZ(),
                  Minecraft.getInstance().player.onGround(),
                  Minecraft.getInstance().player.horizontalCollision
               )
            );
         }

         Vec3 var6 = var2.position();

         for (int var7 = 0; var7 < 10; var7++) {
            PacketQueue.sendPacket2(
               new Pos(var6.x, var6.y, var6.z, Minecraft.getInstance().player.onGround(), Minecraft.getInstance().player.horizontalCollision)
            );
            Minecraft.getInstance().player.setPos(var6.x, var6.y, var6.z);
         }
      }

      return 1;
   }

   private IntegerArgumentType getCountArgument() {
      return IntegerArgumentType.integer(TEXT_2, TEXT_3);
   }

   private int spawnByName(String var1) {
      return this.spawnFakePlayer(this.blockPosResolver.resolveCenter(var1));
   }

   private int spawnAt(double var1, double var3, double var5) {
      return this.spawnFakePlayer(Optional.of(new Vec3(var1, var3, var5)));
   }

   private int spawnFakePlayer(Optional<Vec3> var1) {
      if (var1.isEmpty()) {
         return 0;
      }

      Vec3 var2 = (Vec3)var1.get();
      if (!this.blockPosResolver.isValidPosition(var2)) {
         return 0;
      }

      this.routeWalker.stop();
      this.blockPosResolver.setPosition(var2);
      return 1;
   }

   public FakePlayerCommand() {
      super(TP);
      Minecraft var1 = Minecraft.getInstance();
      this.routeWalker = new RouteWalker(var1);
      this.blockPosResolver = new BlockPosResolver(var1);
      this.eventListener = var1x -> this.routeWalker.update13();
      this.eventListener2 = var1x -> this.routeWalker.reset();
   }

   private int executeRoute(int var1, int var2) {
      this.routeWalker.startWalking(var1, var2);
      return 1;
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(this.literal(STOP).executes(var1x -> this.clearFakePlayers())))
               .then(
                  ((LiteralArgumentBuilder)this.literal(RW)
                        .then(
                           this.requiredArgument(NAME, StringArgumentType.word())
                              .suggests((var1x, var2) -> this.blockPosResolver.suggest(var2))
                              .executes(var1x -> this.spawnByName(StringArgumentType.getString(var1x, NAME4)))
                        ))
                     .then(
                        this.requiredArgument(X, this.getCountArgument())
                           .then(
                              this.requiredArgument(Z, this.getCountArgument())
                                 .executes(var1x -> this.executeRoute(IntegerArgumentType.getInteger(var1x, X4), IntegerArgumentType.getInteger(var1x, Z4)))
                           )
                     )
               ))
            .then(
               this.requiredArgument(NAME2, StringArgumentType.word())
                  .suggests((var1x, var2) -> this.blockPosResolver.suggest(var2))
                  .executes(var1x -> this.removeFakePlayer(StringArgumentType.getString(var1x, NAME3)))
            ))
         .then(
            this.requiredArgument(X2, this.getArgument())
               .then(
                  this.requiredArgument(Y, DoubleArgumentType.doubleArg())
                     .then(
                        this.requiredArgument(Z2, this.getArgument())
                           .executes(
                              var1x -> this.spawnAt(
                                 DoubleArgumentType.getDouble(var1x, X3),
                                 DoubleArgumentType.getDouble(var1x, Y2),
                                 DoubleArgumentType.getDouble(var1x, Z3)
                              )
                           )
                     )
               )
         );
   }

   private DoubleArgumentType getArgument() {
      return DoubleArgumentType.doubleArg(amount, amount2);
   }
}
