package p000;

/* renamed from: Zw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1718Zw {

    /* renamed from: a */
    public final InterfaceC12681q41 f19708a;

    /* renamed from: b */
    public final C9773Ut1 f19709b;

    /* renamed from: c */
    public final AbstractC1188Rn f19710c;

    /* renamed from: d */
    public final IX1 f19711d;

    public C1718Zw(InterfaceC12681q41 interfaceC12681q41, C9773Ut1 c9773Ut1, AbstractC1188Rn abstractC1188Rn, IX1 ix1) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(c9773Ut1, "classProto");
        AbstractC10379bz0.m10865q(ix1, "sourceElement");
        this.f19708a = interfaceC12681q41;
        this.f19709b = c9773Ut1;
        this.f19710c = abstractC1188Rn;
        this.f19711d = ix1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1718Zw)) {
            return false;
        }
        C1718Zw c1718Zw = (C1718Zw) obj;
        return AbstractC10379bz0.m10859k(this.f19708a, c1718Zw.f19708a) && AbstractC10379bz0.m10859k(this.f19709b, c1718Zw.f19709b) && AbstractC10379bz0.m10859k(this.f19710c, c1718Zw.f19710c) && AbstractC10379bz0.m10859k(this.f19711d, c1718Zw.f19711d);
    }

    public final int hashCode() {
        return this.f19711d.hashCode() + ((this.f19710c.hashCode() + ((this.f19709b.hashCode() + (this.f19708a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f19708a + ", classProto=" + this.f19709b + ", metadataVersion=" + this.f19710c + ", sourceElement=" + this.f19711d + ')';
    }
}
