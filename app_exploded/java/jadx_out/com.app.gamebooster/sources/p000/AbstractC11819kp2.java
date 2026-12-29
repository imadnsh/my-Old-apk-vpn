package p000;

import android.app.UiModeManager;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: kp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11819kp2 {

    /* renamed from: a */
    public static boolean f51173a = true;

    /* renamed from: b */
    public static Field f51174b;

    /* renamed from: c */
    public static boolean f51175c;

    /* renamed from: d */
    public static UiModeManager f51176d;

    /* renamed from: a */
    public float mo32060a(View view) {
        float transitionAlpha;
        if (f51173a) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f51173a = false;
            }
        }
        return view.getAlpha();
    }

    /* renamed from: b */
    public void mo32061b(View view, float f) {
        if (f51173a) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f51173a = false;
            }
        }
        view.setAlpha(f);
    }

    /* renamed from: c */
    public void mo32062c(int i, View view) {
        if (!f51175c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f51174b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f51175c = true;
        }
        Field field = f51174b;
        if (field != null) {
            try {
                f51174b.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
