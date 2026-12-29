package p000;

import android.graphics.Bitmap;
import com.facebook.react.bridge.ReactContext;
import com.horcrux.svg.FilterRegion;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class K70 extends AbstractC0028AQ {

    /* renamed from: a */
    public String f7665a;

    /* renamed from: b */
    public final FilterRegion f7666b;

    public K70(ReactContext reactContext) {
        super(reactContext);
        this.f7666b = new FilterRegion();
    }

    /* renamed from: k */
    public static Bitmap m3975k(HashMap hashMap, Bitmap bitmap, String str) {
        Bitmap bitmap2 = str != null ? (Bitmap) hashMap.get(str) : null;
        return bitmap2 != null ? bitmap2 : bitmap;
    }

    /* renamed from: i */
    public abstract Bitmap mo3976i(HashMap hashMap, Bitmap bitmap);

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
    }
}
