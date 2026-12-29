package p000;

import com.app.gamebooster.turbomodule.auth.NativeAuthModule;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class P41 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f11330a;

    /* renamed from: b */
    public final /* synthetic */ NativeAuthModule f11331b;

    /* renamed from: c */
    public final /* synthetic */ String f11332c;

    /* renamed from: d */
    public final /* synthetic */ String f11333d;

    /* renamed from: e */
    public final /* synthetic */ String f11334e;

    /* renamed from: f */
    public final /* synthetic */ String f11335f;

    public /* synthetic */ P41(NativeAuthModule nativeAuthModule, String str, String str2, String str3, String str4, int i) {
        this.f11330a = i;
        this.f11331b = nativeAuthModule;
        this.f11332c = str;
        this.f11333d = str2;
        this.f11334e = str3;
        this.f11335f = str4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int loginWithApple$lambda$6;
        switch (this.f11330a) {
            case 0:
                loginWithApple$lambda$6 = NativeAuthModule.loginWithApple$lambda$6(this.f11331b, this.f11332c, this.f11333d, this.f11334e, this.f11335f, (C10617dT0) obj);
                break;
            default:
                loginWithApple$lambda$6 = NativeAuthModule.loginWithDiscord$lambda$5(this.f11331b, this.f11332c, this.f11333d, this.f11334e, this.f11335f, (C10617dT0) obj);
                break;
        }
        return Integer.valueOf(loginWithApple$lambda$6);
    }
}
