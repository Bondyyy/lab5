package vn.edu.uit.lab5.config;

public enum DatabaseType {
    QLSP("db-qlsp.properties"),
    QLKB("db-qlkb.properties");

    private final String propertiesFile;

    DatabaseType(String propertiesFile) {
        this.propertiesFile = propertiesFile;
    }

    public String getPropertiesFile() {
        return propertiesFile;
    }
}
