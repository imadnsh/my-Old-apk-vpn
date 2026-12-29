package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.K5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3472K5 {

    /* renamed from: a */
    public static final C3472K5 f28828a = new C3472K5();

    private C3472K5() {
    }

    /* renamed from: a */
    public static /* synthetic */ IronSourceError m18796a(C3472K5 c3472k5, EnumC5253q8 enumC5253q8, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 2) != 0) {
            ironSourceError = null;
        }
        return c3472k5.m18798a(enumC5253q8, ironSourceError);
    }

    /* renamed from: b */
    public final IronSourceError m18805b() {
        return m18796a(this, EnumC5253q8.f37077e, null, 2, null);
    }

    /* renamed from: c */
    public final IronSourceError m18808c() {
        return m18796a(this, EnumC5253q8.f37078f, null, 2, null);
    }

    /* renamed from: d */
    public final IronSourceError m18811d() {
        return m18796a(this, EnumC5253q8.f37080h, null, 2, null);
    }

    /* renamed from: e */
    public final IronSourceError m18813e() {
        return m18796a(this, EnumC5253q8.f37081i, null, 2, null);
    }

    /* renamed from: f */
    public final IronSourceError m18814f() {
        return m18796a(this, EnumC5253q8.f37082j, null, 2, null);
    }

    /* renamed from: g */
    public final IronSourceError m18815g() {
        return m18796a(this, EnumC5253q8.f37086n, null, 2, null);
    }

    /* renamed from: h */
    public final IronSourceError m18816h() {
        return m18796a(this, EnumC5253q8.f37083k, null, 2, null);
    }

    /* renamed from: i */
    public final IronSourceError m18817i() {
        return m18796a(this, EnumC5253q8.f37084l, null, 2, null);
    }

    /* renamed from: j */
    public final IronSourceError m18818j() {
        return m18796a(this, EnumC5253q8.f37085m, null, 2, null);
    }

    /* renamed from: k */
    public final IronSourceError m18819k() {
        return m18796a(this, EnumC5253q8.f37093u, null, 2, null);
    }

    /* renamed from: l */
    public final IronSourceError m18820l() {
        return m18796a(this, EnumC5253q8.f37095w, null, 2, null);
    }

    /* renamed from: m */
    public final IronSourceError m18821m() {
        return m18796a(this, EnumC5253q8.f37094v, null, 2, null);
    }

    /* renamed from: n */
    public final IronSourceError m18822n() {
        return m18796a(this, EnumC5253q8.f37087o, null, 2, null);
    }

    /* renamed from: o */
    public final IronSourceError m18823o() {
        return m18796a(this, EnumC5253q8.f37089q, null, 2, null);
    }

    /* renamed from: p */
    public final IronSourceError m18824p() {
        return m18796a(this, EnumC5253q8.f37090r, null, 2, null);
    }

    /* renamed from: q */
    public final IronSourceError m18825q() {
        return m18796a(this, EnumC5253q8.f37088p, null, 2, null);
    }

    /* renamed from: r */
    public final IronSourceError m18826r() {
        return m18796a(this, EnumC5253q8.f37092t, null, 2, null);
    }

    /* renamed from: s */
    public final IronSourceError m18827s() {
        return m18796a(this, EnumC5253q8.f37091s, null, 2, null);
    }

    /* renamed from: t */
    public final IronSourceError m18828t() {
        return m18796a(this, EnumC5253q8.f37097y, null, 2, null);
    }

    /* renamed from: a */
    private final IronSourceError m18798a(EnumC5253q8 enumC5253q8, IronSourceError ironSourceError) {
        String m23461d;
        if (ironSourceError != null) {
            m23461d = enumC5253q8.m23461d() + " Underlying network error: '" + ironSourceError.getErrorCode() + ":" + ironSourceError.getErrorMessage() + "'";
        } else {
            m23461d = enumC5253q8.m23461d();
        }
        return new IronSourceError(enumC5253q8.m23460c(), m23461d);
    }

    /* renamed from: b */
    public final IronSourceError m18806b(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        return m18798a(EnumC5253q8.f37079g, ironSourceError);
    }

    /* renamed from: c */
    public final IronSourceError m18810c(String str) {
        AbstractC10379bz0.m10865q(str, "description");
        return m18799a(EnumC5253q8.f37079g, str);
    }

    /* renamed from: d */
    public final IronSourceError m18812d(String str) {
        return m18799a(EnumC5253q8.f37072B, str);
    }

    /* renamed from: b */
    public static /* synthetic */ IronSourceError m18800b(C3472K5 c3472k5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return c3472k5.m18807b(str);
    }

    /* renamed from: c */
    public final IronSourceError m18809c(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "networkError");
        return m18798a(EnumC5253q8.f37096x, ironSourceError);
    }

    /* renamed from: c */
    public static /* synthetic */ IronSourceError m18801c(C3472K5 c3472k5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return c3472k5.m18812d(str);
    }

    /* renamed from: b */
    public final IronSourceError m18807b(String str) {
        return m18799a(EnumC5253q8.f37098z, str);
    }

    /* renamed from: a */
    private final IronSourceError m18799a(EnumC5253q8 enumC5253q8, String str) {
        if (str == null || str.length() == 0) {
            str = enumC5253q8.m23461d();
        }
        return new IronSourceError(enumC5253q8.m23460c(), str);
    }

    /* renamed from: a */
    public final IronSourceError m18803a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "networkError");
        return m18798a(EnumC5253q8.f37075c, ironSourceError);
    }

    /* renamed from: a */
    public final IronSourceError m18802a() {
        return m18796a(this, EnumC5253q8.f37076d, null, 2, null);
    }

    /* renamed from: a */
    public static /* synthetic */ IronSourceError m18797a(C3472K5 c3472k5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return c3472k5.m18804a(str);
    }

    /* renamed from: a */
    public final IronSourceError m18804a(String str) {
        return m18799a(EnumC5253q8.f37071A, str);
    }
}
