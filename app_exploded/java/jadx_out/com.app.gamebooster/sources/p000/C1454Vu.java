package p000;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.media3.common.text.Cue;

/* renamed from: Vu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1454Vu {

    /* renamed from: c */
    public static final C8579za f16563c = new C8579za(2);

    /* renamed from: a */
    public final Cue f16564a;

    /* renamed from: b */
    public final int f16565b;

    public C1454Vu(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
        Cue.Builder size = new Cue.Builder().setText(spannableStringBuilder).setTextAlignment(alignment).setLine(f, 0).setLineAnchor(i).setPosition(f2).setPositionAnchor(i2).setSize(-3.4028235E38f);
        if (z) {
            size.setWindowColor(i3);
        }
        this.f16564a = size.build();
        this.f16565b = i4;
    }
}
