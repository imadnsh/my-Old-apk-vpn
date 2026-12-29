package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ve */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3678Ve {

    /* renamed from: com.ironsource.Ve$a */
    public static final class a implements InterfaceC3678Ve {

        /* renamed from: a */
        private final C3463Je f30075a;

        public a(C3463Je c3463Je) {
            AbstractC10379bz0.m10865q(c3463Je, "error");
            this.f30075a = c3463Je;
        }

        /* renamed from: a */
        public final C3463Je m19980a() {
            return this.f30075a;
        }

        /* renamed from: b */
        public final C3463Je m19982b() {
            return this.f30075a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f30075a, ((a) obj).f30075a);
        }

        public int hashCode() {
            return this.f30075a.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.f30075a + ")";
        }

        /* renamed from: a */
        public final a m19981a(C3463Je c3463Je) {
            AbstractC10379bz0.m10865q(c3463Je, "error");
            return new a(c3463Je);
        }

        /* renamed from: a */
        public static /* synthetic */ a m19979a(a aVar, C3463Je c3463Je, int i, Object obj) {
            if ((i & 1) != 0) {
                c3463Je = aVar.f30075a;
            }
            return aVar.m19981a(c3463Je);
        }
    }

    /* renamed from: com.ironsource.Ve$b */
    public static final class b implements InterfaceC3678Ve {

        /* renamed from: a */
        private final C3606Re f30076a;

        public b(C3606Re c3606Re) {
            AbstractC10379bz0.m10865q(c3606Re, "sdkInitResponse");
            this.f30076a = c3606Re;
        }

        /* renamed from: a */
        public final C3606Re m19984a() {
            return this.f30076a;
        }

        /* renamed from: b */
        public final C3606Re m19986b() {
            return this.f30076a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && AbstractC10379bz0.m10859k(this.f30076a, ((b) obj).f30076a);
        }

        public int hashCode() {
            return this.f30076a.hashCode();
        }

        public String toString() {
            return "Success(sdkInitResponse=" + this.f30076a + ")";
        }

        /* renamed from: a */
        public final b m19985a(C3606Re c3606Re) {
            AbstractC10379bz0.m10865q(c3606Re, "sdkInitResponse");
            return new b(c3606Re);
        }

        /* renamed from: a */
        public static /* synthetic */ b m19983a(b bVar, C3606Re c3606Re, int i, Object obj) {
            if ((i & 1) != 0) {
                c3606Re = bVar.f30076a;
            }
            return bVar.m19985a(c3606Re);
        }
    }
}
