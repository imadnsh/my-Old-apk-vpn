package io.sentry;

import io.sentry.protocol.C7307w;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7360t1 {

    /* renamed from: a */
    public final C7307w f49343a;

    /* renamed from: b */
    public final C7307w f49344b;

    /* renamed from: c */
    public final ConcurrentHashMap f49345c;

    /* renamed from: d */
    public final File f49346d;

    /* renamed from: e */
    public final double f49347e;

    /* renamed from: f */
    public final String f49348f = "android";

    /* renamed from: g */
    public String f49349g;

    public C7360t1(C7307w c7307w, C7307w c7307w2, Map map, File file, AbstractC7120b2 abstractC7120b2) {
        this.f49343a = c7307w;
        this.f49344b = c7307w2;
        this.f49345c = new ConcurrentHashMap(map);
        this.f49346d = file;
        this.f49347e = abstractC7120b2.mo30442d() / 1.0E9d;
    }
}
