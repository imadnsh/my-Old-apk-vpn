package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.HashMap;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000.AbstractC10379bz0;
import p000.LV1;

/* renamed from: com.ironsource.z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5449z0 {

    /* renamed from: a */
    private final HashMap<String, C3718Y0> f38315a = new HashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.z0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f38316a = new a("DidntAttemptToLoad", 0);

        /* renamed from: b */
        public static final a f38317b = new a("FailedToLoad", 1);

        /* renamed from: c */
        public static final a f38318c = new a("LoadedSuccessfully", 2);

        /* renamed from: d */
        public static final a f38319d = new a("FailedToShow", 3);

        /* renamed from: e */
        public static final a f38320e = new a("ShowedSuccessfully", 4);

        /* renamed from: f */
        public static final a f38321f = new a("NotPartOfWaterfall", 5);

        /* renamed from: g */
        private static final /* synthetic */ a[] f38322g;

        /* renamed from: h */
        private static final /* synthetic */ EnumEntries f38323h;

        static {
            a[] m24862a = m24862a();
            f38322g = m24862a;
            f38323h = LV1.m4405s(m24862a);
        }

        private a(String str, int i) {
        }

        /* renamed from: a */
        private static final /* synthetic */ a[] m24862a() {
            return new a[]{f38316a, f38317b, f38318c, f38319d, f38320e, f38321f};
        }

        /* renamed from: b */
        public static EnumEntries m24863b() {
            return f38323h;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f38322g.clone();
        }
    }

    /* renamed from: a */
    public final C3718Y0 m24861a(String str, List<? extends NetworkSettings> list, int i) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(list, "providers");
        C3718Y0 c3718y0 = this.f38315a.get(str);
        if (c3718y0 != null) {
            return c3718y0;
        }
        C3718Y0 c3718y02 = new C3718Y0(list, i);
        this.f38315a.put(str, c3718y02);
        return c3718y02;
    }
}
