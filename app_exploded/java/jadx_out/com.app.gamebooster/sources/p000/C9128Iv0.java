package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Iv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9128Iv0 {

    /* renamed from: a */
    public final C11599jV0 f6691a;

    /* renamed from: b */
    public final U20 f6692b;

    /* renamed from: c */
    public final C8224uF f6693c;

    /* renamed from: d */
    public EnumC13305tv0 f6694d;

    /* renamed from: e */
    public Q51 f6695e;

    /* renamed from: f */
    public final ArrayList f6696f;

    /* renamed from: g */
    public boolean f6697g;

    /* renamed from: h */
    public boolean f6698h;

    /* renamed from: i */
    public final AtomicBoolean f6699i;

    /* renamed from: j */
    public Integer f6700j;

    /* renamed from: k */
    public C14217zZ1 f6701k;

    /* renamed from: l */
    public C14217zZ1 f6702l;

    /* renamed from: m */
    public C14217zZ1 f6703m;

    /* renamed from: n */
    public volatile boolean f6704n;

    public C9128Iv0(C11599jV0 c11599jV0) {
        this.f6691a = c11599jV0;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        AbstractC10379bz0.m10864p(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        U20 u20 = new U20(newSingleThreadExecutor);
        this.f6692b = u20;
        this.f6693c = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), u20));
        this.f6694d = EnumC13305tv0.f58069a;
        this.f6696f = new ArrayList();
        this.f6699i = new AtomicBoolean(false);
        this.f6704n = true;
    }

    /* renamed from: a */
    public static final void m3696a(C9128Iv0 c9128Iv0, InterfaceC13794wv0 interfaceC13794wv0) {
        int i;
        ArrayList arrayList = c9128Iv0.f6696f;
        Q51 q51 = c9128Iv0.f6695e;
        if (c9128Iv0.f6699i.get() || q51 == null) {
            return;
        }
        C14217zZ1 c14217zZ1 = c9128Iv0.f6701k;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        c9128Iv0.f6701k = null;
        c9128Iv0.m3698c();
        if (interfaceC13794wv0.equals(C13468uv0.f58719a)) {
            i = 214;
        } else {
            if (!(interfaceC13794wv0 instanceof C13631vv0)) {
                throw new NoWhenBranchMatchedException();
            }
            i = ((C13631vv0) interfaceC13794wv0).f59406a;
        }
        boolean z = i == 0;
        List m34825u1 = AbstractC8207tz.m34825u1(arrayList);
        arrayList.clear();
        if (z) {
            c9128Iv0.f6700j = 100;
        }
        c9128Iv0.f6695e = null;
        c9128Iv0.f6694d = EnumC13305tv0.f58069a;
        c9128Iv0.f6697g = false;
        c9128Iv0.f6698h = false;
        c9128Iv0.f6702l = null;
        if (z && c9128Iv0.f6704n) {
            c9128Iv0.f6691a.invoke(100);
        }
        q51.invoke(new C9236Kv0(i));
        Iterator it = m34825u1.iterator();
        while (it.hasNext()) {
            ((InterfaceC13254te0) it.next()).invoke();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x005d, code lost:
    
        if (r12 == r3) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3697b(p000.C9128Iv0 r10, int r11, p000.AbstractC0017AF r12) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.f6699i
            U20 r1 = r10.f6692b
            boolean r2 = r12 instanceof p000.C8804Cv0
            if (r2 == 0) goto L17
            r2 = r12
            Cv0 r2 = (p000.C8804Cv0) r2
            int r3 = r2.f2301i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f2301i = r3
            goto L1c
        L17:
            Cv0 r2 = new Cv0
            r2.<init>(r10, r12)
        L1c:
            java.lang.Object r12 = r2.f2299g
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.f2301i
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            Ti2 r9 = p000.Ti2.f14964a
            if (r4 == 0) goto L46
            if (r4 == r7) goto L40
            if (r4 == r6) goto L3c
            if (r4 != r5) goto L34
            p000.AbstractC13426uh0.m34954S(r12)
            return r9
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            p000.AbstractC13426uh0.m34954S(r12)
            return r9
        L40:
            int r11 = r2.f2298f
            p000.AbstractC13426uh0.m34954S(r12)
            goto L60
        L46:
            p000.AbstractC13426uh0.m34954S(r12)
            boolean r12 = r0.get()
            if (r12 == 0) goto L50
            goto L9d
        L50:
            Fv0 r12 = new Fv0
            r12.<init>(r10, r8)
            r2.f2298f = r11
            r2.f2301i = r7
            java.lang.Object r12 = p000.AbstractC13263th0.m34711c0(r1, r12, r2)
            if (r12 != r3) goto L60
            goto L9c
        L60:
            xv0 r12 = (p000.EnumC13957xv0) r12
            int r12 = r12.ordinal()
            if (r12 == 0) goto L9d
            if (r12 == r7) goto L8d
            if (r12 != r6) goto L87
            int r12 = com.app.gamebooster.Utils.appLoad(r11)
            boolean r0 = r0.get()
            if (r0 == 0) goto L77
            goto L9d
        L77:
            Ev0 r0 = new Ev0
            r0.<init>(r10, r12, r8)
            r2.f2298f = r11
            r2.f2301i = r5
            java.lang.Object r10 = p000.AbstractC13263th0.m34711c0(r1, r0, r2)
            if (r10 != r3) goto L9d
            goto L9c
        L87:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L8d:
            Dv0 r12 = new Dv0
            r12.<init>(r10, r8)
            r2.f2298f = r11
            r2.f2301i = r6
            java.lang.Object r10 = p000.AbstractC13263th0.m34711c0(r1, r12, r2)
            if (r10 != r3) goto L9d
        L9c:
            return r3
        L9d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9128Iv0.m3697b(Iv0, int, AF):java.lang.Object");
    }

    /* renamed from: c */
    public final void m3698c() {
        C14217zZ1 c14217zZ1 = this.f6703m;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        this.f6703m = null;
        this.f6698h = false;
    }
}
