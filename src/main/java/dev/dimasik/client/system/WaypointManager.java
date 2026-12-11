package dev.dimasik.client.system;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.dimasik.client.DimasikClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class WaypointManager implements MinecraftAccess {
   private static final WaypointManager manager = new WaypointManager();
   private final List<NamedBlockPos> namedBlockPosList = new ArrayList<>();
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final Path path;
   private final EventListener<Render2DEvent> eventListener;
   private boolean enabled;
   private static final String DIMASIK = "dimasik";
   private static final String WAYPOINTS_JSON = "waypoints.json";
   private static final String WAY = "WAY";
   private static final float TEXT_1 = 16.0F;
   private static final float TEXT_2 = 12.0F;
   private static final float TEXT_3 = 12.0F;
   private static final float TEXT_4 = 16.0F;
   private static final float TEXT_5 = 32.0F;
   private static final float TEXT_6 = 0.5F;
   private static final float TEXT_7 = 0.5F;
   private static final float TEXT_8 = 10.0F;
   private static final float TEXT_9 = 16.0F;
   private static final float TEXT_10 = 11.0F;
   private static final float TEXT_11 = 6.0F;
   private static final float TEXT_12 = 7.0F;
   private static final float TEXT_13 = 9.0F;
   private static final double TEXT_14 = 255.0;
   private static final float TEXT_15 = 12.0F;
   private static final float TEXT_16 = 11.0F;
   private static final float TEXT_17 = 0.5F;
   private static final String NAME = "name";
   private static final String X = "x";
   private static final String Y = "y";
   private static final String Z = "z";
   private static final String NAME2 = "name";
   private static final String X2 = "x";
   private static final String Y2 = "y";
   private static final String Z2 = "z";

   public boolean addWaypoint(String var1, BlockPos var2) {
      if (this.findWaypoint(var1).isPresent()) {
         return false;
      }

      this.namedBlockPosList.add(new NamedBlockPos(var1, var2));
      this.save();
      return true;
   }

   public void enable() {
      if (!this.enabled) {
         this.enabled = true;
         this.load();
         DimasikClient.getDimasikClient().getEventBus().registerListener(this);
      }
   }

   private void onRender2D(Render2DEvent var1) {
      if (!ConfigLoadingState.isLoading() && mc.player != null && mc.level != null && !this.namedBlockPosList.isEmpty()) {
         for (NamedBlockPos var3 : this.namedBlockPosList) {
            Vec3 var4 = Vec3.atCenterOf(var3.pos());
            Vector2f var5 = WorldToScreen.toScreen(var4);
            if (var5 != null) {
               double var6 = mc.player.position().distanceTo(var4);
               String var8 = WAY;
               String var9 = var3.name();
               String var10 = Math.round(var6) + "";
               float var11 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var8, 10);
               float var12 = RenderContext.measureTextWidth(Fonts.getMediumFontPacket(), var9, 13);
               float var13 = RenderContext.measureTextWidth(Fonts.getRegularFont(), var10, 11);
               float var14 = TEXT_1 + var11 + TEXT_2 + var12 + TEXT_3 + var13 + TEXT_4;
               float var15 = TEXT_5;
               float var16 = var5.x - var14 * TEXT_6;
               float var17 = var5.y - var15 * TEXT_7;
               RenderContext.drawGlow(var16, var17, var14, var15, TEXT_8);
               float var18 = var16 + TEXT_9;
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(), var8, var18, var17 + TEXT_10, 11, ThemeManager.getThemeColor2(ThemeColor.MAIN)
               );
               float var19 = var18 + var11 + TEXT_11;
               float var20 = var19 + TEXT_12;
               RenderContext.drawText(
                  Fonts.getMediumFontPacket(), var9, var20, var17 + TEXT_13, 13, ColorHelper.packArgb(235, 239, 247, TEXT_14)
               );
               RenderContext.drawText(
                  Fonts.getRegularFont(),
                  var10,
                  var20 + var12 + TEXT_15,
                  var17 + TEXT_16,
                  11,
                  ColorHelper.withAlpha(ThemeManager.getThemeColor2(ThemeColor.MAIN), TEXT_17)
               );
            }
         }
      }
   }

   public WaypointManager() {
      this.path = FabricLoader.getInstance().getConfigDir().resolve(DIMASIK).resolve(WAYPOINTS_JSON);
      this.eventListener = this::onRender2D;
   }

   public boolean removeWaypoint(String var1) {
      boolean var2 = this.namedBlockPosList.removeIf(var1x -> var1x.name().equalsIgnoreCase(var1));
      if (var2) {
         this.save();
      }

      return var2;
   }

   public void load() {
      this.namedBlockPosList.clear();
      if (Files.exists(this.path)) {
         try {
            for (JsonElement var3 : JsonParser.parseString(Files.readString(this.path, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonObject var4 = var3.getAsJsonObject();
               this.namedBlockPosList
                  .add(
                     new NamedBlockPos(
                        var4.get(NAME2).getAsString(), new BlockPos(var4.get(X2).getAsInt(), var4.get(Y2).getAsInt(), var4.get(Z2).getAsInt())
                     )
                  );
            }
         } catch (Exception var5) {
            this.namedBlockPosList.clear();
         }
      }
   }

   public List<NamedBlockPos> getWaypoints() {
      return List.copyOf(this.namedBlockPosList);
   }

   public Optional<NamedBlockPos> findWaypoint(String var1) {
      return this.namedBlockPosList.stream().filter(var1x -> var1x.name().equalsIgnoreCase(var1)).findFirst();
   }

   public int clearWaypoints() {
      int var1 = this.namedBlockPosList.size();
      this.namedBlockPosList.clear();
      this.save();
      return var1;
   }

   public static WaypointManager getManager() {
      return manager;
   }

   public void save() {
      try {
         Files.createDirectories(this.path.getParent());
         JsonArray var1 = new JsonArray();

         for (NamedBlockPos var3 : this.namedBlockPosList) {
            JsonObject var4 = new JsonObject();
            var4.addProperty(NAME, var3.name());
            var4.addProperty(X, var3.pos().getX());
            var4.addProperty(Y, var3.pos().getY());
            var4.addProperty(Z, var3.pos().getZ());
            var1.add(var4);
         }

         Files.writeString(this.path, this.gson.toJson(var1), StandardCharsets.UTF_8);
      } catch (Exception var5) {
      }
   }
}
