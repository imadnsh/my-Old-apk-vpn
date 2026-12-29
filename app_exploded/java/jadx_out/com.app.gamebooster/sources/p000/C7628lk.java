package p000;

import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import expo.modules.securestore.AuthenticationException;

/* renamed from: lk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7628lk extends AbstractC0677K8 {

    /* renamed from: w */
    public final /* synthetic */ C10112aL1 f51770w;

    public C7628lk(C0495HS c0495hs, C10112aL1 c10112aL1) {
        this.f51770w = c10112aL1;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: V */
    public final void mo4056V(int i, CharSequence charSequence) {
        String str;
        AbstractC10379bz0.m10865q(charSequence, "errString");
        switch (i) {
            case 1:
                str = "Hardware unavailable";
                break;
            case 2:
                str = "Unable to process";
                break;
            case 3:
                str = AndroidInitializeBoldSDK.MSG_TIMEOUT;
                break;
            case 4:
                str = "No space";
                break;
            case 5:
            case 6:
            default:
                str = GD0.m2526h(i, "Unknown error (code: ", ")");
                break;
            case 7:
                str = "Lockout";
                break;
            case 8:
                str = "Vendor error";
                break;
            case 9:
                str = "Lockout permanent";
                break;
            case 10:
            case 13:
                str = "User canceled the authentication";
                break;
            case 11:
                str = "No biometrics enrolled";
                break;
            case 12:
                str = "Hardware not present";
                break;
            case 14:
                str = "No device credential";
                break;
        }
        this.f51770w.resumeWith(AbstractC13426uh0.m34972o(new AuthenticationException(str + ". " + ((Object) charSequence))));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: X */
    public final void mo4058X(C7493jo c7493jo) {
        AbstractC10379bz0.m10865q(c7493jo, "result");
        this.f51770w.resumeWith(c7493jo);
    }
}
