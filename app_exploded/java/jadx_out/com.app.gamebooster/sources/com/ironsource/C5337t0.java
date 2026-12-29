package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.t0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5337t0 implements InterfaceC5283s0 {

    /* renamed from: com.ironsource.t0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f37841a = new a();

        /* renamed from: b */
        public static final String f37842b = "Mediation_Shared_Preferences";

        /* renamed from: c */
        public static final String f37843c = "asdt.";

        /* renamed from: d */
        public static final String f37844d = "asdt.tlr";

        /* renamed from: e */
        public static final String f37845e = "asdt.nr";

        /* renamed from: f */
        public static final String f37846f = "asdt.fg";

        /* renamed from: g */
        public static final String f37847g = "asdt.ti";

        /* renamed from: h */
        public static final String f37848h = "asdt.ni";

        /* renamed from: i */
        public static final String f37849i = "asdt.fi";

        /* renamed from: j */
        public static final String f37850j = "asdt.tip";

        /* renamed from: k */
        public static final String f37851k = "asdt.nip";

        /* renamed from: l */
        public static final String f37852l = "asdt.fip";

        private a() {
        }
    }

    /* renamed from: b */
    private final SharedPreferences m24212b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(a.f37842b, 0);
        AbstractC10379bz0.m10864p(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.ironsource.InterfaceC5283s0
    /* renamed from: a */
    public C5226p0 mo23603a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        SharedPreferences m24212b = m24212b(context);
        C5226p0 c5226p0 = new C5226p0(null, 0L, 0L, null, null, null, null, null, null, 511, null);
        Long m24211a = m24211a(m24212b, a.f37844d);
        Long m24211a2 = m24211a(m24212b, a.f37845e);
        long longValue = m24211a2 != null ? m24211a2.longValue() : c5226p0.m23383q();
        Long m24211a3 = m24211a(m24212b, a.f37846f);
        return new C5226p0(m24211a, longValue, m24211a3 != null ? m24211a3.longValue() : c5226p0.m23379m(), m24211a(m24212b, a.f37847g), m24211a(m24212b, a.f37848h), m24211a(m24212b, a.f37849i), m24211a(m24212b, a.f37850j), m24211a(m24212b, a.f37851k), m24211a(m24212b, a.f37852l));
    }

    @Override // com.ironsource.InterfaceC5283s0
    /* renamed from: a */
    public void mo23604a(Context context, C5226p0 c5226p0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5226p0, "state");
        SharedPreferences.Editor edit = m24212b(context).edit();
        AbstractC10379bz0.m10864p(edit, "edit(...)");
        SharedPreferences.Editor m24210a = m24210a(edit, a.f37844d, c5226p0.m23377k());
        AbstractC10379bz0.m10864p(m24210a, "putOrRemove(...)");
        SharedPreferences.Editor m24210a2 = m24210a(m24210a, a.f37845e, Long.valueOf(c5226p0.m23383q()));
        AbstractC10379bz0.m10864p(m24210a2, "putOrRemove(...)");
        SharedPreferences.Editor m24210a3 = m24210a(m24210a2, a.f37846f, Long.valueOf(c5226p0.m23379m()));
        AbstractC10379bz0.m10864p(m24210a3, "putOrRemove(...)");
        SharedPreferences.Editor m24210a4 = m24210a(m24210a3, a.f37847g, c5226p0.m23376j());
        AbstractC10379bz0.m10864p(m24210a4, "putOrRemove(...)");
        SharedPreferences.Editor m24210a5 = m24210a(m24210a4, a.f37848h, c5226p0.m23384r());
        AbstractC10379bz0.m10864p(m24210a5, "putOrRemove(...)");
        SharedPreferences.Editor m24210a6 = m24210a(m24210a5, a.f37849i, c5226p0.m23378l());
        AbstractC10379bz0.m10864p(m24210a6, "putOrRemove(...)");
        SharedPreferences.Editor m24210a7 = m24210a(m24210a6, a.f37850j, c5226p0.m23380n());
        AbstractC10379bz0.m10864p(m24210a7, "putOrRemove(...)");
        SharedPreferences.Editor m24210a8 = m24210a(m24210a7, a.f37851k, c5226p0.m23382p());
        AbstractC10379bz0.m10864p(m24210a8, "putOrRemove(...)");
        m24210a(m24210a8, a.f37852l, c5226p0.m23381o()).apply();
    }

    /* renamed from: a */
    private final Long m24211a(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences.contains(str)) {
            return Long.valueOf(sharedPreferences.getLong(str, 0L));
        }
        return null;
    }

    /* renamed from: a */
    private final SharedPreferences.Editor m24210a(SharedPreferences.Editor editor, String str, Long l) {
        return l == null ? editor.remove(str) : editor.putLong(str, l.longValue());
    }
}
