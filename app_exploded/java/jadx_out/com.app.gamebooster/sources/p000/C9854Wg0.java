package p000;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function2;

/* renamed from: Wg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9854Wg0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17102f;

    /* renamed from: g */
    public /* synthetic */ Object f17103g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC10488ch0 f17104h;

    /* renamed from: i */
    public final /* synthetic */ Context f17105i;

    /* renamed from: j */
    public final /* synthetic */ int f17106j;

    /* renamed from: k */
    public final /* synthetic */ Bundle f17107k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9854Wg0(AbstractC10488ch0 abstractC10488ch0, Context context, int i, Bundle bundle, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17104h = abstractC10488ch0;
        this.f17105i = context;
        this.f17106j = i;
        this.f17107k = bundle;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9854Wg0 c9854Wg0 = new C9854Wg0(this.f17104h, this.f17105i, this.f17106j, this.f17107k, interfaceC8489yF);
        c9854Wg0.f17103g = obj;
        return c9854Wg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9854Wg0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (r13 == r0) goto L18;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f17102f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p000.AbstractC13426uh0.m34954S(r13)
            return r2
        Lf:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L17:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f17103g
            SG r13 = (p000.InterfaceC1218SG) r13
            android.content.Context r1 = r12.f17105i
            ch0 r4 = r12.f17104h
            p000.AbstractC10488ch0.m11122a(r4, r13, r1)
            Lg0 r8 = r4.mo11123b()
            r12.f17102f = r3
            xV1 r13 = r8.mo4463b()
            boolean r13 = r13 instanceof p000.C13722wV1
            if (r13 != 0) goto L58
            Lg r7 = new Lg
            int r13 = r12.f17106j
            r7.<init>(r13)
            wR1 r13 = r8.f8805a
            Jg0 r10 = new Jg0
            r1 = 0
            r3 = 0
            android.os.Bundle r9 = r12.f17107k
            r10.<init>(r9, r1, r3)
            Ig0 r5 = new Ig0
            r11 = 0
            android.content.Context r6 = r12.f17105i
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.Object r13 = r13.m35395a(r5, r12)
            if (r13 != r0) goto L54
            goto L55
        L54:
            r13 = r2
        L55:
            if (r13 != r0) goto L58
            goto L59
        L58:
            r13 = r2
        L59:
            if (r13 != r0) goto L5c
            return r0
        L5c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9854Wg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
