package com.vungle.ads.internal.model;

import com.ironsource.C3378F1;
import com.ironsource.C4933c7;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9028Gz0;
import p000.C13488v12;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.GD0;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.p3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6089p3 {
    public static final C6069l3 Companion = new C6069l3();

    /* renamed from: a */
    public final String f42142a;

    /* renamed from: b */
    public final String f42143b;

    /* renamed from: c */
    public final String f42144c;

    /* renamed from: d */
    public final String f42145d;

    /* renamed from: e */
    public final String f42146e;

    /* renamed from: f */
    public int f42147f;

    /* renamed from: g */
    public int f42148g;

    /* renamed from: h */
    public String f42149h;

    /* renamed from: i */
    public String f42150i;

    /* renamed from: j */
    public Integer f42151j;

    /* renamed from: k */
    public C6084o3 f42152k;

    public /* synthetic */ C6089p3(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, C6084o3 c6084o3) {
        if (119 != (i & 119)) {
            AbstractC9028Gz0.m2870a0(i, 119, C6064k3.f42072a.getDescriptor());
            throw null;
        }
        this.f42142a = str;
        this.f42143b = str2;
        this.f42144c = str3;
        if ((i & 8) == 0) {
            this.f42145d = null;
        } else {
            this.f42145d = str4;
        }
        this.f42146e = str5;
        this.f42147f = i2;
        this.f42148g = i3;
        if ((i & 128) == 0) {
            this.f42149h = null;
        } else {
            this.f42149h = str6;
        }
        if ((i & 256) == 0) {
            this.f42150i = null;
        } else {
            this.f42150i = str7;
        }
        if ((i & 512) == 0) {
            this.f42151j = null;
        } else {
            this.f42151j = num;
        }
        if ((i & 1024) == 0) {
            this.f42152k = null;
        } else {
            this.f42152k = c6084o3;
        }
    }

    /* renamed from: a */
    public static C6089p3 m28011a(C6089p3 c6089p3) {
        String str = c6089p3.f42142a;
        String str2 = c6089p3.f42143b;
        String str3 = c6089p3.f42144c;
        String str4 = c6089p3.f42145d;
        String str5 = c6089p3.f42146e;
        int i = c6089p3.f42147f;
        int i2 = c6089p3.f42148g;
        String str6 = c6089p3.f42149h;
        String str7 = c6089p3.f42150i;
        Integer num = c6089p3.f42151j;
        C6084o3 c6084o3 = c6089p3.f42152k;
        AbstractC10379bz0.m10865q(str, C4933c7.f34732t);
        AbstractC10379bz0.m10865q(str2, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str3, C4933c7.f34619G);
        AbstractC10379bz0.m10865q(str5, C4933c7.f34616F);
        return new C6089p3(str, str2, str3, str4, str5, i, i2, str6, str7, num, c6084o3);
    }

    /* renamed from: b */
    public final void m28019b(int i) {
        this.f42147f = i;
    }

    /* renamed from: c */
    public final Integer m28021c() {
        return this.f42151j;
    }

    /* renamed from: d */
    public final String m28022d() {
        return this.f42146e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6089p3)) {
            return false;
        }
        C6089p3 c6089p3 = (C6089p3) obj;
        return AbstractC10379bz0.m10859k(this.f42142a, c6089p3.f42142a) && AbstractC10379bz0.m10859k(this.f42143b, c6089p3.f42143b) && AbstractC10379bz0.m10859k(this.f42144c, c6089p3.f42144c) && AbstractC10379bz0.m10859k(this.f42145d, c6089p3.f42145d) && AbstractC10379bz0.m10859k(this.f42146e, c6089p3.f42146e) && this.f42147f == c6089p3.f42147f && this.f42148g == c6089p3.f42148g && AbstractC10379bz0.m10859k(this.f42149h, c6089p3.f42149h) && AbstractC10379bz0.m10859k(this.f42150i, c6089p3.f42150i) && AbstractC10379bz0.m10859k(this.f42151j, c6089p3.f42151j) && AbstractC10379bz0.m10859k(this.f42152k, c6089p3.f42152k);
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f42142a.hashCode() * 31, 31, this.f42143b), 31, this.f42144c);
        String str = this.f42145d;
        int m2519a = GD0.m2519a(this.f42148g, GD0.m2519a(this.f42147f, AbstractC13186t92.m34585c((m34585c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f42146e), 31), 31);
        String str2 = this.f42149h;
        int hashCode = (m2519a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42150i;
        int hashCode2 = (hashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f42151j;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C6084o3 c6084o3 = this.f42152k;
        return hashCode3 + (c6084o3 != null ? c6084o3.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceNode(make=" + this.f42142a + ", model=" + this.f42143b + ", osv=" + this.f42144c + ", carrier=" + this.f42145d + ", os=" + this.f42146e + ", w=" + this.f42147f + ", h=" + this.f42148g + ", ua=" + this.f42149h + ", ifa=" + this.f42150i + ", lmt=" + this.f42151j + ", ext=" + this.f42152k + ')';
    }

    public C6089p3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, C6084o3 c6084o3) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34732t);
        AbstractC10379bz0.m10865q(str2, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str3, C4933c7.f34619G);
        AbstractC10379bz0.m10865q(str5, C4933c7.f34616F);
        this.f42142a = str;
        this.f42143b = str2;
        this.f42144c = str3;
        this.f42145d = str4;
        this.f42146e = str5;
        this.f42147f = i;
        this.f42148g = i2;
        this.f42149h = str6;
        this.f42150i = str7;
        this.f42151j = num;
        this.f42152k = c6084o3;
    }

    /* renamed from: a */
    public static final void m28012a(C6089p3 c6089p3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6089p3, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6089p3.f42142a);
        interfaceC7592lC.mo3516p(c9009Gp1, 1, c6089p3.f42143b);
        interfaceC7592lC.mo3516p(c9009Gp1, 2, c6089p3.f42144c);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6089p3.f42145d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, C13488v12.f58779a, c6089p3.f42145d);
        }
        interfaceC7592lC.mo3516p(c9009Gp1, 4, c6089p3.f42146e);
        interfaceC7592lC.mo3502B(5, c6089p3.f42147f, c9009Gp1);
        interfaceC7592lC.mo3502B(6, c6089p3.f42148g, c9009Gp1);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6089p3.f42149h != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 7, C13488v12.f58779a, c6089p3.f42149h);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6089p3.f42150i != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 8, C13488v12.f58779a, c6089p3.f42150i);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6089p3.f42151j != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 9, C8916Ex0.f3867a, c6089p3.f42151j);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6089p3.f42152k == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 10, C6074m3.f42100a, c6089p3.f42152k);
    }

    /* renamed from: b */
    public final void m28020b(String str) {
        this.f42149h = str;
    }

    /* renamed from: a */
    public final void m28014a(int i) {
        this.f42148g = i;
    }

    /* renamed from: b */
    public final String m28018b() {
        return this.f42150i;
    }

    /* renamed from: a */
    public final void m28017a(String str) {
        this.f42150i = str;
    }

    /* renamed from: a */
    public final void m28016a(Integer num) {
        this.f42151j = num;
    }

    /* renamed from: a */
    public final C6084o3 m28013a() {
        return this.f42152k;
    }

    /* renamed from: a */
    public final void m28015a(C6084o3 c6084o3) {
        this.f42152k = c6084o3;
    }

    public /* synthetic */ C6089p3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6) {
        this(str, str2, str3, str4, str5, i, i2, str6, null, null, null);
    }
}
