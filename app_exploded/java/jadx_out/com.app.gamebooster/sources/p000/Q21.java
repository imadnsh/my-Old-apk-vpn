package p000;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q21 implements InterfaceC8493yJ, InterfaceC8429xJ {

    /* renamed from: a */
    public final ArrayList f12164a;

    /* renamed from: b */
    public final InterfaceC13291tq1 f12165b;

    /* renamed from: c */
    public int f12166c;

    /* renamed from: d */
    public EnumC10359bs1 f12167d;

    /* renamed from: e */
    public InterfaceC8429xJ f12168e;

    /* renamed from: f */
    public List f12169f;

    /* renamed from: g */
    public boolean f12170g;

    public Q21(ArrayList arrayList, InterfaceC13291tq1 interfaceC13291tq1) {
        this.f12165b = interfaceC13291tq1;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f12164a = arrayList;
        this.f12166c = 0;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        return ((InterfaceC8493yJ) this.f12164a.get(0)).mo2370a();
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        List list = this.f12169f;
        if (list != null) {
            this.f12165b.mo3939a(list);
        }
        this.f12169f = null;
        Iterator it = this.f12164a.iterator();
        while (it.hasNext()) {
            ((InterfaceC8493yJ) it.next()).mo2371b();
        }
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: c */
    public final void mo4094c(Exception exc) {
        List list = this.f12169f;
        H02.m2941p(list, "Argument must not be null");
        list.add(exc);
        m5872g();
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        this.f12170g = true;
        Iterator it = this.f12164a.iterator();
        while (it.hasNext()) {
            ((InterfaceC8493yJ) it.next()).cancel();
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        this.f12167d = enumC10359bs1;
        this.f12168e = interfaceC8429xJ;
        this.f12169f = (List) this.f12165b.mo3940b();
        ((InterfaceC8493yJ) this.f12164a.get(this.f12166c)).mo2372d(enumC10359bs1, this);
        if (this.f12170g) {
            cancel();
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return ((InterfaceC8493yJ) this.f12164a.get(0)).mo2373e();
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: f */
    public final void mo4095f(Object obj) {
        if (obj != null) {
            this.f12168e.mo4095f(obj);
        } else {
            m5872g();
        }
    }

    /* renamed from: g */
    public final void m5872g() {
        if (this.f12170g) {
            return;
        }
        if (this.f12166c < this.f12164a.size() - 1) {
            this.f12166c++;
            mo2372d(this.f12167d, this.f12168e);
        } else {
            H02.m2940o(this.f12169f);
            this.f12168e.mo4094c(new GlideException("Fetch failed", new ArrayList(this.f12169f)));
        }
    }
}
