package dev.dimasik.client.system;

public enum RemoteDesktopError {
   NONE("Без ошибки", 0, ""),
   WAYLAND("Wayland", 18, "display_server_not_supported"),
   REJECTED("Подключение отклонено", 6, "desk_rt_rejected"),
   AUTH_FAILED("Ошибка авторизации", 3, "desk_rt_auth_failed"),
   ACL_DENIED("Доступ запрещён", 14, "desk_rt_acl_denied"),
   NO_CAPTURE_PERMISSIONS("Нет разрешения на захват экрана", 21, "desk_rt_no_capture_permissions"),
   INVALID_VERSION("Несовместимая версия", 5, "desk_rt_invalid_ver"),
   LOGON_DISABLED("Удалённый вход отключён", 7, "desk_rt_logon_disabled"),
   TWO_FACTOR_FAILED("Ошибка двухфакторной авторизации", 23, "desk_rt_two_factor_auth_failed"),
   TWO_FACTOR_UNSUPPORTED("Двухфакторная авторизация не поддерживается", 24, "desk_rt_two_factor_auth_not_supported"),
   RESTARTING("Удалённый клиент перезапускается", 13, "desk_rt_restarting"),
   USER_CLOSE("Сеанс завершён пользователем", 4, "desk_rt_user_close"),
   PROTOCOL_ERROR("Ошибка протокола", 25, "desk_rt_protocol_error"),
   INTERNAL_ERROR("Внутренняя ошибка", 26, "desk_rt_internal_error"),
   FREEZE("Freeze", -1, "freeze");

   private final String text;
   private final int count;
   private final String text2;

   RemoteDesktopError(String var3, int var4, String var5) {
      this.text = var3;
      this.count = var4;
      this.text2 = var5;
   }

   public String getText() {
      return this.text;
   }

   public int getCount() {
      return this.count;
   }

   public String getText2() {
      return this.text2;
   }

   public static RemoteDesktopError fromString(String var0) {
      for (RemoteDesktopError var4 : values()) {
         if (var4.text.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }

   public static RemoteDesktopError fromText(String var0) {
      for (RemoteDesktopError var4 : values()) {
         if (var4.text2.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }
}
