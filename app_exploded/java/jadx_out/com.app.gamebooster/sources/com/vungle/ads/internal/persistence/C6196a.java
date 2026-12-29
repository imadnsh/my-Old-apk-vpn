package com.vungle.ads.internal.persistence;

import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.util.PathProvider;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.persistence.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6196a {
    /* renamed from: a */
    public final synchronized FilePreferences m28194a(C5940j c5940j, PathProvider pathProvider, String str) {
        ConcurrentHashMap concurrentHashMap;
        Object obj;
        Object putIfAbsent;
        try {
            AbstractC10379bz0.m10865q(c5940j, "ioExecutor");
            AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
            AbstractC10379bz0.m10865q(str, "filename");
            concurrentHashMap = FilePreferences.f42365e;
            obj = concurrentHashMap.get(str);
            if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(str, (obj = new FilePreferences(c5940j, pathProvider, str, 0)))) != null) {
                obj = putIfAbsent;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (FilePreferences) obj;
    }
}
