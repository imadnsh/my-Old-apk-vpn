package p000;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: Br */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0121Br {
    /* renamed from: a */
    public static InputStream m881a(String str) {
        AbstractC10379bz0.m10865q(str, "path");
        ClassLoader classLoader = C0121Br.class.getClassLoader();
        if (classLoader == null) {
            return ClassLoader.getSystemResourceAsStream(str);
        }
        URL resource = classLoader.getResource(str);
        if (resource == null) {
            return null;
        }
        URLConnection openConnection = resource.openConnection();
        openConnection.setUseCaches(false);
        return openConnection.getInputStream();
    }
}
