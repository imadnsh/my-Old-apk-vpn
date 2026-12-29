package io.sentry.util;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.sentry.C6826L;
import io.sentry.C6864U2;
import io.sentry.C6878Y0;
import io.sentry.C7125c;
import io.sentry.C7230k2;
import io.sentry.C7252n1;
import io.sentry.C7319r2;
import io.sentry.C7414w;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6934a0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.hints.InterfaceC7187b;
import io.sentry.hints.InterfaceC7189d;
import io.sentry.protocol.C7273C;
import io.sentry.protocol.C7275E;
import io.sentry.protocol.C7306v;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC8323vk;
import p000.GD0;
import p000.O02;

/* renamed from: io.sentry.util.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7386b {

    /* renamed from: a */
    public static final String[] f49414a = new String[0];

    /* renamed from: a */
    public static void m31260a(String str) {
        C7319r2.m31227d().m31228a(str);
    }

    /* renamed from: b */
    public static O02 m31261b(O02 o02) {
        if (((Double) o02.f10595c) != null) {
            return o02;
        }
        return new O02((Boolean) o02.f10593a, (Double) o02.f10594b, m31262c((Boolean) o02.f10593a, null, (Double) o02.f10594b), (Boolean) o02.f10596d, (Double) o02.f10597e);
    }

    /* renamed from: c */
    public static Double m31262c(Boolean bool, Double d, Double d2) {
        if (d != null) {
            return d;
        }
        double m31300c = AbstractC7399o.m31303a().m31300c();
        if (d2 == null || bool == null) {
            return Double.valueOf(m31300c);
        }
        if (bool.booleanValue()) {
            return Double.valueOf(d2.doubleValue() * m31300c);
        }
        return Double.valueOf(((1.0d - d2.doubleValue()) * m31300c) + d2.doubleValue());
    }

    /* renamed from: d */
    public static ClassLoader m31263d(ClassLoader classLoader) {
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader != null ? contextClassLoader : ClassLoader.getSystemClassLoader();
    }

    /* renamed from: e */
    public static boolean m31264e(File file) {
        return file.isDirectory() || file.mkdirs() || file.isDirectory();
    }

    /* renamed from: f */
    public static C6826L m31265f(Object obj) {
        C6826L c6826l = new C6826L();
        c6826l.m30526d(obj, "sentry:typeCheckHint");
        return c6826l;
    }

    /* renamed from: g */
    public static boolean m31266g(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file2 : listFiles) {
            if (!m31266g(file2)) {
                return false;
            }
        }
        return file.delete();
    }

    /* renamed from: h */
    public static C7125c m31267h(C7125c c7125c, Boolean bool, Double d, Double d2) {
        if (c7125c == null) {
            c7125c = new C7125c(C6878Y0.f47582a);
        }
        if (c7125c.f48589d == null) {
            Double d3 = c7125c.f48588c;
            if (d3 != null) {
                d = d3;
            }
            Double m31262c = m31262c(bool, d2, d);
            if (c7125c.f48591f) {
                c7125c.f48589d = m31262c;
            }
        }
        if (c7125c.f48591f && c7125c.f48592g) {
            c7125c.f48591f = false;
        }
        return c7125c;
    }

    /* renamed from: i */
    public static boolean m31268i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: j */
    public static void m31269j(SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.getProfilingTracesDirPath() != null) {
            return;
        }
        File file = new File(System.getProperty("java.io.tmpdir"), "sentry_profiling_traces");
        if (file.mkdirs() || file.exists()) {
            sentryAndroidOptions.setProfilingTracesDirPath(file.getAbsolutePath());
        } else {
            throw new IllegalArgumentException("Creating a fallback directory for profiling failed in " + file.getAbsolutePath());
        }
    }

    /* renamed from: k */
    public static boolean m31270k(C6826L c6826l, Class cls) {
        return cls.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
    }

    /* renamed from: l */
    public static byte[] m31271l(InputStream inputStream, long j) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                long j2 = 0;
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArray;
                    }
                    j2 += read;
                    if (j2 > j) {
                        throw new IOException(String.format("Reading input failed, because %d read bytes is bigger than the maximum allowed size of %d bytes.", Long.valueOf(j2), Long.valueOf(j)));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: m */
    public static boolean m31272m(C6826L c6826l) {
        return Boolean.TRUE.equals(c6826l.m30525c(Boolean.class, "sentry:isFromHybridSdk"));
    }

    /* renamed from: n */
    public static boolean m31273n(C7230k2 c7230k2, SentryAndroidOptions sentryAndroidOptions) {
        return AbstractC7388d.m31288b(sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getLogger(), c7230k2) <= 1048576;
    }

    /* renamed from: o */
    public static boolean m31274o(Double d, boolean z) {
        return d == null ? z : !d.isNaN() && d.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d.doubleValue() <= 1.0d;
    }

    /* renamed from: p */
    public static void m31275p(Class cls, Object obj, ILogger iLogger) {
        iLogger.mo30505i(EnumC7361t2.DEBUG, "%s is not %s", obj != null ? obj.getClass().getCanonicalName() : "Hint", cls.getCanonicalName());
    }

    /* renamed from: q */
    public static ConcurrentHashMap m31276q(Map map) {
        if (map == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: r */
    public static byte[] m31277r(String str, long j) {
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException(AbstractC8323vk.m35203n("File '", file.getName(), "' doesn't exists"));
        }
        if (!file.isFile()) {
            throw new IOException(AbstractC8323vk.m35203n("Reading path ", str, " failed, because it's not a file."));
        }
        if (!file.canRead()) {
            throw new IOException(AbstractC8323vk.m35203n("Reading the item ", str, " failed, because can't read the file."));
        }
        if (file.length() > j) {
            throw new IOException(String.format("Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", str, Long.valueOf(file.length()), Long.valueOf(j)));
        }
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            try {
                byte[] m31271l = m31271l(bufferedInputStream, j);
                bufferedInputStream.close();
                fileInputStream.close();
                return m31271l;
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: s */
    public static String m31278s(File file) {
        if (!file.exists() || !file.isFile() || !file.canRead()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                sb.append(readLine2);
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: t */
    public static void m31279t(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: u */
    public static void m31280u(Throwable th) {
        if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof LinkageError)) {
            throw ((Error) th);
        }
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: v */
    public static boolean m31281v(C6826L c6826l) {
        return !(InterfaceC7189d.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) || InterfaceC7187b.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"))) || C6934a0.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
    }

    /* renamed from: w */
    public static boolean m31282w(C6864U2 c6864u2, SentryAndroidOptions sentryAndroidOptions, boolean z) {
        boolean z2 = AbstractC7395k.f49425a;
        if (!z2 && (sentryAndroidOptions.getVersionDetector() instanceof C7252n1)) {
            sentryAndroidOptions.setVersionDetector(new C7414w(sentryAndroidOptions, 1));
        }
        if (!sentryAndroidOptions.getVersionDetector().mo31190a()) {
            return !z || c6864u2 == null || sentryAndroidOptions.isForceInit() || c6864u2.getInitPriority().ordinal() <= sentryAndroidOptions.getInitPriority().ordinal();
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", new Object[0]);
        throw new IllegalStateException(AbstractC8323vk.m35203n("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See ", z2 ? "https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions" : "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions", " for more details."));
    }

    /* renamed from: x */
    public static void m31283x(C7230k2 c7230k2, SentryAndroidOptions sentryAndroidOptions) {
        ArrayList m31151d = c7230k2.m31151d();
        if (m31151d != null) {
            Iterator it = m31151d.iterator();
            while (it.hasNext()) {
                C7273C c7273c = ((C7306v) it.next()).f49156e;
                if (c7273c != null) {
                    m31284y(c7273c, c7230k2, sentryAndroidOptions, "Truncated exception stack frames of event %s");
                }
            }
        }
        ArrayList m31152e = c7230k2.m31152e();
        if (m31152e != null) {
            Iterator it2 = m31152e.iterator();
            while (it2.hasNext()) {
                C7273C c7273c2 = ((C7275E) it2.next()).f48956i;
                if (c7273c2 != null) {
                    m31284y(c7273c2, c7230k2, sentryAndroidOptions, "Truncated thread stack frames for event %s");
                }
            }
        }
    }

    /* renamed from: y */
    public static void m31284y(C7273C c7273c, C7230k2 c7230k2, C6864U2 c6864u2, String str) {
        List list = c7273c.f48942a;
        if (list == null || list.size() <= 500) {
            return;
        }
        ArrayList arrayList = new ArrayList(500);
        arrayList.addAll(list.subList(0, 250));
        arrayList.addAll(list.subList(list.size() - 250, list.size()));
        c7273c.f48942a = arrayList;
        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, str, c7230k2.f47583a);
    }

    /* renamed from: z */
    public static CopyOnWriteArrayList m31285z(CopyOnWriteArrayList copyOnWriteArrayList) {
        ArrayList arrayList = new ArrayList();
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
        }
        return new CopyOnWriteArrayList(arrayList);
    }
}
