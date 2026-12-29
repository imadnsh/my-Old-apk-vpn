package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: Wh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9856Wh0 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f17125f;

    /* renamed from: g */
    public C9532Qh0 f17126g;

    /* renamed from: h */
    public TE1 f17127h;

    /* renamed from: i */
    public YE1 f17128i;

    /* renamed from: j */
    public int f17129j;

    /* renamed from: k */
    public final /* synthetic */ C9532Qh0 f17130k;

    /* renamed from: l */
    public final /* synthetic */ TE1 f17131l;

    /* renamed from: m */
    public final /* synthetic */ YE1 f17132m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9856Wh0(C9532Qh0 c9532Qh0, TE1 te1, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17130k = c9532Qh0;
        this.f17131l = te1;
        this.f17132m = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9856Wh0(this.f17130k, this.f17131l, this.f17132m, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9856Wh0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0045, code lost:
    
        if (r11.m31419e(r10) == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f17129j
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlinx.coroutines.sync.Mutex r0 = r10.f17125f
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: java.lang.Throwable -> L14 kotlinx.coroutines.TimeoutCancellationException -> L95
            goto L92
        L14:
            r11 = move-exception
            goto La3
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            YE1 r1 = r10.f17128i
            TE1 r5 = r10.f17127h
            Qh0 r6 = r10.f17126g
            kotlinx.coroutines.sync.Mutex r7 = r10.f17125f
            p000.AbstractC13426uh0.m34954S(r11)
            r11 = r7
            goto L48
        L2c:
            p000.AbstractC13426uh0.m34954S(r11)
            Qh0 r6 = r10.f17130k
            j41 r11 = r6.f12604d
            r10.f17125f = r11
            r10.f17126g = r6
            TE1 r5 = r10.f17131l
            r10.f17127h = r5
            YE1 r1 = r10.f17132m
            r10.f17128i = r1
            r10.f17129j = r3
            java.lang.Object r7 = r11.m31419e(r10)
            if (r7 != r0) goto L48
            goto L90
        L48:
            Yh0 r7 = r6.f12606f     // Catch: java.lang.Throwable -> L5b
            if (r7 == 0) goto L73
            android.location.Location r0 = r6.f12608h     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L60
            F20 r0 = r6.f12605e     // Catch: java.lang.Throwable -> L5b
            Uh0 r1 = new Uh0     // Catch: java.lang.Throwable -> L5b
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L5b
            r0.m2065a(r1)     // Catch: java.lang.Throwable -> L5b
            goto L69
        L5b:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
            goto La3
        L60:
            android.location.Location r0 = r6.getLastLocation()     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L69
            p000.C9532Qh0.m6084a(r6, r0)     // Catch: java.lang.Throwable -> L5b
        L69:
            Qh0$d r0 = r6.f12607g     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L70
            r0.m6086c(r3)     // Catch: java.lang.Throwable -> L5b
        L70:
            r5.f14597a = r3     // Catch: java.lang.Throwable -> L5b
            goto L9b
        L73:
            Qh0$a r3 = p000.C9532Qh0.f12599i     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r3.getClass()     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            int r3 = p000.C9532Qh0.f12600j     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            long r7 = (long) r3     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            Vh0 r3 = new Vh0     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r3.<init>(r1, r6, r5, r4)     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r10.f17125f = r11     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r10.f17126g = r4     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r10.f17127h = r4     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r10.f17128i = r4     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            r10.f17129j = r2     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            java.lang.Object r1 = p000.C90.m1098l0(r7, r3, r10)     // Catch: java.lang.Throwable -> L5b kotlinx.coroutines.TimeoutCancellationException -> L94
            if (r1 != r0) goto L91
        L90:
            return r0
        L91:
            r0 = r11
        L92:
            r11 = r0
            goto L9b
        L94:
            r0 = r11
        L95:
            java.lang.String r11 = "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions."
            p000.PS0.m5640g(r11, r4)     // Catch: java.lang.Throwable -> L14
            goto L92
        L9b:
            j41 r11 = (p000.C11537j41) r11
            r11.m31421g(r4)
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        La3:
            j41 r0 = (p000.C11537j41) r0
            r0.m31421g(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9856Wh0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
