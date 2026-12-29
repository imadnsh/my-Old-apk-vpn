package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.k5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5086k5 {

    /* renamed from: a */
    private final String f35374a;

    /* renamed from: com.ironsource.k5$a */
    public static final class a extends AbstractC5086k5 {

        /* renamed from: b */
        private final long f35375b;

        public a(long j) {
            super("scheduler_expired", null);
            this.f35375b = j;
        }

        /* renamed from: a */
        public final a m22182a(long j) {
            return new a(j);
        }

        /* renamed from: b */
        public final long m22183b() {
            return this.f35375b;
        }

        /* renamed from: c */
        public final long m22184c() {
            return this.f35375b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f35375b == ((a) obj).f35375b;
        }

        public int hashCode() {
            return Long.hashCode(this.f35375b);
        }

        public String toString() {
            return AbstractC9327Mm1.m4806m(this.f35375b, "SchedulerExpired(durationMs=", ")");
        }

        /* renamed from: a */
        public static /* synthetic */ a m22181a(a aVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = aVar.f35375b;
            }
            return aVar.m22182a(j);
        }
    }

    /* renamed from: com.ironsource.k5$b */
    public static final class b extends AbstractC5086k5 {

        /* renamed from: b */
        public static final b f35376b = new b();

        private b() {
            super("show_flow", null);
        }
    }

    /* renamed from: com.ironsource.k5$c */
    public static final class c extends AbstractC5086k5 {

        /* renamed from: b */
        public static final c f35377b = new c();

        private c() {
            super("show_recovery", null);
        }
    }

    public /* synthetic */ AbstractC5086k5(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* renamed from: a */
    public final String m22180a() {
        return this.f35374a;
    }

    private AbstractC5086k5(String str) {
        this.f35374a = str;
    }
}
