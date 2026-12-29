package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Xg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9908Xg0 extends P32 implements Function2 {

    /* renamed from: f */
    public AbstractC10488ch0 f17870f;

    /* renamed from: g */
    public Context f17871g;

    /* renamed from: h */
    public int f17872h;

    /* renamed from: i */
    public int f17873i;

    /* renamed from: j */
    public int f17874j;

    /* renamed from: k */
    public /* synthetic */ Object f17875k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC10488ch0 f17876l;

    /* renamed from: m */
    public final /* synthetic */ Context f17877m;

    /* renamed from: n */
    public final /* synthetic */ int[] f17878n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9908Xg0(AbstractC10488ch0 abstractC10488ch0, Context context, int[] iArr, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17876l = abstractC10488ch0;
        this.f17877m = context;
        this.f17878n = iArr;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9908Xg0 c9908Xg0 = new C9908Xg0(this.f17876l, this.f17877m, this.f17878n, interfaceC8489yF);
        c9908Xg0.f17875k = obj;
        return c9908Xg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9908Xg0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0051 -> B:5:0x0054). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f17874j
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            int r1 = r8.f17873i
            int r3 = r8.f17872h
            android.content.Context r4 = r8.f17871g
            ch0 r5 = r8.f17870f
            java.lang.Object r6 = r8.f17875k
            int[] r6 = (int[]) r6
            p000.AbstractC13426uh0.m34954S(r9)
            goto L54
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.Object r9 = r8.f17875k
            SG r9 = (p000.InterfaceC1218SG) r9
            ch0 r1 = r8.f17876l
            android.content.Context r3 = r8.f17877m
            p000.AbstractC10488ch0.m11122a(r1, r9, r3)
            int[] r9 = r8.f17878n
            int r4 = r9.length
            r5 = 0
            r6 = r5
            r5 = r1
            r1 = r4
            r4 = r3
            r3 = r6
            r6 = r9
        L39:
            if (r3 >= r1) goto L56
            r9 = r6[r3]
            Lg0 r7 = r5.mo11123b()
            r8.f17875k = r6
            r8.f17870f = r5
            r8.f17871g = r4
            r8.f17872h = r3
            r8.f17873i = r1
            r8.f17874j = r2
            java.lang.Object r9 = r7.m4462a(r4, r9, r8)
            if (r9 != r0) goto L54
            return r0
        L54:
            int r3 = r3 + r2
            goto L39
        L56:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9908Xg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
