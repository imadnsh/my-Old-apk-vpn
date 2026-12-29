package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: es0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10848es0 {

    /* renamed from: a */
    public Object[] f44436a;

    /* renamed from: b */
    public int f44437b;

    /* renamed from: c */
    public boolean f44438c;

    public AbstractC10848es0(int i) {
        Cg2.m1353y(i, "initialCapacity");
        this.f44436a = new Object[i];
        this.f44437b = 0;
    }

    /* renamed from: e */
    public static int m29207e(int i, int i2) {
        if (i2 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            i3 = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    /* renamed from: a */
    public final void m29208a(Object obj) {
        obj.getClass();
        m29212f(this.f44437b + 1);
        Object[] objArr = this.f44436a;
        int i = this.f44437b;
        this.f44437b = i + 1;
        objArr[i] = obj;
    }

    /* renamed from: b */
    public final void m29209b(Object... objArr) {
        int length = objArr.length;
        AbstractC6490eM.m29074m(length, objArr);
        m29212f(this.f44437b + length);
        System.arraycopy(objArr, 0, this.f44436a, this.f44437b, length);
        this.f44437b += length;
    }

    /* renamed from: c */
    public abstract AbstractC10848es0 mo29210c(Object obj);

    /* renamed from: d */
    public final void m29211d(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            m29212f(collection.size() + this.f44437b);
            if (collection instanceof AbstractC11011fs0) {
                this.f44437b = ((AbstractC11011fs0) collection).mo29646b(this.f44437b, this.f44436a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo29210c(it.next());
        }
    }

    /* renamed from: f */
    public final void m29212f(int i) {
        Object[] objArr = this.f44436a;
        if (objArr.length < i) {
            this.f44436a = Arrays.copyOf(objArr, m29207e(objArr.length, i));
            this.f44438c = false;
        } else if (this.f44438c) {
            this.f44436a = (Object[]) objArr.clone();
            this.f44438c = false;
        }
    }
}
