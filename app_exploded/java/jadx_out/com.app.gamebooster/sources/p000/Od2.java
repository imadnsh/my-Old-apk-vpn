package p000;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Od2 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f11009a;

    /* renamed from: b */
    public Iterator f11010b;

    /* renamed from: c */
    public final Object f11011c;

    public Od2(C6732i1 c6732i1) {
        this.f11009a = 1;
        this.f11011c = new ArrayList();
        this.f11010b = c6732i1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11009a) {
        }
        return this.f11010b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11009a) {
            case 0:
                return ((Pd2) this.f11011c).f11727b.invoke(this.f11010b.next());
            default:
                Object next = this.f11010b.next();
                ArrayList arrayList = (ArrayList) this.f11011c;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                C6732i1 c6732i1 = viewGroup != null ? new C6732i1(viewGroup, 10) : null;
                if (c6732i1 == null || !c6732i1.hasNext()) {
                    while (!this.f11010b.hasNext() && !arrayList.isEmpty()) {
                        this.f11010b = (Iterator) AbstractC8207tz.m34804Z0(arrayList);
                        AbstractC8539yz.m36250C0(arrayList);
                    }
                } else {
                    arrayList.add(this.f11010b);
                    this.f11010b = c6732i1;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f11009a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public Od2(Pd2 pd2) {
        this.f11009a = 0;
        this.f11011c = pd2;
        this.f11010b = pd2.f11726a.iterator();
    }
}
