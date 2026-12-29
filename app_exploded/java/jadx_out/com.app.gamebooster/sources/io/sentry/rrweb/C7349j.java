package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: io.sentry.rrweb.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7349j extends AbstractC7341b implements InterfaceC6831M0 {

    /* renamed from: c */
    public String f49294c;

    /* renamed from: d */
    public int f49295d;

    /* renamed from: e */
    public int f49296e;

    /* renamed from: f */
    public HashMap f49297f;

    public C7349j() {
        super(EnumC7342c.Meta);
        this.f49294c = "";
    }

    @Override // io.sentry.rrweb.AbstractC7341b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7349j.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7349j c7349j = (C7349j) obj;
        return this.f49295d == c7349j.f49295d && this.f49296e == c7349j.f49296e && AbstractC7386b.m31268i(this.f49294c, c7349j.f49294c);
    }

    @Override // io.sentry.rrweb.AbstractC7341b
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f49294c, Integer.valueOf(this.f49295d), Integer.valueOf(this.f49296e)});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("href").mo30640n(this.f49294c);
        interfaceC7263p1.mo30639l("height").mo30631b(this.f49295d);
        interfaceC7263p1.mo30639l("width").mo30631b(this.f49296e);
        HashMap hashMap = this.f49297f;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49297f.get(str);
                interfaceC7263p1.mo30639l(str);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
        interfaceC7263p1.endObject();
    }
}
