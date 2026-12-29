package io.sentry.profilemeasurements;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.profilemeasurements.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7266a implements InterfaceC6831M0 {

    /* renamed from: a */
    public ConcurrentHashMap f48913a;

    /* renamed from: b */
    public String f48914b;

    /* renamed from: c */
    public Collection f48915c;

    public C7266a(String str, AbstractCollection abstractCollection) {
        this.f48914b = str;
        this.f48915c = abstractCollection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7266a.class != obj.getClass()) {
            return false;
        }
        C7266a c7266a = (C7266a) obj;
        return AbstractC7386b.m31268i(this.f48913a, c7266a.f48913a) && this.f48914b.equals(c7266a.f48914b) && new ArrayList(this.f48915c).equals(new ArrayList(c7266a.f48915c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48913a, this.f48914b, this.f48915c});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("unit").mo30647u(iLogger, this.f48914b);
        interfaceC7263p1.mo30639l(AdaptyCustomAssetTypeAdapterFactory.VALUES).mo30647u(iLogger, this.f48915c);
        ConcurrentHashMap concurrentHashMap = this.f48913a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48913a, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
