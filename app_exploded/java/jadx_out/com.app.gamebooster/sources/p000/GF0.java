package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GF0 {

    /* renamed from: c */
    public static final GF0 f4863c = new GF0(null, null);

    /* renamed from: a */
    public final IF0 f4864a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f4865b;

    public GF0(IF0 if0, InterfaceC14176zF0 interfaceC14176zF0) {
        String str;
        this.f4864a = if0;
        this.f4865b = interfaceC14176zF0;
        if ((if0 == null) == (interfaceC14176zF0 == null)) {
            return;
        }
        if (if0 == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + if0 + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GF0)) {
            return false;
        }
        GF0 gf0 = (GF0) obj;
        return this.f4864a == gf0.f4864a && AbstractC10379bz0.m10859k(this.f4865b, gf0.f4865b);
    }

    public final int hashCode() {
        IF0 if0 = this.f4864a;
        int hashCode = (if0 == null ? 0 : if0.hashCode()) * 31;
        InterfaceC14176zF0 interfaceC14176zF0 = this.f4865b;
        return hashCode + (interfaceC14176zF0 != null ? interfaceC14176zF0.hashCode() : 0);
    }

    public final String toString() {
        IF0 if0 = this.f4864a;
        int i = if0 == null ? -1 : FF0.f4122a[if0.ordinal()];
        if (i == -1) {
            return "*";
        }
        InterfaceC14176zF0 interfaceC14176zF0 = this.f4865b;
        if (i == 1) {
            return String.valueOf(interfaceC14176zF0);
        }
        if (i == 2) {
            return "in " + interfaceC14176zF0;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + interfaceC14176zF0;
    }
}
