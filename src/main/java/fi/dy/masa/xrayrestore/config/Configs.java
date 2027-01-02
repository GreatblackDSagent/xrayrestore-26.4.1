package fi.dy.masa.xrayrestore.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.config.IConfigHandler;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigColor;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import fi.dy.masa.malilib.config.options.ConfigStringList;
import fi.dy.masa.malilib.util.FileUtils;
import fi.dy.masa.malilib.util.data.json.JsonUtils;
import fi.dy.masa.xrayrestore.Reference;

public class Configs implements IConfigHandler {
    private static final String CONFIG_FILE_NAME = Reference.MOD_ID + ".json";
    private static final String GENERIC_KEY = Reference.MOD_ID + ".config.generic";

    public static class Generic {
        public static final ConfigBoolean XRAY_RESTORE_ENABLED = new ConfigBoolean("xrayRestoreEnabled", true).apply(GENERIC_KEY);
        public static final ConfigBoolean AUTO_RECONNECT_ENABLED = new ConfigBoolean("autoReconnectEnabled", false).apply(GENERIC_KEY);
        public static final ConfigInteger AUTO_RECONNECT_INTERVAL_SECONDS = new ConfigInteger("autoReconnectIntervalSeconds", 5, 1, 300).apply(GENERIC_KEY);
        public static final ConfigBoolean CONTAINER_INTERACTION_ENABLED = new ConfigBoolean("containerInteractionEnabled", false).apply(GENERIC_KEY);
        public static final ConfigBoolean CONTAINER_HIGHLIGHT_ENABLED = new ConfigBoolean("containerHighlightEnabled", false).apply(GENERIC_KEY);
        public static final ConfigColor CONTAINER_HIGHLIGHT_COLOR = new ConfigColor("containerHighlightColor", "#FFFFC000").apply(GENERIC_KEY);
        public static final ConfigStringList CONTAINER_WHITELIST = new ConfigStringList("containerWhitelist", ImmutableList.of()).apply(GENERIC_KEY);
        public static final ConfigStringList CONTAINER_BLACKLIST = new ConfigStringList("containerBlacklist", ImmutableList.of()).apply(GENERIC_KEY);

        public static final List<IConfigBase> OPTIONS = List.of(
                XRAY_RESTORE_ENABLED,
                AUTO_RECONNECT_ENABLED,
                AUTO_RECONNECT_INTERVAL_SECONDS,
                CONTAINER_INTERACTION_ENABLED,
                CONTAINER_HIGHLIGHT_ENABLED,
                CONTAINER_HIGHLIGHT_COLOR,
                CONTAINER_WHITELIST,
                CONTAINER_BLACKLIST
        );
    }

    public static final List<IConfigBase> OPTIONS = Generic.OPTIONS;

    public static void loadFromFile() {
        Path configFile = FileUtils.getConfigDirectory().resolve(CONFIG_FILE_NAME);
        if (!Files.exists(configFile) || !Files.isReadable(configFile)) {
            return;
        }
        JsonElement element = JsonUtils.parseJsonFile(configFile);
        if (element != null && element.isJsonObject()) {
            JsonObject root = element.getAsJsonObject();
            ConfigUtils.readConfigBase(root, "Generic", Generic.OPTIONS);
        }
    }

    public static void saveToFile() {
        Path dir = FileUtils.getConfigDirectory();
        if (!Files.exists(dir)) {
            FileUtils.createDirectoriesIfMissing(dir);
        }
        if (!Files.isDirectory(dir)) {
            return;
        }
        JsonObject root = new JsonObject();
        ConfigUtils.writeConfigBase(root, "Generic", Generic.OPTIONS);
        JsonUtils.writeJsonToFile(root, dir.resolve(CONFIG_FILE_NAME));
    }

    @Override
    public void load() {
        loadFromFile();
    }

    @Override
    public void save() {
        saveToFile();
    }
}
