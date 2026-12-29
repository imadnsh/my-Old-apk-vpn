package p000;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ironsource.C5191n3;

/* renamed from: vX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC13563vX1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59099a;

    /* renamed from: b */
    public final /* synthetic */ View f59100b;

    public /* synthetic */ RunnableC13563vX1(View view, int i) {
        this.f59099a = i;
        this.f59100b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59099a) {
            case 0:
                View view = this.f59100b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 1:
                View view2 = this.f59100b;
                ((InputMethodManager) view2.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view2, 1);
                break;
            default:
                C5191n3.a.m23093a(this.f59100b);
                break;
        }
    }
}
