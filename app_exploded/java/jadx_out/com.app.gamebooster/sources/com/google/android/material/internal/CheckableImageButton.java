package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import p000.AbstractC13935xn2;
import p000.C7706mw;
import p000.C8251uf;
import p000.InterfaceC7643lw;
import p000.LB1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class CheckableImageButton extends C8251uf implements Checkable {

    /* renamed from: h */
    public static final int[] f27123h = {R.attr.state_checked};

    /* renamed from: d */
    public boolean f27124d;

    /* renamed from: e */
    public boolean f27125e;

    /* renamed from: f */
    public boolean f27126f;

    /* renamed from: g */
    public InterfaceC7643lw f27127g;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969279);
        this.f27125e = true;
        this.f27126f = true;
        AbstractC13935xn2.m35857q(this, new LB1(this, 2));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f27124d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.f27124d ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), f27123h) : super.onCreateDrawableState(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        this.f27127g = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C7706mw)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C7706mw c7706mw = (C7706mw) parcelable;
        super.onRestoreInstanceState(c7706mw.f58132a);
        setChecked(c7706mw.f52825c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C7706mw c7706mw = new C7706mw(super.onSaveInstanceState());
        c7706mw.f52825c = this.f27124d;
        return c7706mw;
    }

    public void setCheckable(boolean z) {
        if (this.f27125e != z) {
            this.f27125e = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f27125e || this.f27124d == z) {
            return;
        }
        this.f27124d = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        InterfaceC7643lw interfaceC7643lw;
        boolean isFocusable = isFocusable();
        super.setFocusable(z);
        if (isFocusable == z || (interfaceC7643lw = this.f27127g) == null) {
            return;
        }
        interfaceC7643lw.mo4877e();
    }

    public void setOnFocusableChangedListener(InterfaceC7643lw interfaceC7643lw) {
        this.f27127g = interfaceC7643lw;
    }

    public void setPressable(boolean z) {
        this.f27126f = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f27126f) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f27124d);
    }
}
