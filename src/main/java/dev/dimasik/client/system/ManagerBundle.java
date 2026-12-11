package dev.dimasik.client.system;

import lombok.Generated;

public class ManagerBundle {
   private final IrcPacketRegistry ircPacketRegistry = new IrcPacketRegistry();
   private final CustomPacketList customPacketList = new CustomPacketList();
   private final LanguageFileLoader languageFileLoader = new LanguageFileLoader();
   private final NicknameList nicknameList = new NicknameList();
   private final StringEntryList stringEntryList = new StringEntryList();
   private final PacketList packetList = new PacketList();

   @Generated
   public StringEntryList getStringEntryList() {
      return this.stringEntryList;
   }

   @Generated
   public LanguageFileLoader getLanguageFileLoader() {
      return this.languageFileLoader;
   }

   @Generated
   public IrcPacketRegistry getIrcPacketRegistry() {
      return this.ircPacketRegistry;
   }

   @Generated
   public PacketList getPacketList() {
      return this.packetList;
   }

   @Generated
   public NicknameList getNicknameList() {
      return this.nicknameList;
   }

   @Generated
   public CustomPacketList getCustomPacketList() {
      return this.customPacketList;
   }
}
