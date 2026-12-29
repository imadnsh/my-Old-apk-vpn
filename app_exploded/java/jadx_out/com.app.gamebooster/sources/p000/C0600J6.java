package p000;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: J6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0600J6 implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ C0876N6 f6840a;

    /* renamed from: b */
    public final /* synthetic */ C0675K6 f6841b;

    public C0600J6(C0675K6 c0675k6, C0876N6 c0876n6) {
        this.f6841b = c0675k6;
        this.f6840a = c0876n6;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0675K6 c0675k6 = this.f6841b;
        DialogInterface.OnClickListener onClickListener = c0675k6.f7652p;
        C0876N6 c0876n6 = this.f6840a;
        onClickListener.onClick(c0876n6.f9877b, i);
        if (c0675k6.f7654r) {
            return;
        }
        c0876n6.f9877b.dismiss();
    }
}
