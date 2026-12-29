package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Method;

/* renamed from: rP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12894rP0 implements UT1 {

    /* renamed from: A */
    public static final Method f56118A;

    /* renamed from: B */
    public static final Method f56119B;

    /* renamed from: a */
    public final Context f56120a;

    /* renamed from: b */
    public ListAdapter f56121b;

    /* renamed from: c */
    public C0297EX f56122c;

    /* renamed from: f */
    public int f56125f;

    /* renamed from: g */
    public int f56126g;

    /* renamed from: i */
    public boolean f56128i;

    /* renamed from: j */
    public boolean f56129j;

    /* renamed from: k */
    public boolean f56130k;

    /* renamed from: n */
    public C1543XH f56133n;

    /* renamed from: o */
    public View f56134o;

    /* renamed from: p */
    public AdapterView.OnItemClickListener f56135p;

    /* renamed from: q */
    public AdapterView.OnItemSelectedListener f56136q;

    /* renamed from: v */
    public final Handler f56141v;

    /* renamed from: x */
    public Rect f56143x;

    /* renamed from: y */
    public boolean f56144y;

    /* renamed from: z */
    public final C8451xf f56145z;

    /* renamed from: d */
    public final int f56123d = -2;

    /* renamed from: e */
    public int f56124e = -2;

    /* renamed from: h */
    public final int f56127h = 1002;

    /* renamed from: l */
    public int f56131l = 0;

    /* renamed from: m */
    public final int f56132m = Integer.MAX_VALUE;

    /* renamed from: r */
    public final RunnableC12404oP0 f56137r = new RunnableC12404oP0(this, 1);

    /* renamed from: s */
    public final ViewOnTouchListenerC12731qP0 f56138s = new ViewOnTouchListenerC12731qP0(this, 0);

    /* renamed from: t */
    public final C12568pP0 f56139t = new C12568pP0(this);

    /* renamed from: u */
    public final RunnableC12404oP0 f56140u = new RunnableC12404oP0(this, 0);

    /* renamed from: w */
    public final Rect f56142w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f56118A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f56119B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C12894rP0(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.f56120a = context;
        this.f56141v = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42933o, i, i2);
        this.f56125f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f56126g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f56128i = true;
        }
        obtainStyledAttributes.recycle();
        C8451xf c8451xf = new C8451xf(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42937s, i, i2);
        if (obtainStyledAttributes2.hasValue(2)) {
            c8451xf.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        c8451xf.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC12602pe0.m33386y(resourceId, context));
        obtainStyledAttributes2.recycle();
        this.f56145z = c8451xf;
        c8451xf.setInputMethodMode(1);
    }

    @Override // p000.UT1
    /* renamed from: a */
    public final boolean mo1908a() {
        return this.f56145z.isShowing();
    }

    /* renamed from: b */
    public final int m33812b() {
        return this.f56125f;
    }

    /* renamed from: c */
    public final void m33813c(int i) {
        this.f56125f = i;
    }

    @Override // p000.UT1
    public final void dismiss() {
        C8451xf c8451xf = this.f56145z;
        c8451xf.dismiss();
        c8451xf.setContentView(null);
        this.f56122c = null;
        this.f56141v.removeCallbacks(this.f56137r);
    }

    /* renamed from: f */
    public final Drawable m33814f() {
        return this.f56145z.getBackground();
    }

    /* renamed from: h */
    public final void m33815h(int i) {
        this.f56126g = i;
        this.f56128i = true;
    }

    /* renamed from: k */
    public final int m33816k() {
        if (this.f56128i) {
            return this.f56126g;
        }
        return 0;
    }

    /* renamed from: l */
    public void mo2758l(ListAdapter listAdapter) {
        C1543XH c1543xh = this.f56133n;
        if (c1543xh == null) {
            this.f56133n = new C1543XH(this, 1);
        } else {
            ListAdapter listAdapter2 = this.f56121b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1543xh);
            }
        }
        this.f56121b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f56133n);
        }
        C0297EX c0297ex = this.f56122c;
        if (c0297ex != null) {
            c0297ex.setAdapter(this.f56121b);
        }
    }

    @Override // p000.UT1
    /* renamed from: m */
    public final C0297EX mo1916m() {
        return this.f56122c;
    }

    /* renamed from: n */
    public final void m33817n(Drawable drawable) {
        this.f56145z.setBackgroundDrawable(drawable);
    }

    /* renamed from: o */
    public C0297EX mo2665o(Context context, boolean z) {
        return new C0297EX(context, z);
    }

    /* renamed from: q */
    public final void m33818q(int i) {
        Drawable background = this.f56145z.getBackground();
        if (background == null) {
            this.f56124e = i;
            return;
        }
        Rect rect = this.f56142w;
        background.getPadding(rect);
        this.f56124e = rect.left + rect.right + i;
    }

    @Override // p000.UT1
    public final void show() {
        int i;
        int paddingBottom;
        C0297EX c0297ex;
        C0297EX c0297ex2 = this.f56122c;
        Context context = this.f56120a;
        C8451xf c8451xf = this.f56145z;
        if (c0297ex2 == null) {
            C0297EX mo2665o = mo2665o(context, !this.f56144y);
            this.f56122c = mo2665o;
            mo2665o.setAdapter(this.f56121b);
            this.f56122c.setOnItemClickListener(this.f56135p);
            this.f56122c.setFocusable(true);
            this.f56122c.setFocusableInTouchMode(true);
            this.f56122c.setOnItemSelectedListener(new C11913lP0(this, 0));
            this.f56122c.setOnScrollListener(this.f56139t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f56136q;
            if (onItemSelectedListener != null) {
                this.f56122c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c8451xf.setContentView(this.f56122c);
        }
        Drawable background = c8451xf.getBackground();
        Rect rect = this.f56142w;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.f56128i) {
                this.f56126g = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int m32476a = AbstractC12076mP0.m32476a(c8451xf, this.f56134o, this.f56126g, c8451xf.getInputMethodMode() == 2);
        int i3 = this.f56123d;
        if (i3 == -1) {
            paddingBottom = m32476a + i;
        } else {
            int i4 = this.f56124e;
            int m1901a = this.f56122c.m1901a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), m32476a);
            paddingBottom = m1901a + (m1901a > 0 ? this.f56122c.getPaddingBottom() + this.f56122c.getPaddingTop() + i : 0);
        }
        boolean z = this.f56145z.getInputMethodMode() == 2;
        c8451xf.setWindowLayoutType(this.f56127h);
        if (c8451xf.isShowing()) {
            if (this.f56134o.isAttachedToWindow()) {
                int i5 = this.f56124e;
                if (i5 == -1) {
                    i5 = -1;
                } else if (i5 == -2) {
                    i5 = this.f56134o.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    if (z) {
                        c8451xf.setWidth(this.f56124e == -1 ? -1 : 0);
                        c8451xf.setHeight(0);
                    } else {
                        c8451xf.setWidth(this.f56124e == -1 ? -1 : 0);
                        c8451xf.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                c8451xf.setOutsideTouchable(true);
                int i6 = i5;
                View view = this.f56134o;
                int i7 = this.f56125f;
                int i8 = this.f56126g;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                c8451xf.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int i10 = this.f56124e;
        if (i10 == -1) {
            i10 = -1;
        } else if (i10 == -2) {
            i10 = this.f56134o.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        c8451xf.setWidth(i10);
        c8451xf.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f56118A;
            if (method != null) {
                try {
                    method.invoke(c8451xf, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            AbstractC12239nP0.m32699b(c8451xf, true);
        }
        c8451xf.setOutsideTouchable(true);
        c8451xf.setTouchInterceptor(this.f56138s);
        if (this.f56130k) {
            c8451xf.setOverlapAnchor(this.f56129j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f56119B;
            if (method2 != null) {
                try {
                    method2.invoke(c8451xf, this.f56143x);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            AbstractC12239nP0.m32698a(c8451xf, this.f56143x);
        }
        c8451xf.showAsDropDown(this.f56134o, this.f56125f, this.f56126g, this.f56131l);
        this.f56122c.setSelection(-1);
        if ((!this.f56144y || this.f56122c.isInTouchMode()) && (c0297ex = this.f56122c) != null) {
            c0297ex.setListSelectionHidden(true);
            c0297ex.requestLayout();
        }
        if (this.f56144y) {
            return;
        }
        this.f56141v.post(this.f56140u);
    }
}
