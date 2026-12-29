package io.sentry;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7306v;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.k2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7230k2 extends AbstractC6879Y1 implements InterfaceC6831M0 {

    /* renamed from: p */
    public Date f48844p;

    /* renamed from: q */
    public C7297p f48845q;

    /* renamed from: r */
    public String f48846r;

    /* renamed from: s */
    public C6819J0 f48847s;

    /* renamed from: t */
    public C6819J0 f48848t;

    /* renamed from: u */
    public EnumC7361t2 f48849u;

    /* renamed from: v */
    public String f48850v;

    /* renamed from: w */
    public List f48851w;

    /* renamed from: x */
    public ConcurrentHashMap f48852x;

    /* renamed from: y */
    public AbstractMap f48853y;

    public C7230k2(Throwable th) {
        this();
        this.f47592j = th;
    }

    /* renamed from: d */
    public final ArrayList m31151d() {
        C6819J0 c6819j0 = this.f48848t;
        if (c6819j0 == null) {
            return null;
        }
        return c6819j0.f47451a;
    }

    /* renamed from: e */
    public final ArrayList m31152e() {
        C6819J0 c6819j0 = this.f48847s;
        if (c6819j0 != null) {
            return c6819j0.f47451a;
        }
        return null;
    }

    /* renamed from: f */
    public final C7306v m31153f() {
        Boolean bool;
        C6819J0 c6819j0 = this.f48848t;
        if (c6819j0 == null) {
            return null;
        }
        Iterator it = c6819j0.f47451a.iterator();
        while (it.hasNext()) {
            C7306v c7306v = (C7306v) it.next();
            C7296o c7296o = c7306v.f49157f;
            if (c7296o != null && (bool = c7296o.f49093d) != null && !bool.booleanValue()) {
                return c7306v;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m31154g() {
        C6819J0 c6819j0 = this.f48848t;
        return (c6819j0 == null || c6819j0.f47451a.isEmpty()) ? false : true;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, this.f48844p);
        if (this.f48845q != null) {
            interfaceC7263p1.mo30639l("message").mo30647u(iLogger, this.f48845q);
        }
        if (this.f48846r != null) {
            interfaceC7263p1.mo30639l("logger").mo30640n(this.f48846r);
        }
        C6819J0 c6819j0 = this.f48847s;
        if (c6819j0 != null && !c6819j0.f47451a.isEmpty()) {
            interfaceC7263p1.mo30639l("threads");
            interfaceC7263p1.beginObject();
            interfaceC7263p1.mo30639l(AdaptyCustomAssetTypeAdapterFactory.VALUES).mo30647u(iLogger, this.f48847s.f47451a);
            interfaceC7263p1.endObject();
        }
        C6819J0 c6819j02 = this.f48848t;
        if (c6819j02 != null && !c6819j02.f47451a.isEmpty()) {
            interfaceC7263p1.mo30639l("exception");
            interfaceC7263p1.beginObject();
            interfaceC7263p1.mo30639l(AdaptyCustomAssetTypeAdapterFactory.VALUES).mo30647u(iLogger, this.f48848t.f47451a);
            interfaceC7263p1.endObject();
        }
        if (this.f48849u != null) {
            interfaceC7263p1.mo30639l("level").mo30647u(iLogger, this.f48849u);
        }
        if (this.f48850v != null) {
            interfaceC7263p1.mo30639l("transaction").mo30640n(this.f48850v);
        }
        if (this.f48851w != null) {
            interfaceC7263p1.mo30639l(FileUploadManager.f38892c).mo30647u(iLogger, this.f48851w);
        }
        if (this.f48853y != null) {
            interfaceC7263p1.mo30639l("modules").mo30647u(iLogger, this.f48853y);
        }
        AbstractC7152a.m31027O(this, interfaceC7263p1, iLogger);
        ConcurrentHashMap concurrentHashMap = this.f48852x;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48852x, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7230k2() {
        /*
            r2 = this;
            io.sentry.protocol.w r0 = new io.sentry.protocol.w
            r0.<init>()
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            r2.<init>(r0)
            r2.f48844p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C7230k2.<init>():void");
    }
}
