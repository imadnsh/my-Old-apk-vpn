package p000;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;

/* renamed from: go2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11164go2 extends AbstractC11979lo2 {

    /* renamed from: i */
    public final /* synthetic */ int f45851i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11164go2(InterfaceC13680wB1 interfaceC13680wB1, String str, Method method, int i) {
        super(interfaceC13680wB1, str, method);
        this.f45851i = i;
    }

    @Override // p000.AbstractC11979lo2
    /* renamed from: a */
    public final Object mo29842a(Context context, Object obj) {
        switch (this.f45851i) {
            case 0:
                return (ReadableArray) obj;
            case 1:
                if (obj != null) {
                    return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
                }
                return null;
            case 2:
                if (obj != null) {
                    return ColorPropConverter.getColor(obj, context);
                }
                return null;
            case 3:
                if (obj != null) {
                    return obj instanceof Double ? Integer.valueOf(((Double) obj).intValue()) : (Integer) obj;
                }
                return null;
            case 4:
                return obj instanceof Dynamic ? obj : new DynamicFromObject(obj);
            case 5:
                return (ReadableMap) obj;
            default:
                return (String) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11164go2(InterfaceC13843xB1 interfaceC13843xB1, String str, Method method, int i, int i2) {
        super(interfaceC13843xB1, str, method, i);
        this.f45851i = i2;
    }
}
