package p000;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LS0 {

    /* renamed from: a */
    public final String f8690a;

    /* renamed from: b */
    public final String f8691b;

    /* renamed from: c */
    public final String f8692c;

    /* renamed from: d */
    public final Context f8693d;

    /* renamed from: e */
    public final InterfaceC13254te0 f8694e;

    public LS0(String str, String str2, String str3, Context context, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(str, "crashStoragePath");
        AbstractC10379bz0.m10865q(str2, "appPackageId");
        AbstractC10379bz0.m10865q(str3, "appVersion");
        this.f8690a = str;
        this.f8691b = str2;
        this.f8692c = str3;
        this.f8693d = context;
        this.f8694e = interfaceC13254te0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LS0)) {
            return false;
        }
        LS0 ls0 = (LS0) obj;
        return AbstractC10379bz0.m10859k(this.f8690a, ls0.f8690a) && AbstractC10379bz0.m10859k(this.f8691b, ls0.f8691b) && AbstractC10379bz0.m10859k(this.f8692c, ls0.f8692c) && AbstractC10379bz0.m10859k(this.f8693d, ls0.f8693d) && AbstractC10379bz0.m10859k(this.f8694e, ls0.f8694e);
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f8690a.hashCode() * 31, 31, this.f8691b), 31, this.f8692c);
        Context context = this.f8693d;
        int hashCode = (m34585c + (context == null ? 0 : context.hashCode())) * 31;
        InterfaceC13254te0 interfaceC13254te0 = this.f8694e;
        return hashCode + (interfaceC13254te0 != null ? interfaceC13254te0.hashCode() : 0);
    }

    public final String toString() {
        return "LoggerPlatformProviderConfig(crashStoragePath=" + this.f8690a + ", appPackageId=" + this.f8691b + ", appVersion=" + this.f8692c + ", context=" + this.f8693d + ", getIsInForeground=" + this.f8694e + ')';
    }

    public /* synthetic */ LS0(String str, String str2, String str3, Context context, InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : context, (i & 16) != 0 ? null : interfaceC13254te0);
    }
}
