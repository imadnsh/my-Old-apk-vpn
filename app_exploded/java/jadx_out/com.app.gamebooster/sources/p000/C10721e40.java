package p000;

import com.ironsource.C5126m4;

/* renamed from: e40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10721e40 {

    /* renamed from: a */
    public final float f43787a;

    /* renamed from: b */
    public final String f43788b;

    /* renamed from: c */
    public final String f43789c;

    /* renamed from: d */
    public final String f43790d;

    /* renamed from: e */
    public final String f43791e;

    /* renamed from: f */
    public final String f43792f;

    /* renamed from: g */
    public final boolean f43793g;

    /* renamed from: h */
    public final long f43794h;

    /* renamed from: i */
    public final int f43795i;

    /* renamed from: j */
    public final String f43796j;

    /* renamed from: k */
    public final InterfaceC13254te0 f43797k;

    /* renamed from: l */
    public final InterfaceC13254te0 f43798l;

    /* renamed from: m */
    public final InterfaceC13254te0 f43799m;

    public C10721e40(float f, String str, String str2, String str3, String str4, String str5, boolean z, long j, int i, String str6, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(str2, "message");
        AbstractC10379bz0.m10865q(str3, "confirmText");
        AbstractC10379bz0.m10865q(str4, "dismissText");
        AbstractC10379bz0.m10865q(str5, "confirmLoadingText");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onDismissRequest");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onBack");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "onConfirm");
        this.f43787a = f;
        this.f43788b = str;
        this.f43789c = str2;
        this.f43790d = str3;
        this.f43791e = str4;
        this.f43792f = str5;
        this.f43793g = z;
        this.f43794h = j;
        this.f43795i = i;
        this.f43796j = str6;
        this.f43797k = interfaceC13254te0;
        this.f43798l = interfaceC13254te02;
        this.f43799m = interfaceC13254te03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10721e40)) {
            return false;
        }
        C10721e40 c10721e40 = (C10721e40) obj;
        return Float.compare(this.f43787a, c10721e40.f43787a) == 0 && AbstractC10379bz0.m10859k(this.f43788b, c10721e40.f43788b) && AbstractC10379bz0.m10859k(this.f43789c, c10721e40.f43789c) && AbstractC10379bz0.m10859k(this.f43790d, c10721e40.f43790d) && AbstractC10379bz0.m10859k(this.f43791e, c10721e40.f43791e) && AbstractC10379bz0.m10859k(this.f43792f, c10721e40.f43792f) && this.f43793g == c10721e40.f43793g && M92.m4647a(this.f43794h, c10721e40.f43794h) && this.f43795i == c10721e40.f43795i && AbstractC10379bz0.m10859k(this.f43796j, c10721e40.f43796j) && AbstractC10379bz0.m10859k(this.f43797k, c10721e40.f43797k) && AbstractC10379bz0.m10859k(this.f43798l, c10721e40.f43798l) && AbstractC10379bz0.m10859k(this.f43799m, c10721e40.f43799m);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(Float.hashCode(this.f43787a) * 31, 31, this.f43788b), 31, this.f43789c), 31, this.f43790d), 31, this.f43791e), 31, this.f43792f), 31, this.f43793g);
        N92[] n92Arr = M92.f9202b;
        int m2519a = GD0.m2519a(this.f43795i, GD0.m2519a(3, AbstractC9327Mm1.m4799f(m34587e, 31, this.f43794h), 31), 31);
        String str = this.f43796j;
        return this.f43799m.hashCode() + ((this.f43798l.hashCode() + ((this.f43797k.hashCode() + ((m2519a + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String m4651e = M92.m4651e(this.f43794h);
        String m3742a = J62.m3742a(this.f43795i);
        StringBuilder sb = new StringBuilder("ExpandedDialogPresentation(dialogProgress=");
        sb.append(this.f43787a);
        sb.append(", title=");
        sb.append(this.f43788b);
        sb.append(", message=");
        AbstractC8323vk.m35210u(sb, this.f43789c, ", confirmText=", this.f43790d, ", dismissText=");
        AbstractC8323vk.m35210u(sb, this.f43791e, ", confirmLoadingText=", this.f43792f, ", confirmLoading=");
        sb.append(this.f43793g);
        sb.append(", titleFontSize=");
        sb.append(m4651e);
        sb.append(", titleTextAlign=");
        AbstractC8323vk.m35210u(sb, "Center", ", messageTextAlign=", m3742a, ", errorMessage=");
        sb.append(this.f43796j);
        sb.append(", onDismissRequest=");
        sb.append(this.f43797k);
        sb.append(", onBack=");
        sb.append(this.f43798l);
        sb.append(", onConfirm=");
        sb.append(this.f43799m);
        sb.append(")");
        return sb.toString();
    }
}
