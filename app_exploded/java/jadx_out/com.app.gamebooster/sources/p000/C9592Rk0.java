package p000;

import com.huawei.hms.location.FusedLocationProviderClient;
import kotlin.jvm.functions.Function1;

/* renamed from: Rk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9592Rk0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f13312f;

    /* renamed from: g */
    public final /* synthetic */ FusedLocationProviderClient f13313g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f13314h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9592Rk0(FusedLocationProviderClient fusedLocationProviderClient, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f13313g = fusedLocationProviderClient;
        this.f13314h = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9592Rk0(this.f13313g, this.f13314h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9592Rk0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f13312f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Sq2 sq2 = new Sq2();
            this.f13313g.getLastLocation().addOnSuccessListener(new C9484Pk0()).addOnFailureListener(new C9538Qk0());
            this.f13312f = 1;
            if (sq2.f14158a.mo129d(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
