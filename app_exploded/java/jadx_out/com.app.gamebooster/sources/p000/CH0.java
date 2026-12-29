package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CH0 {

    /* renamed from: a */
    public int f1768a;

    /* renamed from: b */
    public final ArrayList f1769b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f1770c = new ArrayList(0);

    /* renamed from: d */
    public final ArrayList f1771d = new ArrayList(0);

    /* renamed from: e */
    public final ArrayList f1772e;

    public CH0(int i) {
        this.f1768a = i;
        InterfaceC11036g01.f45334a.getClass();
        List m29273a = C10873f01.m29273a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29273a, 10));
        Iterator it = m29273a.iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            arrayList.add(new ZC0());
        }
        this.f1772e = arrayList;
    }
}
