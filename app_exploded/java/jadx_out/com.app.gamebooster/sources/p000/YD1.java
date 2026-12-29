package p000;

import expo.modules.kotlin.records.Field;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class YD1 {

    /* renamed from: a */
    public final InterfaceC11955lg2 f18419a;

    /* renamed from: b */
    public final Field f18420b;

    /* renamed from: c */
    public final boolean f18421c;

    /* renamed from: d */
    public final ArrayList f18422d;

    public YD1(InterfaceC11955lg2 interfaceC11955lg2, Field field, boolean z, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(interfaceC11955lg2, "typeConverter");
        this.f18419a = interfaceC11955lg2;
        this.f18420b = field;
        this.f18421c = z;
        this.f18422d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YD1)) {
            return false;
        }
        YD1 yd1 = (YD1) obj;
        return AbstractC10379bz0.m10859k(this.f18419a, yd1.f18419a) && this.f18420b.equals(yd1.f18420b) && this.f18421c == yd1.f18421c && this.f18422d.equals(yd1.f18422d);
    }

    public final int hashCode() {
        return this.f18422d.hashCode() + AbstractC13186t92.m34587e((this.f18420b.hashCode() + (this.f18419a.hashCode() * 31)) * 31, 31, this.f18421c);
    }

    public final String toString() {
        return "PropertyDescriptor(typeConverter=" + this.f18419a + ", fieldAnnotation=" + this.f18420b + ", isRequired=" + this.f18421c + ", validators=" + this.f18422d + ")";
    }
}
