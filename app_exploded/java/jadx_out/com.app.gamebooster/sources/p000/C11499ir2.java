package p000;

import java.lang.ref.WeakReference;

/* renamed from: ir2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11499ir2 {

    /* renamed from: a */
    public final WeakReference f49599a;

    /* renamed from: b */
    public final int f49600b;

    public C11499ir2(ClassLoader classLoader) {
        this.f49599a = new WeakReference(classLoader);
        this.f49600b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C11499ir2) && this.f49599a.get() == ((C11499ir2) obj).f49599a.get();
    }

    public final int hashCode() {
        return this.f49600b;
    }

    public final String toString() {
        String obj;
        ClassLoader classLoader = (ClassLoader) this.f49599a.get();
        return (classLoader == null || (obj = classLoader.toString()) == null) ? "<null>" : obj;
    }
}
