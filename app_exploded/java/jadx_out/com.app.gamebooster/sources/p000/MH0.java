package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MH0 {

    /* renamed from: a */
    public int f9261a;

    /* renamed from: b */
    public final ArrayList f9262b;

    /* renamed from: c */
    public final ArrayList f9263c;

    /* renamed from: d */
    public final ArrayList f9264d;

    /* renamed from: e */
    public final ArrayList f9265e;

    /* renamed from: f */
    public final ArrayList f9266f;

    /* renamed from: g */
    public final ArrayList f9267g;

    /* renamed from: h */
    public final ArrayList f9268h;

    public MH0(int i, String str) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f9261a = i;
        this.f9262b = new ArrayList(0);
        this.f9263c = new ArrayList(0);
        this.f9264d = new ArrayList(0);
        this.f9265e = new ArrayList();
        this.f9266f = new ArrayList(0);
        this.f9267g = new ArrayList(0);
        InterfaceC11036g01.f45334a.getClass();
        List m29273a = C10873f01.m29273a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29273a, 10));
        Iterator it = m29273a.iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            arrayList.add(new C10258bD0());
        }
        this.f9268h = arrayList;
    }
}
