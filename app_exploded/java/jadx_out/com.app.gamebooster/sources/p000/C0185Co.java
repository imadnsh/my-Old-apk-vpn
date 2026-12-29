package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.util.ArrayList;

/* renamed from: Co */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0185Co implements InterfaceC11218h62 {

    /* renamed from: a */
    public final ImageView f2218a;

    /* renamed from: b */
    public final Wo2 f2219b;

    /* renamed from: c */
    public Animatable f2220c;

    /* renamed from: d */
    public final /* synthetic */ int f2221d;

    public C0185Co(ImageView imageView, int i) {
        this.f2221d = i;
        H02.m2941p(imageView, "Argument must not be null");
        this.f2218a = imageView;
        this.f2219b = new Wo2(imageView);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: a */
    public final InterfaceC11572jH1 mo1394a() {
        Object tag = this.f2218a.getTag(2131362237);
        if (tag == null) {
            return null;
        }
        if (tag instanceof InterfaceC11572jH1) {
            return (InterfaceC11572jH1) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: b */
    public final void mo1395b(WU1 wu1) {
        this.f2219b.f17196b.remove(wu1);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: c */
    public final void mo1396c(Object obj) {
        m1402i(obj);
        if (!(obj instanceof Animatable)) {
            this.f2220c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f2220c = animatable;
        animatable.start();
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: d */
    public final void mo1397d(Drawable drawable) {
        m1402i(null);
        this.f2220c = null;
        this.f2218a.setImageDrawable(drawable);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: e */
    public final void mo1398e(Drawable drawable) {
        Wo2 wo2 = this.f2219b;
        ViewTreeObserver viewTreeObserver = wo2.f17195a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(wo2.f17197c);
        }
        wo2.f17197c = null;
        wo2.f17196b.clear();
        Animatable animatable = this.f2220c;
        if (animatable != null) {
            animatable.stop();
        }
        m1402i(null);
        this.f2220c = null;
        this.f2218a.setImageDrawable(drawable);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: f */
    public final void mo1399f(WU1 wu1) {
        Wo2 wo2 = this.f2219b;
        ArrayList arrayList = wo2.f17196b;
        View view = wo2.f17195a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int m8017a = wo2.m8017a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int m8017a2 = wo2.m8017a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((m8017a > 0 || m8017a == Integer.MIN_VALUE) && (m8017a2 > 0 || m8017a2 == Integer.MIN_VALUE)) {
            wu1.m7951l(m8017a, m8017a2);
            return;
        }
        if (!arrayList.contains(wu1)) {
            arrayList.add(wu1);
        }
        if (wo2.f17197c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC1084QF viewTreeObserverOnPreDrawListenerC1084QF = new ViewTreeObserverOnPreDrawListenerC1084QF(wo2);
            wo2.f17197c = viewTreeObserverOnPreDrawListenerC1084QF;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1084QF);
        }
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: g */
    public final void mo1400g(InterfaceC11572jH1 interfaceC11572jH1) {
        this.f2218a.setTag(2131362237, interfaceC11572jH1);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: h */
    public final void mo1401h(Drawable drawable) {
        m1402i(null);
        this.f2220c = null;
        this.f2218a.setImageDrawable(drawable);
    }

    /* renamed from: i */
    public final void m1402i(Object obj) {
        switch (this.f2221d) {
            case 0:
                this.f2218a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f2218a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // p000.VN0
    public final void onDestroy() {
    }

    @Override // p000.VN0
    public final void onStart() {
        Animatable animatable = this.f2220c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p000.VN0
    public final void onStop() {
        Animatable animatable = this.f2220c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f2218a;
    }
}
