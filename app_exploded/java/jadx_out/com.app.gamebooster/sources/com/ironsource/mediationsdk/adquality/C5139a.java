package com.ironsource.mediationsdk.adquality;

import com.ironsource.C4933c7;
import com.ironsource.C5422x9;
import com.ironsource.EnumC3571Pe;
import java.util.LinkedHashSet;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import p000.AbstractC10379bz0;
import p000.LV1;

/* renamed from: com.ironsource.mediationsdk.adquality.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5139a {

    /* renamed from: a */
    public static final b f36129a = new b(null);

    /* renamed from: b */
    private static a f36130b = a.f36133c;

    /* renamed from: c */
    private static boolean f36131c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.mediationsdk.adquality.a$a */
    public static final class a {

        /* renamed from: b */
        public static final C8634a f36132b;

        /* renamed from: c */
        public static final a f36133c = new a("DONT_INITIALIZE", 0, 0);

        /* renamed from: d */
        public static final a f36134d = new a("LEVELPLAY_ONLY", 1, 1);

        /* renamed from: e */
        public static final a f36135e = new a("ALL_MEDIATIONS", 2, 2);

        /* renamed from: f */
        public static final a f36136f = new a("OTHER_ONLY", 3, 3);

        /* renamed from: g */
        private static final /* synthetic */ a[] f36137g;

        /* renamed from: h */
        private static final /* synthetic */ EnumEntries f36138h;

        /* renamed from: a */
        private final int f36139a;

        /* renamed from: com.ironsource.mediationsdk.adquality.a$a$a, reason: collision with other inner class name */
        public static final class C8634a {
            public /* synthetic */ C8634a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m22473a(int i) {
                a aVar;
                a[] values = a.values();
                int length = values.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = values[i2];
                    if (aVar.m22472c() == i) {
                        break;
                    }
                    i2++;
                }
                return aVar == null ? a.f36133c : aVar;
            }

            private C8634a() {
            }
        }

        static {
            a[] m22470a = m22470a();
            f36137g = m22470a;
            f36138h = LV1.m4405s(m22470a);
            f36132b = new C8634a(null);
        }

        private a(String str, int i, int i2) {
            this.f36139a = i2;
        }

        /* renamed from: a */
        private static final /* synthetic */ a[] m22470a() {
            return new a[]{f36133c, f36134d, f36135e, f36136f};
        }

        /* renamed from: b */
        public static EnumEntries m22471b() {
            return f36138h;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f36137g.clone();
        }

        /* renamed from: c */
        public final int m22472c() {
            return this.f36139a;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adquality.a$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final a m22474a() {
            return C5139a.f36130b;
        }

        /* renamed from: b */
        public final boolean m22477b() {
            return C5139a.f36131c;
        }

        private b() {
        }

        /* renamed from: a */
        public final void m22475a(a aVar) {
            AbstractC10379bz0.m10865q(aVar, "<set-?>");
            C5139a.f36130b = aVar;
        }

        /* renamed from: a */
        public final void m22476a(boolean z) {
            C5139a.f36131c = z;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adquality.a$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36140a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.f36134d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.f36135e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.f36136f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36140a = iArr;
        }
    }

    /* renamed from: c */
    public final boolean m22469c() {
        EnumC3571Pe enumC3571Pe;
        JSONArray optJSONArray = new C5422x9().m24684a().optJSONArray(C4933c7.f34694g0);
        if (optJSONArray == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = optJSONArray.getInt(i);
            EnumC3571Pe[] values = EnumC3571Pe.values();
            int length2 = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    enumC3571Pe = null;
                    break;
                }
                enumC3571Pe = values[i3];
                if (enumC3571Pe.m19361c() == i2) {
                    break;
                }
                i3++;
            }
            if (enumC3571Pe != null) {
                linkedHashSet.add(enumC3571Pe);
            }
        }
        int i4 = c.f36140a[f36130b.ordinal()];
        if (i4 == 1) {
            return linkedHashSet.contains(EnumC3571Pe.f29592b);
        }
        if (i4 != 2) {
            if (i4 == 3) {
                return linkedHashSet.contains(EnumC3571Pe.f29593c);
            }
        } else if (linkedHashSet.contains(EnumC3571Pe.f29592b) || linkedHashSet.contains(EnumC3571Pe.f29593c)) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public final void m22468b(boolean z) {
        f36131c = z;
    }

    /* renamed from: a */
    public final void m22467a(int i) {
        f36130b = a.f36132b.m22473a(i);
    }
}
