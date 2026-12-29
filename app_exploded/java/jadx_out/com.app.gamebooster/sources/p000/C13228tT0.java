package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: tT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13228tT0 {

    /* renamed from: a */
    public final C9280Lq0 f57739a;

    /* renamed from: b */
    public final Rk2 f57740b;

    /* renamed from: c */
    public final InterfaceC9976Yn0 f57741c;

    /* renamed from: d */
    public final C7791oD f57742d;

    /* renamed from: e */
    public final C13980y22 f57743e;

    /* renamed from: f */
    public final C9550Qq0 f57744f;

    /* renamed from: g */
    public final Object f57745g;

    /* renamed from: tT0$a */
    public static final class C8174a {

        /* renamed from: a */
        public final String f57746a;

        /* renamed from: b */
        public final String f57747b;

        public C8174a(String str, String str2) {
            AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
            AbstractC10379bz0.m10865q(str2, "newOnesignalId");
            this.f57746a = str;
            this.f57747b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8174a)) {
                return false;
            }
            C8174a c8174a = (C8174a) obj;
            return AbstractC10379bz0.m10859k(this.f57746a, c8174a.f57746a) && AbstractC10379bz0.m10859k(this.f57747b, c8174a.f57747b);
        }

        public final int hashCode() {
            return this.f57747b.hashCode() + (this.f57746a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LogoutEnqueueContext(appId=");
            sb.append(this.f57746a);
            sb.append(", newOnesignalId=");
            return GD0.m2531m(sb, this.f57747b, ')');
        }
    }

    public C13228tT0(C9280Lq0 c9280Lq0, Rk2 rk2, InterfaceC9976Yn0 interfaceC9976Yn0, C7791oD c7791oD, C13980y22 c13980y22, C9550Qq0 c9550Qq0, Object obj) {
        AbstractC10379bz0.m10865q(c9280Lq0, "identityModelStore");
        AbstractC10379bz0.m10865q(rk2, "userSwitcher");
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "operationRepo");
        AbstractC10379bz0.m10865q(c7791oD, "configModel");
        AbstractC10379bz0.m10865q(c13980y22, "subscriptionModelStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "identityVerificationService");
        AbstractC10379bz0.m10865q(obj, "lock");
        this.f57739a = c9280Lq0;
        this.f57740b = rk2;
        this.f57741c = interfaceC9976Yn0;
        this.f57742d = c7791oD;
        this.f57743e = c13980y22;
        this.f57744f = c9550Qq0;
        this.f57745g = obj;
    }
}
