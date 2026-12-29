package p000;

import java.util.Map;

/* renamed from: iG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11407iG1 extends AbstractC13622vs0 {

    /* renamed from: d */
    public final transient AbstractC12970rs0 f47019d;

    /* renamed from: e */
    public final transient Object[] f47020e;

    /* renamed from: f */
    public final transient int f47021f;

    public C11407iG1(AbstractC12970rs0 abstractC12970rs0, Object[] objArr, int i) {
        this.f47019d = abstractC12970rs0;
        this.f47020e = objArr;
        this.f47021f = i;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        return mo29645a().mo29646b(i, objArr);
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f47019d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return true;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        return mo29645a().listIterator(0);
    }

    @Override // p000.AbstractC13622vs0
    /* renamed from: q */
    public final AbstractC12315ns0 mo30275q() {
        return new C11244hG1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f47021f;
    }
}
