package p000;

import android.view.View;
import android.widget.EditText;
import com.ironsource.C3690W8;

/* renamed from: nv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7771nv implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f53623a;

    /* renamed from: b */
    public final /* synthetic */ Object f53624b;

    /* renamed from: c */
    public final /* synthetic */ Object f53625c;

    public /* synthetic */ ViewOnClickListenerC7771nv(int i, Object obj, Object obj2) {
        this.f53623a = i;
        this.f53624b = obj;
        this.f53625c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f53623a) {
            case 0:
                ((EditText) this.f53624b).setText((String) this.f53625c);
                break;
            case 1:
                ((EditText) this.f53624b).setText((String) this.f53625c);
                break;
            default:
                C3690W8.m20042a((C3690W8) this.f53624b, (C3690W8.b) this.f53625c, view);
                break;
        }
    }
}
