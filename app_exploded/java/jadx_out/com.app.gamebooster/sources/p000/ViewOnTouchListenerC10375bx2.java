package p000;

import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.C2555d2;
import com.applovin.impl.C2575f2;
import com.applovin.impl.adview.C2513b;

/* renamed from: bx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class ViewOnTouchListenerC10375bx2 implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ int f22175a;

    public /* synthetic */ ViewOnTouchListenerC10375bx2(int i) {
        this.f22175a = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean m11729a;
        boolean m12071a;
        boolean m12248a;
        switch (this.f22175a) {
            case 0:
                m11729a = C2513b.m11729a(view, motionEvent);
                return m11729a;
            case 1:
                m12071a = C2555d2.m12071a(view, motionEvent);
                return m12071a;
            default:
                m12248a = C2575f2.m12248a(view, motionEvent);
                return m12248a;
        }
    }
}
