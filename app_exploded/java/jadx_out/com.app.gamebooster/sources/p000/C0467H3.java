package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: H3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0467H3 extends C8318vf implements InterfaceC0742L3 {

    /* renamed from: d */
    public final /* synthetic */ C0672K3 f5442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467H3(C0672K3 c0672k3, Context context) {
        super(context, null, 2130968609);
        this.f5442d = c0672k3;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC13739wc2.m35482a(this, getContentDescription());
        setOnTouchListener(new C0203D3(this, this));
    }

    @Override // p000.InterfaceC0742L3
    /* renamed from: a */
    public final boolean mo2958a() {
        return false;
    }

    @Override // p000.InterfaceC0742L3
    /* renamed from: c */
    public final boolean mo2959c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f5442d.m3958n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
