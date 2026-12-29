package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: bp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10351bp2 {
    /* renamed from: a */
    public static final int m10729a(int i) {
        return i % 2 == 0 ? 2 : 1;
    }

    /* renamed from: b */
    public static final int m10730b(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        return m10729a(view.getId());
    }

    /* renamed from: c */
    public static boolean m10731c(float f) {
        return Float.compare(f, Float.NaN) == 0;
    }
}
