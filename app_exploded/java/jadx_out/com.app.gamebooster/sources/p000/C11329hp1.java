package p000;

import android.view.View;
import android.widget.TextView;
import androidx.media3.common.util.Util;
import androidx.recyclerview.widget.AbstractC1905q;

/* renamed from: hp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11329hp1 extends AbstractC1905q {

    /* renamed from: b */
    public final TextView f46615b;

    /* renamed from: c */
    public final View f46616c;

    public C11329hp1(View view) {
        super(view);
        if (Util.SDK_INT < 26) {
            view.setFocusable(true);
        }
        this.f46615b = (TextView) view.findViewById(2131362199);
        this.f46616c = view.findViewById(2131362160);
    }
}
