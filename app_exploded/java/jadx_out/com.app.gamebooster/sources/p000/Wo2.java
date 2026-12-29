package p000;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Wo2 {

    /* renamed from: d */
    public static Integer f17194d;

    /* renamed from: a */
    public final View f17195a;

    /* renamed from: b */
    public final ArrayList f17196b = new ArrayList();

    /* renamed from: c */
    public ViewTreeObserverOnPreDrawListenerC1084QF f17197c;

    public Wo2(ImageView imageView) {
        this.f17195a = imageView;
    }

    /* renamed from: a */
    public final int m8017a(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        View view = this.f17195a;
        if (view.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        if (Log.isLoggable("ViewTarget", 4)) {
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = view.getContext();
        if (f17194d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            H02.m2941p(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f17194d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f17194d.intValue();
    }
}
