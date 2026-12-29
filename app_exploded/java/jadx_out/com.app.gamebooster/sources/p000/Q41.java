package p000;

import com.app.gamebooster.turbomodule.auth.NativeAuthModule;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Q41 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f12222a;

    /* renamed from: b */
    public final /* synthetic */ NativeAuthModule f12223b;

    /* renamed from: c */
    public final /* synthetic */ String f12224c;

    /* renamed from: d */
    public final /* synthetic */ String f12225d;

    public /* synthetic */ Q41(NativeAuthModule nativeAuthModule, String str, String str2, int i) {
        this.f12222a = i;
        this.f12223b = nativeAuthModule;
        this.f12224c = str;
        this.f12225d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int loginWithEncryptedPassword$lambda$2;
        switch (this.f12222a) {
            case 0:
                loginWithEncryptedPassword$lambda$2 = NativeAuthModule.loginWithEncryptedPassword$lambda$2(this.f12223b, this.f12224c, this.f12225d, (C10617dT0) obj);
                break;
            default:
                loginWithEncryptedPassword$lambda$2 = NativeAuthModule.login$lambda$1(this.f12223b, this.f12224c, this.f12225d, (C10617dT0) obj);
                break;
        }
        return Integer.valueOf(loginWithEncryptedPassword$lambda$2);
    }
}
