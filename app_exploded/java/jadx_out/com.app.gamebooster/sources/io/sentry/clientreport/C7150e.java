package io.sentry.clientreport;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.clientreport.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7150e implements InterfaceC6831M0 {

    /* renamed from: a */
    public final String f48650a;

    /* renamed from: b */
    public final String f48651b;

    /* renamed from: c */
    public final Long f48652c;

    /* renamed from: d */
    public HashMap f48653d;

    public C7150e(String str, String str2, Long l) {
        this.f48650a = str;
        this.f48651b = str2;
        this.f48652c = l;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("reason").mo30640n(this.f48650a);
        interfaceC7263p1.mo30639l("category").mo30640n(this.f48651b);
        interfaceC7263p1.mo30639l(FirebaseAnalytics.Param.QUANTITY).mo30645s(this.f48652c);
        HashMap hashMap = this.f48653d;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f48653d.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }

    public final String toString() {
        return "DiscardedEvent{reason='" + this.f48650a + "', category='" + this.f48651b + "', quantity=" + this.f48652c + '}';
    }
}
