package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* renamed from: Xe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1566Xe extends CheckedTextView {

    /* renamed from: a */
    public final C1631Ye f17801a;

    /* renamed from: b */
    public final C1306Te f17802b;

    /* renamed from: c */
    public final C1370Uf f17803c;

    /* renamed from: d */
    public C8186tf f17804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0087 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004e, B:5:0x0054, B:8:0x005a, B:9:0x0080, B:11:0x0087, B:12:0x008e, B:14:0x0095, B:21:0x0069, B:23:0x006f, B:25:0x0075), top: B:2:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0095 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004e, B:5:0x0054, B:8:0x005a, B:9:0x0080, B:11:0x0087, B:12:0x008e, B:14:0x0095, B:21:0x0069, B:23:0x006f, B:25:0x0075), top: B:2:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1566Xe(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            r9 = this;
            p000.AbstractC9899Xb2.m8229a(r10)
            r6 = 2130968813(0x7f0400ed, float:1.754629E38)
            r9.<init>(r10, r11, r6)
            android.content.Context r10 = r9.getContext()
            p000.R92.m6255a(r9, r10)
            Uf r10 = new Uf
            r10.<init>(r9)
            r9.f17803c = r10
            r10.m7381f(r11, r6)
            r10.m7378b()
            Te r10 = new Te
            r10.<init>(r9)
            r9.f17802b = r10
            r10.m7047h(r11, r6)
            Ye r10 = new Ye
            r0 = 0
            r10.<init>(r9, r0)
            r9.f17801a = r10
            android.content.Context r10 = r9.getContext()
            int[] r3 = p000.AbstractC10535cw1.f42930l
            pI1 r10 = p000.C12555pI1.m33194n(r6, r0, r10, r11, r3)
            java.lang.Object r1 = r10.f54707c
            r8 = r1
            android.content.res.TypedArray r8 = (android.content.res.TypedArray) r8
            android.content.Context r2 = r9.getContext()
            java.lang.Object r1 = r10.f54707c
            r5 = r1
            android.content.res.TypedArray r5 = (android.content.res.TypedArray) r5
            r7 = 0
            r1 = r9
            r4 = r11
            p000.AbstractC13935xn2.m35856p(r1, r2, r3, r4, r5, r6, r7)
            r11 = 1
            boolean r2 = r8.hasValue(r11)     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L69
            int r11 = r8.getResourceId(r11, r0)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto L69
            android.content.Context r2 = r9.getContext()     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            android.graphics.drawable.Drawable r11 = p000.AbstractC12602pe0.m33386y(r11, r2)     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            r9.setCheckMarkDrawable(r11)     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            goto L80
        L66:
            r0 = move-exception
            r11 = r0
            goto Lad
        L69:
            boolean r11 = r8.hasValue(r0)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto L80
            int r11 = r8.getResourceId(r0, r0)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto L80
            android.content.Context r0 = r9.getContext()     // Catch: java.lang.Throwable -> L66
            android.graphics.drawable.Drawable r11 = p000.AbstractC12602pe0.m33386y(r11, r0)     // Catch: java.lang.Throwable -> L66
            r9.setCheckMarkDrawable(r11)     // Catch: java.lang.Throwable -> L66
        L80:
            r11 = 2
            boolean r0 = r8.hasValue(r11)     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L8e
            android.content.res.ColorStateList r11 = r10.m33196f(r11)     // Catch: java.lang.Throwable -> L66
            r9.setCheckMarkTintList(r11)     // Catch: java.lang.Throwable -> L66
        L8e:
            r11 = 3
            boolean r0 = r8.hasValue(r11)     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto La2
            r0 = -1
            int r11 = r8.getInt(r11, r0)     // Catch: java.lang.Throwable -> L66
            r0 = 0
            android.graphics.PorterDuff$Mode r11 = p000.AbstractC1493WW.m7954c(r11, r0)     // Catch: java.lang.Throwable -> L66
            r9.setCheckMarkTintMode(r11)     // Catch: java.lang.Throwable -> L66
        La2:
            r10.m33204p()
            tf r10 = r9.getEmojiTextViewHelper()
            r10.m34676b(r4, r6)
            return
        Lad:
            r10.m33204p()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1566Xe.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private C8186tf getEmojiTextViewHelper() {
        if (this.f17804d == null) {
            this.f17804d = new C8186tf(this);
        }
        return this.f17804d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1370Uf c1370Uf = this.f17803c;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            c1631Ye.m8648b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC13032sC2.m34171Y(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            return (ColorStateList) c1631Ye.f18706b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            return (PorterDuff.Mode) c1631Ye.f18707c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f17803c.m7379d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f17803c.m7380e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC11621je0.m31649J(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m34677c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            if (c1631Ye.f18710f) {
                c1631Ye.f18710f = false;
            } else {
                c1631Ye.f18710f = true;
                c1631Ye.m8648b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f17803c;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f17803c;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC13032sC2.m34172Z(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m34678d(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f17802b;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            c1631Ye.f18706b = colorStateList;
            c1631Ye.f18708d = true;
            c1631Ye.m8648b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1631Ye c1631Ye = this.f17801a;
        if (c1631Ye != null) {
            c1631Ye.f18707c = mode;
            c1631Ye.f18709e = true;
            c1631Ye.m8648b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1370Uf c1370Uf = this.f17803c;
        c1370Uf.m7383h(colorStateList);
        c1370Uf.m7378b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1370Uf c1370Uf = this.f17803c;
        c1370Uf.m7384i(mode);
        c1370Uf.m7378b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1370Uf c1370Uf = this.f17803c;
        if (c1370Uf != null) {
            c1370Uf.m7382g(i, context);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }
}
