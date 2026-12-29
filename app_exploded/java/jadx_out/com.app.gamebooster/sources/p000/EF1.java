package p000;

import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EF1 {

    /* renamed from: a */
    public final Class f3257a;

    /* renamed from: b */
    public final C11573jI0 f3258b;

    public EF1(Class cls, C11573jI0 c11573jI0) {
        this.f3257a = cls;
        this.f3258b = c11573jI0;
    }

    /* renamed from: a */
    public final String m1845a() {
        return E12.m1731r0(this.f3257a.getName(), FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX).concat(".class");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof EF1) {
            return AbstractC10379bz0.m10859k(this.f3257a, ((EF1) obj).f3257a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3257a.hashCode();
    }

    public final String toString() {
        return EF1.class.getName() + ": " + this.f3257a;
    }
}
