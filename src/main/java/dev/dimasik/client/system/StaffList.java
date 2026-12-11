package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;

public class StaffList implements MinecraftAccess {
   private final ArrayList<StaffList.StaffMemberEntry> staffMemberEntryList = new ArrayList<>();
   private final ArrayList<StaffList.StaffMemberEntry> staffMemberEntryList2 = new ArrayList<>();
   private final Map<String, Integer> map = new HashMap<>();
   private static final String PERSONAL = "Персонал";
   private static final int count2 = Integer.MIN_VALUE;
   private static final int count3 = Integer.MIN_VALUE;
   private static final float TEXT_2 = 0.1F;

   public void updateStaff() {
      if (mc.level != null
         && mc.player != null
         && mc.getConnection() != null
         && DimasikClient.getDimasikClient().getClientManagerRegistry().getManager().getHud().getElementy().isOptionEnabled(PERSONAL)) {
         this.staffMemberEntryList2.clear();
         HashSet var1 = new HashSet();
         HashSet var2 = new HashSet();

         for (PlayerInfo var4 : mc.player.connection.getListedOnlinePlayers()) {
            var1.add(var4.getProfile().name().toLowerCase(Locale.ROOT));
            var2.add(var4.getProfile().id());
         }

         for (VoiceChatPlayerResolver.VoicePlayerInfo var15 : VoiceChatPlayerResolver.getPlayers()) {
            String var5 = var15.name();
            if (NameValidator.getPattern().matcher(var5).matches() && !var2.contains(var15.uuid()) && !var1.contains(var5.toLowerCase(Locale.ROOT))) {
               PlayerTeam var6 = this.findTeam(var5);
               this.staffMemberEntryList2
                  .add(
                     new StaffList.StaffMemberEntry(
                        var5,
                        (Component)(var6 == null ? Component.empty() : var6.getPlayerPrefix()),
                        StaffTracker.StaffDisplayMode.VANISH,
                        System.currentTimeMillis(),
                        true
                     )
                  );
            }
         }

         for (PlayerInfo var16 : mc.player.connection.getListedOnlinePlayers()) {
            try {
               this.staffMemberEntryList2.removeIf(var1x -> var1x.getText().equals(var16.getProfile().name()));
            } catch (Exception var11) {
            }

            if (var16.getTeam() != null && var16.getGameMode() == GameType.SPECTATOR) {
               this.staffMemberEntryList2
                  .add(
                     new StaffList.StaffMemberEntry(
                        var16.getProfile().name(),
                        var16.getTeam().getPlayerPrefix(),
                        StaffTracker.StaffDisplayMode.SPECTATOR,
                        System.currentTimeMillis(),
                        true
                     )
                  );
            }
         }

         HashSet var14 = new HashSet();

         for (StaffList.StaffMemberEntry var20 : this.staffMemberEntryList2) {
            var14.add(var20.getText().toLowerCase(Locale.ROOT));
         }

         for (PlayerTeam var21 : mc.level.getScoreboard().getPlayerTeams()) {
            int var25 = count2;

            for (String var8 : var21.getPlayers()) {
               String var9 = var8.toLowerCase(Locale.ROOT);
               if (var1.contains(var9)) {
                  boolean var10 = DimasikClient.getDimasikClient().getClientManagerRegistry().getNameList().containsIgnoreCase(var8);
                  if (!var10) {
                     if (var25 == count3) {
                        var25 = this.getRoleColor(var21.getPlayerPrefix());
                     }

                     if (var25 < 0 || !NameValidator.getPattern().matcher(var8).matches()) {
                        continue;
                     }
                  }

                  if (var14.add(var9)) {
                     this.staffMemberEntryList2
                        .add(
                           new StaffList.StaffMemberEntry(
                              var8, var21.getPlayerPrefix(), StaffTracker.StaffDisplayMode.NONE, System.currentTimeMillis(), true
                           )
                        );
                  }
               }
            }
         }

         HashMap var19 = new HashMap();

         for (StaffList.StaffMemberEntry var26 : this.staffMemberEntryList) {
            var19.put(var26.getText(), var26);
         }

         for (StaffList.StaffMemberEntry var27 : this.staffMemberEntryList2) {
            StaffList.StaffMemberEntry var32 = (StaffList.StaffMemberEntry)var19.get(var27.getText());
            if (var32 == null) {
               this.staffMemberEntryList.add(var27);
            } else {
               if (var32.getStaffDisplayMode() != var27.getStaffDisplayMode()) {
                  var32.setStaffDisplayMode(var27.getStaffDisplayMode());
               }

               var32.setEnabled(true);
            }
         }

         HashSet var24 = new HashSet();

         for (StaffList.StaffMemberEntry var33 : this.staffMemberEntryList2) {
            var24.add(var33.getText());
         }

         for (StaffList.StaffMemberEntry var34 : this.staffMemberEntryList) {
            if (!var24.contains(var34.getText())) {
               var34.setEnabled(false);
            }
         }

         for (StaffList.StaffMemberEntry var35 : this.staffMemberEntryList) {
            int var37 = Math.max(0, this.getRoleColor(var35.getLabel()));
            var35.count = var35.getStaffDisplayMode() == StaffTracker.StaffDisplayMode.NONE ? -var37 : -999 - var37;
         }

         this.staffMemberEntryList.sort(Comparator.comparingInt(var0 -> var0.count));
         this.staffMemberEntryList.removeIf(var0 -> var0.getAnimation().getValue() < TEXT_2 && !var0.getEnabled());

         for (StaffList.StaffMemberEntry var36 : this.staffMemberEntryList) {
            var36.getAnimation().setTargetValue(var36.getEnabled() ? 1.0F : 0.0F);
         }
      } else {
         this.staffMemberEntryList.clear();
         this.staffMemberEntryList2.clear();
         this.map.clear();
      }
   }

