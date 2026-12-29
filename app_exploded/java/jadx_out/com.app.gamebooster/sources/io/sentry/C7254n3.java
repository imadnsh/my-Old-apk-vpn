package io.sentry;

import io.sentry.protocol.C7307w;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.n3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7254n3 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final C7307w f48886a;

    /* renamed from: b */
    public final String f48887b;

    /* renamed from: c */
    public final String f48888c;

    /* renamed from: d */
    public final String f48889d;

    /* renamed from: e */
    public final String f48890e;

    /* renamed from: f */
    public final String f48891f;

    /* renamed from: g */
    public final String f48892g;

    /* renamed from: h */
    public final String f48893h;

    /* renamed from: i */
    public final String f48894i;

    /* renamed from: j */
    public final C7307w f48895j;

    /* renamed from: k */
    public ConcurrentHashMap f48896k;

    public C7254n3(C7307w c7307w, String str, String str2, String str3, String str4, String str5, String str6, String str7, C7307w c7307w2, String str8) {
        this.f48886a = c7307w;
        this.f48887b = str;
        this.f48888c = str2;
        this.f48889d = str3;
        this.f48890e = str4;
        this.f48891f = str5;
        this.f48892g = str6;
        this.f48894i = str7;
        this.f48895j = c7307w2;
        this.f48893h = str8;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("trace_id").mo30647u(iLogger, this.f48886a);
        interfaceC7263p1.mo30639l("public_key").mo30640n(this.f48887b);
        String str = this.f48888c;
        if (str != null) {
            interfaceC7263p1.mo30639l("release").mo30640n(str);
        }
        String str2 = this.f48889d;
        if (str2 != null) {
            interfaceC7263p1.mo30639l("environment").mo30640n(str2);
        }
        String str3 = this.f48890e;
        if (str3 != null) {
            interfaceC7263p1.mo30639l("user_id").mo30640n(str3);
        }
        String str4 = this.f48891f;
        if (str4 != null) {
            interfaceC7263p1.mo30639l("transaction").mo30640n(str4);
        }
        String str5 = this.f48892g;
        if (str5 != null) {
            interfaceC7263p1.mo30639l("sample_rate").mo30640n(str5);
        }
        String str6 = this.f48893h;
        if (str6 != null) {
            interfaceC7263p1.mo30639l("sample_rand").mo30640n(str6);
        }
        String str7 = this.f48894i;
        if (str7 != null) {
            interfaceC7263p1.mo30639l("sampled").mo30640n(str7);
        }
        C7307w c7307w = this.f48895j;
        if (c7307w != null) {
            interfaceC7263p1.mo30639l("replay_id").mo30647u(iLogger, c7307w);
        }
        ConcurrentHashMap concurrentHashMap = this.f48896k;
        if (concurrentHashMap != null) {
            for (String str8 : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48896k, str8, interfaceC7263p1, str8, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
