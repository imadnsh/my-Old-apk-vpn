package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: yW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14049yW1 extends AbstractC0531I1 {

    /* renamed from: c */
    public static final /* synthetic */ int f61227c = 0;

    /* renamed from: a */
    public Object f61228a;

    /* renamed from: b */
    public int f61229b;

    public C14049yW1(int i) {
    }

    @Override // p000.AbstractC0531I1
    /* renamed from: a */
    public final int mo3213a() {
        return this.f61229b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object[] objArr;
        int i = this.f61229b;
        if (i == 0) {
            this.f61228a = obj;
        } else if (i == 1) {
            if (AbstractC10379bz0.m10859k(this.f61228a, obj)) {
                return false;
            }
            this.f61228a = new Object[]{this.f61228a, obj};
        } else if (i < 5) {
            Object obj2 = this.f61228a;
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr2 = (Object[]) obj2;
            if (AbstractC7626li.m32285d0(objArr2, obj)) {
                return false;
            }
            int i2 = this.f61229b;
            if (i2 == 4) {
                Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
                AbstractC10379bz0.m10865q(copyOf, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(copyOf.length));
                AbstractC7626li.m32276N0(copyOf, linkedHashSet);
                linkedHashSet.add(obj);
                objArr = linkedHashSet;
            } else {
                Object[] copyOf2 = Arrays.copyOf(objArr2, i2 + 1);
                AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
                copyOf2[copyOf2.length - 1] = obj;
                objArr = copyOf2;
            }
            this.f61228a = objArr;
        } else {
            Object obj3 = this.f61228a;
            AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!Cg2.m1336n(obj3).add(obj)) {
                return false;
            }
        }
        this.f61229b++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f61228a = null;
        this.f61229b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (mo3213a() == 0) {
            return false;
        }
        if (mo3213a() == 1) {
            return AbstractC10379bz0.m10859k(this.f61228a, obj);
        }
        if (mo3213a() < 5) {
            Object obj2 = this.f61228a;
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return AbstractC7626li.m32285d0((Object[]) obj2, obj);
        }
        Object obj3 = this.f61228a;
        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.f61229b;
        if (i == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (i == 1) {
            return new C13712wQ1(this.f61228a, 1);
        }
        if (i < 5) {
            Object obj = this.f61228a;
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new C13934xn1((Object[]) obj);
        }
        Object obj2 = this.f61228a;
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return Cg2.m1336n(obj2).iterator();
    }
}
