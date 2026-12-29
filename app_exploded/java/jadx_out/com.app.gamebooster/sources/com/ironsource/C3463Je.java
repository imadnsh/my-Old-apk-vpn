package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Je */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3463Je {

    /* renamed from: c */
    public static final a f28775c = new a(null);

    /* renamed from: d */
    public static final int f28776d = 2070;

    /* renamed from: e */
    public static final int f28777e = 2080;

    /* renamed from: f */
    public static final int f28778f = 2090;

    /* renamed from: g */
    public static final int f28779g = 2100;

    /* renamed from: h */
    public static final int f28780h = 2110;

    /* renamed from: a */
    private final int f28781a;

    /* renamed from: b */
    private final String f28782b;

    /* renamed from: com.ironsource.Je$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3463Je(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        this.f28781a = i;
        this.f28782b = str;
    }

    /* renamed from: a */
    public final int m18723a() {
        return this.f28781a;
    }

    /* renamed from: b */
    public final String m18725b() {
        return this.f28782b;
    }

    /* renamed from: c */
    public final int m18726c() {
        return this.f28781a;
    }

    /* renamed from: d */
    public final String m18727d() {
        return this.f28782b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3463Je)) {
            return false;
        }
        C3463Je c3463Je = (C3463Je) obj;
        return this.f28781a == c3463Je.f28781a && AbstractC10379bz0.m10859k(this.f28782b, c3463Je.f28782b);
    }

    public int hashCode() {
        return this.f28782b.hashCode() + (Integer.hashCode(this.f28781a) * 31);
    }

    public String toString() {
        return "SdkError(errorCode=" + this.f28781a + ", errorMessage=" + this.f28782b + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3463Je(com.ironsource.mediationsdk.logger.IronSourceError r3) {
        /*
            r2 = this;
            java.lang.String r0 = "error"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            int r0 = r3.getErrorCode()
            java.lang.String r3 = r3.getErrorMessage()
            java.lang.String r1 = "getErrorMessage(...)"
            p000.AbstractC10379bz0.m10864p(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3463Je.<init>(com.ironsource.mediationsdk.logger.IronSourceError):void");
    }

    /* renamed from: a */
    public final C3463Je m18724a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        return new C3463Je(i, str);
    }

    /* renamed from: a */
    public static /* synthetic */ C3463Je m18722a(C3463Je c3463Je, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = c3463Je.f28781a;
        }
        if ((i2 & 2) != 0) {
            str = c3463Je.f28782b;
        }
        return c3463Je.m18724a(i, str);
    }
}
