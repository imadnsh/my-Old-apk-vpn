package p000;

import com.safedk.android.analytics.brandsafety.FileUploadManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: im */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6779im implements InterfaceC1458Vy {

    /* renamed from: c */
    public static final HashSet f47302c = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", FileUploadManager.f38890a, "modified_url", "image_color_space"));

    /* renamed from: a */
    public final HashMap f47303a = new HashMap();

    /* renamed from: b */
    public C11660jr0 f47304b;

    @Override // p000.InterfaceC1458Vy
    /* renamed from: W */
    public InterfaceC9345Mv1 mo523W() {
        return C13296ts0.f58034d;
    }

    /* renamed from: c */
    public final void m30385c(Map map) {
        if (map == null) {
            return;
        }
        Iterator it = f47302c.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = map.get(str);
            if (obj != null) {
                this.f47303a.put(str, obj);
            }
        }
    }

    @Override // p000.InterfaceC11497ir0
    public final Map getExtras() {
        return this.f47303a;
    }

    @Override // p000.InterfaceC1458Vy
    /* renamed from: j */
    public boolean mo7204j() {
        return false;
    }
}
