package p000;

import androidx.fragment.app.AbstractC1831x;

/* renamed from: uh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8253uh extends AbstractC11455id0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1831x f58585a;

    /* renamed from: b */
    public final /* synthetic */ Sq2 f58586b;

    public C8253uh(AbstractC1831x abstractC1831x, Sq2 sq2) {
        this.f58585a = abstractC1831x;
        this.f58586b = sq2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        ((java.util.concurrent.CopyOnWriteArrayList) r4.f6091c).remove(r1);
     */
    @Override // p000.AbstractC11455id0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFragmentDetached(androidx.fragment.app.AbstractC1831x r4, androidx.fragment.app.AbstractComponentCallbacksC1822o r5) {
        /*
            r3 = this;
            java.lang.String r4 = "fragmentDetached"
            p000.AbstractC10379bz0.m10865q(r5, r4)
            boolean r4 = r5 instanceof androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
            if (r4 == 0) goto L44
            androidx.fragment.app.x r4 = r3.f58585a
            Hw0 r4 = r4.f21058o
            r4.getClass()
            java.lang.Object r5 = r4.f6091c
            java.util.concurrent.CopyOnWriteArrayList r5 = (java.util.concurrent.CopyOnWriteArrayList) r5
            monitor-enter(r5)
            java.lang.Object r0 = r4.f6091c     // Catch: java.lang.Throwable -> L36
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Throwable -> L36
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L36
            r1 = 0
        L1e:
            if (r1 >= r0) goto L3b
            java.lang.Object r2 = r4.f6091c     // Catch: java.lang.Throwable -> L36
            java.util.concurrent.CopyOnWriteArrayList r2 = (java.util.concurrent.CopyOnWriteArrayList) r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L36
            dd0 r2 = (p000.C10640dd0) r2     // Catch: java.lang.Throwable -> L36
            id0 r2 = r2.f43480a     // Catch: java.lang.Throwable -> L36
            if (r2 != r3) goto L38
            java.lang.Object r4 = r4.f6091c     // Catch: java.lang.Throwable -> L36
            java.util.concurrent.CopyOnWriteArrayList r4 = (java.util.concurrent.CopyOnWriteArrayList) r4     // Catch: java.lang.Throwable -> L36
            r4.remove(r1)     // Catch: java.lang.Throwable -> L36
            goto L3b
        L36:
            r4 = move-exception
            goto L42
        L38:
            int r1 = r1 + 1
            goto L1e
        L3b:
            monitor-exit(r5)
            Sq2 r4 = r3.f58586b
            r4.m6792a()
            return
        L42:
            monitor-exit(r5)
            throw r4
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8253uh.onFragmentDetached(androidx.fragment.app.x, androidx.fragment.app.o):void");
    }
}
