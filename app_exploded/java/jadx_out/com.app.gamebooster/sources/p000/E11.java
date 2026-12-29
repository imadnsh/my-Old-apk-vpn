package p000;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class E11 {

    /* renamed from: a */
    public final HashMap f3098a = new HashMap();

    /* renamed from: b */
    public final ArrayList f3099b;

    /* renamed from: c */
    public volatile boolean f3100c;

    public E11(List list, ArrayList arrayList) {
        new HashMap();
        this.f3099b = new ArrayList();
        this.f3100c = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m1721b((InterfaceC13314ty0) it.next());
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            throw GD0.m2522d(it2);
        }
    }

    /* renamed from: a */
    public final void m1720a() {
        ArrayList arrayList = new ArrayList(this.f3098a.values());
        Iterator it = this.f3099b.iterator();
        while (it.hasNext()) {
            InterfaceC13314ty0 interfaceC13314ty0 = (InterfaceC13314ty0) ((WeakReference) it.next()).get();
            if (interfaceC13314ty0 != null) {
                arrayList.add(interfaceC13314ty0);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC13314ty0) it2.next()).mo32538b(this);
        }
    }

    /* renamed from: b */
    public final void m1721b(InterfaceC13314ty0 interfaceC13314ty0) {
        Iterator it = interfaceC13314ty0.mo4162a().iterator();
        while (it.hasNext()) {
            this.f3098a.put((Class) it.next(), interfaceC13314ty0);
        }
    }
}
