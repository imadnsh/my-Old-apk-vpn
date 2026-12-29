package p000;

import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Field;

/* renamed from: jC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11561jC1 {

    /* renamed from: a */
    public static final C13497v42 f49875a = AbstractC13019s81.m34078U(new R71(12));

    /* renamed from: a */
    public static final ReadableMap m31451a(C11398iC1 c11398iC1) {
        try {
            Object obj = getBackingMapField().get(c11398iC1);
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
            return (ReadableMap) obj;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unable to access internal_backingMap via reflection", e);
        }
    }

    private static final Field getBackingMapField() {
        Object value = f49875a.getValue();
        AbstractC10379bz0.m10864p(value, "getValue(...)");
        return (Field) value;
    }
}
