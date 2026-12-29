package p000;

import java.lang.ref.SoftReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HF1 implements InterfaceC13254te0 {

    /* renamed from: c */
    public static final C13252td1 f5589c = new C13252td1(3);

    /* renamed from: a */
    public final InterfaceC13254te0 f5590a;

    /* renamed from: b */
    public volatile SoftReference f5591b;

    public HF1(Object obj, InterfaceC13254te0 interfaceC13254te0) {
        if (interfaceC13254te0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        this.f5591b = null;
        this.f5590a = interfaceC13254te0;
        if (obj != null) {
            this.f5591b = new SoftReference(obj);
        }
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Object obj;
        Object obj2 = f5589c;
        SoftReference softReference = this.f5591b;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object invoke = this.f5590a.invoke();
        if (invoke != null) {
            obj2 = invoke;
        }
        this.f5591b = new SoftReference(obj2);
        return invoke;
    }
}
