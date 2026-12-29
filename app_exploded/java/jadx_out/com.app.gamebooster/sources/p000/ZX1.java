package p000;

import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZX1 {

    /* renamed from: a */
    public final String f19395a;

    /* renamed from: b */
    public final C12352o41 f19396b;

    /* renamed from: c */
    public final String f19397c;

    /* renamed from: d */
    public final String f19398d;

    /* renamed from: e */
    public final String f19399e;

    public ZX1(String str, C12352o41 c12352o41, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "classInternalName");
        this.f19395a = str;
        this.f19396b = c12352o41;
        this.f19397c = str2;
        this.f19398d = str3;
        String str4 = c12352o41 + '(' + str2 + ')' + str3;
        AbstractC10379bz0.m10865q(str4, "jvmDescriptor");
        this.f19399e = str + FilenameUtils.EXTENSION_SEPARATOR + str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZX1)) {
            return false;
        }
        ZX1 zx1 = (ZX1) obj;
        return AbstractC10379bz0.m10859k(this.f19395a, zx1.f19395a) && AbstractC10379bz0.m10859k(this.f19396b, zx1.f19396b) && AbstractC10379bz0.m10859k(this.f19397c, zx1.f19397c) && AbstractC10379bz0.m10859k(this.f19398d, zx1.f19398d);
    }

    public final int hashCode() {
        return this.f19398d.hashCode() + AbstractC13186t92.m34585c((this.f19396b.hashCode() + (this.f19395a.hashCode() * 31)) * 31, 31, this.f19397c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NameAndSignature(classInternalName=");
        sb.append(this.f19395a);
        sb.append(", name=");
        sb.append(this.f19396b);
        sb.append(", parameters=");
        sb.append(this.f19397c);
        sb.append(", returnType=");
        return GD0.m2531m(sb, this.f19398d, ')');
    }
}
