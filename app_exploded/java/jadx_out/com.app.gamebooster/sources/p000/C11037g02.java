package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: g02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11037g02 extends AbstractC1926b2 implements W31, InterfaceC13999y90, InterfaceC12276nf0 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45335f = AtomicReferenceFieldUpdater.newUpdater(C11037g02.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e */
    public int f45336e;

    public C11037g02(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p000.InterfaceC12276nf0
    /* renamed from: a */
    public final InterfaceC13999y90 mo29679a(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return (((i < 0 || i >= 2) && i != -2) || enumC6392cr != EnumC6392cr.f42843b) ? U51.m7260s(this, interfaceC0481HG, i, enumC6392cr) : this;
    }

    @Override // p000.S31
    /* renamed from: b */
    public final boolean mo6630b(Object obj) {
        m29681j(obj);
        return true;
    }

    @Override // p000.S31
    /* renamed from: c */
    public final void mo6631c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b0, code lost:
    
        if (r0.equals(r2) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0112, code lost:
    
        if (r6 == r4) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0096, code lost:
    
        if (r2 != r4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x007e, code lost:
    
        if (((p000.C10880f22) r0).m29282a(r3) == r4) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009e A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0039, B:14:0x0096, B:16:0x009e, B:19:0x00a5, B:20:0x00a9, B:24:0x00ac, B:26:0x00cd, B:29:0x00dd, B:30:0x00f9, B:36:0x0109, B:32:0x0100, B:35:0x0106, B:45:0x00b2, B:48:0x00b9, B:56:0x0052, B:58:0x005d, B:59:0x0087), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0039, B:14:0x0096, B:16:0x009e, B:19:0x00a5, B:20:0x00a9, B:24:0x00ac, B:26:0x00cd, B:29:0x00dd, B:30:0x00f9, B:36:0x0109, B:32:0x0100, B:35:0x0106, B:45:0x00b2, B:48:0x00b9, B:56:0x0052, B:58:0x005d, B:59:0x0087), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00dc -> B:14:0x0096). Please report as a decompilation issue!!! */
    @Override // p000.InterfaceC13999y90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(p000.A90 r18, p000.InterfaceC8489yF r19) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11037g02.collect(A90, yF):java.lang.Object");
    }

    @Override // p000.AbstractC1926b2
    /* renamed from: e */
    public final AbstractC1990c2 mo10533e() {
        return new C11200h02();
    }

    @Override // p000.S31, p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        m29681j(obj);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC1926b2
    /* renamed from: f */
    public final AbstractC1990c2[] mo10534f() {
        return new C11200h02[2];
    }

    @Override // p000.InterfaceC10711e02
    public final Object getValue() {
        C7894pV c7894pV = Y51.f18240g;
        Object obj = f45335f.get(this);
        if (obj == c7894pV) {
            return null;
        }
        return obj;
    }

    /* renamed from: i */
    public final boolean m29680i(Object obj, Object obj2) {
        C7894pV c7894pV = Y51.f18240g;
        if (obj == null) {
            obj = c7894pV;
        }
        if (obj2 == null) {
            obj2 = c7894pV;
        }
        return m29682k(obj, obj2);
    }

    /* renamed from: j */
    public final void m29681j(Object obj) {
        if (obj == null) {
            obj = Y51.f18240g;
        }
        m29682k(null, obj);
    }

    /* renamed from: k */
    public final boolean m29682k(Object obj, Object obj2) {
        int i;
        AbstractC1990c2[] abstractC1990c2Arr;
        C7894pV c7894pV;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45335f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC10379bz0.m10859k(obj3, obj)) {
                return false;
            }
            if (AbstractC10379bz0.m10859k(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.f45336e;
            if ((i2 & 1) != 0) {
                this.f45336e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.f45336e = i3;
            AbstractC1990c2[] abstractC1990c2Arr2 = this.f21627a;
            while (true) {
                C11200h02[] c11200h02Arr = (C11200h02[]) abstractC1990c2Arr2;
                if (c11200h02Arr != null) {
                    for (C11200h02 c11200h02 : c11200h02Arr) {
                        if (c11200h02 != null) {
                            AtomicReference atomicReference = c11200h02.f45987a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (c7894pV = AbstractC8978Ga2.f5100g)) {
                                    C7894pV c7894pV2 = AbstractC8978Ga2.f5099f;
                                    if (obj4 != c7894pV2) {
                                        while (!atomicReference.compareAndSet(obj4, c7894pV2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C7770nu) obj4).resumeWith(Ti2.f14964a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, c7894pV)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f45336e;
                    if (i == i3) {
                        this.f45336e = i3 + 1;
                        return true;
                    }
                    abstractC1990c2Arr = this.f21627a;
                }
                abstractC1990c2Arr2 = abstractC1990c2Arr;
                i3 = i;
            }
        }
    }
}
