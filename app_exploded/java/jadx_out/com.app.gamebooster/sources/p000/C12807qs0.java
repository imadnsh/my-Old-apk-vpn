package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: qs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12807qs0 {

    /* renamed from: a */
    public Object[] f55827a;

    /* renamed from: b */
    public int f55828b = 0;

    /* renamed from: c */
    public C12644ps0 f55829c;

    public C12807qs0(int i) {
        this.f55827a = new Object[i * 2];
    }

    /* renamed from: a */
    public final C11896lG1 m33704a(boolean z) {
        C12644ps0 c12644ps0;
        C12644ps0 c12644ps02;
        if (z && (c12644ps02 = this.f55829c) != null) {
            throw c12644ps02.m33436a();
        }
        C11896lG1 m32185f = C11896lG1.m32185f(this.f55828b, this.f55827a, this);
        if (!z || (c12644ps0 = this.f55829c) == null) {
            return m32185f;
        }
        throw c12644ps0.m33436a();
    }

    /* renamed from: b */
    public final void m33705b(Object obj, Object obj2) {
        int i = (this.f55828b + 1) * 2;
        Object[] objArr = this.f55827a;
        if (i > objArr.length) {
            this.f55827a = Arrays.copyOf(objArr, AbstractC10848es0.m29207e(objArr.length, i));
        }
        Cg2.m1352x(obj, obj2);
        Object[] objArr2 = this.f55827a;
        int i2 = this.f55828b;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.f55828b = i2 + 1;
    }

    /* renamed from: c */
    public final void m33706c(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.f55828b) * 2;
            Object[] objArr = this.f55827a;
            if (size > objArr.length) {
                this.f55827a = Arrays.copyOf(objArr, AbstractC10848es0.m29207e(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m33705b(entry.getKey(), entry.getValue());
        }
    }
}
