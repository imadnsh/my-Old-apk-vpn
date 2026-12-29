package com.ironsource;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: com.ironsource.K1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3468K1 {

    /* renamed from: a */
    private final String f28792a;

    /* renamed from: b */
    private final String f28793b;

    /* renamed from: c */
    private final int f28794c;

    /* renamed from: d */
    private final int f28795d;

    /* renamed from: e */
    private final String f28796e;

    /* renamed from: f */
    private final int f28797f;

    /* renamed from: g */
    private final long f28798g;

    /* renamed from: h */
    private final long f28799h;

    /* renamed from: i */
    private final String f28800i;

    /* renamed from: j */
    private final int f28801j;

    /* renamed from: k */
    private final String f28802k;

    /* renamed from: l */
    private final int f28803l;

    public C3468K1(String str, String str2, int i, int i2, String str3, int i3, long j, long j2, String str4, int i4, String str5, int i5) {
        AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_SIGNATURE);
        AbstractC10379bz0.m10865q(str2, "compactStack");
        AbstractC10379bz0.m10865q(str3, "topSdkFrame");
        AbstractC10379bz0.m10865q(str4, "description");
        AbstractC10379bz0.m10865q(str5, "processLabel");
        this.f28792a = str;
        this.f28793b = str2;
        this.f28794c = i;
        this.f28795d = i2;
        this.f28796e = str3;
        this.f28797f = i3;
        this.f28798g = j;
        this.f28799h = j2;
        this.f28800i = str4;
        this.f28801j = i4;
        this.f28802k = str5;
        this.f28803l = i5;
    }

    /* renamed from: a */
    public final String m18738a() {
        return this.f28792a;
    }

    /* renamed from: b */
    public final int m18739b() {
        return this.f28801j;
    }

    /* renamed from: c */
    public final String m18740c() {
        return this.f28802k;
    }

    /* renamed from: d */
    public final int m18741d() {
        return this.f28803l;
    }

    /* renamed from: e */
    public final String m18742e() {
        return this.f28793b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3468K1)) {
            return false;
        }
        C3468K1 c3468k1 = (C3468K1) obj;
        return AbstractC10379bz0.m10859k(this.f28792a, c3468k1.f28792a) && AbstractC10379bz0.m10859k(this.f28793b, c3468k1.f28793b) && this.f28794c == c3468k1.f28794c && this.f28795d == c3468k1.f28795d && AbstractC10379bz0.m10859k(this.f28796e, c3468k1.f28796e) && this.f28797f == c3468k1.f28797f && this.f28798g == c3468k1.f28798g && this.f28799h == c3468k1.f28799h && AbstractC10379bz0.m10859k(this.f28800i, c3468k1.f28800i) && this.f28801j == c3468k1.f28801j && AbstractC10379bz0.m10859k(this.f28802k, c3468k1.f28802k) && this.f28803l == c3468k1.f28803l;
    }

    /* renamed from: f */
    public final int m18743f() {
        return this.f28794c;
    }

    /* renamed from: g */
    public final int m18744g() {
        return this.f28795d;
    }

    /* renamed from: h */
    public final String m18745h() {
        return this.f28796e;
    }

    public int hashCode() {
        return Integer.hashCode(this.f28803l) + AbstractC13186t92.m34585c(GD0.m2519a(this.f28801j, AbstractC13186t92.m34585c(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(GD0.m2519a(this.f28797f, AbstractC13186t92.m34585c(GD0.m2519a(this.f28795d, GD0.m2519a(this.f28794c, AbstractC13186t92.m34585c(this.f28792a.hashCode() * 31, 31, this.f28793b), 31), 31), 31, this.f28796e), 31), 31, this.f28798g), 31, this.f28799h), 31, this.f28800i), 31), 31, this.f28802k);
    }

    /* renamed from: i */
    public final int m18746i() {
        return this.f28797f;
    }

    /* renamed from: j */
    public final long m18747j() {
        return this.f28798g;
    }

    /* renamed from: k */
    public final long m18748k() {
        return this.f28799h;
    }

    /* renamed from: l */
    public final String m18749l() {
        return this.f28800i;
    }

    /* renamed from: m */
    public final long m18750m() {
        return this.f28798g;
    }

    /* renamed from: n */
    public final String m18751n() {
        return this.f28793b;
    }

    /* renamed from: o */
    public final String m18752o() {
        return this.f28800i;
    }

    /* renamed from: p */
    public final int m18753p() {
        return this.f28801j;
    }

    /* renamed from: q */
    public final int m18754q() {
        return this.f28797f;
    }

    /* renamed from: r */
    public final String m18755r() {
        return this.f28802k;
    }

    /* renamed from: s */
    public final long m18756s() {
        return this.f28799h;
    }

    /* renamed from: t */
    public final int m18757t() {
        return this.f28803l;
    }

    public String toString() {
        String str = this.f28792a;
        String str2 = this.f28793b;
        int i = this.f28794c;
        int i2 = this.f28795d;
        String str3 = this.f28796e;
        int i3 = this.f28797f;
        long j = this.f28798g;
        long j2 = this.f28799h;
        String str4 = this.f28800i;
        int i4 = this.f28801j;
        String str5 = this.f28802k;
        int i5 = this.f28803l;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AnrReport(signature=", str, ", compactStack=", str2, ", stackDepth=");
        AbstractC0804Lz.m4601r(i, i2, ", topSdkFrameIndex=", ", topSdkFrame=", m34593k);
        AbstractC8323vk.m35208s(i3, str3, ", importance=", ", anrTimestampMillis=", m34593k);
        m34593k.append(j);
        AbstractC0804Lz.m4607x(m34593k, ", reportLagMillis=", j2, ", description=");
        AbstractC8323vk.m35208s(i4, str4, ", exitReason=", ", processLabel=", m34593k);
        m34593k.append(str5);
        m34593k.append(", sequence=");
        m34593k.append(i5);
        m34593k.append(")");
        return m34593k.toString();
    }

    /* renamed from: u */
    public final String m18758u() {
        return this.f28792a;
    }

    /* renamed from: v */
    public final int m18759v() {
        return this.f28794c;
    }

    /* renamed from: w */
    public final String m18760w() {
        return this.f28796e;
    }

    /* renamed from: x */
    public final int m18761x() {
        return this.f28795d;
    }

    /* renamed from: a */
    public final C3468K1 m18737a(String str, String str2, int i, int i2, String str3, int i3, long j, long j2, String str4, int i4, String str5, int i5) {
        AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_SIGNATURE);
        AbstractC10379bz0.m10865q(str2, "compactStack");
        AbstractC10379bz0.m10865q(str3, "topSdkFrame");
        AbstractC10379bz0.m10865q(str4, "description");
        AbstractC10379bz0.m10865q(str5, "processLabel");
        return new C3468K1(str, str2, i, i2, str3, i3, j, j2, str4, i4, str5, i5);
    }
}
