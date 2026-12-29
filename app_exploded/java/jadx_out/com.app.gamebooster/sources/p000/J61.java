package p000;

import android.view.MotionEvent;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface J61 {
    /* renamed from: a */
    boolean mo2032a();

    /* renamed from: b */
    boolean mo2033b(MotionEvent motionEvent);

    /* renamed from: c */
    boolean mo2034c();

    /* renamed from: d */
    boolean mo2035d();

    /* renamed from: e */
    default boolean mo3741e(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        return view.isPressed();
    }

    /* renamed from: f */
    Boolean mo2036f(AbstractC11627jg0 abstractC11627jg0);

    /* renamed from: g */
    Boolean mo2037g(View view, MotionEvent motionEvent);

    /* renamed from: h */
    void mo2038h(MotionEvent motionEvent);

    /* renamed from: i */
    void mo2039i(MotionEvent motionEvent);
}
