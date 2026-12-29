package p000;

/* renamed from: mG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12059mG1 extends AbstractC13622vs0 {

    /* renamed from: i */
    public static final Object[] f52298i;

    /* renamed from: j */
    public static final C12059mG1 f52299j;

    /* renamed from: d */
    public final transient Object[] f52300d;

    /* renamed from: e */
    public final transient int f52301e;

    /* renamed from: f */
    public final transient Object[] f52302f;

    /* renamed from: g */
    public final transient int f52303g;

    /* renamed from: h */
    public final transient int f52304h;

    static {
        Object[] objArr = new Object[0];
        f52298i = objArr;
        f52299j = new C12059mG1(objArr, 0, objArr, 0, 0);
    }

    public C12059mG1(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f52300d = objArr;
        this.f52301e = i;
        this.f52302f = objArr2;
        this.f52303g = i2;
        this.f52304h = i3;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        Object[] objArr2 = this.f52300d;
        int i2 = this.f52304h;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f52302f;
            if (objArr.length != 0) {
                int m34952Q = AbstractC13426uh0.m34952Q(obj);
                while (true) {
                    int i = m34952Q & this.f52303g;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    m34952Q = i + 1;
                }
            }
        }
        return false;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: d */
    public final Object[] mo29647d() {
        return this.f52300d;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: f */
    public final int mo29648f() {
        return this.f52304h;
    }

    @Override // p000.AbstractC13622vs0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f52301e;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: j */
    public final int mo29649j() {
        return 0;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return false;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        return mo29645a().listIterator(0);
    }

    @Override // p000.AbstractC13622vs0
    /* renamed from: q */
    public final AbstractC12315ns0 mo30275q() {
        return AbstractC12315ns0.m32840m(this.f52304h, this.f52300d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f52304h;
    }
}
