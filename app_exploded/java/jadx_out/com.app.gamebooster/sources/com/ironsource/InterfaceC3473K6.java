package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import p000.AbstractC10379bz0;
import p000.LV1;

@InterfaceC3460Jb
/* renamed from: com.ironsource.K6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3473K6 {

    /* renamed from: com.ironsource.K6$a */
    public static final class a {

        /* renamed from: a */
        private final c f28829a;

        public a(c cVar) {
            AbstractC10379bz0.m10865q(cVar, "strategyType");
            this.f28829a = cVar;
        }

        /* renamed from: a */
        public final c m18832a() {
            return this.f28829a;
        }

        /* renamed from: b */
        public final c m18833b() {
            return this.f28829a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f28829a == ((a) obj).f28829a;
        }

        public int hashCode() {
            return this.f28829a.hashCode();
        }

        public String toString() {
            return "Config(strategyType=" + this.f28829a + ")";
        }

        /* renamed from: a */
        public final a m18831a(c cVar) {
            AbstractC10379bz0.m10865q(cVar, "strategyType");
            return new a(cVar);
        }

        /* renamed from: a */
        public static /* synthetic */ a m18830a(a aVar, c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = aVar.f28829a;
            }
            return aVar.m18831a(cVar);
        }
    }

    /* renamed from: com.ironsource.K6$b */
    public static final class b {

        /* renamed from: com.ironsource.K6$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f28830a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.f28831b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.f28832c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.f28833d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f28830a = iArr;
            }
        }

        /* renamed from: a */
        public final InterfaceC3473K6 m18834a(C5413x0 c5413x0, a aVar, InterfaceC3401G6 interfaceC3401G6, InterfaceC3437I6 interfaceC3437I6, InterfaceC3455J6 interfaceC3455J6) {
            AbstractC10379bz0.m10865q(c5413x0, "adTools");
            AbstractC10379bz0.m10865q(aVar, "config");
            AbstractC10379bz0.m10865q(interfaceC3401G6, "fullscreenAdUnitFactory");
            AbstractC10379bz0.m10865q(interfaceC3437I6, "fullscreenAdUnitListener");
            AbstractC10379bz0.m10865q(interfaceC3455J6, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            int i = a.f28830a[aVar.m18833b().ordinal()];
            if (i == 1) {
                return new C3724Y6(c5413x0, aVar, interfaceC3401G6, interfaceC3437I6, interfaceC3455J6);
            }
            if (i == 2) {
                return new C3598R6(c5413x0, interfaceC3401G6, interfaceC3437I6, interfaceC3455J6);
            }
            if (i == 3) {
                return new C3491L6(c5413x0, interfaceC3401G6, interfaceC3437I6, interfaceC3455J6);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.K6$c */
    public static final class c {

        /* renamed from: b */
        public static final c f28831b = new c("SINGLE", 0, "Single");

        /* renamed from: c */
        public static final c f28832c = new c("PROGRESSIVE_ON_SHOW_SUCCESS", 1, "OnShowSuccess");

        /* renamed from: d */
        public static final c f28833d = new c("PROGRESSIVE_ON_LOAD_SUCCESS", 2, "OnLoadSuccess");

        /* renamed from: e */
        private static final /* synthetic */ c[] f28834e;

        /* renamed from: f */
        private static final /* synthetic */ EnumEntries f28835f;

        /* renamed from: a */
        private final String f28836a;

        static {
            c[] m18835a = m18835a();
            f28834e = m18835a;
            f28835f = LV1.m4405s(m18835a);
        }

        private c(String str, int i, String str2) {
            this.f28836a = str2;
        }

        /* renamed from: a */
        private static final /* synthetic */ c[] m18835a() {
            return new c[]{f28831b, f28832c, f28833d};
        }

        /* renamed from: c */
        public static EnumEntries m18836c() {
            return f28835f;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f28834e.clone();
        }

        /* renamed from: b */
        public final String m18837b() {
            return this.f28836a;
        }
    }

    /* renamed from: a */
    void mo18829a(Activity activity);

    void loadAd();
}
