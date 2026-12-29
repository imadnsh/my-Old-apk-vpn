package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* renamed from: k71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11709k71 extends FrameLayout implements InterfaceC11057g71 {

    /* renamed from: a */
    public final TextView f50612a;

    /* renamed from: b */
    public boolean f50613b;

    /* renamed from: c */
    public boolean f50614c;

    /* renamed from: d */
    public C13566vZ0 f50615d;

    /* renamed from: e */
    public ColorStateList f50616e;

    public C11709k71(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(2131559067, (ViewGroup) this, true);
        this.f50612a = (TextView) findViewById(2131362385);
    }

    /* renamed from: a */
    public final void m31849a() {
        C13566vZ0 c13566vZ0 = this.f50615d;
        if (c13566vZ0 != null) {
            setVisibility((!c13566vZ0.isVisible() || (!this.f50613b && this.f50614c)) ? 8 : 0);
        }
    }

    @Override // p000.KZ0
    /* renamed from: b */
    public final void mo4152b(C13566vZ0 c13566vZ0) {
        this.f50615d = c13566vZ0;
        c13566vZ0.setCheckable(false);
        this.f50612a.setText(c13566vZ0.f59119e);
        m31849a();
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return this.f50615d;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override // p000.InterfaceC11057g71
    public void setExpanded(boolean z) {
        this.f50613b = z;
        m31849a();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // p000.InterfaceC11057g71
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f50614c = z;
        m31849a();
    }

    public void setTextAppearance(int i) {
        TextView textView = this.f50612a;
        textView.setTextAppearance(i);
        ColorStateList colorStateList = this.f50616e;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f50616e = colorStateList;
        if (colorStateList != null) {
            this.f50612a.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
    }
}
