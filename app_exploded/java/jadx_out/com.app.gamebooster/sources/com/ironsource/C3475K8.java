package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.K8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3475K8 implements InterfaceC3330C7 {

    /* renamed from: a */
    private static Map<String, Object> f28837a = new HashMap();

    /* renamed from: com.ironsource.K8$a */
    public static class a {

        /* renamed from: a */
        String f28838a;

        /* renamed from: b */
        String f28839b;

        /* renamed from: c */
        String f28840c;

        /* renamed from: d */
        Context f28841d;

        /* renamed from: e */
        String f28842e;

        /* renamed from: f */
        String f28843f;

        /* renamed from: a */
        public a m18847a(String str) {
            this.f28839b = str;
            return this;
        }

        /* renamed from: b */
        public a m18849b(String str) {
            this.f28843f = str;
            return this;
        }

        /* renamed from: c */
        public a m18850c(String str) {
            this.f28840c = str;
            return this;
        }

        /* renamed from: d */
        public a m18851d(String str) {
            this.f28838a = str;
            return this;
        }

        /* renamed from: e */
        public a m18852e(String str) {
            this.f28842e = str;
            return this;
        }

        /* renamed from: a */
        public a m18846a(Context context) {
            this.f28841d = context;
            return this;
        }

        /* renamed from: a */
        public C3475K8 m18848a() {
            return new C3475K8(this, 0);
        }
    }

    public /* synthetic */ C3475K8(a aVar, int i) {
        this(aVar);
    }

    /* renamed from: a */
    private void m18842a(Context context) {
        f28837a.put(C3597R5.f29683e, C5066j4.m22084b(context));
        f28837a.put(C3597R5.f29684f, C5066j4.m22087d(context));
    }

    /* renamed from: b */
    public static void m18845b(String str) {
        f28837a.put(C3597R5.f29684f, SDKUtils.encodeString(str));
    }

    private C3475K8(a aVar) {
        m18843a(aVar);
        m18842a(aVar.f28841d);
    }

    /* renamed from: a */
    private void m18843a(a aVar) {
        Context context = aVar.f28841d;
        C5193n5 m23105b = C5193n5.m23105b(context);
        f28837a.put(C3597R5.f29688j, SDKUtils.encodeString(m23105b.m23112e()));
        f28837a.put(C3597R5.f29689k, SDKUtils.encodeString(m23105b.m23113f()));
        f28837a.put(C3597R5.f29690l, Integer.valueOf(m23105b.m23108a()));
        f28837a.put(C3597R5.f29691m, SDKUtils.encodeString(m23105b.m23111d()));
        f28837a.put(C3597R5.f29692n, SDKUtils.encodeString(m23105b.m23110c()));
        f28837a.put(C3597R5.f29682d, SDKUtils.encodeString(context.getPackageName()));
        f28837a.put(C3597R5.f29685g, SDKUtils.encodeString(aVar.f28839b));
        f28837a.put("sessionid", SDKUtils.encodeString(aVar.f28838a));
        f28837a.put(C3597R5.f29680b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f28837a.put(C3597R5.f29693o, C3597R5.f29698t);
        f28837a.put("origin", "n");
        if (!TextUtils.isEmpty(aVar.f28842e)) {
            f28837a.put(C3597R5.f29687i, SDKUtils.encodeString(aVar.f28842e));
        }
        if (TextUtils.isEmpty(aVar.f28843f)) {
            return;
        }
        f28837a.put(C3597R5.f29667K, aVar.f28843f);
    }

    @Override // com.ironsource.InterfaceC3330C7
    /* renamed from: a */
    public Map<String, Object> mo17897a() {
        return f28837a;
    }

    /* renamed from: a */
    public static void m18844a(String str) {
        f28837a.put(C3597R5.f29683e, SDKUtils.encodeString(str));
    }
}
