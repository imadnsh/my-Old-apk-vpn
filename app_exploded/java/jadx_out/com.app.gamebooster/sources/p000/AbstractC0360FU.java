package p000;

import java.util.concurrent.CancellationException;

/* renamed from: FU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0360FU extends AbstractRunnableC13014s62 {

    /* renamed from: c */
    public int f4274c;

    public AbstractC0360FU(int i) {
        super(0L, false);
        this.f4274c = i;
    }

    /* renamed from: c */
    public void mo2288c(CancellationException cancellationException) {
    }

    /* renamed from: d */
    public abstract InterfaceC8489yF mo1520d();

    /* renamed from: e */
    public Throwable mo2289e(Object obj) {
        C1339UA c1339ua = obj instanceof C1339UA ? (C1339UA) obj : null;
        if (c1339ua != null) {
            return c1339ua.f15266a;
        }
        return null;
    }

    /* renamed from: g */
    public Object mo2290g(Object obj) {
        return obj;
    }

    /* renamed from: h */
    public final void m2291h(Throwable th) {
        AbstractC1609YI.m8535q(mo1520d().get$context(), new C1607YG("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* renamed from: i */
    public abstract Object mo1521i();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r4 = (p000.ZA0) r5.get(p000.V81.f16067h);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            yF r0 = r11.mo1520d()     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            p000.AbstractC10379bz0.m10863o(r0, r1)     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            DU r0 = (p000.C0231DU) r0     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            AF r1 = r0.f2699e     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            java.lang.Object r0 = r0.f2701g     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            HG r2 = r1.get$context()     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            java.lang.Object r0 = p000.AbstractC0492HP.m3118V(r2, r0)     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            pV r3 = p000.AbstractC0492HP.f5749i     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            r4 = 0
            if (r0 == r3) goto L27
            Mi2 r3 = p000.AbstractC0677K8.m4009E0(r1, r2, r0)     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            goto L28
        L21:
            r0 = move-exception
            goto L8d
        L24:
            r0 = move-exception
            goto L91
        L27:
            r3 = r4
        L28:
            HG r5 = r1.get$context()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r11.mo1521i()     // Catch: java.lang.Throwable -> L4b
            java.lang.Throwable r7 = r11.mo2289e(r6)     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L4d
            int r8 = r11.f4274c     // Catch: java.lang.Throwable -> L4b
            r9 = 1
            if (r8 == r9) goto L40
            r10 = 2
            if (r8 != r10) goto L3f
            goto L40
        L3f:
            r9 = 0
        L40:
            if (r9 == 0) goto L4d
            V81 r4 = p000.V81.f16067h     // Catch: java.lang.Throwable -> L4b
            FG r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L4b
            ZA0 r4 = (p000.ZA0) r4     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r1 = move-exception
            goto L81
        L4d:
            if (r4 == 0) goto L64
            boolean r5 = r4.isActive()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L64
            java.util.concurrent.CancellationException r4 = r4.mo8855g()     // Catch: java.lang.Throwable -> L4b
            r11.mo2288c(r4)     // Catch: java.lang.Throwable -> L4b
            iI1 r4 = p000.AbstractC13426uh0.m34972o(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L64:
            if (r7 == 0) goto L6e
            iI1 r4 = p000.AbstractC13426uh0.m34972o(r7)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L6e:
            java.lang.Object r4 = r11.mo2290g(r6)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
        L75:
            if (r3 == 0) goto L7d
            boolean r1 = r3.m4765k0()     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            if (r1 == 0) goto L9e
        L7d:
            p000.AbstractC0492HP.m3111O(r2, r0)     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            return
        L81:
            if (r3 == 0) goto L89
            boolean r3 = r3.m4765k0()     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
            if (r3 == 0) goto L8c
        L89:
            p000.AbstractC0492HP.m3111O(r2, r0)     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
        L8c:
            throw r1     // Catch: java.lang.Throwable -> L21 kotlinx.coroutines.DispatchException -> L24
        L8d:
            r11.m2291h(r0)
            goto L9e
        L91:
            yF r1 = r11.mo1520d()
            HG r1 = r1.get$context()
            java.lang.Throwable r0 = r0.f51160a
            p000.AbstractC1609YI.m8535q(r1, r0)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0360FU.run():void");
    }
}
