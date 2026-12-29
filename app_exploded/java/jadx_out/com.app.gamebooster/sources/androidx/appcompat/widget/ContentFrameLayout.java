package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import p000.C0331F3;
import p000.C0672K3;
import p000.C13576vc2;
import p000.InterfaceC0754LE;
import p000.InterfaceC0829MM;
import p000.Ko2;
import p000.LayoutInflaterFactory2C7823of;
import p000.MenuC12588pZ0;
import p000.Q71;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    public TypedValue f20492a;

    /* renamed from: b */
    public TypedValue f20493b;

    /* renamed from: c */
    public TypedValue f20494c;

    /* renamed from: d */
    public TypedValue f20495d;

    /* renamed from: e */
    public TypedValue f20496e;

    /* renamed from: f */
    public TypedValue f20497f;

    /* renamed from: g */
    public final Rect f20498g;

    /* renamed from: h */
    public InterfaceC0754LE f20499h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20498g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f20496e == null) {
            this.f20496e = new TypedValue();
        }
        return this.f20496e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f20497f == null) {
            this.f20497f = new TypedValue();
        }
        return this.f20497f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f20494c == null) {
            this.f20494c = new TypedValue();
        }
        return this.f20494c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f20495d == null) {
            this.f20495d = new TypedValue();
        }
        return this.f20495d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f20492a == null) {
            this.f20492a = new TypedValue();
        }
        return this.f20492a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f20493b == null) {
            this.f20493b = new TypedValue();
        }
        return this.f20493b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0754LE interfaceC0754LE = this.f20499h;
        if (interfaceC0754LE != null) {
            interfaceC0754LE.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0672K3 c0672k3;
        super.onDetachedFromWindow();
        InterfaceC0754LE interfaceC0754LE = this.f20499h;
        if (interfaceC0754LE != null) {
            LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) ((Q71) interfaceC0754LE).f12243a;
            InterfaceC0829MM interfaceC0829MM = layoutInflaterFactory2C7823of.f54171r;
            if (interfaceC0829MM != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0829MM;
                actionBarOverlayLayout.m9392k();
                ActionMenuView actionMenuView = ((C13576vc2) actionBarOverlayLayout.f20454e).f59204a.f20524a;
                if (actionMenuView != null && (c0672k3 = actionMenuView.f20481t) != null) {
                    c0672k3.m3956l();
                    C0331F3 c0331f3 = c0672k3.f7588u;
                    if (c0331f3 != null && c0331f3.m1254b()) {
                        c0331f3.f2040j.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C7823of.f54176w != null) {
                layoutInflaterFactory2C7823of.f54165l.getDecorView().removeCallbacks(layoutInflaterFactory2C7823of.f54177x);
                if (layoutInflaterFactory2C7823of.f54176w.isShowing()) {
                    try {
                        layoutInflaterFactory2C7823of.f54176w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C7823of.f54176w = null;
            }
            Ko2 ko2 = layoutInflaterFactory2C7823of.f54178y;
            if (ko2 != null) {
                ko2.m4192b();
            }
            MenuC12588pZ0 menuC12588pZ0 = layoutInflaterFactory2C7823of.m33032A(0).f53364h;
            if (menuC12588pZ0 != null) {
                menuC12588pZ0.m33300c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0754LE interfaceC0754LE) {
        this.f20499h = interfaceC0754LE;
    }
}
