package p000;

import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: vl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13601vl0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f59320f;

    /* renamed from: g */
    public final /* synthetic */ C13275tl0 f59321g;

    /* renamed from: h */
    public final /* synthetic */ String f59322h;

    /* renamed from: i */
    public final /* synthetic */ String f59323i;

    /* renamed from: j */
    public final /* synthetic */ JSONObject f59324j;

    /* renamed from: k */
    public final /* synthetic */ int f59325k;

    /* renamed from: l */
    public final /* synthetic */ C8667Ag1 f59326l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13601vl0(C13275tl0 c13275tl0, String str, String str2, JSONObject jSONObject, int i, C8667Ag1 c8667Ag1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59321g = c13275tl0;
        this.f59322h = str;
        this.f59323i = str2;
        this.f59324j = jSONObject;
        this.f59325k = i;
        this.f59326l = c8667Ag1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13601vl0(this.f59321g, this.f59322h, this.f59323i, this.f59324j, this.f59325k, this.f59326l, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13601vl0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59320f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f59320f = 1;
        Object m34740b = C13275tl0.m34740b(this.f59321g, this.f59322h, this.f59323i, this.f59324j, this.f59325k, this.f59326l, this);
        return m34740b == enumC1281TG ? enumC1281TG : m34740b;
    }
}
