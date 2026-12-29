package p000;

import java.util.NoSuchElementException;

/* renamed from: ar */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1914ar extends AbstractC7649m1 {

    /* renamed from: c */
    public final /* synthetic */ int f21543c = 1;

    /* renamed from: d */
    public final Object f21544d;

    public C1914ar(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.f21544d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f21543c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f21544d;
                int i = this.f52021a;
                this.f52021a = i + 1;
                return objArr[i];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f52021a++;
                return this.f21544d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f21543c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f21544d;
                int i = this.f52021a - 1;
                this.f52021a = i;
                return objArr[i];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f52021a--;
                return this.f21544d;
        }
    }

    public C1914ar(Object obj, int i) {
        super(i, 1);
        this.f21544d = obj;
    }
}
