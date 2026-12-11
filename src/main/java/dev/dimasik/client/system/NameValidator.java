package dev.dimasik.client.system;

import java.util.regex.Pattern;
import lombok.Generated;

public final class NameValidator {
   private static final Pattern pattern = Pattern.compile(NameValidator.W_3_16);
   private static final Pattern pattern2 = Pattern.compile(NameValidator.OWNER_ADMIN_MODER, 66);
   private static final String UTILITY_CLASS_CANNOT = "This is a utility class and cannot be instantiated";
   private static final String W_3_16 = "^\\w{3,16}$";
   private static final String OWNER_ADMIN_MODER = ".*(owner|admin|moder|helper|curator|support|staff|куратор|модер|админ|хелпер|поддержка|сотрудник|стаж[её]р).*";

   @Generated
   public static Pattern getPattern2() {
      return pattern2;
   }

   @Generated
   public static Pattern getPattern() {
      return pattern;
   }

   @Generated
   private NameValidator() {
      throw new UnsupportedOperationException(UTILITY_CLASS_CANNOT);
   }
}
