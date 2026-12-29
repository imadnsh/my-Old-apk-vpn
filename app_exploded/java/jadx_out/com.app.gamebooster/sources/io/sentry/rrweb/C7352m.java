package io.sentry.rrweb;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5672n;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.rrweb.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7352m extends AbstractC7341b implements InterfaceC6831M0 {

    /* renamed from: c */
    public String f49309c;

    /* renamed from: d */
    public int f49310d;

    /* renamed from: e */
    public long f49311e;

    /* renamed from: f */
    public long f49312f;

    /* renamed from: g */
    public String f49313g;

    /* renamed from: h */
    public String f49314h;

    /* renamed from: i */
    public int f49315i;

    /* renamed from: j */
    public int f49316j;

    /* renamed from: k */
    public int f49317k;

    /* renamed from: l */
    public String f49318l;

    /* renamed from: m */
    public int f49319m;

    /* renamed from: n */
    public int f49320n;

    /* renamed from: o */
    public int f49321o;

    /* renamed from: p */
    public HashMap f49322p;

    /* renamed from: q */
    public ConcurrentHashMap f49323q;

    /* renamed from: r */
    public ConcurrentHashMap f49324r;

    public C7352m() {
        super(EnumC7342c.Custom);
        this.f49313g = "h264";
        this.f49314h = C5672n.f41223d;
        this.f49318l = "constant";
        this.f49309c = "video";
    }

    @Override // io.sentry.rrweb.AbstractC7341b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7352m.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7352m c7352m = (C7352m) obj;
        return this.f49310d == c7352m.f49310d && this.f49311e == c7352m.f49311e && this.f49312f == c7352m.f49312f && this.f49315i == c7352m.f49315i && this.f49316j == c7352m.f49316j && this.f49317k == c7352m.f49317k && this.f49319m == c7352m.f49319m && this.f49320n == c7352m.f49320n && this.f49321o == c7352m.f49321o && AbstractC7386b.m31268i(this.f49309c, c7352m.f49309c) && AbstractC7386b.m31268i(this.f49313g, c7352m.f49313g) && AbstractC7386b.m31268i(this.f49314h, c7352m.f49314h) && AbstractC7386b.m31268i(this.f49318l, c7352m.f49318l);
    }

    @Override // io.sentry.rrweb.AbstractC7341b
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f49309c, Integer.valueOf(this.f49310d), Long.valueOf(this.f49311e), Long.valueOf(this.f49312f), this.f49313g, this.f49314h, Integer.valueOf(this.f49315i), Integer.valueOf(this.f49316j), Integer.valueOf(this.f49317k), this.f49318l, Integer.valueOf(this.f49319m), Integer.valueOf(this.f49320n), Integer.valueOf(this.f49321o)});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("tag").mo30640n(this.f49309c);
        interfaceC7263p1.mo30639l(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("segmentId").mo30631b(this.f49310d);
        interfaceC7263p1.mo30639l("size").mo30631b(this.f49311e);
        interfaceC7263p1.mo30639l("duration").mo30631b(this.f49312f);
        interfaceC7263p1.mo30639l(CreativeInfoManager.f39331b).mo30640n(this.f49313g);
        interfaceC7263p1.mo30639l("container").mo30640n(this.f49314h);
        interfaceC7263p1.mo30639l("height").mo30631b(this.f49315i);
        interfaceC7263p1.mo30639l("width").mo30631b(this.f49316j);
        interfaceC7263p1.mo30639l("frameCount").mo30631b(this.f49317k);
        interfaceC7263p1.mo30639l("frameRate").mo30631b(this.f49319m);
        interfaceC7263p1.mo30639l("frameRateType").mo30640n(this.f49318l);
        interfaceC7263p1.mo30639l("left").mo30631b(this.f49320n);
        interfaceC7263p1.mo30639l("top").mo30631b(this.f49321o);
        ConcurrentHashMap concurrentHashMap = this.f49323q;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49323q, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        ConcurrentHashMap concurrentHashMap2 = this.f49324r;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                AbstractC7162e.m31097a(this.f49324r, str2, interfaceC7263p1, str2, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        HashMap hashMap = this.f49322p;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.f49322p.get(str3);
                interfaceC7263p1.mo30639l(str3);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }
}
