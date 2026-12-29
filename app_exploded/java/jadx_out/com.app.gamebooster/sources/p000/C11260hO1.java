package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: hO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11260hO1 extends P32 implements Function2 {

    /* renamed from: f */
    public C11912lO1 f46247f;

    /* renamed from: g */
    public XE1 f46248g;

    /* renamed from: h */
    public long f46249h;

    /* renamed from: i */
    public int f46250i;

    /* renamed from: j */
    public /* synthetic */ Object f46251j;

    /* renamed from: k */
    public final /* synthetic */ C11912lO1 f46252k;

    /* renamed from: l */
    public final /* synthetic */ XE1 f46253l;

    /* renamed from: m */
    public final /* synthetic */ long f46254m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11260hO1(C11912lO1 c11912lO1, XE1 xe1, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46252k = c11912lO1;
        this.f46253l = xe1;
        this.f46254m = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11260hO1 c11260hO1 = new C11260hO1(this.f46252k, this.f46253l, this.f46254m, interfaceC8489yF);
        c11260hO1.f46251j = obj;
        return c11260hO1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11260hO1) create((C11423iO1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11912lO1 c11912lO1;
        XE1 xe1;
        long j;
        C11912lO1 c11912lO12;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46250i;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11423iO1 c11423iO1 = (C11423iO1) this.f46251j;
            c11912lO1 = this.f46252k;
            C11097gO1 c11097gO1 = new C11097gO1(c11912lO1, c11423iO1);
            InterfaceC10083a90 interfaceC10083a90 = c11912lO1.f51539c;
            xe1 = this.f46253l;
            long j2 = xe1.f17533a;
            EnumC8937Fg1 enumC8937Fg1 = c11912lO1.f51540d;
            EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4455b;
            long j3 = this.f46254m;
            float m32205d = c11912lO1.m32205d(enumC8937Fg1 == enumC8937Fg12 ? C13280tm2.m34748b(j3) : C13280tm2.m34749c(j3));
            this.f46251j = c11912lO1;
            this.f46247f = c11912lO1;
            this.f46248g = xe1;
            this.f46249h = j2;
            this.f46250i = 1;
            obj = interfaceC10083a90.performFling(c11097gO1, m32205d, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            j = j2;
            c11912lO12 = c11912lO1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.f46249h;
            xe1 = this.f46248g;
            c11912lO1 = this.f46247f;
            c11912lO12 = (C11912lO1) this.f46251j;
            AbstractC13426uh0.m34954S(obj);
        }
        float m32205d2 = c11912lO12.m32205d(((Number) obj).floatValue());
        xe1.f17533a = c11912lO1.f51540d == EnumC8937Fg1.f4455b ? C13280tm2.m34747a(j, m32205d2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2) : C13280tm2.m34747a(j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m32205d2, 1);
        return Ti2.f14964a;
    }
}
