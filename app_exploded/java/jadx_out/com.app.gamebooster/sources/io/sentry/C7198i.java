package io.sentry;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.sentry.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7198i implements Iterator {

    /* renamed from: a */
    public int f48777a;

    /* renamed from: b */
    public int f48778b = -1;

    /* renamed from: c */
    public boolean f48779c;

    /* renamed from: d */
    public final /* synthetic */ C7222j f48780d;

    public C7198i(C7222j c7222j) {
        this.f48780d = c7222j;
        this.f48777a = c7222j.f48824b;
        this.f48779c = c7222j.f48826d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f48779c || this.f48777a != this.f48780d.f48825c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f48779c = false;
        int i = this.f48777a;
        this.f48778b = i;
        int i2 = i + 1;
        C7222j c7222j = this.f48780d;
        this.f48777a = i2 < c7222j.f48827e ? i2 : 0;
        return c7222j.f48823a[i];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i;
        C7222j c7222j = this.f48780d;
        int i2 = c7222j.f48827e;
        int i3 = this.f48778b;
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        int i4 = c7222j.f48824b;
        if (i3 == i4) {
            c7222j.remove();
            this.f48778b = -1;
            return;
        }
        int i5 = i3 + 1;
        if (i4 >= i3 || i5 >= (i = c7222j.f48825c)) {
            while (i5 != c7222j.f48825c) {
                if (i5 >= i2) {
                    Object[] objArr = c7222j.f48823a;
                    objArr[i5 - 1] = objArr[0];
                } else {
                    Object[] objArr2 = c7222j.f48823a;
                    int i6 = i5 - 1;
                    if (i6 < 0) {
                        i6 = i2 - 1;
                    }
                    objArr2[i6] = objArr2[i5];
                    i5++;
                    if (i5 >= i2) {
                    }
                }
                i5 = 0;
            }
        } else {
            Object[] objArr3 = c7222j.f48823a;
            System.arraycopy(objArr3, i5, objArr3, i3, i - i5);
        }
        this.f48778b = -1;
        int i7 = c7222j.f48825c - 1;
        if (i7 < 0) {
            i7 = i2 - 1;
        }
        c7222j.f48825c = i7;
        c7222j.f48823a[i7] = null;
        c7222j.f48826d = false;
        int i8 = this.f48777a - 1;
        if (i8 < 0) {
            i8 = i2 - 1;
        }
        this.f48777a = i8;
    }
}
