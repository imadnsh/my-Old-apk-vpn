package p000;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D42 {

    /* renamed from: a */
    public final C42 f2416a;

    /* renamed from: b */
    public final ArrayList f2417b = new ArrayList();

    /* renamed from: c */
    public C9670Sw0 f2418c;

    /* renamed from: d */
    public C9670Sw0 f2419d;

    /* renamed from: e */
    public int f2420e;

    public D42(ViewGroup viewGroup) {
        C9670Sw0 c9670Sw0 = C9670Sw0.f14251e;
        this.f2418c = c9670Sw0;
        this.f2419d = c9670Sw0;
        Drawable background = viewGroup.getBackground();
        this.f2420e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        C42 c42 = new C42(this, viewGroup.getContext(), viewGroup);
        this.f2416a = c42;
        c42.setWillNotDraw(true);
        C0367Fb c0367Fb = new C0367Fb(this, 6);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(c42, c0367Fb);
        AbstractC13935xn2.m35859s(c42, new ZM1(this));
        viewGroup.addView(c42, 0);
    }
}
