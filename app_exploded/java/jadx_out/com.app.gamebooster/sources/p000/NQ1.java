package p000;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class NQ1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f10124a;

    public /* synthetic */ NQ1(int i) {
        this.f10124a = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10124a) {
            case 0:
                XD0 xd0 = (XD0) obj;
                List list = (List) obj2;
                AbstractC10379bz0.m10865q(xd0, "clazz");
                AbstractC10379bz0.m10865q(list, "types");
                ArrayList m33265H = AbstractC12586pY0.m33265H(AbstractC12586pY0.f54873d, list, true);
                AbstractC10379bz0.m10862n(m33265H);
                InterfaceC14014yF0 m33298z = AbstractC12586pY0.m33298z(xd0, m33265H, new C7803oP(list, 2));
                if (m33298z != null) {
                    return AbstractC10379bz0.m10824G(m33298z);
                }
                return null;
            case 1:
                C10735e82 c10735e82 = (C10735e82) obj2;
                return Uv2.m7484S(Float.valueOf(c10735e82.f43847a.m4181h()), Boolean.valueOf(((EnumC8937Fg1) c10735e82.f43852f.getValue()) == EnumC8937Fg1.f4454a));
            case 2:
                LL1 ll1 = (LL1) obj;
                B82 b82 = (B82) obj2;
                return Uv2.m7510j(PL1.m5605a(b82.f882a, PL1.f11493a, ll1), PL1.m5605a(new C13512v92(b82.f883b), PL1.f11508p, ll1));
            case 3:
                InterfaceC0344FG interfaceC0344FG = (InterfaceC0344FG) obj2;
                if (!(interfaceC0344FG instanceof U92)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC0344FG : Integer.valueOf(intValue + 1);
            case 4:
                U92 u92 = (U92) obj;
                InterfaceC0344FG interfaceC0344FG2 = (InterfaceC0344FG) obj2;
                if (u92 != null) {
                    return u92;
                }
                if (interfaceC0344FG2 instanceof U92) {
                    return (U92) interfaceC0344FG2;
                }
                return null;
            case 5:
                return (C10143aa2) obj;
            default:
                View view = (View) obj2;
                ViewGroupManager.Companion.getClass();
                Integer m3323a = Hn2.m3323a((View) obj);
                int intValue2 = m3323a != null ? m3323a.intValue() : 0;
                Integer m3323a2 = Hn2.m3323a(view);
                return Integer.valueOf(intValue2 - (m3323a2 != null ? m3323a2.intValue() : 0));
        }
    }
}
