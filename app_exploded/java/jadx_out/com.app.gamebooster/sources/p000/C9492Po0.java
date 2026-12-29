package p000;

import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import com.facebook.react.bridge.ReactApplicationContext;
import java.net.Inet6Address;
import java.util.Collection;
import java.util.List;

/* renamed from: Po0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9492Po0 {

    /* renamed from: a */
    public static final C9492Po0 f11890a = new C9492Po0();

    /* renamed from: b */
    public static final List f11891b = Uv2.m7484S(Uv2.m7484S("2001:4860:4860::8888", "2001:4860:4860::8844"), Uv2.m7484S("2606:4700:4700::1111", "2606:4700:4700::1001"));

    /* renamed from: c */
    public static final C0941O5 f11892c = new C0941O5(22);

    /* renamed from: b */
    public static Object m5703b(ReactApplicationContext reactApplicationContext, O51 o51) {
        LinkProperties linkProperties;
        List<LinkAddress> linkAddresses;
        Network m7240M = U51.m7240M(reactApplicationContext);
        if (m7240M == null) {
            return Boolean.FALSE;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        if (connectivityManager != null && (linkProperties = connectivityManager.getLinkProperties(m7240M)) != null && (linkAddresses = linkProperties.getLinkAddresses()) != null) {
            List<LinkAddress> list = linkAddresses;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (LinkAddress linkAddress : list) {
                    if ((linkAddress.getAddress() instanceof Inet6Address) && !linkAddress.getAddress().isLinkLocalAddress()) {
                        C9330Mo0 c9330Mo0 = new C9330Mo0(m7240M, null);
                        B90 b90 = new B90(o51.getContext(), o51, 1);
                        Object m29079o0 = AbstractC6490eM.m29079o0(b90, true, b90, c9330Mo0);
                        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                        return m29079o0;
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (r14 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5704a(java.util.ArrayList r13, p000.AbstractC0017AF r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof p000.C9168Jo0
            if (r0 == 0) goto L13
            r0 = r14
            Jo0 r0 = (p000.C9168Jo0) r0
            int r1 = r0.f7429i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7429i = r1
            goto L18
        L13:
            Jo0 r0 = new Jo0
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f7427g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f7429i
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.util.List r13 = r0.f7426f
            java.util.List r13 = (java.util.List) r13
            p000.AbstractC13426uh0.m34954S(r14)
            goto La2
        L2c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L34:
            p000.AbstractC13426uh0.m34954S(r14)
            java.util.ArrayList r13 = p000.AbstractC8207tz.m34826v1(r13)
        L3b:
            r14 = r13
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            if (r14 != 0) goto Lb9
            hP1 r5 = new hP1
            HG r14 = r0.getContext()
            r5.<init>(r14)
            r14 = r13
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L54:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L85
            java.lang.Object r2 = r14.next()
            uQ r2 = (p000.InterfaceC8235uQ) r2
            Ts r4 = r2.mo5930H()
            Ko0 r10 = new Ko0
            r6 = 0
            r10.<init>(r2, r6)
            r2 = r4
            fP1 r4 = new fP1
            java.lang.Object r6 = r2.f15038b
            java.lang.Object r7 = r2.f15039c
            He0 r7 = (p000.InterfaceC9040He0) r7
            java.lang.Object r8 = r2.f15040d
            He0 r8 = (p000.InterfaceC9040He0) r8
            java.lang.Object r2 = r2.f15041e
            r11 = r2
            He0 r11 = (p000.InterfaceC9040He0) r11
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r2 = 0
            r5.m30056f(r4, r2)
            goto L54
        L85:
            r14 = r13
            java.util.List r14 = (java.util.List) r14
            r0.f7426f = r14
            r0.f7429i = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = p000.C11262hP1.f46259f
            java.lang.Object r14 = r14.get(r5)
            boolean r14 = r14 instanceof p000.C10936fP1
            if (r14 == 0) goto L9b
            java.lang.Object r14 = r5.m30053c(r0)
            goto L9f
        L9b:
            java.lang.Object r14 = r5.m30054d(r0)
        L9f:
            if (r14 != r1) goto La2
            return r1
        La2:
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Object r2 = r14.f51157a
            uQ r2 = (p000.InterfaceC8235uQ) r2
            java.lang.Object r14 = r14.f51158b
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Lb5
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            return r13
        Lb5:
            r13.remove(r2)
            goto L3b
        Lb9:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9492Po0.m5704a(java.util.ArrayList, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:21|22))(3:23|24|(1:26))|11|(3:13|14|(1:16))|18|19))|30|6|7|(0)(0)|11|(0)|18|19|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        throw r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0054 A[Catch: CancellationException -> 0x0028, Exception -> 0x0062, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0062, blocks: (B:10:0x0024, B:11:0x0048, B:13:0x0054, B:24:0x003c), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5705c(java.lang.String r6, android.net.Network r7, p000.AbstractC0017AF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof p000.C9384No0
            if (r0 == 0) goto L13
            r0 = r8
            No0 r0 = (p000.C9384No0) r0
            int r1 = r0.f10439h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10439h = r1
            goto L18
        L13:
            No0 r0 = new No0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f10437f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f10439h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            goto L48
        L28:
            r6 = move-exception
            goto L67
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p000.AbstractC13426uh0.m34954S(r8)
            HG r8 = r0.getContext()
            p000.AbstractC13426uh0.m34977v(r8)
            O5 r8 = p000.C9492Po0.f11892c     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            r0.f10439h = r4     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            r2 = 2
            java.lang.Object r8 = p000.C0941O5.m5147v(r8, r6, r7, r0, r2)     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            if (r8 != r1) goto L48
            return r1
        L48:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            double r6 = r8.doubleValue()     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            r0 = 0
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 <= 0) goto L62
            double r6 = java.lang.Math.abs(r6)     // Catch: java.util.concurrent.CancellationException -> L28 java.lang.Exception -> L62
            r0 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto L62
            r3 = r4
        L62:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
        L67:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9492Po0.m5705c(java.lang.String, android.net.Network, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        r9 = r12;
        r8 = r13;
        r6 = r14;
        r14 = r2;
        r12 = 0;
        r13 = 0;
        r7 = r5.iterator();
        r5 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0093 -> B:10:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005a -> B:19:0x005c). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5706d(java.util.List r12, android.net.Network r13, int r14, p000.AbstractC0017AF r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof p000.C9438Oo0
            if (r0 == 0) goto L13
            r0 = r15
            Oo0 r0 = (p000.C9438Oo0) r0
            int r1 = r0.f11147q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11147q = r1
            goto L18
        L13:
            Oo0 r0 = new Oo0
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.f11145o
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f11147q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            int r12 = r0.f11144n
            int r13 = r0.f11143m
            int r14 = r0.f11142l
            int r2 = r0.f11141k
            int r5 = r0.f11140j
            int r6 = r0.f11139i
            java.util.Iterator r7 = r0.f11138h
            android.net.Network r8 = r0.f11137g
            java.util.List r9 = r0.f11136f
            java.util.List r9 = (java.util.List) r9
            p000.AbstractC13426uh0.m34954S(r15)
            goto L96
        L3c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L44:
            p000.AbstractC13426uh0.m34954S(r15)
            int r15 = r14 + 1
            r2 = r4
        L4a:
            if (r2 >= r15) goto Lb0
            r5 = r12
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L5e
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L5e
        L5c:
            r5 = r4
            goto La9
        L5e:
            java.util.Iterator r5 = r5.iterator()
            r9 = r12
            r8 = r13
            r6 = r14
            r14 = r2
            r12 = r4
            r13 = r12
            r7 = r5
            r5 = r15
        L6a:
            boolean r15 = r7.hasNext()
            if (r15 == 0) goto La4
            java.lang.Object r15 = r7.next()
            java.lang.String r15 = (java.lang.String) r15
            r10 = r9
            java.util.List r10 = (java.util.List) r10
            r0.f11136f = r10
            r0.f11137g = r8
            r0.f11138h = r7
            r0.f11139i = r6
            r0.f11140j = r5
            r0.f11141k = r2
            r0.f11142l = r14
            r0.f11143m = r13
            r0.f11144n = r12
            r0.f11147q = r3
            Po0 r10 = p000.C9492Po0.f11890a
            java.lang.Object r15 = r10.m5705c(r15, r8, r0)
            if (r15 != r1) goto L96
            return r1
        L96:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L6a
            r15 = r5
            r14 = r6
            r13 = r8
            r12 = r9
            r5 = r3
            goto La9
        La4:
            r15 = r5
            r14 = r6
            r13 = r8
            r12 = r9
            goto L5c
        La9:
            if (r5 == 0) goto Lae
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            return r12
        Lae:
            int r2 = r2 + r3
            goto L4a
        Lb0:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9492Po0.m5706d(java.util.List, android.net.Network, int, AF):java.lang.Object");
    }
}
