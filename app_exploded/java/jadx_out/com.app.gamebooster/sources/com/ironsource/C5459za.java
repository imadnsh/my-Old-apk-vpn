package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.ironsource.InterfaceC3477Ka;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.za */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5459za extends WebView implements InterfaceC3495La {

    /* renamed from: a */
    private InterfaceC3477Ka f38383a;

    /* renamed from: b */
    private InterfaceC5135md f38384b;

    public /* synthetic */ C5459za(Context context, InterfaceC3477Ka interfaceC3477Ka, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new InterfaceC3477Ka.a(0, 1, null) : interfaceC3477Ka);
    }

    @Override // com.ironsource.InterfaceC3495La
    /* renamed from: a */
    public void mo18953a(String str) {
        AbstractC10379bz0.m10865q(str, "script");
        InterfaceC3477Ka interfaceC3477Ka = this.f38383a;
        if (interfaceC3477Ka == null) {
            AbstractC10379bz0.m10851d0("javascriptEngine");
            throw null;
        }
        if (!interfaceC3477Ka.mo18858a()) {
            InterfaceC3477Ka interfaceC3477Ka2 = this.f38383a;
            if (interfaceC3477Ka2 == null) {
                AbstractC10379bz0.m10851d0("javascriptEngine");
                throw null;
            }
            interfaceC3477Ka2.mo18856a(this);
        }
        InterfaceC3477Ka interfaceC3477Ka3 = this.f38383a;
        if (interfaceC3477Ka3 != null) {
            interfaceC3477Ka3.mo18857a(str);
        } else {
            AbstractC10379bz0.m10851d0("javascriptEngine");
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        InterfaceC5135md interfaceC5135md;
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (i == 4 && (interfaceC5135md = this.f38384b) != null && interfaceC5135md.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5459za(Context context, InterfaceC3477Ka interfaceC3477Ka) {
        this(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC3477Ka, "javascriptEngine");
        this.f38383a = interfaceC3477Ka;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5459za(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
    }

    /* renamed from: a */
    public final void m24956a(InterfaceC5135md interfaceC5135md) {
        this.f38384b = interfaceC5135md;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5459za(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(attributeSet, "attrs");
    }

    /* renamed from: a */
    public final void m24955a() {
        this.f38384b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5459za(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(attributeSet, "attrs");
    }
}
