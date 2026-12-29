package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Ne1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9365Ne1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10352f;

    /* renamed from: g */
    public final /* synthetic */ C9149Je1 f10353g;

    /* renamed from: h */
    public final /* synthetic */ Context f10354h;

    /* renamed from: i */
    public final /* synthetic */ String f10355i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9365Ne1(C9149Je1 c9149Je1, Context context, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10353g = c9149Je1;
        this.f10354h = context;
        this.f10355i = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9365Ne1(this.f10353g, this.f10354h, this.f10355i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9365Ne1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0031 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:16:0x001e, B:18:0x0027, B:23:0x0031, B:31:0x0037), top: B:15:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0037 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:16:0x001e, B:18:0x0027, B:23:0x0031, B:31:0x0037), top: B:15:0x001e }] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f10352f
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 != r3) goto Le
            p000.AbstractC13426uh0.m34954S(r8)
            goto L60
        Le:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L16:
            p000.AbstractC13426uh0.m34954S(r8)
            Je1 r8 = r7.f10353g
            java.lang.Object r1 = r8.f7303r
            monitor-enter(r1)
            sv0 r4 = r8.f7287b     // Catch: java.lang.Throwable -> L35
            r4.getClass()     // Catch: java.lang.Throwable -> L35
            sv0 r5 = p000.EnumC13142sv0.IN_PROGRESS     // Catch: java.lang.Throwable -> L35
            if (r4 == r5) goto L2e
            sv0 r6 = p000.EnumC13142sv0.SUCCESS     // Catch: java.lang.Throwable -> L35
            if (r4 != r6) goto L2c
            goto L2e
        L2c:
            r4 = r2
            goto L2f
        L2e:
            r4 = r3
        L2f:
            if (r4 == 0) goto L37
            QA r8 = r8.f7286a     // Catch: java.lang.Throwable -> L35
            r4 = r2
            goto L4a
        L35:
            r8 = move-exception
            goto L7d
        L37:
            r8.f7287b = r5     // Catch: java.lang.Throwable -> L35
            QA r4 = p000.C90.m1075a()     // Catch: java.lang.Throwable -> L35
            r8.f7286a = r4     // Catch: java.lang.Throwable -> L35
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L35
            java.lang.String r5 = "OneSignal initWithContext failed."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L35
            r8.f7288c = r4     // Catch: java.lang.Throwable -> L35
            r8 = 0
            r4 = r3
        L4a:
            monitor-exit(r1)
            if (r4 != 0) goto L6e
            fS0 r1 = p000.EnumC10941fS0.DEBUG
            java.lang.String r4 = "initWithContext: init already in progress or completed, awaiting completion"
            p000.PS0.m5637d(r1, r4)
            p000.AbstractC10379bz0.m10862n(r8)
            r7.f10352f = r3
            java.lang.Object r8 = r8.m32633s(r7)
            if (r8 != r0) goto L60
            return r0
        L60:
            Je1 r8 = r7.f10353g
            sv0 r8 = r8.f7287b
            sv0 r0 = p000.EnumC13142sv0.SUCCESS
            if (r8 != r0) goto L69
            r2 = r3
        L69:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        L6e:
            Je1 r8 = r7.f10353g
            android.content.Context r0 = r7.f10354h
            java.lang.String r1 = r7.f10355i
            boolean r8 = p000.C9149Je1.m3854b(r8, r0, r1)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L7d:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9365Ne1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
