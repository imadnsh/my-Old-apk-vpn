package p000;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: Qw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnTouchListenerC9562Qw0 implements View.OnTouchListener {

    /* renamed from: a */
    public final Dialog f12794a;

    /* renamed from: b */
    public final int f12795b;

    /* renamed from: c */
    public final int f12796c;

    /* renamed from: d */
    public final int f12797d;

    public ViewOnTouchListenerC9562Qw0(Dialog dialog, Rect rect) {
        this.f12794a = dialog;
        this.f12795b = rect.left;
        this.f12796c = rect.top;
        this.f12797d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = findViewById.getLeft() + this.f12795b;
        int width = findViewById.getWidth() + left;
        if (new RectF(left, findViewById.getTop() + this.f12796c, width, findViewById.getHeight() + r4).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.f12797d;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f12794a.onTouchEvent(obtain);
    }
}
