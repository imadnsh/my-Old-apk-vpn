package p000;

import android.view.View;
import com.applovin.impl.adview.C2513b;
import com.qmdeve.blurview.widget.BlurFloatingButtonView;

/* renamed from: cp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ViewOnLongClickListenerC6390cp implements View.OnLongClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f42820a;

    /* renamed from: b */
    public final /* synthetic */ View f42821b;

    public /* synthetic */ ViewOnLongClickListenerC6390cp(View view, int i) {
        this.f42820a = i;
        this.f42821b = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean lambda$init$0;
        boolean m11728a;
        switch (this.f42820a) {
            case 0:
                lambda$init$0 = ((BlurFloatingButtonView) this.f42821b).lambda$init$0(view);
                return lambda$init$0;
            default:
                m11728a = ((C2513b) this.f42821b).m11728a(view);
                return m11728a;
        }
    }
}
