package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: io.sentry.clientreport.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7147b implements InterfaceC6831M0 {

    /* renamed from: a */
    public final Date f48645a;

    /* renamed from: b */
    public final ArrayList f48646b;

    /* renamed from: c */
    public HashMap f48647c;

    public C7147b(Date date, ArrayList arrayList) {
        this.f48645a = date;
        this.f48646b = arrayList;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("timestamp").mo30640n(AbstractC7152a.m31018E(this.f48645a.getTime()));
        interfaceC7263p1.mo30639l("discarded_events").mo30647u(iLogger, this.f48646b);
        HashMap hashMap = this.f48647c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f48647c.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
