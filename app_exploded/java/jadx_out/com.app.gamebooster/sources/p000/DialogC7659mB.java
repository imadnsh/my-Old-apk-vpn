package p000;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: mB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class DialogC7659mB extends Dialog implements XN0, InterfaceC9795Vd1, HL1 {

    /* renamed from: a */
    public ZN0 f52186a;

    /* renamed from: b */
    public final FL1 f52187b;

    /* renamed from: c */
    public final C9741Ud1 f52188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC7659mB(Context context, int i) {
        super(context, i);
        AbstractC10379bz0.m10865q(context, "context");
        this.f52187b = new FL1(new GL1(this, new C6552fG(this, 29)));
        this.f52188c = new C9741Ud1(new RunnableC7512k5(this, 17));
    }

    /* renamed from: a */
    public static void m32399a(DialogC7659mB dialogC7659mB) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        m32400b();
        super.addContentView(view, layoutParams);
    }

    /* renamed from: b */
    public final void m32400b() {
        Window window = getWindow();
        AbstractC10379bz0.m10862n(window);
        View decorView = window.getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window!!.decorView");
        Yo2.m8700g(decorView, this);
        Window window2 = getWindow();
        AbstractC10379bz0.m10862n(window2);
        View decorView2 = window2.getDecorView();
        AbstractC10379bz0.m10864p(decorView2, "window!!.decorView");
        decorView2.setTag(2131362653, this);
        Window window3 = getWindow();
        AbstractC10379bz0.m10862n(window3);
        View decorView3 = window3.getDecorView();
        AbstractC10379bz0.m10864p(decorView3, "window!!.decorView");
        Zo2.m9068c(decorView3, this);
    }

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        ZN0 zn0 = this.f52186a;
        if (zn0 != null) {
            return zn0;
        }
        ZN0 zn02 = new ZN0(this, true);
        this.f52186a = zn02;
        return zn02;
    }

    @Override // p000.InterfaceC9795Vd1
    public final C9741Ud1 getOnBackPressedDispatcher() {
        return this.f52188c;
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        return this.f52187b.f4171b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f52188c.m7372d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            AbstractC10379bz0.m10864p(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            C9741Ud1 c9741Ud1 = this.f52188c;
            c9741Ud1.getClass();
            c9741Ud1.f15604e = onBackInvokedDispatcher;
            c9741Ud1.m7373e(c9741Ud1.f15606g);
        }
        this.f52187b.m2255a(bundle);
        ZN0 zn0 = this.f52186a;
        if (zn0 == null) {
            zn0 = new ZN0(this, true);
            this.f52186a = zn0;
        }
        zn0.m8953e(EN0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        AbstractC10379bz0.m10864p(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f52187b.m2256b(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        ZN0 zn0 = this.f52186a;
        if (zn0 == null) {
            zn0 = new ZN0(this, true);
            this.f52186a = zn0;
        }
        zn0.m8953e(EN0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        ZN0 zn0 = this.f52186a;
        if (zn0 == null) {
            zn0 = new ZN0(this, true);
            this.f52186a = zn0;
        }
        zn0.m8953e(EN0.ON_DESTROY);
        this.f52186a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m32400b();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        m32400b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        m32400b();
        super.setContentView(view, layoutParams);
    }
}
