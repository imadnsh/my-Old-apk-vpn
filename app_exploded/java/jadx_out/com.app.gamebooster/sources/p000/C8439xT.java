package p000;

import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;

/* renamed from: xT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8439xT extends AbstractC10150ad0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC10150ad0 f60396a;

    /* renamed from: b */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1816i f60397b;

    public C8439xT(DialogInterfaceOnCancelListenerC1816i dialogInterfaceOnCancelListenerC1816i, AbstractC10150ad0 abstractC10150ad0) {
        this.f60397b = dialogInterfaceOnCancelListenerC1816i;
        this.f60396a = abstractC10150ad0;
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: b */
    public final View mo9302b(int i) {
        AbstractC10150ad0 abstractC10150ad0 = this.f60396a;
        return abstractC10150ad0.mo9303c() ? abstractC10150ad0.mo9302b(i) : this.f60397b.onFindViewById(i);
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: c */
    public final boolean mo9303c() {
        return this.f60396a.mo9303c() || this.f60397b.onHasView();
    }
}
