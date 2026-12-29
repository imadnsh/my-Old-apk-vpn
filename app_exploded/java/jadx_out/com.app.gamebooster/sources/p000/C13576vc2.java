package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* renamed from: vc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13576vc2 implements InterfaceC0893NM {

    /* renamed from: a */
    public final Toolbar f59204a;

    /* renamed from: b */
    public int f59205b;

    /* renamed from: c */
    public final View f59206c;

    /* renamed from: d */
    public Drawable f59207d;

    /* renamed from: e */
    public Drawable f59208e;

    /* renamed from: f */
    public Drawable f59209f;

    /* renamed from: g */
    public boolean f59210g;

    /* renamed from: h */
    public CharSequence f59211h;

    /* renamed from: i */
    public final CharSequence f59212i;

    /* renamed from: j */
    public final CharSequence f59213j;

    /* renamed from: k */
    public Window.Callback f59214k;

    /* renamed from: l */
    public boolean f59215l;

    /* renamed from: m */
    public C0672K3 f59216m;

    /* renamed from: n */
    public final int f59217n;

    /* renamed from: o */
    public final Drawable f59218o;

    public C13576vc2(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.f59217n = 0;
        this.f59204a = toolbar;
        this.f59211h = toolbar.getTitle();
        this.f59212i = toolbar.getSubtitle();
        this.f59210g = this.f59211h != null;
        this.f59209f = toolbar.getNavigationIcon();
        C12555pI1 m33194n = C12555pI1.m33194n(2130968583, 0, toolbar.getContext(), null, AbstractC10535cw1.f42919a);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        int i = 15;
        this.f59218o = m33194n.m33197h(15);
        if (z) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f59210g = true;
                Toolbar toolbar2 = this.f59204a;
                this.f59211h = text;
                if ((this.f59205b & 8) != 0) {
                    toolbar2.setTitle(text);
                    if (this.f59210g) {
                        AbstractC13935xn2.m35858r(toolbar2.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f59212i = text2;
                if ((this.f59205b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable m33197h = m33194n.m33197h(20);
            if (m33197h != null) {
                this.f59208e = m33197h;
                m35175c();
            }
            Drawable m33197h2 = m33194n.m33197h(17);
            if (m33197h2 != null) {
                this.f59207d = m33197h2;
                m35175c();
            }
            if (this.f59209f == null && (drawable = this.f59218o) != null) {
                this.f59209f = drawable;
                Toolbar toolbar3 = this.f59204a;
                if ((this.f59205b & 4) != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            m35173a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f59206c;
                if (view != null && (this.f59205b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f59206c = inflate;
                if (inflate != null && (this.f59205b & 16) != 0) {
                    toolbar.addView(inflate);
                }
                m35173a(this.f59205b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.m9406d();
                toolbar.f20543t.m32675a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f20535l = resourceId2;
                C1634Yf c1634Yf = toolbar.f20525b;
                if (c1634Yf != null) {
                    c1634Yf.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f20536m = resourceId3;
                C1634Yf c1634Yf2 = toolbar.f20526c;
                if (c1634Yf2 != null) {
                    c1634Yf2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f59218o = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f59205b = i;
        }
        m33194n.m33204p();
        if (2131951647 != this.f59217n) {
            this.f59217n = 2131951647;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i2 = this.f59217n;
                this.f59213j = i2 != 0 ? toolbar.getContext().getString(i2) : null;
                m35174b();
            }
        }
        this.f59213j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new DW0(this));
    }

    /* renamed from: a */
    public final void m35173a(int i) {
        View view;
        int i2 = this.f59205b ^ i;
        this.f59205b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m35174b();
                }
                int i3 = this.f59205b & 4;
                Toolbar toolbar = this.f59204a;
                if (i3 != 0) {
                    Drawable drawable = this.f59209f;
                    if (drawable == null) {
                        drawable = this.f59218o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                m35175c();
            }
            int i4 = i2 & 8;
            Toolbar toolbar2 = this.f59204a;
            if (i4 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.f59211h);
                    toolbar2.setSubtitle(this.f59212i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f59206c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    /* renamed from: b */
    public final void m35174b() {
        if ((this.f59205b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f59213j);
            Toolbar toolbar = this.f59204a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f59217n);
            } else {
                toolbar.setNavigationContentDescription(this.f59213j);
            }
        }
    }

    /* renamed from: c */
    public final void m35175c() {
        Drawable drawable;
        int i = this.f59205b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f59208e;
            if (drawable == null) {
                drawable = this.f59207d;
            }
        } else {
            drawable = this.f59207d;
        }
        this.f59204a.setLogo(drawable);
    }
}
