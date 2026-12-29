package p000;

import com.onesignal.notifications.activities.NotificationOpenedActivityBase;
import kotlin.jvm.functions.Function1;

/* renamed from: Ta1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9679Ta1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f14811f;

    /* renamed from: g */
    public final /* synthetic */ NotificationOpenedActivityBase f14812g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9679Ta1(NotificationOpenedActivityBase notificationOpenedActivityBase, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f14812g = notificationOpenedActivityBase;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9679Ta1(this.f14812g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9679Ta1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        if (((p000.C10003Za1) r7).m9011c(r5, r1, r6) == r0) goto L25;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f14811f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r5 = r6.f14812g
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L14
            goto L6f
        L14:
            r7 = move-exception
            goto L77
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L14
            goto L37
        L22:
            p000.AbstractC13426uh0.m34954S(r7)
            android.content.Context r7 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "getApplicationContext(...)"
            p000.AbstractC10379bz0.m10864p(r7, r1)     // Catch: java.lang.Throwable -> L14
            r6.f14811f = r4     // Catch: java.lang.Throwable -> L14
            java.lang.Object r7 = p000.C12929re1.m33861h(r7, r6)     // Catch: java.lang.Throwable -> L14
            if (r7 != r0) goto L37
            goto L6e
        L37:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L14
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L14
            if (r7 != 0) goto L4a
            oV0 r7 = new oV0
            r0 = 11
            r7.<init>(r5, r0)
        L46:
            r5.runOnUiThread(r7)
            return r2
        L4a:
            re1 r7 = p000.C12929re1.f56291a     // Catch: java.lang.Throwable -> L14
            r7.getClass()     // Catch: java.lang.Throwable -> L14
            Yo0 r7 = p000.C12929re1.m33858e()     // Catch: java.lang.Throwable -> L14
            java.lang.Class<In0> r1 = p000.InterfaceC9112In0.class
            java.lang.Object r7 = r7.mo3855a(r1)     // Catch: java.lang.Throwable -> L14
            In0 r7 = (p000.InterfaceC9112In0) r7     // Catch: java.lang.Throwable -> L14
            android.content.Intent r1 = r5.getIntent()     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "getIntent(...)"
            p000.AbstractC10379bz0.m10864p(r1, r4)     // Catch: java.lang.Throwable -> L14
            r6.f14811f = r3     // Catch: java.lang.Throwable -> L14
            Za1 r7 = (p000.C10003Za1) r7     // Catch: java.lang.Throwable -> L14
            java.lang.Object r7 = r7.m9011c(r5, r1, r6)     // Catch: java.lang.Throwable -> L14
            if (r7 != r0) goto L6f
        L6e:
            return r0
        L6f:
            oV0 r7 = new oV0
            r0 = 11
            r7.<init>(r5, r0)
            goto L46
        L77:
            oV0 r0 = new oV0
            r1 = 11
            r0.<init>(r5, r1)
            r5.runOnUiThread(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9679Ta1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
