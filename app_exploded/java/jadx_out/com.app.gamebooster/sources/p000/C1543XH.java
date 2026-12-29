package p000;

import android.database.DataSetObserver;

/* renamed from: XH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1543XH extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ int f17542a;

    /* renamed from: b */
    public final /* synthetic */ Object f17543b;

    public /* synthetic */ C1543XH(Object obj, int i) {
        this.f17542a = i;
        this.f17543b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f17542a) {
            case 0:
                ViewOnClickListenerC10883f32 viewOnClickListenerC10883f32 = (ViewOnClickListenerC10883f32) this.f17543b;
                viewOnClickListenerC10883f32.f18442a = true;
                viewOnClickListenerC10883f32.notifyDataSetChanged();
                break;
            default:
                C12894rP0 c12894rP0 = (C12894rP0) this.f17543b;
                if (c12894rP0.f56145z.isShowing()) {
                    c12894rP0.show();
                    break;
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f17542a) {
            case 0:
                ViewOnClickListenerC10883f32 viewOnClickListenerC10883f32 = (ViewOnClickListenerC10883f32) this.f17543b;
                viewOnClickListenerC10883f32.f18442a = false;
                viewOnClickListenerC10883f32.notifyDataSetInvalidated();
                break;
            default:
                ((C12894rP0) this.f17543b).dismiss();
                break;
        }
    }
}
