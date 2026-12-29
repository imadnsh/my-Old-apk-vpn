package p000;

import com.ironsource.C5126m4;

/* renamed from: jV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11600jV1 extends AbstractC13622vs0 {

    /* renamed from: d */
    public final transient Object f50036d;

    public C11600jV1(Object obj) {
        obj.getClass();
        this.f50036d = obj;
    }

    @Override // p000.AbstractC13622vs0, p000.AbstractC11011fs0
    /* renamed from: a */
    public final AbstractC12315ns0 mo29645a() {
        return AbstractC12315ns0.m32846u(this.f50036d);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        objArr[i] = this.f50036d;
        return i + 1;
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f50036d.equals(obj);
    }

    @Override // p000.AbstractC13622vs0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f50036d.hashCode();
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return false;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        C8758Bz0 c8758Bz0 = new C8758Bz0();
        c8758Bz0.f1464a = this.f50036d;
        return c8758Bz0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C5126m4.j.f36037d + this.f50036d.toString() + ']';
    }
}
