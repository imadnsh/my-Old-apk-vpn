package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.hints.EnumC7190e;
import io.sentry.protocol.C7306v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p000.AbstractC8432xM;

/* renamed from: io.sentry.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7311q implements InterfaceC6802F {

    /* renamed from: a */
    public final /* synthetic */ int f49181a;

    /* renamed from: b */
    public final Map f49182b;

    /* renamed from: c */
    public final C6864U2 f49183c;

    public C7311q(C6864U2 c6864u2) {
        this.f49181a = 1;
        this.f49182b = Collections.synchronizedMap(new WeakHashMap());
        this.f49183c = c6864u2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    public final C7230k2 mo30450g(C7230k2 c7230k2, C6826L c6826l) {
        C7306v m31153f;
        String str;
        Long l;
        switch (this.f49181a) {
            case 0:
                if (C7320r3.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && (m31153f = c7230k2.m31153f()) != null && (str = m31153f.f49152a) != null && (l = m31153f.f49155d) != null) {
                    Map map = this.f49182b;
                    Long l2 = (Long) map.get(str);
                    if (l2 != null && !l2.equals(l)) {
                        ((SentryAndroidOptions) this.f49183c).getLogger().mo30505i(EnumC7361t2.INFO, "Event %s has been dropped due to multi-threaded deduplication", c7230k2.f47583a);
                        c6826l.m30526d(EnumC7190e.MULTITHREADED_DEDUPLICATION, "sentry:eventDropReason");
                        break;
                    } else {
                        map.put(str, l);
                        break;
                    }
                }
                break;
            default:
                C6864U2 c6864u2 = this.f49183c;
                if (c6864u2.isEnableDeduplication()) {
                    Throwable m30653a = c7230k2.m30653a();
                    if (m30653a != null) {
                        Map map2 = this.f49182b;
                        if (!map2.containsKey(m30653a)) {
                            ArrayList arrayList = new ArrayList();
                            for (Throwable th = m30653a; th.getCause() != null; th = th.getCause()) {
                                arrayList.add(th.getCause());
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (map2.containsKey(it.next())) {
                                }
                            }
                            map2.put(m30653a, null);
                            break;
                        }
                        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", c7230k2.f47583a);
                        break;
                    }
                } else {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Event deduplication is disabled.", new Object[0]);
                    break;
                }
                break;
        }
        return c7230k2;
    }

    public C7311q(SentryAndroidOptions sentryAndroidOptions) {
        this.f49181a = 0;
        this.f49182b = AbstractC8432xM.m35727m();
        this.f49183c = sentryAndroidOptions;
    }
}
