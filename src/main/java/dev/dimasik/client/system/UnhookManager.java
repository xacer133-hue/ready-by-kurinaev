package dev.dimasik.client.system;

import dev.dimasik.client.DimasikClient;
import dev.dimasik.client.manager.ClientManagerRegistry;
import dev.dimasik.client.module.Module;
import dev.dimasik.client.setting.Setting;
import dev.dimasik.client.setting.impl.CheckboxSetting;
import dev.dimasik.client.setting.impl.IntegerSetting;
import dev.dimasik.client.setting.impl.ItemListSetting;
import dev.dimasik.client.setting.impl.MultiChoiceSetting;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;

public final class UnhookManager {
   private static final String TEXT_1 = "0123456789";
   private static final int TEXT_2 = 4;
   private static final Logger logger = System.getLogger(UnhookManager.class.getName());
   private final SecureRandom secureRandom = new SecureRandom();
   private final GamePathResolver gamePathResolver = new GamePathResolver();
   private final BuildInfo buildInfo = new BuildInfo();
   private final Executor executor = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, DIMASIK_UNHOOK_FILES);
      var1.setDaemon(true);
      return var1;
   });
   private final Set<Module> moduleSet = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Map<Module, Integer> map = new IdentityHashMap<>();
   private final Map<IntegerSetting, Integer> map2 = new IdentityHashMap<>();
   private final Map<CheckboxSetting, Integer> map3 = new IdentityHashMap<>();
   private final Map<ModuleOption, Integer> map4 = new IdentityHashMap<>();
   private List<NamedCounter> namedCounterList = List.of();
   private Map<String, Integer> map5 = Map.of();
   private boolean enabled;
   private float value;
   private volatile boolean enabled2;
   private volatile boolean enabled3;
   private volatile String text;
   private static final long TEXT_3 = 10000L;
   private static final String FAILED_PREPARE_UNHOOK = "Failed to prepare unhook files";
   private static final String VOSSTANOVLENIE_KLIENTA = "Восстановление клиента...";
   private static final long TEXT_4 = 10000L;
   private static final String NE_UDALOS_VOSSTANOVIT = "Не удалось восстановить файлы. Введи код восстановления ещё раз, чтобы повторить.";
   private static final long TEXT_5 = 10000L;
   private static final String UNHOOK_OTKLYUCHEN_KLIENT = "Unhook отключён. Клиент восстановлен.";
   private static final String TEXT_6 = "0123456789";
   private static final String TEXT_7 = "0123456789";
   private static final String FAILED_RESTORE_UNHOOK = "Failed to restore unhook files";
   private static final String NE_UDALOS_PODGOTOVIT = "Не удалось подготовить файлы для Unhook. Восстанавливаем клиент.";
   private static final long TEXT_8 = 10000L;
   private static final String DIMASIK_UNHOOK_FILES = "dimasik-unhook-files";

   private void resetModule(Module var1) {
      for (Setting var3 : var1.getSettingList()) {
         if (var3 instanceof IntegerSetting var9) {
            var9.setValue(-1);
         } else if (var3 instanceof CheckboxSetting var8) {
            var8.getKeyBind().setKey(-1);
         } else if (var3 instanceof MultiChoiceSetting var7) {
            for (ModuleOption var11 : var7.getValue()) {
               var11.getKeyBind().setKey(-1);
            }
         } else if (var3 instanceof ItemListSetting var4) {
            for (ModuleOption var6 : var4.getValue()) {
               var6.getKeyBind().setKey(-1);
            }
         }
      }
   }

   private synchronized void restore() {
      ClientManagerRegistry var1 = DimasikClient.getDimasikClient().getClientManagerRegistry();
      this.map.forEach((var0, var1x) -> var0.getKeyBind().setKey(var1x));
      this.map2.forEach(Setting::setValue);
      this.map3.forEach((var0, var1x) -> var0.getKeyBind().setKey(var1x));
      this.map4.forEach((var0, var1x) -> var0.getKeyBind().setKey(var1x));
      var1.getManagerList().clear();
      var1.getManagerList().addAll(this.namedCounterList);
      var1.getManager7().applyState(this.map5, this.enabled, this.value);
      this.text = null;

      for (Module var3 : this.moduleSet) {
         if (!var3.isEnabled()) {
            var3.enable();
         }
      }

      this.clear();
      this.enabled3 = false;
      this.enabled2 = false;
      ConfigLoadingState.setLoading(false);
      this.buildInfo.reset();
      ChatUtil.sendChatMessage(UNHOOK_OTKLYUCHEN_KLIENT);
   }

   private void clear() {
      this.moduleSet.clear();
      this.map.clear();
      this.map2.clear();
      this.map3.clear();
      this.map4.clear();
      this.namedCounterList = List.of();
      this.map5 = Map.of();
   }

   public synchronized void restore2() {
      if (this.enabled2 && !this.enabled3) {
         this.enabled3 = true;
         ChatUtil.sendDelayed(VOSSTANOVLENIE_KLIENTA, TEXT_4);
         this.executor.execute(() -> {
            try {
               this.gamePathResolver.reset();
            } catch (RuntimeException var2) {
               logger.log(Level.ERROR, FAILED_RESTORE_UNHOOK, var2);
               Minecraft.getInstance().execute(this::onRestoreFailed);
               return;
            }

            Minecraft.getInstance().execute(this::restore);
         });
      }
   }

   private void storeValue(Setting<?> var1) {
      if (var1 instanceof IntegerSetting var7) {
         this.map2.put(var7, var7.getValue());
      } else if (var1 instanceof CheckboxSetting var6) {
         this.map3.put(var6, var6.getKeyBind().getKey());
      } else if (var1 instanceof MultiChoiceSetting var5) {
         for (ModuleOption var9 : var5.getValue()) {
            this.map4.put(var9, var9.getKeyBind().getKey());
         }
      } else {
         if (var1 instanceof ItemListSetting var2) {
            for (ModuleOption var4 : var2.getValue()) {
               this.map4.put(var4, var4.getKeyBind().getKey());
            }
         }
      }
   }

   private void prepareUnhook() {
      try {
         this.gamePathResolver.refresh(() -> this.enabled3);
      } catch (RuntimeException var2) {
         logger.log(Level.ERROR, FAILED_PREPARE_UNHOOK, var2);
         Minecraft.getInstance().execute(() -> {
            ChatUtil.sendDelayed(NE_UDALOS_PODGOTOVIT, TEXT_8);
            this.restore2();
         });
      }
   }

   public synchronized String buildReport() {
      if (this.enabled2) {
         return this.text;
      }

      ClientManagerRegistry var1 = DimasikClient.getDimasikClient().getClientManagerRegistry();
      this.clear();

      for (Module var3 : var1.getManager()) {
         this.map.put(var3, var3.getKeyBind().getKey());
         if (var3.isEnabled()) {
            this.moduleSet.add(var3);
         }

         for (Setting var5 : var3.getSettingList()) {
            this.storeValue(var5);
         }
      }

      this.namedCounterList = new ArrayList<>(var1.getManagerList());
      SoundPadManager var6 = var1.getManager7();
      this.map5 = new LinkedHashMap<>(var6.getSoundMap());
      this.enabled = var6.getEnabled();
      this.value = var6.getValue();
      this.text = this.generateToken();
      this.enabled2 = true;
      ConfigLoadingState.setLoading(true);

      for (Module var9 : this.moduleSet) {
         if (var9.isEnabled()) {
            var9.disable();
         }
      }

      for (Module var10 : var1.getManager()) {
         var10.getKeyBind().setKey(-1);
         this.resetModule(var10);
      }

      var1.getManagerList().clear();
      var6.applyState(Map.of(), this.enabled, this.value);
      var6.stopPlayback();
      this.buildInfo.initTitle();
      ChatUtil.sendDelayed(this.text + "", TEXT_3);
      this.executor.execute(this::prepareUnhook);
      return this.text;
   }

   private synchronized void onRestoreFailed() {
      this.enabled3 = false;
      ChatUtil.sendDelayed(NE_UDALOS_VOSSTANOVIT, TEXT_5);
   }

   public boolean getEnabled2() {
      return this.enabled2;
   }

   public String getText() {
      return this.text;
   }

   private String generateToken() {
      StringBuilder var1 = new StringBuilder(4);

      for (int var2 = 0; var2 < 4; var2++) {
         var1.append(TEXT_6.charAt(this.secureRandom.nextInt(TEXT_7.length())));
      }

      return var1.toString();
   }

   public synchronized boolean checkPhrase(String var1) {
      if (this.enabled2 && var1 != null) {
         String var2 = var1.trim();
         if (this.text != null && this.text.equalsIgnoreCase(var2)) {
            this.restore2();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
