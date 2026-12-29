package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: cX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2022cX extends ImageView {

    /* renamed from: g */
    public static boolean f22570g;

    /* renamed from: a */
    public final C8189ti f22571a;

    /* renamed from: b */
    public float f22572b;

    /* renamed from: c */
    public C1631Ye f22573c;

    /* renamed from: d */
    public boolean f22574d;

    /* renamed from: e */
    public boolean f22575e;

    /* renamed from: f */
    public Object f22576f;

    public AbstractC2022cX(Context context) {
        super(context);
        this.f22571a = new C8189ti();
        this.f22572b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f22574d = false;
        this.f22575e = false;
        this.f22576f = null;
        m11056a(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        f22570g = z;
    }

    /* renamed from: a */
    public final void m11056a(Context context) {
        try {
            AbstractC12602pe0.m33331F();
            if (this.f22574d) {
                AbstractC12602pe0.m33331F();
                return;
            }
            boolean z = true;
            this.f22574d = true;
            this.f22573c = new C1631Ye(null);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                AbstractC12602pe0.m33331F();
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f22570g || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.f22575e = z;
            AbstractC12602pe0.m33331F();
        } catch (Throwable th) {
            AbstractC12602pe0.m33331F();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m11057b() {
        Drawable drawable;
        if (!this.f22575e || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public float getAspectRatio() {
        return this.f22572b;
    }

    public InterfaceC1623YW getController() {
        return (InterfaceC1623YW) this.f22573c.f18706b;
    }

    public Object getExtraData() {
        return this.f22576f;
    }

    public InterfaceC1958bX getHierarchy() {
        InterfaceC1958bX interfaceC1958bX = (InterfaceC1958bX) this.f22573c.f18711g;
        interfaceC1958bX.getClass();
        return interfaceC1958bX;
    }

    public Drawable getTopLevelDrawable() {
        InterfaceC1958bX interfaceC1958bX = (InterfaceC1958bX) this.f22573c.f18711g;
        if (interfaceC1958bX == null) {
            return null;
        }
        return ((C10014Zf0) interfaceC1958bX).f19474d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11057b();
        C1631Ye c1631Ye = this.f22573c;
        ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
        c1631Ye.f18709e = true;
        c1631Ye.m8650d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11057b();
        C1631Ye c1631Ye = this.f22573c;
        ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
        c1631Ye.f18709e = false;
        c1631Ye.m8650d();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m11057b();
        C1631Ye c1631Ye = this.f22573c;
        ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
        c1631Ye.f18709e = true;
        c1631Ye.m8650d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        C8189ti c8189ti = this.f22571a;
        c8189ti.f57946a = i;
        c8189ti.f57947b = i2;
        float f = this.f22572b;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && layoutParams != null) {
            int i3 = layoutParams.height;
            if (i3 == 0 || i3 == -2) {
                c8189ti.f57947b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c8189ti.f57946a) - paddingRight) / f) + paddingBottom), c8189ti.f57947b), 1073741824);
            } else {
                int i4 = layoutParams.width;
                if (i4 == 0 || i4 == -2) {
                    c8189ti.f57946a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c8189ti.f57947b) - paddingBottom) * f) + paddingRight), c8189ti.f57946a), 1073741824);
                }
            }
        }
        super.onMeasure(c8189ti.f57946a, c8189ti.f57947b);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m11057b();
        C1631Ye c1631Ye = this.f22573c;
        ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
        c1631Ye.f18709e = false;
        c1631Ye.m8650d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1631Ye c1631Ye = this.f22573c;
        if (c1631Ye.m8652f()) {
            AbstractC8341w0 abstractC8341w0 = (AbstractC8341w0) ((InterfaceC1623YW) c1631Ye.f18706b);
            abstractC8341w0.getClass();
            Class cls = AbstractC8341w0.f59443s;
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35068n(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(abstractC8341w0)), abstractC8341w0.f59451h, motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m11057b();
    }

    public void setAspectRatio(float f) {
        if (f == this.f22572b) {
            return;
        }
        this.f22572b = f;
        requestLayout();
    }

    public void setController(InterfaceC1623YW interfaceC1623YW) {
        this.f22573c.m8655i(interfaceC1623YW);
        InterfaceC1958bX interfaceC1958bX = (InterfaceC1958bX) this.f22573c.f18711g;
        super.setImageDrawable(interfaceC1958bX == null ? null : ((C10014Zf0) interfaceC1958bX).f19474d);
    }

    public void setExtraData(Object obj) {
        this.f22576f = obj;
    }

    public void setHierarchy(InterfaceC1958bX interfaceC1958bX) {
        this.f22573c.m8656j(interfaceC1958bX);
        InterfaceC1958bX interfaceC1958bX2 = (InterfaceC1958bX) this.f22573c.f18711g;
        super.setImageDrawable(interfaceC1958bX2 == null ? null : ((C10014Zf0) interfaceC1958bX2).f19474d);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        m11056a(getContext());
        this.f22573c.m8655i(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        m11056a(getContext());
        this.f22573c.m8655i(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        m11056a(getContext());
        this.f22573c.m8655i(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        m11056a(getContext());
        this.f22573c.m8655i(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.f22575e = z;
    }

    @Override // android.view.View
    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        C1631Ye c1631Ye = this.f22573c;
        m1094j0.m31524f(c1631Ye != null ? c1631Ye.toString() : "<no holder set>", "holder");
        return m1094j0.toString();
    }
}
