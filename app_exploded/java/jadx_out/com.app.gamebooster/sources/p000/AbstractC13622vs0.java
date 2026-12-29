package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: vs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13622vs0 extends AbstractC11011fs0 implements Set {

    /* renamed from: c */
    public static final /* synthetic */ int f59376c = 0;

    /* renamed from: b */
    public transient AbstractC12315ns0 f59377b;

    /* renamed from: m */
    public static int m35231m(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            Cg2.m1349u(max < 1073741824, "collection too large");
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    /* renamed from: n */
    public static AbstractC13622vs0 m35232n(int i, Object... objArr) {
        if (i == 0) {
            return C12059mG1.f52299j;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C11600jV1(obj);
        }
        int m35231m = m35231m(i);
        Object[] objArr2 = new Object[m35231m];
        int i2 = m35231m - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC9327Mm1.m4805l(i5, "at index "));
            }
            int hashCode = obj2.hashCode();
            int m34951P = AbstractC13426uh0.m34951P(hashCode);
            while (true) {
                int i6 = m34951P & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                m34951P++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C11600jV1(obj4);
        }
        if (m35231m(i4) < m35231m / 2) {
            return m35232n(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C12059mG1(objArr, i3, objArr2, i2, i4);
    }

    /* renamed from: o */
    public static AbstractC13622vs0 m35233o(Collection collection) {
        if ((collection instanceof AbstractC13622vs0) && !(collection instanceof SortedSet)) {
            AbstractC13622vs0 abstractC13622vs0 = (AbstractC13622vs0) collection;
            if (!abstractC13622vs0.mo29650k()) {
                return abstractC13622vs0;
            }
        }
        Object[] array = collection.toArray();
        return m35232n(array.length, array);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: a */
    public AbstractC12315ns0 mo29645a() {
        AbstractC12315ns0 abstractC12315ns0 = this.f59377b;
        if (abstractC12315ns0 != null) {
            return abstractC12315ns0;
        }
        AbstractC12315ns0 mo30275q = mo30275q();
        this.f59377b = mo30275q;
        return mo30275q;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC13622vs0) && (this instanceof C12059mG1)) {
            AbstractC13622vs0 abstractC13622vs0 = (AbstractC13622vs0) obj;
            abstractC13622vs0.getClass();
            if ((abstractC13622vs0 instanceof C12059mG1) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return AbstractC10075a61.m9136F(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC10075a61.m9155S(this);
    }

    /* renamed from: q */
    public AbstractC12315ns0 mo30275q() {
        Object[] array = toArray(AbstractC11011fs0.f45247a);
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        return AbstractC12315ns0.m32840m(array.length, array);
    }
}
