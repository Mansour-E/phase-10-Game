module de.sep.gruppe04 {
    requires de.sep.gruppe04.phase10shared;
    requires java.logging;
    requires java.rmi;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;
    requires de.mkammerer.argon2;
    requires de.mkammerer.argon2.nolibs;
    requires org.mariadb.jdbc;

    exports de.sep.gruppe04.database;
    exports de.sep.gruppe04.implementations;
    exports de.sep.gruppe04.objects;
    exports de.sep.gruppe04.utils;
    exports de.sep.gruppe04.utils.threads;
}