   private PlayerTeam findTeam(String var1) {
      for (PlayerTeam var3 : mc.level.getScoreboard().getPlayerTeams()) {
         for (String var5 : var3.getPlayers()) {
            if (var5.equalsIgnoreCase(var1)) {
               return var3;
            }
         }
      }

      return null;
   }

   @Generated
   public ArrayList<StaffList.StaffMemberEntry> getStaffMemberEntryList2() {
      return this.staffMemberEntryList2;
   }

   @Generated
   public ArrayList<StaffList.StaffMemberEntry> getStaffMemberEntryList() {
      return this.staffMemberEntryList;
   }

   @Generated
   public Map<String, Integer> getMap() {
      return this.map;
   }

   private int getRoleColor(Component var1) {
      String var2 = var1.getString().toLowerCase(Locale.ROOT);
      Integer var3 = this.map.get(var2);
      if (var3 != null) {
         return var3;
      }

      int var4 = RolePrefix.isValidName(var2) ? RolePrefix.getRoleLevel(var2) : -1;
      if (this.map.size() >= 512) {
         this.map.clear();
      }

      this.map.put(var2, var4);
      return var4;
   }

   public static class StaffMemberEntry {
      public final String text;
      public final Component label;
      public StaffTracker.StaffDisplayMode staffDisplayMode;
      public final long time;
      public final CategoryAnimation animation;
      public boolean enabled;
      public int count;
      public static final float TEXT_1 = 15.0F;

      @Generated
      public boolean getEnabled() {
         return this.enabled;
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public void setStaffDisplayMode(StaffTracker.StaffDisplayMode var1) {
         this.staffDisplayMode = var1;
      }

      @Generated
      public int getCount() {
         return this.count;
      }

      public StaffMemberEntry(String var1, Component var2, StaffTracker.StaffDisplayMode var3, long var4, boolean var6) {
         this.animation = new CategoryAnimation(0.0F, TEXT_1);
         this.text = var1;
         this.label = var2;
         this.staffDisplayMode = var3;
         this.time = var4;
         this.enabled = var6;
      }

      @Generated
      public CategoryAnimation getAnimation() {
         return this.animation;
      }

      @Generated
      public void setEnabled(boolean var1) {
         this.enabled = var1;
      }

      @Generated
      public String getText() {
         return this.text;
      }

      @Generated
      public StaffTracker.StaffDisplayMode getStaffDisplayMode() {
         return this.staffDisplayMode;
      }

      @Generated
      public Component getLabel() {
         return this.label;
      }

      @Generated
      public void setCount(int var1) {
         this.count = var1;
      }
   }
}
