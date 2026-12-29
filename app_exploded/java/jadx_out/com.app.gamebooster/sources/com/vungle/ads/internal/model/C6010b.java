package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.GD0;

/* renamed from: com.vungle.ads.internal.model.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6010b {

    /* renamed from: a */
    public final String f41946a;

    /* renamed from: b */
    public final String f41947b;

    /* renamed from: c */
    public final String f41948c;

    /* renamed from: d */
    public final boolean f41949d;

    /* renamed from: e */
    public EnumC6004a f41950e;

    /* renamed from: f */
    public long f41951f;

    public C6010b(String str, String str2, String str3, boolean z) {
        AbstractC10379bz0.m10865q(str, "adIdentifier");
        AbstractC10379bz0.m10865q(str2, "serverPath");
        AbstractC10379bz0.m10865q(str3, "localPath");
        this.f41946a = str;
        this.f41947b = str2;
        this.f41948c = str3;
        this.f41949d = z;
        this.f41950e = EnumC6004a.NEW;
    }

    /* renamed from: a */
    public final String m27873a() {
        return this.f41946a;
    }

    /* renamed from: b */
    public final String m27876b() {
        return this.f41948c;
    }

    /* renamed from: c */
    public final String m27877c() {
        return this.f41947b;
    }

    /* renamed from: d */
    public final boolean m27878d() {
        return AbstractC10379bz0.m10859k(this.f41946a, "VUNGLE_AI_LABEL_ICON_URL");
    }

    /* renamed from: e */
    public final boolean m27879e() {
        return this.f41950e == EnumC6004a.DOWNLOAD_SUCCESS;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C6010b.class.equals(obj.getClass())) {
            return false;
        }
        C6010b c6010b = (C6010b) obj;
        if (this.f41950e == c6010b.f41950e && this.f41951f == c6010b.f41951f && this.f41949d == c6010b.f41949d && AbstractC10379bz0.m10859k(this.f41946a, c6010b.f41946a) && AbstractC10379bz0.m10859k(this.f41947b, c6010b.f41947b)) {
            return AbstractC10379bz0.m10859k(this.f41948c, c6010b.f41948c);
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m27880f() {
        return AbstractC10379bz0.m10859k(this.f41946a, "vmURL");
    }

    /* renamed from: g */
    public final boolean m27881g() {
        return AbstractC10379bz0.m10859k(this.f41946a, "MAIN_IMAGE") || AbstractC10379bz0.m10859k(this.f41946a, "MAIN_VIDEO");
    }

    /* renamed from: h */
    public final boolean m27882h() {
        return AbstractC10379bz0.m10859k(this.f41946a, "MAIN_VIDEO");
    }

    public final int hashCode() {
        int hashCode = (this.f41950e.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f41946a.hashCode() * 31, 31, this.f41947b), 31, this.f41948c)) * 31;
        long j = this.f41951f;
        return Boolean.hashCode(this.f41949d) + ((hashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    /* renamed from: i */
    public final boolean m27883i() {
        return AbstractC10379bz0.m10859k(this.f41946a, "VUNGLE_PRIVACY_ICON_URL");
    }

    /* renamed from: j */
    public final boolean m27884j() {
        return this.f41949d;
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AdAsset(adIdentifier=");
        m17298a.append(this.f41946a);
        m17298a.append(", serverPath=");
        m17298a.append(this.f41947b);
        m17298a.append(", localPath=");
        m17298a.append(this.f41948c);
        m17298a.append(", status=");
        m17298a.append(this.f41950e);
        m17298a.append(", fileSize=");
        m17298a.append(this.f41951f);
        m17298a.append(", isRequired=");
        return GD0.m2532n(m17298a, this.f41949d, ')');
    }

    /* renamed from: a */
    public final void m27875a(EnumC6004a enumC6004a) {
        AbstractC10379bz0.m10865q(enumC6004a, "<set-?>");
        this.f41950e = enumC6004a;
    }

    /* renamed from: a */
    public final void m27874a(long j) {
        this.f41951f = j;
    }
}
