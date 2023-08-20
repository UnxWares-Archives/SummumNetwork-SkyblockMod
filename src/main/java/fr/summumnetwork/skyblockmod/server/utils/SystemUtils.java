package fr.summumnetwork.skyblockmod.server.utils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;

import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

public class SystemUtils {

    private static final MBeanServer BEAN_SERVER;
    private static final ObjectName OS_OBJECT;

    private static boolean logCpuError = true;

    static {
        try {
            BEAN_SERVER = ManagementFactory.getPlatformMBeanServer();
            OS_OBJECT = ObjectName.getInstance("java.lang:type=OperatingSystem");
        } catch (MalformedObjectNameException e) {
            throw new RuntimeException(e);
        }
    }

    private SystemUtils() {
        throw new UnsupportedOperationException();
    }

    public static double getCpuUsage() {
        try {
            return (double) BEAN_SERVER.getAttribute(OS_OBJECT, "ProcessCpuLoad") * 100.0;
        } catch (Throwable t) {
            logCpuError = false;
            SkyblockMod.LOGGER.warn("Unable to retrieve CPU usage", t);
        }
        return -1;
    }

    public static double getMemoryUsage() {
        return (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0 / 1024.0;
    }
}
