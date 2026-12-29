package p000;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class DK0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f2580a = 1;

    /* renamed from: b */
    public final /* synthetic */ int f2581b;

    /* renamed from: c */
    public final /* synthetic */ Object f2582c;

    public /* synthetic */ DK0(int i, Collection collection) {
        this.f2581b = i;
        this.f2582c = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f2580a) {
            case 0:
                QL0 ql0 = (QL0) obj;
                C1093QO c1093qo = ((HK0) this.f2582c).f5631a;
                OW1 m29041J = AbstractC6490eM.m29041J();
                AbstractC6490eM.m29075m0(m29041J, AbstractC6490eM.m29059c0(m29041J), m29041J != null ? m29041J.mo5217e() : null);
                c1093qo.getClass();
                int i = ql0.f12415a;
                if (i == -1) {
                    i = 2;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    ql0.m6005a(this.f2581b + i2);
                }
                return Ti2.f14964a;
            default:
                return Boolean.valueOf(((List) obj).addAll(this.f2581b, (Collection) this.f2582c));
        }
    }

    public /* synthetic */ DK0(HK0 hk0, int i) {
        this.f2582c = hk0;
        this.f2581b = i;
    }
}
