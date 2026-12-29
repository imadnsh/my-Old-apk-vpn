package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZK0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19192a;

    /* renamed from: b */
    public final C10111aL0 f19193b;

    public /* synthetic */ ZK0(C10111aL0 c10111aL0, int i) {
        this.f19192a = i;
        this.f19193b = c10111aL0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f19192a) {
            case 0:
                C10111aL0 c10111aL0 = this.f19193b;
                C14046yV0 c14046yV0 = ((C13024sA0) c10111aL0.f19963i.f15038b).f56767l;
                String str = c10111aL0.f16453f.f13237a.f14001a;
                c14046yV0.getClass();
                AbstractC10379bz0.m10865q(str, "packageFqName");
                return AbstractC10949fW0.m29447t0(new ArrayList());
            case 1:
                this.f19193b.f19962h.getClass();
                return new ArrayList(AbstractC8272uz.m35021t0(C12994s00.f56619a, 10));
            default:
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((Map) R81.m6211I(this.f19193b.f19964j, C10111aL0.f19961n[0])).entrySet()) {
                    String str2 = (String) entry.getKey();
                    EF1 ef1 = (EF1) entry.getValue();
                    YC0 m8476c = YC0.m8476c(str2);
                    C11573jI0 c11573jI0 = ef1.f3258b;
                    EnumC11410iI0 enumC11410iI0 = c11573jI0.f49912a;
                    int ordinal = enumC11410iI0.ordinal();
                    if (ordinal == 2) {
                        hashMap.put(m8476c, m8476c);
                    } else if (ordinal == 5) {
                        String str3 = c11573jI0.f49917f;
                        if (enumC11410iI0 != EnumC11410iI0.f47037i) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            hashMap.put(m8476c, YC0.m8476c(str3));
                        }
                    }
                }
                return hashMap;
        }
    }
}
