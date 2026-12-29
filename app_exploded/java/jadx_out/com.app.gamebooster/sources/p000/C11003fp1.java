package p000;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.util.Util;
import androidx.recyclerview.widget.AbstractC1905q;

/* renamed from: fp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11003fp1 extends AbstractC1905q {

    /* renamed from: b */
    public final TextView f45216b;

    /* renamed from: c */
    public final TextView f45217c;

    /* renamed from: d */
    public final ImageView f45218d;

    /* renamed from: e */
    public final /* synthetic */ C12307np1 f45219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11003fp1(C12307np1 c12307np1, View view) {
        super(view);
        this.f45219e = c12307np1;
        if (Util.SDK_INT < 26) {
            view.setFocusable(true);
        }
        this.f45216b = (TextView) view.findViewById(2131362174);
        this.f45217c = (TextView) view.findViewById(2131362196);
        this.f45218d = (ImageView) view.findViewById(2131362172);
        view.setOnClickListener(new ViewOnClickListenerC7924pv(this, 14));
    }
}
