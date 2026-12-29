package p000;

import android.R;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.Window;
import com.app.gamebooster.MainActivity;
import com.facebook.react.views.view.WindowUtilKt;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;

/* renamed from: aZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1759aZ implements InterfaceC9567Qy1 {
    @Override // p000.InterfaceC9567Qy1
    /* renamed from: a */
    public final void mo6125a(MainActivity mainActivity) {
        Object m34972o;
        Object m34972o2;
        Object obj = null;
        try {
            int i = WindowUtilKt.f26861a;
            Class[] clsArr = (Class[]) new ArrayList(0).toArray(new Class[0]);
            Object[] array = new ArrayList(0).toArray(new Object[0]);
            Method declaredMethod = WindowUtilKt.class.getDeclaredMethod("isEdgeToEdgeFeatureFlagOn", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, Arrays.copyOf(array, array.length));
            if (!(invoke instanceof Boolean)) {
                invoke = null;
            }
            m34972o = (Boolean) invoke;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            AbstractC6925S.m30752i("EdgeToEdgePackage", "Failed to invoke 'isEdgeToEdgeFeatureFlagOn' on com.facebook.react.views.view.WindowUtilKt", m31478a);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Boolean bool = (Boolean) m34972o;
        if (bool != null ? bool.booleanValue() : true) {
            Pair[] pairArr = {new Pair(Window.class, mainActivity != null ? mainActivity.getWindow() : null)};
            try {
                int i2 = WindowUtilKt.f26861a;
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((Class) pairArr[0].f51157a);
                Class[] clsArr2 = (Class[]) arrayList.toArray(new Class[0]);
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(pairArr[0].f51158b);
                Object[] array2 = arrayList2.toArray(new Object[0]);
                Method declaredMethod2 = WindowUtilKt.class.getDeclaredMethod("enableEdgeToEdge", (Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                declaredMethod2.setAccessible(true);
                Object invoke2 = declaredMethod2.invoke(null, Arrays.copyOf(array2, array2.length));
                if (invoke2 instanceof Ti2) {
                    obj = invoke2;
                }
                m34972o2 = (Ti2) obj;
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            Throwable m31478a2 = C11574jI1.m31478a(m34972o2);
            if (m31478a2 != null) {
                AbstractC6925S.m30752i("EdgeToEdgePackage", "Failed to invoke 'enableEdgeToEdge' on com.facebook.react.views.view.WindowUtilKt", m31478a2);
            }
            if (mainActivity == null || Build.VERSION.SDK_INT < 29) {
                return;
            }
            Window window = mainActivity.getWindow();
            TypedArray obtainStyledAttributes = mainActivity.getTheme().obtainStyledAttributes(new int[]{R.attr.enforceNavigationBarContrast});
            AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                boolean z = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
                window.setNavigationBarContrastEnforced(z);
            } catch (Throwable th3) {
                obtainStyledAttributes.recycle();
                throw th3;
            }
        }
    }
}
