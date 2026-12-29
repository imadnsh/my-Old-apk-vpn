package p000;

import android.view.View;

/* renamed from: lA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnAttachStateChangeListenerC11881lA1 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f51394a = 1;

    /* renamed from: b */
    public final /* synthetic */ View f51395b;

    /* renamed from: c */
    public final /* synthetic */ Object f51396c;

    public ViewOnAttachStateChangeListenerC11881lA1(View view, VD1 vd1) {
        this.f51395b = view;
        this.f51396c = vd1;
    }

    /* renamed from: a */
    private final void m32154a(View view) {
    }

    /* renamed from: b */
    private final void m32155b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f51394a) {
            case 0:
                this.f51395b.removeOnAttachStateChangeListener(this);
                ((C12207nA1) this.f51396c).f52979i.mo611j(true);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f51394a) {
            case 0:
                break;
            default:
                this.f51395b.removeOnAttachStateChangeListener(this);
                ((VD1) this.f51396c).m7616x();
                break;
        }
    }

    public ViewOnAttachStateChangeListenerC11881lA1(C12207nA1 c12207nA1, View view) {
        this.f51396c = c12207nA1;
        this.f51395b = view;
    }
}
