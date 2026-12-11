package dev.dimasik.client.system;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class WaypointCommand extends CommandBase implements MinecraftAccess {
   private static final String WAY = "way";
   private static final String WAYPOINT = "waypoint";
   private static final String WP = "wp";
   private static final String ADD = "add";
   private static final String NAME = "name";
   private static final String X = "x";
   private static final String Y = "y";
   private static final String Z = "z";
   private static final String REMOVE = "remove";
   private static final String NAME2 = "name";
   private static final String DELETE = "delete";
   private static final String NAME3 = "name";
   private static final String LIST = "list";
   private static final String CLEAR = "clear";
   private static final String CLEARALL = "clearall";
   private static final String LIST_TOCHEK_PUST = "Список точек пуст";
   private static final String TOCHKI = "Точки:";
   private static final String NAME4 = "name";
   private static final String NAME5 = "name";
   private static final String NAME6 = "name";
   private static final String X2 = "x";
   private static final String Y2 = "y";
   private static final String Z2 = "z";
   private static final String NAME7 = "name";

   private int listWaypoints() {
      ChatUtil.sendChatMessage(WaypointManager.getManager().clearWaypoints() + "");
      return 1;
   }

   private int toggleWaypoint(String var1) {
      ChatUtil.sendChatMessage(WaypointManager.getManager().removeWaypoint(var1) ? var1 + "" : var1 + "");
      return 1;
   }

   private int listWaypoints2() {
      if (mc.player == null) {
         return 0;
      }

      if (WaypointManager.getManager().getWaypoints().isEmpty()) {
         ChatUtil.sendChatMessage(LIST_TOCHEK_PUST);
         return 1;
      }

      ChatUtil.sendChatMessage(TOCHKI);

      for (NamedBlockPos var2 : WaypointManager.getManager().getWaypoints()) {
         BlockPos var3 = var2.pos();
         long var4 = Math.round(mc.player.position().distanceTo(Vec3.atCenterOf(var3)));
         ChatUtil.sendChatMessage(var2.name() + var3.getX() + var3.getY() + var3.getZ() + var4);
      }

      return 1;
   }

   public WaypointCommand() {
      super(WAY, WAYPOINT, WP);
   }

   private int addWaypoint(String var1, BlockPos var2) {
      if (mc.player == null) {
         return 0;
      } else if (!WaypointManager.getManager().addWaypoint(var1, var2)) {
         ChatUtil.sendChatMessage(var1 + "");
         return 1;
      } else {
         ChatUtil.sendChatMessage(var1 + var2.getX() + var2.getY() + var2.getZ());
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(
                           var1x -> this.listWaypoints2()
                        ))
                        .then(
                           this.literal(ADD)
                              .then(
                                 ((RequiredArgumentBuilder)this.requiredArgument(NAME, StringArgumentType.word())
                                       .executes(var1x -> this.addWaypoint(StringArgumentType.getString(var1x, NAME7), mc.player.blockPosition())))
                                    .then(
                                       this.requiredArgument(X, IntegerArgumentType.integer())
                                          .then(
                                             this.requiredArgument(Y, IntegerArgumentType.integer())
                                                .then(
                                                   this.requiredArgument(Z, IntegerArgumentType.integer())
                                                      .executes(
                                                         var1x -> this.addWaypoint(
                                                            StringArgumentType.getString(var1x, NAME6),
                                                            new BlockPos(
                                                               IntegerArgumentType.getInteger(var1x, X2),
                                                               IntegerArgumentType.getInteger(var1x, Y2),
                                                               IntegerArgumentType.getInteger(var1x, Z2)
                                                            )
                                                         )
                                                      )
                                                )
                                          )
                                    )
                              )
                        ))
                     .then(
                        this.literal(REMOVE)
                           .then(this.requiredArgument(NAME2, StringArgumentType.word()).executes(var1x -> this.toggleWaypoint(StringArgumentType.getString(var1x, NAME5))))
                     ))
                  .then(
                     this.literal(DELETE)
                        .then(this.requiredArgument(NAME3, StringArgumentType.word()).executes(var1x -> this.toggleWaypoint(StringArgumentType.getString(var1x, NAME4))))
                  ))
               .then(this.literal(LIST).executes(var1x -> this.listWaypoints2())))
            .then(this.literal(CLEAR).executes(var1x -> this.listWaypoints())))
         .then(this.literal(CLEARALL).executes(var1x -> this.listWaypoints()));
   }
}
