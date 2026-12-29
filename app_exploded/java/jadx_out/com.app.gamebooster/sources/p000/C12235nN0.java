package p000;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: nN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12235nN0 {

    /* renamed from: a */
    public final IronSourceError f53176a;

    /* renamed from: b */
    public final String f53177b;

    public C12235nN0(IronSourceError ironSourceError, String str, String str2) {
        this.f53176a = ironSourceError;
        this.f53177b = str2;
    }

    /* renamed from: a */
    public final String m32696a() {
        String errorMessage;
        IronSourceError ironSourceError = this.f53176a;
        return (ironSourceError == null || (errorMessage = ironSourceError.getErrorMessage()) == null) ? "" : errorMessage;
    }

    public final String toString() {
        IronSourceError ironSourceError = this.f53176a;
        return AbstractC9327Mm1.m4812s("adUnitId: ", this.f53177b, " ", ironSourceError != null ? ironSourceError.toString() : null);
    }

    public C12235nN0(int i, String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str2, "adUnitId");
        this.f53176a = new IronSourceError(i, str3);
        this.f53177b = str2;
    }
}
