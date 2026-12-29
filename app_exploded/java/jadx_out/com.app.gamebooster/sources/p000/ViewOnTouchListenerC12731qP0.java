package p000;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* renamed from: qP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnTouchListenerC12731qP0 implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ int f55502a;

    /* renamed from: b */
    public final /* synthetic */ Object f55503b;

    public /* synthetic */ ViewOnTouchListenerC12731qP0(Object obj, int i) {
        this.f55502a = i;
        this.f55503b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C8451xf c8451xf;
        switch (this.f55502a) {
            case 0:
                C12894rP0 c12894rP0 = (C12894rP0) this.f55503b;
                RunnableC12404oP0 runnableC12404oP0 = c12894rP0.f56137r;
                Handler handler = c12894rP0.f56141v;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && (c8451xf = c12894rP0.f56145z) != null && c8451xf.isShowing() && x >= 0 && x < c12894rP0.f56145z.getWidth() && y >= 0 && y < c12894rP0.f56145z.getHeight()) {
                    handler.postDelayed(runnableC12404oP0, 250L);
                    return false;
                }
                if (action != 1) {
                    return false;
                }
                handler.removeCallbacks(runnableC12404oP0);
                return false;
            default:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) this.f55503b).onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
