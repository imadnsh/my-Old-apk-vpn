package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Y91 extends P32 implements Function1 {

    /* renamed from: f */
    public int f18311f;

    /* renamed from: g */
    public final /* synthetic */ Context f18312g;

    /* renamed from: h */
    public final /* synthetic */ BroadcastReceiver.PendingResult f18313h;

    /* renamed from: i */
    public final /* synthetic */ Intent f18314i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y91(Context context, BroadcastReceiver.PendingResult pendingResult, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f18312g = context;
        this.f18313h = pendingResult;
        this.f18314i = intent;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new Y91(this.f18312g, this.f18313h, this.f18314i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((Y91) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r5, r7, r9) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0034, code lost:
    
        if (r10 == r0) goto L21;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.f18311f
            Ti2 r2 = p000.Ti2.f14964a
            android.content.BroadcastReceiver$PendingResult r3 = r9.f18313h
            android.content.Context r4 = r9.f18312g
            r5 = 1
            r6 = 2
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1e
            if (r1 != r6) goto L16
            p000.AbstractC13426uh0.m34954S(r10)
            goto L70
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L37
        L22:
            p000.AbstractC13426uh0.m34954S(r10)
            android.content.Context r10 = r4.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            p000.AbstractC10379bz0.m10864p(r10, r1)
            r9.f18311f = r5
            java.lang.Object r10 = p000.C12929re1.m33861h(r10, r9)
            if (r10 != r0) goto L37
            goto L6f
        L37:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r1 = 0
            if (r10 != 0) goto L4b
            java.lang.String r10 = "NotificationOpenedReceiver skipped due to failed OneSignal init"
            p000.PS0.m5640g(r10, r1)
            if (r3 == 0) goto L75
            r3.finish()
            return r2
        L4b:
            re1 r10 = p000.C12929re1.f56291a
            r10.getClass()
            Yo0 r10 = p000.C12929re1.m33858e()
            java.lang.Class<In0> r5 = p000.InterfaceC9112In0.class
            java.lang.Object r10 = r10.mo3855a(r5)
            In0 r10 = (p000.InterfaceC9112In0) r10
            AP r5 = p000.AbstractC0624JU.f7176a
            qj0 r5 = p000.AbstractC11925lV0.f51611a
            X91 r7 = new X91
            android.content.Intent r8 = r9.f18314i
            r7.<init>(r10, r4, r8, r1)
            r9.f18311f = r6
            java.lang.Object r10 = p000.AbstractC13263th0.m34711c0(r5, r7, r9)
            if (r10 != r0) goto L70
        L6f:
            return r0
        L70:
            if (r3 == 0) goto L75
            r3.finish()
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y91.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
