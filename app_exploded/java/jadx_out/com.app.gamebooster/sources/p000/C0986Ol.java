package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* renamed from: Ol */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0986Ol extends Drawable implements C72 {

    /* renamed from: a */
    public final WeakReference f11103a;

    /* renamed from: b */
    public final RW0 f11104b;

    /* renamed from: c */
    public final D72 f11105c;

    /* renamed from: d */
    public final Rect f11106d;

    /* renamed from: e */
    public final C1122Ql f11107e;

    /* renamed from: f */
    public float f11108f;

    /* renamed from: g */
    public float f11109g;

    /* renamed from: h */
    public final int f11110h;

    /* renamed from: i */
    public float f11111i;

    /* renamed from: j */
    public float f11112j;

    /* renamed from: k */
    public float f11113k;

    /* renamed from: l */
    public WeakReference f11114l;

    /* renamed from: m */
    public WeakReference f11115m;

    public C0986Ol(Context context, C1051Pl c1051Pl) {
        S62 s62;
        WeakReference weakReference = new WeakReference(context);
        this.f11103a = weakReference;
        AbstractC6490eM.m29080p(context, "Theme.MaterialComponents", AbstractC6490eM.f44030f);
        this.f11106d = new Rect();
        D72 d72 = new D72(this);
        this.f11105c = d72;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = d72.f2447a;
        textPaint.setTextAlign(align);
        C1122Ql c1122Ql = new C1122Ql(context, c1051Pl);
        this.f11107e = c1122Ql;
        boolean m5369f = m5369f();
        C1051Pl c1051Pl2 = c1122Ql.f12647b;
        RW0 rw0 = new RW0(DS1.m1514e(context, m5369f ? c1051Pl2.f11840g.intValue() : c1051Pl2.f11838e.intValue(), m5369f() ? c1051Pl2.f11841h.intValue() : c1051Pl2.f11839f.intValue()).m1190a());
        this.f11104b = rw0;
        m5372i();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && d72.f2453g != (s62 = new S62(context2, c1051Pl2.f11837d.intValue()))) {
            d72.m1467b(s62, context2);
            m5373j();
            m5375l();
            invalidateSelf();
        }
        int i = c1051Pl2.f11845l;
        if (i != -2) {
            this.f11110h = ((int) Math.pow(10.0d, i - 1.0d)) - 1;
        } else {
            this.f11110h = c1051Pl2.f11846m;
        }
        d72.f2451e = true;
        m5375l();
        invalidateSelf();
        m5371h();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(c1051Pl2.f11835b.intValue());
        if (rw0.f13172b.f11615c != valueOf) {
            rw0.m6417q(valueOf);
            invalidateSelf();
        }
        m5373j();
        WeakReference weakReference2 = this.f11114l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f11114l.get();
            WeakReference weakReference3 = this.f11115m;
            m5374k(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        m5375l();
        setVisible(c1051Pl2.f11853t.booleanValue(), false);
    }

    @Override // p000.C72
    /* renamed from: a */
    public final void mo1005a() {
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.ViewParent] */
    /* renamed from: b */
    public final void m5365b(View view, View view2) {
        float f;
        float f2;
        View view3;
        boolean z;
        FrameLayout m5367d = m5367d();
        if (m5367d == null) {
            float y = view.getY();
            f2 = view.getX();
            view3 = view.getParent();
            f = y;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            view3 = m5367d;
        }
        while (true) {
            z = view3 instanceof View;
            if (!z || view3 == view2) {
                break;
            }
            ViewParent parent = view3.getParent();
            if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
                break;
            }
            View view4 = view3;
            f += view4.getY();
            f2 += view4.getX();
            view3 = view3.getParent();
        }
        if (z) {
            float f3 = (this.f11109g - this.f11113k) + f;
            float f4 = (this.f11108f - this.f11112j) + f2;
            View view5 = view3;
            float height = ((this.f11109g + this.f11113k) - view5.getHeight()) + f;
            float width = ((this.f11108f + this.f11112j) - view5.getWidth()) + f2;
            if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f11109g = Math.abs(f3) + this.f11109g;
            }
            if (f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f11108f = Math.abs(f4) + this.f11108f;
            }
            if (height > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f11109g -= Math.abs(height);
            }
            if (width > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f11108f -= Math.abs(width);
            }
        }
    }

    /* renamed from: c */
    public final String m5366c() {
        C1122Ql c1122Ql = this.f11107e;
        boolean m6092a = c1122Ql.m6092a();
        C1051Pl c1051Pl = c1122Ql.f12647b;
        WeakReference weakReference = this.f11103a;
        if (!m6092a) {
            if (!m5370g()) {
                return null;
            }
            if (this.f11110h == -2 || m5368e() <= this.f11110h) {
                return NumberFormat.getInstance(c1051Pl.f11847n).format(m5368e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(c1051Pl.f11847n, context.getString(2131952061), Integer.valueOf(this.f11110h), "+");
        }
        C1051Pl c1051Pl2 = c1122Ql.f12647b;
        String str = c1051Pl2.f11843j;
        int i = c1051Pl2.f11845l;
        if (i == -2 || str == null || str.length() <= i) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(2131951933), str.substring(0, i - 1), "…");
    }

    /* renamed from: d */
    public final FrameLayout m5367d() {
        WeakReference weakReference = this.f11115m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String m5366c;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f11104b.draw(canvas);
        if (!m5369f() || (m5366c = m5366c()) == null) {
            return;
        }
        Rect rect = new Rect();
        D72 d72 = this.f11105c;
        d72.f2447a.getTextBounds(m5366c, 0, m5366c.length(), rect);
        float exactCenterY = this.f11109g - rect.exactCenterY();
        canvas.drawText(m5366c, this.f11108f, rect.bottom <= 0 ? (int) exactCenterY : Math.round(exactCenterY), d72.f2447a);
    }

    /* renamed from: e */
    public final int m5368e() {
        int i = this.f11107e.f12647b.f11844k;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    /* renamed from: f */
    public final boolean m5369f() {
        return this.f11107e.m6092a() || m5370g();
    }

    /* renamed from: g */
    public final boolean m5370g() {
        C1122Ql c1122Ql = this.f11107e;
        return (c1122Ql.m6092a() || c1122Ql.f12647b.f11844k == -1) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11107e.f12647b.f11842i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f11106d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f11106d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public final void m5371h() {
        this.f11105c.f2451e = true;
        m5372i();
        m5375l();
        invalidateSelf();
    }

    /* renamed from: i */
    public final void m5372i() {
        Context context = (Context) this.f11103a.get();
        if (context == null) {
            return;
        }
        boolean m5369f = m5369f();
        C1122Ql c1122Ql = this.f11107e;
        this.f11104b.setShapeAppearanceModel(DS1.m1514e(context, m5369f ? c1122Ql.f12647b.f11840g.intValue() : c1122Ql.f12647b.f11838e.intValue(), m5369f() ? c1122Ql.f12647b.f11841h.intValue() : c1122Ql.f12647b.f11839f.intValue()).m1190a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public final void m5373j() {
        this.f11105c.f2447a.setColor(this.f11107e.f12647b.f11836c.intValue());
        invalidateSelf();
    }

    /* renamed from: k */
    public final void m5374k(View view, FrameLayout frameLayout) {
        this.f11114l = new WeakReference(view);
        this.f11115m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        m5375l();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0156  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5375l() {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0986Ol.m5375l():void");
    }

    @Override // android.graphics.drawable.Drawable, p000.C72
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        C1122Ql c1122Ql = this.f11107e;
        c1122Ql.f12646a.f11842i = i;
        c1122Ql.f12647b.f11842i = i;
        this.f11105c.f2447a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
