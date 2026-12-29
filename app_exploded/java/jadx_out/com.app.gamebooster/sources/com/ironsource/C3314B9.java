package com.ironsource;

import com.ironsource.InterfaceC5057ie;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.Y51;

/* renamed from: com.ironsource.B9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3314B9 {

    /* renamed from: a */
    private final int f28139a;

    /* renamed from: b */
    private final int f28140b;

    /* renamed from: c */
    private final int f28141c;

    /* renamed from: d */
    private int f28142d;

    /* renamed from: e */
    private boolean f28143e;

    /* renamed from: f */
    private String f28144f;

    public C3314B9() {
        this(0, 0, 0, 7, null);
    }

    /* renamed from: a */
    public final boolean m17832a(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        return c3463Je.m18726c() != 2110;
    }

    /* renamed from: b */
    public final String m17834b() {
        return this.f28144f;
    }

    /* renamed from: c */
    public final int m17835c() {
        return this.f28142d;
    }

    /* renamed from: d */
    public final boolean m17836d() {
        return this.f28143e;
    }

    /* renamed from: e */
    public final void m17837e() {
        this.f28143e = true;
    }

    public C3314B9(int i, int i2, int i3) {
        this.f28139a = i;
        this.f28140b = i2;
        this.f28141c = i3;
    }

    /* renamed from: a */
    public final void m17831a(String str) {
        AbstractC10379bz0.m10865q(str, "reason");
        if (this.f28144f == null) {
            this.f28144f = str;
        }
    }

    /* renamed from: b */
    public final InterfaceC5057ie m17833b(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        m17831a(c3463Je.m18727d());
        if (this.f28142d >= this.f28139a) {
            return InterfaceC5057ie.a.f35291a;
        }
        m17837e();
        C1624YX c1624yx = C1691ZX.f19391b;
        long m8413T = Y51.m8413T(m17830a(), EnumC6439dY.f43422e);
        this.f28142d++;
        return new InterfaceC5057ie.b(m8413T, null);
    }

    /* renamed from: a */
    private final int m17830a() {
        return this.f28141c << Math.min(this.f28142d, this.f28140b);
    }

    public /* synthetic */ C3314B9(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 62 : i, (i4 & 2) != 0 ? 12 : i2, (i4 & 4) != 0 ? 1 : i3);
    }
}
