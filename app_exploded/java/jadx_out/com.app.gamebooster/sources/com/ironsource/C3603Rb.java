package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.Rb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3603Rb {

    /* renamed from: b */
    public static final a f29739b = new a(null);

    /* renamed from: c */
    public static final String f29740c = "duration";

    /* renamed from: a */
    private final long f29741a;

    /* renamed from: com.ironsource.Rb$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3603Rb m19498a(JSONObject jSONObject) {
            if (jSONObject != null) {
                return m19497a(jSONObject.optLong("duration"));
            }
            return null;
        }

        private a() {
        }

        /* renamed from: a */
        public final C3603Rb m19497a(long j) {
            if (j > 0) {
                return new C3603Rb(j);
            }
            return null;
        }
    }

    public C3603Rb(long j) {
        this.f29741a = j;
    }

    /* renamed from: a */
    public final long m19494a() {
        return this.f29741a;
    }

    /* renamed from: b */
    public final long m19496b() {
        return this.f29741a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3603Rb) && this.f29741a == ((C3603Rb) obj).f29741a;
    }

    public int hashCode() {
        return Long.hashCode(this.f29741a);
    }

    public String toString() {
        return AbstractC9327Mm1.m4806m(this.f29741a, "LoadGraceConfig(graceDurationMs=", ")");
    }

    /* renamed from: a */
    public final C3603Rb m19495a(long j) {
        return new C3603Rb(j);
    }

    /* renamed from: a */
    public static /* synthetic */ C3603Rb m19493a(C3603Rb c3603Rb, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c3603Rb.f29741a;
        }
        return c3603Rb.m19495a(j);
    }
}
