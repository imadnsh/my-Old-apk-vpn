package p000;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Zy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10053Zy1 extends ClickableSpan implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final int f19728a;

    /* renamed from: b */
    public boolean f19729b;

    /* renamed from: c */
    public int f19730c;

    public C10053Zy1(int i) {
        this.f19728a = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        Context context = view.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int i = this.f19728a;
        EventDispatcher m4412z = LV1.m4412z(reactContext, i);
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(LV1.m4349E(reactContext), i, 26));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "ds");
        if (this.f19729b) {
            textPaint.bgColor = this.f19730c;
        }
    }
}
