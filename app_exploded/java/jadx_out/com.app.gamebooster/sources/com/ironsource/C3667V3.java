package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.ironsource.V3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3667V3 {

    /* renamed from: a */
    private final boolean f30032a;

    /* renamed from: b */
    private final EnumC3703X3 f30033b;

    /* renamed from: com.ironsource.V3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30034a;

        static {
            int[] iArr = new int[EnumC3703X3.values().length];
            try {
                iArr[EnumC3703X3.f30171c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3703X3.f30169a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3703X3.f30170b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30034a = iArr;
        }
    }

    public C3667V3(boolean z, EnumC3703X3 enumC3703X3) {
        this.f30032a = z;
        this.f30033b = enumC3703X3;
    }

    /* renamed from: a */
    public final boolean m19912a() {
        return this.f30032a;
    }

    /* renamed from: b */
    public final EnumC3703X3 m19913b() {
        return this.f30033b;
    }

    /* renamed from: c */
    public final EnumC3703X3 m19914c() {
        return this.f30033b;
    }

    /* renamed from: d */
    public final boolean m19915d() {
        return this.f30032a;
    }

    /* renamed from: e */
    public final String m19916e() {
        EnumC3703X3 enumC3703X3 = this.f30033b;
        int i = enumC3703X3 == null ? -1 : a.f30034a[enumC3703X3.ordinal()];
        if (i == 1) {
            return "Placement delivery is false";
        }
        if (i == 2) {
            return "In pacing mode";
        }
        if (i != 3) {
            return null;
        }
        return "Max ad cap reached";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3667V3)) {
            return false;
        }
        C3667V3 c3667v3 = (C3667V3) obj;
        return this.f30032a == c3667v3.f30032a && this.f30033b == c3667v3.f30033b;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.f30032a) * 31;
        EnumC3703X3 enumC3703X3 = this.f30033b;
        return hashCode + (enumC3703X3 == null ? 0 : enumC3703X3.hashCode());
    }

    public String toString() {
        return "CappingStatus(isCapped=" + this.f30032a + " reason=" + this.f30033b + ")";
    }

    public /* synthetic */ C3667V3(boolean z, EnumC3703X3 enumC3703X3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : enumC3703X3);
    }

    /* renamed from: a */
    public final C3667V3 m19911a(boolean z, EnumC3703X3 enumC3703X3) {
        return new C3667V3(z, enumC3703X3);
    }

    /* renamed from: a */
    public static /* synthetic */ C3667V3 m19910a(C3667V3 c3667v3, boolean z, EnumC3703X3 enumC3703X3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = c3667v3.f30032a;
        }
        if ((i & 2) != 0) {
            enumC3703X3 = c3667v3.f30033b;
        }
        return c3667v3.m19911a(z, enumC3703X3);
    }
}
