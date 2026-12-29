package p000;

import android.text.Layout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class K62 {

    /* renamed from: a */
    public static final Layout.Alignment f7661a;

    /* renamed from: b */
    public static final Layout.Alignment f7662b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (AbstractC10379bz0.m10859k(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (AbstractC10379bz0.m10859k(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f7661a = alignment;
        f7662b = alignment2;
    }
}
