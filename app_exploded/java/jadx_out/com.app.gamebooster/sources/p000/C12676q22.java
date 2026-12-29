package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: q22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12676q22 {

    /* renamed from: a */
    public final List f55277a;

    /* renamed from: b */
    public final InterfaceC9006Go0 f55278b;

    public C12676q22(List<? extends InterfaceC11002fp0> list, InterfaceC9006Go0 interfaceC9006Go0) {
        AbstractC10379bz0.m10865q(list, "collection");
        AbstractC10379bz0.m10865q(interfaceC9006Go0, "_fallbackPushSub");
        this.f55277a = list;
        this.f55278b = interfaceC9006Go0;
    }

    /* renamed from: a */
    public final InterfaceC9006Go0 m33467a() {
        List list = this.f55277a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof InterfaceC9006Go0) {
                arrayList.add(obj);
            }
        }
        InterfaceC9006Go0 interfaceC9006Go0 = (InterfaceC9006Go0) AbstractC8207tz.m34797S0(arrayList);
        return interfaceC9006Go0 == null ? this.f55278b : interfaceC9006Go0;
    }
}
