package p000;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Model.ServerInfo;
import com.speedchecker.android.sdk.Public.Model.ServersPickModel;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.HttpUrl;

/* renamed from: wx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13802wx2 {

    /* renamed from: a */
    public static long f60036a;

    /* renamed from: a */
    public static Config m35549a(Context context, Location location) {
        Config config = null;
        try {
            context = context.getApplicationContext();
            config = Dz2.m1692h(context).m1696B();
            if (config != null) {
                EDebug.m27038l("ConfigUtils::getConfig(): Load Config from the SharedPref");
                long m1700f = Dz2.m1692h(context).m1700f("SPROBE_CONFIG_LAST_REQUEST_TIME_KEY", 0L);
                EDebug.m27039l("PREF:getConfigLastRequestTime: %d", Long.valueOf(m1700f));
                if ((config.getCheckInterval() * 1000) + m1700f < System.currentTimeMillis()) {
                    EDebug.m27038l("ConfigUtils::getConfig(): Old config. Need to refresh");
                    config = m35553e(context, location);
                }
            } else {
                EDebug.m27038l("ConfigUtils::getConfig(): Load Config from the server");
                Dz2 m1692h = Dz2.m1692h(context);
                m1692h.getClass();
                EDebug.m27038l("PREF:getConfigNotFoundLastTimestamp");
                if (m1692h.m1700f("SPROBE_CONFIG_NOT_FOUND_LAST_TIMESTAMP_KEY", 0L) + 86400000 < System.currentTimeMillis()) {
                    config = m35553e(context, location);
                }
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (config != null) {
            try {
                if (config.getSettings() != null && config.getSettings().getLocationHelper() != null) {
                    int minAccuracy = config.getSettings().getLocationHelper().getMinAccuracy(context);
                    int maxAccuracy = config.getSettings().getLocationHelper().getMaxAccuracy(context);
                    int intValue = config.getSettings().getLocationHelper().getMaxValidTimeMs(context).intValue();
                    Dz2.m1692h(context.getApplicationContext()).m1706p("LOCATION_HELPER_TIMEOUT", config.getSettings().getLocationHelper().getLocationTimeout(context).intValue());
                    Dz2.m1692h(context.getApplicationContext()).m1705o("LOCATION_HELPER_MIN_VALID_ACCURACY", minAccuracy);
                    Dz2.m1692h(context.getApplicationContext()).m1705o("LOCATION_HELPER_MAX_VALID_ACCURACY", maxAccuracy);
                    Dz2.m1692h(context.getApplicationContext()).m1706p("LOCATION_HELPER_MAX_VALID_TIME_MS", intValue);
                }
            } catch (Exception e2) {
                EDebug.m27040l(e2);
            }
        }
        return config;
    }

    /* renamed from: b */
    public static ServerInfo m35550b() {
        ServerInfo serverInfo = new ServerInfo();
        serverInfo.f41264ID = 0;
        serverInfo.download = "https://uk.loadingtest.com";
        serverInfo.upload = "https://uk.loadingtest.com/upload.php?";
        serverInfo.ping = "https://uk.loadingtest.com/latency.gif?";
        serverInfo.Server = "Cloudflare";
        return serverInfo;
    }

    /* renamed from: c */
    public static String m35551c(Context context) {
        String m1701i;
        boolean z;
        try {
            m1701i = Dz2.m1692h(context).m1701i("key_send_results_url", "");
            int length = m1701i.length();
            z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                int codePointAt = m1701i.codePointAt(i);
                if (!Character.isWhitespace(codePointAt)) {
                    break;
                }
                i += Character.charCount(codePointAt);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (!z) {
            return m1701i;
        }
        Config m35549a = m35549a(context, null);
        if (m35549a != null && m35549a.getSettings() != null && m35549a.getSettings().getSendingResults() != null && m35549a.getSettings().getSendingResults().getUrl(context) != null && !m35549a.getSettings().getSendingResults().getUrl(context).isEmpty()) {
            return m35549a.getSettings().getSendingResults().getUrl(context);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0251  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap m35552d(android.content.Context r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13802wx2.m35552d(android.content.Context, java.lang.String):java.util.HashMap");
    }

    /* renamed from: e */
    public static Config m35553e(Context context, Location location) {
        if (context == null) {
            EDebug.m27038l("ConfigUtils::getConfigFromTheServer(): context == null");
            return null;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            EDebug.m27038l("ConfigUtils::getConfigFromTheServer(): CONFIG DOWNLOAD IN UI THREAD!");
            return null;
        }
        if (System.currentTimeMillis() - f60036a < 60000) {
            EDebug.m27038l("ConfigUtils::Skip load config too often");
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        f60036a = System.currentTimeMillis();
        try {
            String str = AbstractC10684dr2.m28923a(applicationContext).f60834o;
            try {
                HashMap m35552d = m35552d(applicationContext, Ur2.m7437f(applicationContext, location));
                if (!m35552d.isEmpty()) {
                    HttpUrl.Builder newBuilder = HttpUrl.parse(str).newBuilder(str);
                    for (String str2 : m35552d.keySet()) {
                        newBuilder.addQueryParameter(str2, (String) m35552d.get(str2));
                    }
                    str = newBuilder.build().getUrl();
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            Config body = Tw2.m7164a().f15095a.m7194a(str).execute().body();
            if (body == null) {
                EDebug.m27038l("ConfigUtils::getConfigFromTheServer():config == null");
            } else {
                Dz2 m1692h = Dz2.m1692h(applicationContext);
                long currentTimeMillis = System.currentTimeMillis();
                m1692h.getClass();
                EDebug.m27039l("PREF:setConfigLastRequestTime: %d", Long.valueOf(currentTimeMillis));
                m1692h.m1706p("SPROBE_CONFIG_LAST_REQUEST_TIME_KEY", currentTimeMillis);
                Dz2 m1692h2 = Dz2.m1692h(applicationContext);
                m1692h2.getClass();
                try {
                    String m7080j = new C9696Ti0().m7080j(body);
                    EDebug.m27039l("PREF:setGeofenceConfig: %s", m7080j);
                    m1692h2.m1707q("SPROBE_GEOFENCE_CONFIG_KEY", m7080j);
                } catch (Throwable th) {
                    Dz2.m1694l(th);
                }
            }
            return body;
        } catch (Exception e2) {
            EDebug.m27040l(e2);
            return null;
        }
    }

    /* renamed from: f */
    public static ServersPickModel m35554f() {
        HttpURLConnection httpURLConnection;
        ServersPickModel serversPickModel = new ServersPickModel();
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL("https://uk.loadingtest.com/image1.jpg?ts=check&sdk=4.2.299").openConnection();
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.getInputStream().close();
            for (String str : httpURLConnection.getHeaderField("SC-Settings").split(";")) {
                if (str.startsWith("dd")) {
                    String[] split = str.substring(3).split(",");
                    serversPickModel.downloadServers = new ArrayList();
                    for (String str2 : split) {
                        serversPickModel.downloadServers.add(Integer.valueOf(Integer.parseInt(str2)));
                    }
                }
                if (str.startsWith("pd")) {
                    String[] split2 = str.substring(3).split(",");
                    serversPickModel.pingServers = new ArrayList();
                    for (String str3 : split2) {
                        serversPickModel.pingServers.add(Integer.valueOf(Integer.parseInt(str3)));
                    }
                }
                if (str.startsWith("ud")) {
                    String[] split3 = str.substring(3).split(",");
                    serversPickModel.uploadServers = new ArrayList();
                    for (String str4 : split3) {
                        serversPickModel.uploadServers.add(Integer.valueOf(Integer.parseInt(str4)));
                    }
                }
            }
            httpURLConnection.disconnect();
            return serversPickModel;
        } catch (Exception unused2) {
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return serversPickModel;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* renamed from: g */
    public static List m35555g(Context context) {
        Dz2 m1692h = Dz2.m1692h(context);
        m1692h.getClass();
        List list = null;
        try {
            String m1701i = m1692h.m1701i("ServerListConfigKey", "");
            if (!m1701i.isEmpty()) {
                list = (List) new C9696Ti0().m7075e(m1701i, new C12667pz2().getType());
            }
        } catch (Throwable unused) {
        }
        if (list == null) {
            return m35556h(context);
        }
        if (Dz2.m1692h(context).m1700f("ServerListLastRequestTime", 0L) + 86400000 >= System.currentTimeMillis()) {
            return list;
        }
        EDebug.m27038l("ConfigUtils::getConfig(): Old server list. Need to refresh");
        return m35556h(context);
    }

    /* renamed from: h */
    public static List m35556h(Context context) {
        try {
            List<ServerInfo> body = Tw2.m7164a().f15095a.m7197b("https://sdkconfig.speedcheckerapi.com/alt-server-list.json").execute().body();
            if (body != null) {
                Dz2.m1692h(context).m1706p("ServerListLastRequestTime", System.currentTimeMillis());
                Dz2 m1692h = Dz2.m1692h(context);
                m1692h.getClass();
                try {
                    m1692h.m1707q("ServerListConfigKey", new C9696Ti0().m7080j(body));
                } catch (Throwable unused) {
                }
            }
            return body;
        } catch (Exception unused2) {
            return null;
        }
    }
}
