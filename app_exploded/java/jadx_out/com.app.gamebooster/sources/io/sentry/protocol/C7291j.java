package io.sentry.protocol;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7291j implements InterfaceC6831M0 {

    /* renamed from: a */
    public final List f49063a;

    /* renamed from: b */
    public ConcurrentHashMap f49064b;

    public C7291j(List list) {
        this.f49063a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7291j.class != obj.getClass()) {
            return false;
        }
        return AbstractC7386b.m31268i(this.f49063a, ((C7291j) obj).f49063a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49063a});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l(AdaptyCustomAssetTypeAdapterFactory.VALUES).mo30647u(iLogger, this.f49063a);
        ConcurrentHashMap concurrentHashMap = this.f49064b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49064b.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
