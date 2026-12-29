package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.u7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5363u7 {

    /* renamed from: com.ironsource.u7$a */
    public interface a extends InterfaceC5363u7 {

        /* renamed from: com.ironsource.u7$a$a, reason: collision with other inner class name */
        public static final class C8646a implements a {

            /* renamed from: a */
            private final Exception f37974a;

            public C8646a(Exception exc) {
                AbstractC10379bz0.m10865q(exc, "exception");
                this.f37974a = exc;
            }

            /* renamed from: a */
            public final C8646a m24357a(Exception exc) {
                AbstractC10379bz0.m10865q(exc, "exception");
                return new C8646a(exc);
            }

            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: b */
            public boolean mo24355b() {
                return true;
            }

            /* renamed from: c */
            public final Exception m24358c() {
                return this.f37974a;
            }

            /* renamed from: d */
            public final Exception m24359d() {
                return this.f37974a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C8646a) && AbstractC10379bz0.m10859k(this.f37974a, ((C8646a) obj).f37974a);
            }

            public int hashCode() {
                return this.f37974a.hashCode();
            }

            public String toString() {
                return "Exception(exception=" + this.f37974a + ")";
            }

            /* renamed from: a */
            public static /* synthetic */ C8646a m24356a(C8646a c8646a, Exception exc, int i, Object obj) {
                if ((i & 1) != 0) {
                    exc = c8646a.f37974a;
                }
                return c8646a.m24357a(exc);
            }

            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: a */
            public String mo24354a() {
                String message = this.f37974a.getMessage();
                if (message == null) {
                    message = "No message";
                }
                return "Exception - ".concat(message);
            }
        }

        /* renamed from: com.ironsource.u7$a$b */
        public static final class b implements a {

            /* renamed from: a */
            private final int f37975a;

            /* renamed from: b */
            private final String f37976b;

            public b(int i, String str) {
                this.f37975a = i;
                this.f37976b = str;
            }

            /* renamed from: a */
            public final b m24361a(int i, String str) {
                return new b(i, str);
            }

            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: b */
            public boolean mo24355b() {
                return this.f37975a != 400;
            }

            /* renamed from: c */
            public final int m24362c() {
                return this.f37975a;
            }

            /* renamed from: d */
            public final String m24363d() {
                return this.f37976b;
            }

            /* renamed from: e */
            public final int m24364e() {
                return this.f37975a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f37975a == bVar.f37975a && AbstractC10379bz0.m10859k(this.f37976b, bVar.f37976b);
            }

            /* renamed from: f */
            public final String m24365f() {
                return this.f37976b;
            }

            public int hashCode() {
                int hashCode = Integer.hashCode(this.f37975a) * 31;
                String str = this.f37976b;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "HttpError(errorCode=" + this.f37975a + ", errorMessage=" + this.f37976b + ")";
            }

            /* renamed from: a */
            public static /* synthetic */ b m24360a(b bVar, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = bVar.f37975a;
                }
                if ((i2 & 2) != 0) {
                    str = bVar.f37976b;
                }
                return bVar.m24361a(i, str);
            }

            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: a */
            public String mo24354a() {
                int i = this.f37975a;
                String str = this.f37976b;
                if (str == null) {
                    str = "Unknown";
                }
                return AbstractC8432xM.m35717c(i, "HTTP Error - Code: ", ", Message: ", str);
            }
        }

        /* renamed from: com.ironsource.u7$a$c */
        public static final class c implements a {
            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: a */
            public String mo24354a() {
                return "Parse Error - Unable to parse the response";
            }

            @Override // com.ironsource.InterfaceC5363u7.a
            /* renamed from: b */
            public boolean mo24355b() {
                return true;
            }
        }

        /* renamed from: a */
        String mo24354a();

        /* renamed from: b */
        boolean mo24355b();
    }

    /* renamed from: com.ironsource.u7$b */
    public static final class b implements InterfaceC5363u7 {

        /* renamed from: a */
        private final String f37977a;

        public b(String str) {
            AbstractC10379bz0.m10865q(str, C5115lf.f35640n);
            this.f37977a = str;
        }

        /* renamed from: a */
        public final b m24367a(String str) {
            AbstractC10379bz0.m10865q(str, C5115lf.f35640n);
            return new b(str);
        }

        /* renamed from: c */
        public final String m24368c() {
            return this.f37977a;
        }

        /* renamed from: d */
        public final String m24369d() {
            return this.f37977a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && AbstractC10379bz0.m10859k(this.f37977a, ((b) obj).f37977a);
        }

        public int hashCode() {
            return this.f37977a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Success(response=", this.f37977a, ")");
        }

        /* renamed from: a */
        public static /* synthetic */ b m24366a(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.f37977a;
            }
            return bVar.m24367a(str);
        }
    }
}
