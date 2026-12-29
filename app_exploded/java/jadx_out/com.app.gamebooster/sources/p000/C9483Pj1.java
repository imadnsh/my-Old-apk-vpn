package p000;

import android.telephony.TelephonyManager$CellInfoCallback;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Pj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9483Pj1 extends TelephonyManager$CellInfoCallback {

    /* renamed from: a */
    public final /* synthetic */ List[] f11813a;

    /* renamed from: b */
    public final /* synthetic */ boolean[] f11814b;

    public C9483Pj1(List[] listArr, boolean[] zArr) {
        this.f11813a = listArr;
        this.f11814b = zArr;
    }

    public final void onCellInfo(List list) {
        this.f11813a[0] = new ArrayList(list);
        this.f11814b[0] = true;
    }
}
