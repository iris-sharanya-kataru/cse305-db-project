package listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import dao.DBConnection;

public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Server started. Initializing database...");
        DBConnection.createDatabaseIfNotExists();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Cleanup if necessary
    }
}
