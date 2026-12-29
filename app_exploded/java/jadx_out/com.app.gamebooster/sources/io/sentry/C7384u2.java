package io.sentry;

import com.ironsource.C5126m4;
import com.safedk.android.internal.SafeDKWebAppInterface;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.u2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7384u2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public int f49406a;

    /* renamed from: b */
    public String f49407b;

    /* renamed from: c */
    public String f49408c;

    /* renamed from: d */
    public String f49409d;

    /* renamed from: e */
    public Long f49410e;

    /* renamed from: f */
    public ConcurrentHashMap f49411f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7384u2.class != obj.getClass()) {
            return false;
        }
        return AbstractC7386b.m31268i(this.f49407b, ((C7384u2) obj).f49407b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49407b});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30631b(this.f49406a);
        if (this.f49407b != null) {
            interfaceC7263p1.mo30639l(SafeDKWebAppInterface.f40850j).mo30640n(this.f49407b);
        }
        if (this.f49408c != null) {
            interfaceC7263p1.mo30639l(C5126m4.i.f35952Y).mo30640n(this.f49408c);
        }
        if (this.f49409d != null) {
            interfaceC7263p1.mo30639l("class_name").mo30640n(this.f49409d);
        }
        if (this.f49410e != null) {
            interfaceC7263p1.mo30639l("thread_id").mo30645s(this.f49410e);
        }
        ConcurrentHashMap concurrentHashMap = this.f49411f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49411f, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
