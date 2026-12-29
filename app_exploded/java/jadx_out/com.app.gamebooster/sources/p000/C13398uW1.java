package p000;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: uW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13398uW1 implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ int f58504a;

    /* renamed from: b */
    public int f58505b = -1;

    /* renamed from: c */
    public boolean f58506c;

    /* renamed from: d */
    public Iterator f58507d;

    /* renamed from: e */
    public final /* synthetic */ AbstractMap f58508e;

    public /* synthetic */ C13398uW1(AbstractMap abstractMap, int i) {
        this.f58504a = i;
        this.f58508e = abstractMap;
    }

    /* renamed from: a */
    public final Iterator m34921a() {
        switch (this.f58504a) {
            case 0:
                if (this.f58507d == null) {
                    this.f58507d = ((C12254nW1) this.f58508e).f53280c.entrySet().iterator();
                }
                break;
            case 1:
                if (this.f58507d == null) {
                    this.f58507d = ((C12419oW1) this.f58508e).f54039c.entrySet().iterator();
                }
                break;
            default:
                if (this.f58507d == null) {
                    this.f58507d = ((C12583pW1) this.f58508e).f54861b.entrySet().iterator();
                }
                break;
        }
        return this.f58507d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f58504a) {
            case 0:
                int i = this.f58505b + 1;
                C12254nW1 c12254nW1 = (C12254nW1) this.f58508e;
                if (i >= c12254nW1.f53279b.size()) {
                    if (c12254nW1.f53280c.isEmpty() || !m34921a().hasNext()) {
                    }
                }
                break;
            case 1:
                if (this.f58505b + 1 < ((C12419oW1) this.f58508e).f54038b.size() || m34921a().hasNext()) {
                }
                break;
            default:
                int i2 = this.f58505b + 1;
                C12583pW1 c12583pW1 = (C12583pW1) this.f58508e;
                if (i2 >= c12583pW1.f54860a.size()) {
                    if (c12583pW1.f54861b.isEmpty() || !m34921a().hasNext()) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f58504a) {
            case 0:
                this.f58506c = true;
                int i = this.f58505b + 1;
                this.f58505b = i;
                C12254nW1 c12254nW1 = (C12254nW1) this.f58508e;
                if (i >= c12254nW1.f53279b.size()) {
                    break;
                } else {
                    break;
                }
            case 1:
                this.f58506c = true;
                int i2 = this.f58505b + 1;
                this.f58505b = i2;
                C12419oW1 c12419oW1 = (C12419oW1) this.f58508e;
                if (i2 >= c12419oW1.f54038b.size()) {
                    break;
                } else {
                    break;
                }
            default:
                this.f58506c = true;
                int i3 = this.f58505b + 1;
                this.f58505b = i3;
                C12583pW1 c12583pW1 = (C12583pW1) this.f58508e;
                if (i3 >= c12583pW1.f54860a.size()) {
                    break;
                } else {
                    break;
                }
        }
        return (Map.Entry) m34921a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.f58504a;
        AbstractMap abstractMap = this.f58508e;
        switch (i) {
            case 0:
                C12254nW1 c12254nW1 = (C12254nW1) abstractMap;
                if (!this.f58506c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f58506c = false;
                int i2 = C12254nW1.f53277g;
                c12254nW1.m32743b();
                if (this.f58505b >= c12254nW1.f53279b.size()) {
                    m34921a().remove();
                    return;
                }
                int i3 = this.f58505b;
                this.f58505b = i3 - 1;
                c12254nW1.m32748g(i3);
                return;
            case 1:
                C12419oW1 c12419oW1 = (C12419oW1) abstractMap;
                if (!this.f58506c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f58506c = false;
                int i4 = C12419oW1.f54036f;
                c12419oW1.m33009b();
                if (this.f58505b >= c12419oW1.f54038b.size()) {
                    m34921a().remove();
                    return;
                }
                int i5 = this.f58505b;
                this.f58505b = i5 - 1;
                c12419oW1.m33013f(i5);
                return;
            default:
                C12583pW1 c12583pW1 = (C12583pW1) abstractMap;
                if (!this.f58506c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f58506c = false;
                int i6 = C12583pW1.f54859f;
                c12583pW1.m33250b();
                if (this.f58505b >= c12583pW1.f54860a.size()) {
                    m34921a().remove();
                    return;
                }
                int i7 = this.f58505b;
                this.f58505b = i7 - 1;
                c12583pW1.m33255h(i7);
                return;
        }
    }
}
