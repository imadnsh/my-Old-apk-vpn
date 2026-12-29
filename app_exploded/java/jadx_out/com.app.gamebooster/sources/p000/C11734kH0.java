package p000;

import org.apache.commons.p027io.FilenameUtils;

/* renamed from: kH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11734kH0 extends AbstractC13693wH0 {

    /* renamed from: a */
    public final String f50741a;

    /* renamed from: b */
    public final String f50742b;

    public C11734kH0(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "enumClassName");
        AbstractC10379bz0.m10865q(str2, "enumEntryName");
        this.f50741a = str;
        this.f50742b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11734kH0)) {
            return false;
        }
        C11734kH0 c11734kH0 = (C11734kH0) obj;
        return AbstractC10379bz0.m10859k(this.f50741a, c11734kH0.f50741a) && AbstractC10379bz0.m10859k(this.f50742b, c11734kH0.f50742b);
    }

    public final int hashCode() {
        return this.f50742b.hashCode() + (this.f50741a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnumValue(");
        sb.append(this.f50741a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        return GD0.m2531m(sb, this.f50742b, ')');
    }
}
