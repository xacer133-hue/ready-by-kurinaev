package dev.dimasik.client.system;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.dimasik.client.DimasikClient;
import java.util.ArrayList;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class CommandManager extends ArrayList<CommandBase> {
   private final CommandDispatcher<ClientSuggestionProvider> commandDispatcher = new CommandDispatcher();
   private final Consumer<Throwable> consumer = Throwable::printStackTrace;
   private Character character = '.';
   private static final String POKAZYVAET_LIST_VSEKH = "Показывает список всех команд и их описания";
   private static final String POKAZAT_LIST_KOMAND = "Показать список команд клиента";
   private static final String VYDELYAET_REGION_AROUND = "Выделяет регион вокруг участника IRC-пати по синхронизированным координатам";
   private static final String NICKNAME_RADIUS = "<nickname> <radius>";
   private static final String MINECRAFT_NIK_UCHASTNIKA = "Minecraft-ник участника пати и радиус выделения по всем осям";
   private static final String SOKHRANYAET_I_ZAGRUZHAET = "Сохраняет и загружает конфигурации клиента";
   private static final String SAVEALL = "saveall";
   private static final String SOKHRANIT_ALL_TEKUSCHIE = "Сохранить все текущие настройки";
   private static final String LOADALL = "loadall";
   private static final String ZAGRUZIT_ALL_OSNOVNYE = "Загрузить все основные настройки";
   private static final String SAVE_NAME = "save <name>";
   private static final String SOKHRANIT_POLZOVATELSKIY_KONFIG = "Сохранить пользовательский конфиг";
   private static final String LOAD_NAME = "load <name>";
   private static final String ZAGRUZIT_POLZOVATELSKIY_KONFIG = "Загрузить пользовательский конфиг";
   private static final String LOAD_NAME_MODULE = "load <name> <module>";
   private static final String ZAGRUZIT_SETTINGS_ODNOGO = "Загрузить настройки одного модуля из конфига";
   private static final String REMOVE_NAME = "remove <name>";
   private static final String UDALIT_POLZOVATELSKIY_KONFIG = "Удалить пользовательский конфиг";
   private static final String LIST = "list";
   private static final String POKAZAT_SOKHRANENNYE_KONFIGI = "Показать сохранённые конфиги";
   private static final String DIR = "dir";
   private static final String OTKRYT_PAPKU_KONFIGOV = "Открыть папку конфигов";
   private static final String RESET = "reset";
   private static final String SBROSIT_SETTINGS_MODULEY = "Сбросить настройки модулей к значениям по умолчанию";
   private static final String ZADAET_OTOBRAZHAEMYY_NIK = "Задаёт отображаемый ник для NameProtect";
   private static final String POKAZAT_TEKUSCHIY_OTOBRAZHAEMYY = "Показать текущий отображаемый ник";
   private static final String NIK = "<ник>";
   private static final String text = "Установить отображаемый ник; поддерживаются русский и английский";
   private static final String OFF = "off";
   private static final String SBROSIT_KASTOMNYY_NIK = "Сбросить кастомный ник, не выключая NameProtect";
   private static final String UPRAVLYAET_SPISKOM_FRIENDS = "Управляет списком друзей";
   private static final String ADD_NICK_FAKENAME = "add <nick> [fakeName]";
   private static final String text2 = "Добавить друга; fakeName задаёт отображаемый ник";
   private static final String REMOVE_NICK = "remove <nick>";
   private static final String UDALIT_FRIEND = "Удалить друга";
   private static final String LIST2 = "list";
   private static final String POKAZAT_FRIENDS_I = "Показать друзей и их отображаемые ники";
   private static final String CLEAR = "clear";
   private static final String OCHISTIT_LIST_FRIENDS = "Очистить список друзей";
   private static final String FIKSIRUET_AURA_ODNOM = "Фиксирует Aura на одном игроке и красит его неймтег";
   private static final String POKAZAT_TEKUSCHUYU_TARGET = "Показать текущую цель";
   private static final String NIK2 = "<ник>";
   private static final String ZAFIKSIROVAT_AURA_ONLY = "Зафиксировать Aura только на этом игроке";
   private static final String OFF2 = "off";
   private static final String SNYAT_FIKSATSIYU_TARGET = "Снять фиксацию цели";
   private static final String SOZDAET_I_UDALYAET = "Создаёт и удаляет макросы на клавиши";
   private static final String ADD_KEY_COMMAND = "add <key> <command...>";
   private static final String NAZNACHIT_VYPOLNENIE_KOMANDY = "Назначить выполнение команды на клавишу";
   private static final String REMOVE_KEY = "remove <key>";
   private static final String UDALIT_MAKROS_KLAVISHI = "Удалить макрос с клавиши";
   private static final String CLEAR2 = "clear";
   private static final String UDALIT_ALL_MAKROSY = "Удалить все макросы";
   private static final String PEREMESCHAET_IGROKA_VERTIKALI = "Перемещает игрока по вертикали";
   private static final String UP = "up";
   private static final String PEREMESTITSYA_UP = "Переместиться вверх";
   private static final String DOWN = "down";
   private static final String PEREMESTITSYA_DOWN = "Переместиться вниз";
   private static final String BLOCKS = "<blocks>";
   private static final String PEREMESTITSYA_UKAZANNOE_CHISLO = "Переместиться на указанное число блоков";
   private static final String PEREMESCHAET_IGROKA_K = "Перемещает игрока к указанным координатам";
   private static final String NICK = "<nick>";
   private static final String TELEPORTIROVATSYA_K_ZAGRUZHENNOMU = "Телепортироваться к загруженному игроку";
   private static final String X_Y_Z = "<x> <y> <z>";
   private static final String TELEPORTIROVATSYA_KOORDINATAM = "Телепортироваться по координатам";
   private static final String RW_NICK = "rw <nick>";
   private static final String TELEPORTIROVAT_NOGI_BLIZHAYSHIY = "Телепортировать ноги в ближайший к игроку блок";
   private static final String RW_X_Z = "rw <x> <z>";
   private static final String ZAPUSTIT_POSHAGOVYY_MARSHRUT = "Запустить пошаговый маршрут TP RW";
   private static final String STOP = "stop";
   private static final String OSTANOVIT_AKTIVNYY_MARSHRUT = "Остановить активный маршрут TP RW";
   private static final String PEREMESCHAET_IGROKA_GORIZONTALI = "Перемещает игрока по горизонтали";
   private static final String DISTANCE = "<distance>";
   private static final String PEREMESTITSYA_FORWARD_RASSTOYANIE = "Переместиться вперёд на расстояние от 1 до 10000 блоков";
   private static final String UPRAVLYAET_SOKHRANENNYMI_TOCHKAMI = "Управляет сохранёнными точками мира";
   private static final String POKAZAT_SOKHRANENNYE_TOCHKI = "Показать сохранённые точки";
   private static final String ADD_NAME = "add <name>";
   private static final String SOKHRANIT_TEKUSCHUYU_POZITSIYU = "Сохранить текущую позицию";
   private static final String ADD_NAME_X = "add <name> <x> <y> <z>";
   private static final String SOKHRANIT_TOCHKU_UKAZANNYMI = "Сохранить точку с указанными координатами";
   private static final String REMOVE_NAME2 = "remove <name>";
   private static final String UDALIT_TOCHKU = "Удалить точку";
   private static final String DELETE_NAME = "delete <name>";
   private static final String UDALIT_TOCHKU2 = "Удалить точку";
   private static final String LIST3 = "list";
   private static final String POKAZAT_SOKHRANENNYE_TOCHKI2 = "Показать сохранённые точки";
   private static final String CLEAR3 = "clear";
   private static final String UDALIT_ALL_TOCHKI = "Удалить все точки";
   private static final String CLEARALL = "clearall";
   private static final String UDALIT_ALL_TOCHKI2 = "Удалить все точки";
   private static final String USTANAVLIVAET_ILI_OTKLYUCHAET = "Устанавливает или отключает GPS-указатель";
   private static final String X_Z = "<x> <z>";
   private static final String USTANOVIT_GPS_COORDINATES = "Установить GPS на координаты";
   private static final String INFO = "info";
   private static final String POKAZAT_TEKUSCHUYU_TARGET2 = "Показать текущую цель GPS";
   private static final String OFF3 = "off";
   private static final String OTKLYUCHIT_GPS = "Отключить GPS";
   private static final String USTANAVLIVAET_BINDY_FUNKTSIY = "Устанавливает бинды функций на кнопки";
   private static final String ADD_MODULE_KEY = "add <module> <key>";
   private static final String NAZNACHIT_MODULYU_KLAVISHU = "Назначить модулю клавишу";
   private static final String REMOVE_MODULE_KEY = "remove <module|key>";
   private static final String UDALIT_BIND_MODULYU = "Удалить бинд по модулю или клавише";
   private static final String LIST4 = "list";
   private static final String POKAZAT_AKTIVNYE_BINDY = "Показать активные бинды";
   private static final String CLEAR4 = "clear";
   private static final String text3 = "Очистить бинды; бинд ClickGui сохранится";
   private static final String VREMENNO_OTKLYUCHAET_KLIENT = "Временно отключает клиент до ввода кода восстановления в чат";
   private static final String OTKLYUCHIT_MODULES_KOMANDY = "Отключить модули, команды и бинды и получить код восстановления";
   private static final String PEREZAKHODIT_TEKUSCHIY_GRIF = "Перезаходит на текущий гриф через Auto Joiner";
   private static final String NACHAT_PEREZAKHOD_TEKUSCHIY = "Начать перезаход на текущий гриф или анархию";
   private static final String GRIEF = "<grief>";
   private static final String PEREZAYTI_UKAZANNYY_GRIF = "Перезайти на указанный гриф от 1 до 96";
   private static final String ZADAET_TARGET_DLYA = "Задаёт цель для модуля AutoContract";
   private static final String POKAZAT_TEKUSCHUYU_TARGET3 = "Показать текущую цель";
   private static final String NICKNAME = "<nickname>";
   private static final String USTANOVIT_NIK_TARGET = "Установить ник цели";
   private static final String ISCHET_ITEM_RUKE = "Ищет предмет в руке на аукционе или выставляет его по цене рынка";
   private static final String NAYTI_ITEM_OSNOVNOY = "Найти предмет из основной руки на аукционе";
   private static final String SELL = "sell";
   private static final String VYSTAVIT_DONATNYY_ITEM = "Выставить донатный предмет по рассчитанной цене";
   private static final String SELL_PROTSENT = "sell <процент>";
   private static final String VYSTAVIT_ITEM_SO = "Выставить предмет со скидкой от рассчитанной цены";
   private static final String UPRAVLYAET_SPISKOM_ANARKHIY = "Управляет списком анархий для Auto Warden";
   private static final String ADD_ANARKHIYA = "add <анархия>";
   private static final String DOBAVIT_ANARKHIYU_LIST = "Добавить анархию в список фарма";
   private static final String REMOVE_ANARKHIYA = "remove <анархия>";
   private static final String UDALIT_ANARKHIYU_SPISKA = "Удалить анархию из списка";
   private static final String LIST5 = "list";
   private static final String POKAZAT_LIST_ANARKHIY = "Показать список анархий";
   private static final String CLEAR5 = "clear";
   private static final String OCHISTIT_LIST_ANARKHIY = "Очистить список анархий";
   private static final String NASTRAIVAET_LIST_PREDMETOV = "Настраивает список предметов ChestStealer";
   private static final String POKAZAT_VYBRANNYE_ITEMS = "Показать выбранные предметы";
   private static final String ADD_ITEM = "add <item>";
   private static final String DOBAVIT_ITEM_DLYA = "Добавить предмет для лутания";
   private static final String REMOVE_ITEM = "remove <item>";
   private static final String UDALIT_ITEM_SPISKA = "Удалить предмет из списка";
   private static final String LIST6 = "list";
   private static final String POKAZAT_VYBRANNYE_ITEMS2 = "Показать выбранные предметы";
   private static final String CLEAR6 = "clear";
   private static final String OCHISTIT_LIST_PREDMETOV = "Очистить список предметов";
   private static final String NASTRAIVAET_ITEM_DLYA = "Настраивает предмет для HeadSwap";
   private static final String POKAZAT_TEKUSCHIY_ITEM = "Показать текущий предмет";
   private static final String ADD = "add";
   private static final String DOBAVIT_ITEM_RUKI = "Добавить предмет из руки";
   private static final String REMOVE = "remove";
   private static final String UDALIT_TEKUSCHIY_ITEM = "Удалить текущий предмет";
   private static final String CLEAR7 = "clear";
   private static final String UDALIT_TEKUSCHIY_ITEM2 = "Удалить текущий предмет";
   private static final String LIST7 = "list";
   private static final String POKAZAT_TEKUSCHIY_ITEM2 = "Показать текущий предмет";
   private static final String NASTRAIVAET_PODSVETKU_BLOKOV = "Настраивает подсветку блоков и сущностей";
   private static final String ADD_BLOCK_ENTITY = "add <block|entity> <color>";
   private static final String text4 = "Добавить подсветку; цвет — имя или #RRGGBB";
   private static final String ADD_SHULKERS_COLOR = "add shulkers <color>";
   private static final String DOBAVIT_PODSVETKU_VSEKH = "Добавить подсветку всех шалкеров";
   private static final String REMOVE_BLOCK_ENTITY = "remove <block|entity>";
   private static final String UDALIT_BLOCK_ILI = "Удалить блок или сущность из подсветки";
   private static final String LIST8 = "list";
   private static final String POKAZAT_SETTINGS_BLOCKESP = "Показать настройки BlockESP";
   private static final String CLEAR8 = "clear";
   private static final String OCHISTIT_SETTINGS_BLOCKESP = "Очистить настройки BlockESP";
   private static final String UPRAVLYAET_FEYKOVYMI_IGROKAMI = "Управляет фейковыми игроками и их экипировкой";
   private static final String POKAZAT_FEYKOVYKH_IGROKOV = "Показать фейковых игроков";
   private static final String ADD_NAME2 = "add [name]";
   private static final String SOZDAT_FEYKOVOGO_IGROKA = "Создать фейкового игрока";
   private static final String REMOVE_NAME3 = "remove <name>";
   private static final String UDALIT_FEYKOVOGO_IGROKA = "Удалить фейкового игрока";
   private static final String EQUIP_NAME_SLOT = "equip <name> <slot> <item> [count]";
   private static final String NADET_ITEM_VYBRANNYY = "Надеть предмет в выбранный слот";
   private static final String GIVE_NAME_ITEM = "give <name> <item> [count]";
   private static final String DOBAVIT_ITEM_INVENTORY = "Добавить предмет в инвентарь";
   private static final String COPY_NAME = "copy <name>";
   private static final String SKOPIROVAT_EKIPIROVKU_IGROKA = "Скопировать экипировку на игрока";
   private static final String LIST9 = "list";
   private static final String POKAZAT_FEYKOVYKH_IGROKOV2 = "Показать фейковых игроков";
   private static final String CLEAR9 = "clear";
   private static final String UDALIT_VSEKH_FEYKOVYKH = "Удалить всех фейковых игроков";
   private static final String DOBAVLYAET_SOOBSCHENIYA_AFTER = "Добавляет сообщения после убийства для KillMessage";
   private static final String POKAZAT_KILL_SOOBSCHENIYA = "Показать kill-сообщения";
   private static final String ADD_TEXT = "add <text...>";
   private static final String DOBAVIT_MESSAGE_AFTER = "Добавить сообщение после убийства";
   private static final String REMOVE_INDEX = "remove <index>";
   private static final String UDALIT_MESSAGE_NOMERU = "Удалить сообщение по номеру";
   private static final String LIST10 = "list";
   private static final String POKAZAT_KILL_SOOBSCHENIYA2 = "Показать kill-сообщения";
   private static final String CLEAR10 = "clear";
   private static final String OCHISTIT_KILL_SOOBSCHENIYA = "Очистить kill-сообщения";
   private static final String DOBAVLYAET_SOOBSCHENIYA_AFTER2 = "Добавляет сообщения после сноса тотема для KillMessage";
   private static final String POKAZAT_SOOBSCHENIYA_AFTER = "Показать сообщения после сноса тотема";
   private static final String ADD_TEXT2 = "add <text...>";
   private static final String DOBAVIT_MESSAGE_AFTER2 = "Добавить сообщение после сноса тотема";
   private static final String REMOVE_INDEX2 = "remove <index>";
   private static final String UDALIT_MESSAGE_NOMERU2 = "Удалить сообщение по номеру";
   private static final String LIST11 = "list";
   private static final String POKAZAT_PT_SOOBSCHENIYA = "Показать pt-сообщения";
   private static final String CLEAR11 = "clear";
   private static final String OCHISTIT_PT_SOOBSCHENIYA = "Очистить pt-сообщения";
   private static final String OTPRAVLYAET_SOOBSCHENIYA_OBSCHIY = "Отправляет сообщения в общий IRC-чат клиента";
   private static final String MESSAGE = "<сообщение...>";
   private static final String text5 = "Отправить сообщение; модуль IRC должен быть включён";
   private static final String UPRAVLYAET_IRC_PATI = "Управляет IRC-пати и отправляет сообщения её участникам";
   private static final String CREATE_NAME_PASSWORD = "create <name> [password]";
   private static final String SOZDAT_PATI_NEOBYAZATELNYM = "Создать пати с необязательным паролем";
   private static final String JOIN_NAME_PASSWORD = "join <name> [password]";
   private static final String text6 = "Войти в пати; указать пароль, если он установлен";
   private static final String LEAVE = "leave";
   private static final String VYYTI_PATI = "Выйти из пати";
   private static final String DISBAND = "disband";
   private static final String RASPUSTIT_SVOYU_PATI = "Распустить свою пати";
   private static final String MESSAGE2 = "<сообщение...>";
   private static final String OTPRAVIT_MESSAGE_UCHASTNIKAM = "Отправить сообщение участникам пати";
   private static final String TRACE = "trace";
   private static final String POKAZAT_SOSTOYANIE_PODKLYUCHENIYA = "Показать состояние подключения и синхронизации пати";
   private static final String S = "\\s+";
   private static final String COMMAND_NE_NAYDENA = "Команда не найдена";

   private void register(CommandBase var1) {
      this.registerCommand(var1, var1.getText());

      for (String var5 : var1.getTexts()) {
         this.registerCommand(var1, var5);
      }

      DimasikClient.getDimasikClient().getEventBus().registerListener(var1);
   }

   @Generated
   public Consumer<Throwable> getConsumer() {
      return this.consumer;
   }

   public CommandManager() {
      WaypointManager.getManager().enable();
      this.registerCommand(new HelpCommand(), POKAZYVAET_LIST_VSEKH, createUsage("", POKAZAT_LIST_KOMAND));
      this.registerCommand(new RgExploitCommand(), VYDELYAET_REGION_AROUND, createUsage(NICKNAME_RADIUS, MINECRAFT_NIK_UCHASTNIKA));
      this.registerCommand(
         new ConfigCommand(),
         SOKHRANYAET_I_ZAGRUZHAET,
         createUsage(SAVEALL, SOKHRANIT_ALL_TEKUSCHIE),
         createUsage(LOADALL, ZAGRUZIT_ALL_OSNOVNYE),
         createUsage(SAVE_NAME, SOKHRANIT_POLZOVATELSKIY_KONFIG),
         createUsage(LOAD_NAME, ZAGRUZIT_POLZOVATELSKIY_KONFIG),
         createUsage(LOAD_NAME_MODULE, ZAGRUZIT_SETTINGS_ODNOGO),
         createUsage(REMOVE_NAME, UDALIT_POLZOVATELSKIY_KONFIG),
         createUsage(LIST, POKAZAT_SOKHRANENNYE_KONFIGI),
         createUsage(DIR, OTKRYT_PAPKU_KONFIGOV),
         createUsage(RESET, SBROSIT_SETTINGS_MODULEY)
      );
      this.registerCommand(new CustomNameCommand(), ZADAET_OTOBRAZHAEMYY_NIK, createUsage("", POKAZAT_TEKUSCHIY_OTOBRAZHAEMYY), createUsage(NIK, text), createUsage(OFF, SBROSIT_KASTOMNYY_NIK));
      this.registerCommand(new FriendCommand(), UPRAVLYAET_SPISKOM_FRIENDS, createUsage(ADD_NICK_FAKENAME, text2), createUsage(REMOVE_NICK, UDALIT_FRIEND), createUsage(LIST2, POKAZAT_FRIENDS_I), createUsage(CLEAR, OCHISTIT_LIST_FRIENDS));
      this.registerCommand(new TargetCommand(), FIKSIRUET_AURA_ODNOM, createUsage("", POKAZAT_TEKUSCHUYU_TARGET), createUsage(NIK2, ZAFIKSIROVAT_AURA_ONLY), createUsage(OFF2, SNYAT_FIKSATSIYU_TARGET));
      this.registerCommand(new MacroCommand(), SOZDAET_I_UDALYAET, createUsage(ADD_KEY_COMMAND, NAZNACHIT_VYPOLNENIE_KOMANDY), createUsage(REMOVE_KEY, UDALIT_MAKROS_KLAVISHI), createUsage(CLEAR2, UDALIT_ALL_MAKROSY));
      this.registerCommand(new VClipCommand(), PEREMESCHAET_IGROKA_VERTIKALI, createUsage(UP, PEREMESTITSYA_UP), createUsage(DOWN, PEREMESTITSYA_DOWN), createUsage(BLOCKS, PEREMESTITSYA_UKAZANNOE_CHISLO));
      this.registerCommand(
         new FakePlayerCommand(),
         PEREMESCHAET_IGROKA_K,
         createUsage(NICK, TELEPORTIROVATSYA_K_ZAGRUZHENNOMU),
         createUsage(X_Y_Z, TELEPORTIROVATSYA_KOORDINATAM),
         createUsage(RW_NICK, TELEPORTIROVAT_NOGI_BLIZHAYSHIY),
         createUsage(RW_X_Z, ZAPUSTIT_POSHAGOVYY_MARSHRUT),
         createUsage(STOP, OSTANOVIT_AKTIVNYY_MARSHRUT)
      );
      this.registerCommand(new HClipCommand(), PEREMESCHAET_IGROKA_GORIZONTALI, createUsage(DISTANCE, PEREMESTITSYA_FORWARD_RASSTOYANIE));
      this.registerCommand(
         new WaypointCommand(),
         UPRAVLYAET_SOKHRANENNYMI_TOCHKAMI,
         createUsage("", POKAZAT_SOKHRANENNYE_TOCHKI),
         createUsage(ADD_NAME, SOKHRANIT_TEKUSCHUYU_POZITSIYU),
         createUsage(ADD_NAME_X, SOKHRANIT_TOCHKU_UKAZANNYMI),
         createUsage(REMOVE_NAME2, UDALIT_TOCHKU),
         createUsage(DELETE_NAME, UDALIT_TOCHKU2),
         createUsage(LIST3, POKAZAT_SOKHRANENNYE_TOCHKI2),
         createUsage(CLEAR3, UDALIT_ALL_TOCHKI),
         createUsage(CLEARALL, UDALIT_ALL_TOCHKI2)
      );
      this.registerCommand(new GpsCommand(), USTANAVLIVAET_ILI_OTKLYUCHAET, createUsage(X_Z, USTANOVIT_GPS_COORDINATES), createUsage(INFO, POKAZAT_TEKUSCHUYU_TARGET2), createUsage(OFF3, OTKLYUCHIT_GPS));
      this.registerCommand(new BindCommand(), USTANAVLIVAET_BINDY_FUNKTSIY, createUsage(ADD_MODULE_KEY, NAZNACHIT_MODULYU_KLAVISHU), createUsage(REMOVE_MODULE_KEY, UDALIT_BIND_MODULYU), createUsage(LIST4, POKAZAT_AKTIVNYE_BINDY), createUsage(CLEAR4, text3));
      this.registerCommand(new UnhookCommand(), VREMENNO_OTKLYUCHAET_KLIENT, createUsage("", OTKLYUCHIT_MODULES_KOMANDY));
      this.registerCommand(new GriefCommand(), PEREZAKHODIT_TEKUSCHIY_GRIF, createUsage("", NACHAT_PEREZAKHOD_TEKUSCHIY), createUsage(GRIEF, PEREZAYTI_UKAZANNYY_GRIF));
      this.registerCommand(new AutoContractCommand(), ZADAET_TARGET_DLYA, createUsage("", POKAZAT_TEKUSCHUYU_TARGET3), createUsage(NICKNAME, USTANOVIT_NIK_TARGET));
      this.registerCommand(new SellCommand(), ISCHET_ITEM_RUKE, createUsage("", NAYTI_ITEM_OSNOVNOY), createUsage(SELL, VYSTAVIT_DONATNYY_ITEM), createUsage(SELL_PROTSENT, VYSTAVIT_ITEM_SO));
      this.registerCommand(new WardenCommand(), UPRAVLYAET_SPISKOM_ANARKHIY, createUsage(ADD_ANARKHIYA, DOBAVIT_ANARKHIYU_LIST), createUsage(REMOVE_ANARKHIYA, UDALIT_ANARKHIYU_SPISKA), createUsage(LIST5, POKAZAT_LIST_ANARKHIY), createUsage(CLEAR5, OCHISTIT_LIST_ANARKHIY));
      this.registerCommand(
         new ChestStealerCommand(),
         NASTRAIVAET_LIST_PREDMETOV,
         createUsage("", POKAZAT_VYBRANNYE_ITEMS),
         createUsage(ADD_ITEM, DOBAVIT_ITEM_DLYA),
         createUsage(REMOVE_ITEM, UDALIT_ITEM_SPISKA),
         createUsage(LIST6, POKAZAT_VYBRANNYE_ITEMS2),
         createUsage(CLEAR6, OCHISTIT_LIST_PREDMETOV)
      );
      this.registerCommand(
         new HeadSwapCommand(),
         NASTRAIVAET_ITEM_DLYA,
         createUsage("", POKAZAT_TEKUSCHIY_ITEM),
         createUsage(ADD, DOBAVIT_ITEM_RUKI),
         createUsage(REMOVE, UDALIT_TEKUSCHIY_ITEM),
         createUsage(CLEAR7, UDALIT_TEKUSCHIY_ITEM2),
         createUsage(LIST7, POKAZAT_TEKUSCHIY_ITEM2)
      );
      this.registerCommand(
         new BlockEspCommand(),
         NASTRAIVAET_PODSVETKU_BLOKOV,
         createUsage(ADD_BLOCK_ENTITY, text4),
         createUsage(ADD_SHULKERS_COLOR, DOBAVIT_PODSVETKU_VSEKH),
         createUsage(REMOVE_BLOCK_ENTITY, UDALIT_BLOCK_ILI),
         createUsage(LIST8, POKAZAT_SETTINGS_BLOCKESP),
         createUsage(CLEAR8, OCHISTIT_SETTINGS_BLOCKESP)
      );
      this.registerCommand(
         new FakePlayerSpawnCommand(),
         UPRAVLYAET_FEYKOVYMI_IGROKAMI,
         createUsage("", POKAZAT_FEYKOVYKH_IGROKOV),
         createUsage(ADD_NAME2, SOZDAT_FEYKOVOGO_IGROKA),
         createUsage(REMOVE_NAME3, UDALIT_FEYKOVOGO_IGROKA),
         createUsage(EQUIP_NAME_SLOT, NADET_ITEM_VYBRANNYY),
         createUsage(GIVE_NAME_ITEM, DOBAVIT_ITEM_INVENTORY),
         createUsage(COPY_NAME, SKOPIROVAT_EKIPIROVKU_IGROKA),
         createUsage(LIST9, POKAZAT_FEYKOVYKH_IGROKOV2),
         createUsage(CLEAR9, UDALIT_VSEKH_FEYKOVYKH)
      );
      this.registerCommand(
         new KillMessageCommand(),
         DOBAVLYAET_SOOBSCHENIYA_AFTER,
         createUsage("", POKAZAT_KILL_SOOBSCHENIYA),
         createUsage(ADD_TEXT, DOBAVIT_MESSAGE_AFTER),
         createUsage(REMOVE_INDEX, UDALIT_MESSAGE_NOMERU),
         createUsage(LIST10, POKAZAT_KILL_SOOBSCHENIYA2),
         createUsage(CLEAR10, OCHISTIT_KILL_SOOBSCHENIYA)
      );
      this.registerCommand(
         new PtMessageCommand(),
         DOBAVLYAET_SOOBSCHENIYA_AFTER2,
         createUsage("", POKAZAT_SOOBSCHENIYA_AFTER),
         createUsage(ADD_TEXT2, DOBAVIT_MESSAGE_AFTER2),
         createUsage(REMOVE_INDEX2, UDALIT_MESSAGE_NOMERU2),
         createUsage(LIST11, POKAZAT_PT_SOOBSCHENIYA),
         createUsage(CLEAR11, OCHISTIT_PT_SOOBSCHENIYA)
      );
      this.registerCommand(new IrcCommand(), OTPRAVLYAET_SOOBSCHENIYA_OBSCHIY, createUsage(MESSAGE, text5));
      this.registerCommand(
         new PartyCommand(),
         UPRAVLYAET_IRC_PATI,
         createUsage(CREATE_NAME_PASSWORD, SOZDAT_PATI_NEOBYAZATELNYM),
         createUsage(JOIN_NAME_PASSWORD, text6),
         createUsage(LEAVE, VYYTI_PATI),
         createUsage(DISBAND, RASPUSTIT_SVOYU_PATI),
         createUsage(MESSAGE2, OTPRAVIT_MESSAGE_UCHASTNIKAM),
         createUsage(TRACE, POKAZAT_SOSTOYANIE_PODKLYUCHENIYA)
      );
      this.forEach(this::register);
   }

   private CommandBase findCommand(String var1) {
      String var2 = var1.split(S, 2)[0];

      for (CommandBase var4 : this) {
         if (var2.equals(var4.getText())) {
            return var4;
         }

         for (String var8 : var4.getTexts()) {
            if (var2.equals(var8)) {
               return var4;
            }
         }
      }

      return null;
   }

   public boolean hasCommand(String var1) {
      String var2 = var1.startsWith(this.character.toString()) ? var1.substring(1) : var1;
      return this.findCommand(var2) != null;
   }

   private static CommandBase.CommandUsage createUsage(String var0, String var1) {
      return new CommandBase.CommandUsage(var0, var1);
   }

   @Generated
   public void setCharacter(Character var1) {
      this.character = var1;
   }

   @Generated
   public Character getCharacter() {
      return this.character;
   }

   private void registerCommand(CommandBase var1, String var2, CommandBase.CommandUsage... var3) {
      var1.setText2(var2);
      var1.setUsages(var3);
      this.add(var1);
   }

   public void handleCommand(String var1) {
      try {
         if (DimasikClient.getDimasikClient().getClientManagerRegistry().getManager8().getEnabled2()) {
            return;
         }

         if (!var1.startsWith(this.character.toString())) {
            return;
         }

         var1 = var1.substring(1);
         if (var1.isEmpty()) {
            return;
         }

         try {
            this.commandDispatcher.execute(var1, null);
         } catch (CommandSyntaxException var4) {
            CommandBase var3 = this.findCommand(var1);
            if (var3 == null) {
               ChatUtil.sendChatMessage(COMMAND_NE_NAYDENA);
            } else {
               var3.executeCommand(this.character.toString());
            }
         }
      } catch (Throwable var5) {
         this.consumer.accept(var5);
      }
   }

   @Generated
   public CommandDispatcher<ClientSuggestionProvider> getCommandDispatcher() {
      return this.commandDispatcher;
   }

   private void registerCommand(CommandBase var1, String var2) {
      LiteralArgumentBuilder var3 = var1.literal(var2);
      var1.build(var3);
      var1.addHelp(var3, () -> this.character.toString());
      this.commandDispatcher.register(var3);
   }
}
