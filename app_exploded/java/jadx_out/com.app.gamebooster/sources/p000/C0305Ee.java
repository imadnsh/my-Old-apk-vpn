package p000;

import android.os.Build;

/* renamed from: Ee */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0305Ee extends AbstractC0370Fe {

    /* renamed from: d */
    public final /* synthetic */ int f3542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0305Ee(String str, String str2, int i) {
        super(str, str2);
        this.f3542d = i;
    }

    @Override // p000.AbstractC0370Fe
    /* renamed from: a */
    public final boolean mo1933a() {
        switch (this.f3542d) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 28) {
                }
                break;
            default:
                if (Build.VERSION.SDK_INT >= 29) {
                }
                break;
        }
        return true;
    }
}
