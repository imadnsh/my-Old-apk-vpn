package p000;

import kotlin.KotlinNothingValueException;

/* renamed from: fv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11021fv1 {

    /* renamed from: a */
    public final AbstractC10695dv1 f45302a;

    /* renamed from: b */
    public final boolean f45303b;

    /* renamed from: c */
    public final InterfaceC10299bX1 f45304c;

    /* renamed from: d */
    public final boolean f45305d;

    /* renamed from: e */
    public final Object f45306e;

    /* renamed from: f */
    public boolean f45307f = true;

    public C11021fv1(AbstractC10695dv1 abstractC10695dv1, Object obj, boolean z, InterfaceC10299bX1 interfaceC10299bX1, boolean z2) {
        this.f45302a = abstractC10695dv1;
        this.f45303b = z;
        this.f45304c = interfaceC10299bX1;
        this.f45305d = z2;
        this.f45306e = obj;
    }

    /* renamed from: a */
    public final Object m29655a() {
        if (this.f45303b) {
            return null;
        }
        Object obj = this.f45306e;
        if (obj != null) {
            return obj;
        }
        AbstractC6613gC.m29748b("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }
}
