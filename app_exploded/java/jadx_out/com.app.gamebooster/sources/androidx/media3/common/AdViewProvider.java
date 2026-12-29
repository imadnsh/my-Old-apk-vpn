package androidx.media3.common;

import android.view.ViewGroup;
import java.util.List;
import p000.AbstractC12315ns0;
import p000.C11081gG1;
import p000.C11663js0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        return C11081gG1.f45491e;
    }

    ViewGroup getAdViewGroup();
}
