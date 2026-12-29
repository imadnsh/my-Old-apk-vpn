package p000;

import android.net.Network;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: Mo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9330Mo0 extends P32 implements Function2 {

    /* renamed from: f */
    public ArrayList f9638f;

    /* renamed from: g */
    public int f9639g;

    /* renamed from: h */
    public /* synthetic */ Object f9640h;

    /* renamed from: i */
    public final /* synthetic */ Network f9641i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9330Mo0(Network network, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9641i = network;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9330Mo0 c9330Mo0 = new C9330Mo0(this.f9641i, interfaceC8489yF);
        c9330Mo0.f9640h = obj;
        return c9330Mo0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9330Mo0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0087 A[LOOP:1: B:18:0x0081->B:20:0x0087, LOOP_END] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f9640h
            SG r0 = (p000.InterfaceC1218SG) r0
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r8.f9639g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1e
            if (r2 != r3) goto L16
            java.util.ArrayList r0 = r8.f9638f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L14
            goto L5f
        L14:
            r9 = move-exception
            goto L7d
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            p000.AbstractC13426uh0.m34954S(r9)
            java.util.List r9 = p000.C9492Po0.f11891b
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = p000.AbstractC8272uz.m35021t0(r9, r5)
            r2.<init>(r5)
            java.util.Iterator r9 = r9.iterator()
        L34:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r9.next()
            java.util.List r5 = (java.util.List) r5
            Lo0 r6 = new Lo0
            android.net.Network r7 = r8.f9641i
            r6.<init>(r5, r7, r4)
            vQ r5 = p000.AbstractC13263th0.m34710c(r0, r6)
            r2.add(r5)
            goto L34
        L4f:
            Po0 r9 = p000.C9492Po0.f11890a     // Catch: java.lang.Throwable -> L7b
            r8.f9640h = r4     // Catch: java.lang.Throwable -> L7b
            r8.f9638f = r2     // Catch: java.lang.Throwable -> L7b
            r8.f9639g = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r9 = r9.m5704a(r2, r8)     // Catch: java.lang.Throwable -> L7b
            if (r9 != r1) goto L5e
            return r1
        L5e:
            r0 = r2
        L5f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L14
            r9.booleanValue()     // Catch: java.lang.Throwable -> L14
            java.util.Iterator r0 = r0.iterator()
        L68:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7a
            java.lang.Object r1 = r0.next()
            uQ r1 = (p000.InterfaceC8235uQ) r1
            nB0 r1 = (p000.C12209nB0) r1
            r1.mo8854c(r4)
            goto L68
        L7a:
            return r9
        L7b:
            r9 = move-exception
            r0 = r2
        L7d:
            java.util.Iterator r0 = r0.iterator()
        L81:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L93
            java.lang.Object r1 = r0.next()
            uQ r1 = (p000.InterfaceC8235uQ) r1
            nB0 r1 = (p000.C12209nB0) r1
            r1.mo8854c(r4)
            goto L81
        L93:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9330Mo0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
