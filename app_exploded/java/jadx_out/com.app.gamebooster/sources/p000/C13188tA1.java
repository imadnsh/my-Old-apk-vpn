package p000;

import android.util.DisplayMetrics;
import com.facebook.react.views.modal.ReactModalHostView;

/* renamed from: tA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13188tA1 {
    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC7613lV
    public final long getScreenDisplayMetricsWithoutInsets() {
        DisplayMetrics m8947z = AbstractC1676ZI.m8947z();
        return (Float.floatToRawIntBits(AbstractC13263th0.m34702W(m8947z.widthPixels)) << 32) | Float.floatToRawIntBits(AbstractC13263th0.m34702W(m8947z.heightPixels - ReactModalHostView.f26841l));
    }
}
