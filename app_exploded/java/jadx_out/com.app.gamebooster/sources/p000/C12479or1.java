package p000;

import com.ironsource.C3427He;
import com.ironsource.C3463Je;
import com.ironsource.C3696We;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: or1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C12479or1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f54325a;

    /* renamed from: b */
    public final /* synthetic */ YE1 f54326b;

    public /* synthetic */ C12479or1(YE1 ye1, int i) {
        this.f54325a = i;
        this.f54326b = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ti2 m20086a;
        Ti2 m20087a;
        switch (this.f54325a) {
            case 0:
                InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) obj;
                AbstractC10379bz0.m10863o(interfaceC14232ze2, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                SL0 sl0 = ((Be2) interfaceC14232ze2).f1194a;
                YE1 ye1 = this.f54326b;
                List list = (List) ye1.f18428a;
                if (list != null) {
                    list.add(sl0);
                } else {
                    list = Uv2.m7487V(sl0);
                }
                ye1.f18428a = list;
                return EnumC14070ye2.f61312b;
            case 1:
                InterfaceC10279bN1 interfaceC10279bN1 = (InterfaceC10279bN1) obj;
                AbstractC10379bz0.m10865q(interfaceC10279bN1, "it");
                return Boolean.valueOf(interfaceC10279bN1 != this.f54326b.f18428a && ((C10116aN1) interfaceC10279bN1).mo6346a());
            case 2:
                SM1 sm1 = (SM1) obj;
                AbstractC10379bz0.m10865q(sm1, "it");
                return Boolean.valueOf(sm1 != this.f54326b.f18428a);
            case 3:
                SM1 sm12 = (SM1) obj;
                AbstractC10379bz0.m10865q(sm12, "it");
                return Boolean.valueOf(sm12 != this.f54326b.f18428a);
            case 4:
                OB0 ob0 = (OB0) obj;
                AbstractC10379bz0.m10865q(ob0, "it");
                this.f54326b.f18428a = ob0;
                return Ti2.f14964a;
            case 5:
                m20086a = C3696We.m20086a(this.f54326b, (C3427He) obj);
                return m20086a;
            default:
                m20087a = C3696We.m20087a(this.f54326b, (C3463Je) obj);
                return m20087a;
        }
    }
}
