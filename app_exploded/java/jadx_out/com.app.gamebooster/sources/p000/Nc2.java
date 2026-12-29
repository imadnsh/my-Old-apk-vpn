package p000;

import android.os.Build;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Nc2 {

    /* renamed from: a */
    public static final AtomicBoolean f10302a = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m5014a() {
        if (Build.VERSION.SDK_INT < 29 || !f10302a.get()) {
            return;
        }
        Oc2.f10996a.m5287b("GlanceAppWidget::update", 0);
    }
}
