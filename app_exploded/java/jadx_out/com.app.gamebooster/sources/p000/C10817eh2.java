package p000;

import android.content.Context;
import android.graphics.Typeface;
import androidx.media3.common.C1848C;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: eh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10817eh2 extends C10654dh2 {
    @Override // p000.C10654dh2, p000.AbstractC0000A
    /* renamed from: A0 */
    public final Typeface mo3A0(Context context, Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    @Override // p000.C10654dh2
    /* renamed from: H0 */
    public final Typeface mo28863H0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f43533c, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f43539i.invoke(null, newInstance, C1848C.SANS_SERIF_NAME, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000.C10654dh2
    /* renamed from: L0 */
    public final Method mo28865L0(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
