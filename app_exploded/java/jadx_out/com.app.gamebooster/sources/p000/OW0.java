package p000;

import android.R;
import android.content.res.ColorStateList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OW0 extends C8519yf {

    /* renamed from: g */
    public static final int[][] f10922g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e */
    public ColorStateList f10923e;

    /* renamed from: f */
    public boolean f10924f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f10923e == null) {
            int m4369Y = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968879, this));
            int m4369Y2 = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968899, this));
            int m4369Y3 = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968922, this));
            this.f10923e = new ColorStateList(f10922g, new int[]{LV1.m4357M(1.0f, m4369Y3, m4369Y), LV1.m4357M(0.54f, m4369Y3, m4369Y2), LV1.m4357M(0.38f, m4369Y3, m4369Y2), LV1.m4357M(0.38f, m4369Y3, m4369Y2)});
        }
        return this.f10923e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10924f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f10924f = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
