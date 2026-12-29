package p000;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class YD0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f18418a = new ConcurrentHashMap();

    /* renamed from: a */
    public static final String m8480a(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        ConcurrentHashMap concurrentHashMap = f18418a;
        String str = (String) concurrentHashMap.get(xd0);
        if (str != null) {
            return str;
        }
        String name = AbstractC13019s81.m34065H(xd0).getName();
        concurrentHashMap.put(xd0, name);
        return name;
    }
}
