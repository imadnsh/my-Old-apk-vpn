package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: vW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13561vW1 implements Iterator {

    /* renamed from: b */
    public static final C13561vW1 f59093b = new C13561vW1(0);

    /* renamed from: a */
    public final /* synthetic */ int f59094a;

    public /* synthetic */ C13561vW1(int i) {
        this.f59094a = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f59094a) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f59094a) {
            case 0:
                throw new NoSuchElementException();
            case 1:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f59094a) {
            case 0:
                throw new IllegalStateException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
