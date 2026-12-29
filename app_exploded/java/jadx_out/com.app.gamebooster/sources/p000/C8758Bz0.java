package p000;

import java.util.NoSuchElementException;

/* renamed from: Bz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8758Bz0 extends AbstractC13434uj2 {

    /* renamed from: b */
    public static final Object f1463b = new Object();

    /* renamed from: a */
    public Object f1464a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1464a != f1463b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f1464a;
        Object obj2 = f1463b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f1464a = obj2;
        return obj;
    }
}
