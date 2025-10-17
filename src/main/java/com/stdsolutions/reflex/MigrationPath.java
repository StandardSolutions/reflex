package com.stdsolutions.reflex;

import java.nio.file.Path;

public interface MigrationPath {

    Path value();

    boolean isClasspath();

    boolean isFileSystem();
}