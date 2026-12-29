package p000;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1905q;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AE1 extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC1905q f122a;

    /* renamed from: b */
    public final Rect f123b;

    /* renamed from: c */
    public boolean f124c;

    /* renamed from: d */
    public boolean f125d;

    public AE1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123b = new Rect();
        this.f124c = true;
        this.f125d = false;
    }

    public AE1(int i, int i2) {
        super(i, i2);
        this.f123b = new Rect();
        this.f124c = true;
        this.f125d = false;
    }

    public AE1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f123b = new Rect();
        this.f124c = true;
        this.f125d = false;
    }

    public AE1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f123b = new Rect();
        this.f124c = true;
        this.f125d = false;
    }

    public AE1(AE1 ae1) {
        super((ViewGroup.LayoutParams) ae1);
        this.f123b = new Rect();
        this.f124c = true;
        this.f125d = false;
    }
}
