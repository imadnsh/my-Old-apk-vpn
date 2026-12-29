package p000;

/* renamed from: jG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11570jG1 extends AbstractC13622vs0 {

    /* renamed from: d */
    public final transient AbstractC12970rs0 f49902d;

    /* renamed from: e */
    public final transient C11733kG1 f49903e;

    public C11570jG1(AbstractC12970rs0 abstractC12970rs0, C11733kG1 c11733kG1) {
        this.f49902d = abstractC12970rs0;
        this.f49903e = c11733kG1;
    }

    @Override // p000.AbstractC13622vs0, p000.AbstractC11011fs0
    /* renamed from: a */
    public final AbstractC12315ns0 mo29645a() {
        return this.f49903e;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        return this.f49903e.mo29646b(i, objArr);
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f49902d.get(obj) != null;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return true;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        return this.f49903e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((C11896lG1) this.f49902d).f51451f;
    }
}
