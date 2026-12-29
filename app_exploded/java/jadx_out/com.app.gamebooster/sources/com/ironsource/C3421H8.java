package com.ironsource;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;

/* renamed from: com.ironsource.H8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3421H8 {

    /* renamed from: a */
    private HashMap<String, Object> f28581a = new HashMap<>();

    /* renamed from: a */
    public HashMap<String, Object> m18527a() {
        return this.f28581a;
    }

    /* renamed from: a */
    public C3421H8 m18526a(String str, Object obj) {
        if (obj != null) {
            this.f28581a.put(str, SDKUtils.encodeString(obj.toString()));
        }
        return this;
    }
}
