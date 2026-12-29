package p000;

import com.app.gamebooster.turbomodule.auth.NativeAuthModule;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class O41 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f10628a;

    /* renamed from: b */
    public final /* synthetic */ NativeAuthModule f10629b;

    /* renamed from: c */
    public final /* synthetic */ String f10630c;

    public /* synthetic */ O41(NativeAuthModule nativeAuthModule, String str, int i) {
        this.f10628a = i;
        this.f10629b = nativeAuthModule;
        this.f10630c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int loginWithWhmcsJwt$lambda$4;
        switch (this.f10628a) {
            case 0:
                loginWithWhmcsJwt$lambda$4 = NativeAuthModule.loginWithWhmcsJwt$lambda$4(this.f10629b, this.f10630c, (C10617dT0) obj);
                break;
            default:
                loginWithWhmcsJwt$lambda$4 = NativeAuthModule.loginWithGoogle$lambda$3(this.f10629b, this.f10630c, (C10617dT0) obj);
                break;
        }
        return Integer.valueOf(loginWithWhmcsJwt$lambda$4);
    }
}
