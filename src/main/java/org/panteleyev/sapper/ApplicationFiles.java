// Copyright © 2024-2026 Petr Panteleyev
// SPDX-License-Identifier: BSD-2-Clause
package org.panteleyev.sapper;

import org.panteleyev.freedesktop.directory.XDGBaseDirectory;
import org.panteleyev.functional.Result;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import static org.panteleyev.freedesktop.Utility.isLinux;

public class ApplicationFiles {
    private static final String PACKAGE_NAME = "panteleyev.org";
    private static final String APP_NAME = "Sapper";

    public enum AppFile {
        SETTINGS("settings.xml"),
        SCORES("scores.xml");

        static final Set<AppFile> CONFIG_FILES = Set.of(
                SETTINGS
        );

        static final Set<AppFile> DATA_FILES = Set.of(
                SCORES
        );

        private final String fileName;

        AppFile(String fileName) {
            this.fileName = fileName;
        }

        public String getFileName() {
            return fileName;
        }
    }

    private final Path configDirectory;
    private final Path dataDirectory;

    private final Map<AppFile, Path> fileMap = new EnumMap<>(AppFile.class);

    private static final ApplicationFiles FILES = new ApplicationFiles();

    public static ApplicationFiles files() {
        return FILES;
    }

    private ApplicationFiles() {
        if (isLinux()) {
            configDirectory = XDGBaseDirectory.getConfigHome()
                    .resolve(PACKAGE_NAME)
                    .resolve(APP_NAME);
            dataDirectory = XDGBaseDirectory.getDataHome()
                    .resolve(PACKAGE_NAME)
                    .resolve(APP_NAME);
        } else {
            configDirectory = Path.of(System.getProperty("user.home"), ".sapper");
            dataDirectory = configDirectory;
        }

        for (var appFile : AppFile.CONFIG_FILES) {
            fileMap.put(appFile, configDirectory.resolve(appFile.getFileName()));
        }
        for (var appFile : AppFile.DATA_FILES) {
            fileMap.put(appFile, dataDirectory.resolve(appFile.getFileName()));
        }
    }

    public Result<Void> initialize() {
        try {
            initDirectory(configDirectory, "Application");
            initDirectory(dataDirectory, "Data");
            return Result.empty();
        } catch (Exception ex) {
            return Result.failure(ex);
        }
    }

    public Result<Void> write(AppFile appFile, Consumer<OutputStream> fileConsumer) {
        try (var out = Files.newOutputStream(fileMap.get(appFile))) {
            fileConsumer.accept(out);
            return Result.empty();
        } catch (Exception ex) {
            return Result.failure(ex);
        }
    }

    public Result<Void> read(AppFile appFile, Consumer<InputStream> fileConsumer) {
        var file = fileMap.get(appFile);
        if (!Files.exists(file)) {
            return Result.failure(new FileNotFoundException());
        }

        try (var in = Files.newInputStream(file)) {
            fileConsumer.accept(in);
            return Result.empty();
        } catch (Exception ex) {
            return Result.failure(ex);
        }
    }

    private static void initDirectory(Path path, String name) {
        try {
            Files.createDirectories(path);
        } catch (FileAlreadyExistsException ex) {
            // Do nothing
        } catch (IOException ex) {
            throw new RuntimeException(name + " directory cannot be created");
        }
    }
}
