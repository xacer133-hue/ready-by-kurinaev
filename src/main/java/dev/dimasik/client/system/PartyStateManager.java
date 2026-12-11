package dev.dimasik.client.system;

public final class PartyStateManager {
   private PartyStateManager.PartyPendingAction partyPendingAction;
   private PartyStateManager.PartyCredentials partyCredentials;
   private boolean enabled;
   private static final String ZA_Z0_9 = "[A-Za-z0-9_.+\\-]{1,128}";
   private static final String PARTY_CREATED = "party.created";
   private static final String PARTY_JOINED = "party.joined";
   private static final String PARTY_ALREADY = "party.already";
   private static final String PARTY_JOINED2 = "party.joined";
   private static final String PARTY_LEAVED = "party.leaved";
   private static final String PARTY_DISBAND = "party.disband";
   private static final String PARTY_DISBANDED = "party.disbanded";
   private static final String PARTY_DELETED = "party.deleted";
   private static final String PARTY_NULL = "party.null";
   private static final String PARTY_KICKED = "party.kicked";
   private static final String PARTY_NOT_OWNER = "party.not.owner";
   private static final String UNKNOWN_DATA = "unknown.data";
   private static final String PARTY_NOT_OWNER2 = "party.not.owner";
   private static final String PARTY_NOT_FOUND = "party.not.found";
   private static final String PARTY_EXIST = "party.exist";
   private static final String PARTY_PASSWORD_INCORRECT = "party.password.incorrect";
   private static final String PARTY_ALREADY2 = "party.already";
   private static final long TEXT_1 = 5000000000L;

   public void handleEvent(PartyManager var1, String var2, long var3) {
      PartyStateManager.PartyPendingAction var5 = this.partyPendingAction;
      boolean var6 = var2.equals(PARTY_CREATED) || var2.equals(PARTY_JOINED);
      if (var5 != null && var5.restoring && var2.equals(PARTY_ALREADY) && this.partyCredentials != null && this.partyCredentials.name.equalsIgnoreCase(var5.credentials.name)) {
         var2 = PARTY_JOINED2;
         var6 = true;
      }

      var1.handleMessage(var2, var3);

      boolean var7 = switch (var2) {
         case PARTY_LEAVED, PARTY_DISBAND, PARTY_DISBANDED, PARTY_DELETED, PARTY_NULL, PARTY_KICKED -> true;
         default -> false;
      };
      if (var7) {
         this.partyPendingAction = null;
         this.partyCredentials = null;
         this.enabled = false;
         var1.clearQueue();
      } else if (var5 != null && var5.joining() && var6 && var1.hasUuid()) {
         this.partyCredentials = var5.credentials;
         this.enabled = false;
         this.partyPendingAction = null;
      } else if (var5 != null && this.isErrorState(var2)) {
         PartyStateManager.PartyCredentials var10 = this.partyCredentials;
         this.completePendingAction(var1, var5);
         if (!var5.joining() && var2.equals(PARTY_NOT_OWNER) && var1.hasUuid()) {
            this.partyCredentials = var10;
         }
      }
   }

   public PartyStateManager.PartyPendingAction queueAction(
      PartyManager var1, PartyStateManager.PartyAction var2, String var3, String var4, boolean var5, long var6
   ) {
      if (this.partyPendingAction != null) {
         return null;
      }

      boolean var8 = var2 == PartyStateManager.PartyAction.JOIN || var2 == PartyStateManager.PartyAction.CREATE;
      if (!var8 || isValidName(var3) && isValidOrEmpty(var4) && var1.queueJoin(var3)) {
         this.partyPendingAction = new PartyStateManager.PartyPendingAction(
            var2, var8 ? new PartyStateManager.PartyCredentials(var3, var4) : null, var6, var5
         );
         if (!var8) {
            this.enabled = false;
         }

         return this.partyPendingAction;
      } else {
         return null;
      }
   }

   public static boolean isValidOrEmpty(String var0) {
      return var0 != null && (var0.isEmpty() || isValidName(var0));
   }

   public boolean completePendingAction(PartyManager var1, PartyStateManager.PartyPendingAction var2) {
      if (var2 != null && this.partyPendingAction == var2) {
         this.partyPendingAction = null;
         var1.clearQueue();
         if (var2.restoring || !var2.joining()) {
            this.partyCredentials = null;
            this.enabled = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public void clear() {
      this.partyCredentials = null;
      this.enabled = false;
   }

   public PartyStateManager.PartyPendingAction getPartyPendingAction() {
      return this.partyPendingAction;
   }

   public void resetState(PartyManager var1) {
      if (this.partyPendingAction != null && !this.partyPendingAction.joining()) {
         this.partyCredentials = null;
      }

      this.partyPendingAction = null;
      this.enabled = this.partyCredentials != null;
      var1.reset21();
   }

   public static boolean isValidName(String var0) {
      return var0 != null && var0.matches(ZA_Z0_9);
   }

   private boolean isErrorState(String var1) {
      return var1.equals(UNKNOWN_DATA) || var1.equals(PARTY_NOT_OWNER2) || var1.equals(PARTY_NOT_FOUND) || var1.equals(PARTY_EXIST) || var1.equals(PARTY_PASSWORD_INCORRECT) || var1.equals(PARTY_ALREADY2);
   }

   public PartyStateManager.PartyCredentials getCredentials() {
      return this.enabled ? this.partyCredentials : null;
   }

   public boolean isPendingTimeout(long var1) {
      return this.partyPendingAction != null && var1 - this.partyPendingAction.started >= TEXT_1;
   }

   public record PartyCredentials(String name, String password) {
   }

   public enum PartyAction {
      JOIN,
      CREATE,
      LEAVE,
      DISBAND;
   }

   public record PartyPendingAction(
      PartyStateManager.PartyAction action, PartyStateManager.PartyCredentials credentials, long started, boolean restoring
   ) {
      public boolean joining() {
         return this.action == PartyStateManager.PartyAction.JOIN || this.action == PartyStateManager.PartyAction.CREATE;
      }
   }
}
