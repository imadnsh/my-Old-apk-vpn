package p000;

import android.content.Context;
import android.view.View;

/* renamed from: wI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8359wI extends HO1 {

    /* renamed from: k0 */
    public CO1 f59623k0;

    /* renamed from: l0 */
    public View.OnClickListener f59624l0;

    /* renamed from: m0 */
    public final C7923pu f59625m0;

    public C8359wI(Context context, C10116aN1 c10116aN1) {
        super(context);
        C8293vI c8293vI = new C8293vI(this, 0);
        C7923pu c7923pu = new C7923pu();
        c7923pu.f55172c = c10116aN1;
        c7923pu.f55173d = c8293vI;
        c7923pu.f55171b = true;
        this.f59625m0 = c7923pu;
        super.setOnSearchClickListener(new ViewOnClickListenerC7924pv(this, 2));
        super.setOnCloseListener(new C7647m(this, 13));
        setMaxWidth(Integer.MAX_VALUE);
    }

    public final boolean getOverrideBackAction() {
        return this.f59625m0.f55171b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5713P) {
            return;
        }
        this.f59625m0.m33441c();
    }

    @Override // p000.HO1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7923pu c7923pu = this.f59625m0;
        if (c7923pu.f55170a) {
            ((C8293vI) c7923pu.f55173d).remove();
            c7923pu.f55170a = false;
        }
    }

    @Override // p000.HO1
    public void setOnCloseListener(CO1 co1) {
        this.f59623k0 = co1;
    }

    @Override // p000.HO1
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f59624l0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z) {
        this.f59625m0.f55171b = z;
    }

    public final void setText(String str) {
        AbstractC10379bz0.m10865q(str, "text");
        m3090r(str);
    }
}
