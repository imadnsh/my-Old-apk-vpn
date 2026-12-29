package p000;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* renamed from: a71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10078a71 extends FrameLayout implements InterfaceC11057g71 {

    /* renamed from: a */
    public boolean f19823a;

    /* renamed from: b */
    public boolean f19824b;

    /* renamed from: c */
    public boolean f19825c;

    /* renamed from: a */
    public final void m9216a() {
        setVisibility((!this.f19825c || (!this.f19823a && this.f19824b)) ? 8 : 0);
    }

    @Override // p000.KZ0
    /* renamed from: b */
    public final void mo4152b(C13566vZ0 c13566vZ0) {
        m9216a();
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setDividersEnabled(boolean z) {
        this.f19825c = z;
        m9216a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override // p000.InterfaceC11057g71
    public void setExpanded(boolean z) {
        this.f19823a = z;
        m9216a();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // p000.InterfaceC11057g71
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f19824b = z;
        m9216a();
    }

    public void setTitle(CharSequence charSequence) {
    }
}
