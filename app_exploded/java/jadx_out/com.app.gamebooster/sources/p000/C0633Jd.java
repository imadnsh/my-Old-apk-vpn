package p000;

import java.util.Map;

/* renamed from: Jd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0633Jd implements InterfaceC0569Id {

    /* renamed from: a */
    public final AbstractC13206tI0 f7276a;

    /* renamed from: b */
    public final Map f7277b;

    /* renamed from: c */
    public final IX1 f7278c;

    public C0633Jd(KU1 ku1, Map map, IX1 ix1) {
        if (ku1 == null) {
            m3853c(0);
            throw null;
        }
        if (map == null) {
            m3853c(1);
            throw null;
        }
        this.f7276a = ku1;
        this.f7277b = map;
        this.f7278c = ix1;
    }

    /* renamed from: c */
    public static /* synthetic */ void m3853c(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: a */
    public final Map mo2125a() {
        Map map = this.f7277b;
        if (map != null) {
            return map;
        }
        m3853c(4);
        throw null;
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: b */
    public final C9576Rc0 mo3619b() {
        InterfaceC6464dx m3543d = AbstractC0557IR.m3543d(this);
        if (m3543d != null) {
            if (X10.m8104f(m3543d)) {
                m3543d = null;
            }
            if (m3543d != null) {
                return AbstractC0557IR.m3542c(m3543d);
            }
        }
        return null;
    }

    @Override // p000.InterfaceC0569Id
    public final IX1 getSource() {
        IX1 ix1 = this.f7278c;
        if (ix1 != null) {
            return ix1;
        }
        m3853c(5);
        throw null;
    }

    @Override // p000.InterfaceC0569Id
    public final AbstractC13206tI0 getType() {
        AbstractC13206tI0 abstractC13206tI0 = this.f7276a;
        if (abstractC13206tI0 != null) {
            return abstractC13206tI0;
        }
        m3853c(3);
        throw null;
    }

    public final String toString() {
        return C0095BR.f1058c.m598x(this, null);
    }
}
