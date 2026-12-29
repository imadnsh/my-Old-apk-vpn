package p000;

import android.net.Uri;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: xr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13945xr0 {

    /* renamed from: k */
    public static final CancellationException f60688k = new CancellationException("Prefetching is not enabled");

    /* renamed from: a */
    public final C8745Bs1 f60689a;

    /* renamed from: b */
    public final InterfaceC12024m32 f60690b;

    /* renamed from: c */
    public final InterfaceC12024m32 f60691c;

    /* renamed from: d */
    public final C9144Jc0 f60692d;

    /* renamed from: e */
    public final C9090Ic0 f60693e;

    /* renamed from: f */
    public final InterfaceC10629dZ0 f60694f;

    /* renamed from: g */
    public final InterfaceC10629dZ0 f60695g;

    /* renamed from: h */
    public final C8364wN f60696h;

    /* renamed from: i */
    public final AtomicLong f60697i;

    /* renamed from: j */
    public final C14269zr0 f60698j;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public C13945xr0(C8745Bs1 c8745Bs1, Set set, Set set2, InterfaceC12024m32 interfaceC12024m32, C11197gz2 c11197gz2, C11197gz2 c11197gz22, InterfaceC12024m32 interfaceC12024m322, C8364wN c8364wN, HU1 hu1, C6762iU c6762iU, C14269zr0 c14269zr0) {
        AbstractC10379bz0.m10865q(c8745Bs1, "producerSequenceFactory");
        AbstractC10379bz0.m10865q(set, "requestListeners");
        AbstractC10379bz0.m10865q(set2, "requestListener2s");
        AbstractC10379bz0.m10865q(interfaceC12024m32, "isPrefetchEnabledSupplier");
        AbstractC10379bz0.m10865q(c11197gz2, "bitmapMemoryCache");
        AbstractC10379bz0.m10865q(c11197gz22, "encodedMemoryCache");
        AbstractC10379bz0.m10865q(interfaceC12024m322, "diskCachesStoreSupplier");
        AbstractC10379bz0.m10865q(c8364wN, "cacheKeyFactory");
        AbstractC10379bz0.m10865q(hu1, "threadHandoffProducerQueue");
        AbstractC10379bz0.m10865q(c6762iU, "suppressBitmapPrefetchingSupplier");
        AbstractC10379bz0.m10865q(c14269zr0, "config");
        this.f60689a = c8745Bs1;
        this.f60690b = interfaceC12024m32;
        this.f60691c = interfaceC12024m322;
        this.f60692d = new C9144Jc0(set);
        this.f60693e = new C9090Ic0(set2);
        this.f60697i = new AtomicLong();
        this.f60694f = c11197gz2;
        this.f60695g = c11197gz22;
        this.f60696h = c8364wN;
        this.f60698j = c14269zr0;
    }

    /* renamed from: a */
    public final AbstractC8140t0 m35882a(C9120Ir0 c9120Ir0, Object obj, EnumC9066Hr0 enumC9066Hr0, InterfaceC13042sH1 interfaceC13042sH1, String str) {
        if (c9120Ir0 == null) {
            return C10987fk0.m29543Q(new NullPointerException());
        }
        try {
            C8745Bs1 c8745Bs1 = this.f60689a;
            c8745Bs1.getClass();
            AbstractC12602pe0.m33331F();
            InterfaceC13460us1 m882a = c8745Bs1.m882a(c9120Ir0);
            if (c9120Ir0.f6650p != null) {
                m882a = c8745Bs1.m884c(m882a);
            }
            InterfaceC13460us1 interfaceC13460us1 = m882a;
            if (enumC9066Hr0 == null) {
                enumC9066Hr0 = EnumC9066Hr0.FULL_FETCH;
            }
            return m35885d(interfaceC13460us1, c9120Ir0, enumC9066Hr0, obj, interfaceC13042sH1, str);
        } catch (Exception e) {
            return C10987fk0.m29543Q(e);
        }
    }

    /* renamed from: b */
    public final boolean m35883b(Uri uri, EnumC9012Gr0 enumC9012Gr0) {
        boolean m33088b;
        C9174Jr0 m3916d = C9174Jr0.m3916d(uri);
        m3916d.f7464g = enumC9012Gr0;
        C9120Ir0 m3917a = m3916d.m3917a();
        Object obj = this.f60691c.get();
        AbstractC10379bz0.m10864p(obj, "get(...)");
        C8104sU c8104sU = (C8104sU) obj;
        C8364wN c8364wN = this.f60696h;
        c8364wN.getClass();
        C13231tU1 m35381F = c8364wN.m35381F(m3917a.f6636b);
        EnumC9012Gr0 enumC9012Gr02 = m3917a.f6635a;
        AbstractC10379bz0.m10864p(enumC9012Gr02, "getCacheChoice(...)");
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int ordinal = enumC9012Gr02.ordinal();
            if (ordinal == 0) {
                m33088b = c8104sU.m34242c().m33088b(m35381F);
            } else if (ordinal == 1) {
                m33088b = c8104sU.m34241b().m33088b(m35381F);
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m33088b = m35884c(m3917a);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return m33088b;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    /* renamed from: c */
    public final boolean m35884c(C9120Ir0 c9120Ir0) {
        Object obj = this.f60691c.get();
        AbstractC10379bz0.m10864p(obj, "get(...)");
        C8364wN c8364wN = this.f60696h;
        c8364wN.getClass();
        C13231tU1 m35381F = c8364wN.m35381F(c9120Ir0.f6636b);
        Iterator it = ((C8104sU) obj).m34240a().entrySet().iterator();
        while (it.hasNext()) {
            if (((C7841or) ((Map.Entry) it.next()).getValue()).m33088b(m35381F)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final AbstractC8140t0 m35885d(InterfaceC13460us1 interfaceC13460us1, C9120Ir0 c9120Ir0, EnumC9066Hr0 enumC9066Hr0, Object obj, InterfaceC13042sH1 interfaceC13042sH1, String str) {
        boolean z;
        AbstractC12602pe0.m33331F();
        if (c9120Ir0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C9144Jc0 c9144Jc0 = this.f60692d;
        if (interfaceC13042sH1 != null) {
            c9144Jc0 = new C9144Jc0(c9144Jc0, interfaceC13042sH1);
        }
        C13477uy0 c13477uy0 = new C13477uy0(c9144Jc0, this.f60693e);
        try {
            EnumC9066Hr0 enumC9066Hr02 = c9120Ir0.f6646l;
            EnumC9066Hr0 enumC9066Hr03 = enumC9066Hr02.f6018a > enumC9066Hr0.f6018a ? enumC9066Hr02 : enumC9066Hr0;
            String valueOf = String.valueOf(this.f60697i.getAndIncrement());
            if (!c9120Ir0.f6639e && Ck2.m1381c(c9120Ir0.f6636b)) {
                z = false;
                C12411oS1 c12411oS1 = new C12411oS1(c9120Ir0, valueOf, str, c13477uy0, obj, enumC9066Hr03, false, z, c9120Ir0.f6645k, this.f60698j);
                AbstractC12602pe0.m33331F();
                C1523Wy c1523Wy = new C1523Wy(interfaceC13460us1, c12411oS1, c13477uy0, 0);
                AbstractC12602pe0.m33331F();
                return c1523Wy;
            }
            z = true;
            C12411oS1 c12411oS12 = new C12411oS1(c9120Ir0, valueOf, str, c13477uy0, obj, enumC9066Hr03, false, z, c9120Ir0.f6645k, this.f60698j);
            AbstractC12602pe0.m33331F();
            C1523Wy c1523Wy2 = new C1523Wy(interfaceC13460us1, c12411oS12, c13477uy0, 0);
            AbstractC12602pe0.m33331F();
            return c1523Wy2;
        } catch (Exception e) {
            return C10987fk0.m29543Q(e);
        }
    }

    /* renamed from: e */
    public final AbstractC8140t0 m35886e(InterfaceC13460us1 interfaceC13460us1, C9120Ir0 c9120Ir0, Object obj) {
        EnumC10039Zr1 enumC10039Zr1 = EnumC10039Zr1.f19651c;
        C13477uy0 c13477uy0 = new C13477uy0(this.f60692d, this.f60693e);
        Uri uri = c9120Ir0.f6636b;
        AbstractC10379bz0.m10864p(uri, "getSourceUri(...)");
        if (!uri.equals(uri)) {
            C9174Jr0 m3914b = C9174Jr0.m3914b(c9120Ir0);
            m3914b.f7458a = uri;
            c9120Ir0 = m3914b.m3917a();
        }
        C9120Ir0 c9120Ir02 = c9120Ir0;
        try {
            EnumC9066Hr0 enumC9066Hr0 = c9120Ir02.f6646l;
            if (enumC9066Hr0.f6018a <= 1) {
                enumC9066Hr0 = EnumC9066Hr0.FULL_FETCH;
            }
            EnumC9066Hr0 enumC9066Hr02 = enumC9066Hr0;
            String valueOf = String.valueOf(this.f60697i.getAndIncrement());
            C14269zr0 c14269zr0 = this.f60698j;
            C12273ne0 c12273ne0 = c14269zr0.f62084u;
            return new C1523Wy(interfaceC13460us1, new C12411oS1(c9120Ir02, valueOf, null, c13477uy0, obj, enumC9066Hr02, true, false, enumC10039Zr1, c14269zr0), c13477uy0, 1);
        } catch (Exception e) {
            return C10987fk0.m29543Q(e);
        }
    }
}
