package p000;

import java.net.HttpURLConnection;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: xl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13927xl0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f60571f;

    /* renamed from: g */
    public HttpURLConnection f60572g;

    /* renamed from: h */
    public HttpURLConnection f60573h;

    /* renamed from: i */
    public String f60574i;

    /* renamed from: j */
    public int f60575j;

    /* renamed from: k */
    public final /* synthetic */ C13275tl0 f60576k;

    /* renamed from: l */
    public final /* synthetic */ String f60577l;

    /* renamed from: m */
    public final /* synthetic */ int f60578m;

    /* renamed from: n */
    public final /* synthetic */ JSONObject f60579n;

    /* renamed from: o */
    public final /* synthetic */ String f60580o;

    /* renamed from: p */
    public final /* synthetic */ C8667Ag1 f60581p;

    /* renamed from: q */
    public final /* synthetic */ YE1 f60582q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13927xl0(C13275tl0 c13275tl0, String str, int i, JSONObject jSONObject, String str2, C8667Ag1 c8667Ag1, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f60576k = c13275tl0;
        this.f60577l = str;
        this.f60578m = i;
        this.f60579n = jSONObject;
        this.f60580o = str2;
        this.f60581p = c8667Ag1;
        this.f60582q = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C13927xl0(this.f60576k, this.f60577l, this.f60578m, this.f60579n, this.f60580o, this.f60581p, this.f60582q, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C13927xl0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0467 A[Catch: all -> 0x0485, TryCatch #2 {all -> 0x0485, blocks: (B:53:0x0463, B:55:0x0467, B:58:0x046c, B:59:0x0499, B:66:0x0487), top: B:52:0x0463 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04a8  */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v36 */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13927xl0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
