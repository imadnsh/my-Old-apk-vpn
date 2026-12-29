package p000;

import com.ironsource.C5126m4;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class E31 {

    /* renamed from: a */
    public Object[] f3111a;

    /* renamed from: b */
    public int f3112b;

    /* renamed from: c */
    public C31 f3113c;

    public E31(int i) {
        this.f3111a = i == 0 ? AbstractC9793Vc1.f16371a : new Object[i];
    }

    /* renamed from: a */
    public final void m1768a(Object obj) {
        int i = this.f3112b + 1;
        Object[] objArr = this.f3111a;
        if (objArr.length < i) {
            m1780m(i, objArr);
        }
        Object[] objArr2 = this.f3111a;
        int i2 = this.f3112b;
        objArr2[i2] = obj;
        this.f3112b = i2 + 1;
    }

    /* renamed from: b */
    public final void m1769b(E31 e31) {
        AbstractC10379bz0.m10865q(e31, "elements");
        if (e31.m1775h()) {
            return;
        }
        int i = this.f3112b + e31.f3112b;
        Object[] objArr = this.f3111a;
        if (objArr.length < i) {
            m1780m(i, objArr);
        }
        AbstractC7626li.m32291j0(e31.f3111a, this.f3112b, this.f3111a, 0, e31.f3112b);
        this.f3112b += e31.f3112b;
    }

    /* renamed from: c */
    public final void m1770c(List list) {
        AbstractC10379bz0.m10865q(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i = this.f3112b;
        int size = list.size() + i;
        Object[] objArr = this.f3111a;
        if (objArr.length < size) {
            m1780m(size, objArr);
        }
        Object[] objArr2 = this.f3111a;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.f3112b = list.size() + this.f3112b;
    }

    /* renamed from: d */
    public final void m1771d() {
        AbstractC7626li.m32298q0(0, this.f3112b, null, this.f3111a);
        this.f3112b = 0;
    }

    /* renamed from: e */
    public final Object m1772e() {
        if (!m1775h()) {
            return this.f3111a[0];
        }
        FB1.m2135H0("ObjectList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof E31) {
            E31 e31 = (E31) obj;
            int i = e31.f3112b;
            int i2 = this.f3112b;
            if (i == i2) {
                Object[] objArr = this.f3111a;
                Object[] objArr2 = e31.f3111a;
                C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i2);
                int i3 = m29598w0.f62137a;
                int i4 = m29598w0.f62138b;
                if (i3 > i4) {
                    return true;
                }
                while (AbstractC10379bz0.m10859k(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final Object m1773f(int i) {
        if (i >= 0 && i < this.f3112b) {
            return this.f3111a[i];
        }
        m1781n(i);
        throw null;
    }

    /* renamed from: g */
    public final int m1774g(Object obj) {
        int i = 0;
        if (obj == null) {
            Object[] objArr = this.f3111a;
            int i2 = this.f3112b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.f3111a;
        int i3 = this.f3112b;
        while (i < i3) {
            if (obj.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: h */
    public final boolean m1775h() {
        return this.f3112b == 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f3111a;
        int i = this.f3112b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i2;
    }

    /* renamed from: i */
    public final boolean m1776i() {
        return this.f3112b != 0;
    }

    /* renamed from: j */
    public final boolean m1777j(Object obj) {
        int m1774g = m1774g(obj);
        if (m1774g < 0) {
            return false;
        }
        m1778k(m1774g);
        return true;
    }

    /* renamed from: k */
    public final Object m1778k(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f3112b)) {
            m1781n(i);
            throw null;
        }
        Object[] objArr = this.f3111a;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            AbstractC7626li.m32291j0(objArr, i, objArr, i + 1, i2);
        }
        int i3 = this.f3112b - 1;
        this.f3112b = i3;
        objArr[i3] = null;
        return obj;
    }

    /* renamed from: l */
    public final void m1779l(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.f3112b) || i2 < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "Start (", i2, ") and end (", ") must be in 0..");
            m2533o.append(this.f3112b);
            FB1.m2133G0(m2533o.toString());
            throw null;
        }
        if (i2 < i) {
            FB1.m2131F0("Start (" + i + ") is more than end (" + i2 + ')');
            throw null;
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.f3111a;
                AbstractC7626li.m32291j0(objArr, i, objArr, i2, i3);
            }
            int i4 = this.f3112b;
            int i5 = i4 - (i2 - i);
            AbstractC7626li.m32298q0(i5, i4, null, this.f3111a);
            this.f3112b = i5;
        }
    }

    /* renamed from: m */
    public final void m1780m(int i, Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "oldContent");
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        AbstractC7626li.m32291j0(objArr, 0, objArr2, 0, length);
        this.f3111a = objArr2;
    }

    /* renamed from: n */
    public final void m1781n(int i) {
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index ", " must be in 0..");
        m4814u.append(this.f3112b - 1);
        FB1.m2133G0(m4814u.toString());
        throw null;
    }

    public final String toString() {
        C9739Uc1 c9739Uc1 = new C9739Uc1(this, 0);
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        Object[] objArr = this.f3111a;
        int i = this.f3112b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) C5126m4.j.f36039e);
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) c9739Uc1.invoke(obj));
            i2++;
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ E31() {
        this(16);
    }
}
