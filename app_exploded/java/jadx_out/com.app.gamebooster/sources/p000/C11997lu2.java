package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.jvm.functions.Function2;

/* renamed from: lu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11997lu2 extends P32 implements Function2 {

    /* renamed from: f */
    public C6523er f51931f;

    /* renamed from: g */
    public int f51932g;

    /* renamed from: h */
    public /* synthetic */ Object f51933h;

    /* renamed from: i */
    public final /* synthetic */ ContentResolver f51934i;

    /* renamed from: j */
    public final /* synthetic */ Uri f51935j;

    /* renamed from: k */
    public final /* synthetic */ C1478WH f51936k;

    /* renamed from: l */
    public final /* synthetic */ C7496jr f51937l;

    /* renamed from: m */
    public final /* synthetic */ Context f51938m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11997lu2(ContentResolver contentResolver, Uri uri, C1478WH c1478wh, C7496jr c7496jr, Context context, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51934i = contentResolver;
        this.f51935j = uri;
        this.f51936k = c1478wh;
        this.f51937l = c7496jr;
        this.f51938m = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11997lu2 c11997lu2 = new C11997lu2(this.f51934i, this.f51935j, this.f51936k, this.f51937l, this.f51938m, interfaceC8489yF);
        c11997lu2.f51933h = obj;
        return c11997lu2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11997lu2) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        if (r6.emit(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:9:0x0044, B:15:0x0055, B:17:0x005d, B:25:0x002c, B:27:0x003d), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f51932g
            r2 = 2
            r3 = 1
            WH r4 = r10.f51936k
            android.content.ContentResolver r5 = r10.f51934i
            if (r1 == 0) goto L30
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            er r1 = r10.f51931f
            java.lang.Object r6 = r10.f51933h
            A90 r6 = (p000.A90) r6
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            er r1 = r10.f51931f
            java.lang.Object r6 = r10.f51933h
            A90 r6 = (p000.A90) r6
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p000.AbstractC13426uh0.m34954S(r11)
            java.lang.Object r11 = r10.f51933h
            A90 r11 = (p000.A90) r11
            android.net.Uri r1 = r10.f51935j
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            jr r1 = r10.f51937l     // Catch: java.lang.Throwable -> L1c
            er r6 = new er     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f51933h = r11     // Catch: java.lang.Throwable -> L1c
            r10.f51931f = r6     // Catch: java.lang.Throwable -> L1c
            r10.f51932g = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.m29205a(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            goto L7f
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.m29206c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f51938m     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f51933h = r6     // Catch: java.lang.Throwable -> L1c
            r10.f51931f = r1     // Catch: java.lang.Throwable -> L1c
            r10.f51932g = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
        L7f:
            return r0
        L80:
            r5.unregisterContentObserver(r4)
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        L86:
            r5.unregisterContentObserver(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11997lu2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
