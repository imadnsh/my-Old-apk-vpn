package p000;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: qW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12745qW0 extends AbstractC7581l1 {

    /* renamed from: a */
    public final /* synthetic */ int f55629a = 1;

    /* renamed from: b */
    public final Object f55630b;

    public C12745qW0(C13071sW0 c13071sW0) {
        this.f55630b = c13071sW0;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f55629a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.f55629a) {
            case 0:
                String group = ((C13071sW0) this.f55630b).f57039a.group(i);
                return group == null ? "" : group;
            default:
                return ((List) this.f55630b).get(AbstractC8207tz.m34783E0(i, this));
        }
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        switch (this.f55629a) {
            case 0:
                return ((C13071sW0) this.f55630b).f57039a.groupCount() + 1;
            default:
                return ((List) this.f55630b).size();
        }
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f55629a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p000.AbstractC7581l1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f55629a) {
            case 1:
                return new GI1(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f55629a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public ListIterator listIterator() {
        switch (this.f55629a) {
            case 1:
                return new GI1(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.f55629a) {
            case 1:
                return new GI1(this, i);
            default:
                return super.listIterator(i);
        }
    }

    public C12745qW0(List list) {
        AbstractC10379bz0.m10865q(list, "delegate");
        this.f55630b = list;
    }
}
