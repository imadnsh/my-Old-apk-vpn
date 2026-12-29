package com.adjust.sdk.sig;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.ironsource.C3597R5;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.security.InvalidKeyException;
import java.security.UnrecoverableKeyException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p000.AbstractC8323vk;

/* renamed from: com.adjust.sdk.sig.u2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2464u2 {

    /* renamed from: a */
    public final Context f23042a;

    /* renamed from: b */
    public final InterfaceC2381d1 f23043b;

    /* renamed from: c */
    public final NativeLibHelper f23044c;

    /* renamed from: d */
    public final Map f23045d;

    /* renamed from: e */
    public final Map f23046e;

    /* renamed from: f */
    public final Map f23047f;

    /* renamed from: g */
    public final C2475x1 f23048g;

    public C2464u2(Context context, C2459t1 c2459t1, NativeLibHelper nativeLibHelper, Map map, Map map2, Map map3) {
        this.f23042a = context;
        this.f23043b = c2459t1;
        this.f23044c = nativeLibHelper;
        this.f23045d = map;
        this.f23046e = map2;
        this.f23047f = map3;
        if (map.isEmpty()) {
            throw new IllegalArgumentException("sign: Empty input parameters");
        }
        this.f23048g = new C2475x1(map);
    }

    /* renamed from: a */
    public final void m11426a() {
        byte[] bArr;
        this.f23048g.m11435a("Signature execution begin: ");
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f23045d);
        C2389f c2389f = new C2389f(new String[]{"activity_kind", "client_sdk"});
        while (c2389f.hasNext()) {
            String str = (String) c2389f.next();
            Object obj = this.f23046e.get(str);
            if (obj == null) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("sign: ", str, " is null").toString());
            }
            linkedHashMap.put(str, obj);
        }
        if (!FutureC5932b.f41786b.equals(this.f23046e.get("a"))) {
            linkedHashMap.put("adj_verification", AbstractC2438o3.m11417a(new C2365a0()));
            this.f23048g.m11435a("Signing all the parameters begin: ");
            Context context = this.f23042a;
            InterfaceC2381d1 interfaceC2381d1 = this.f23043b;
            int i = 2;
            while (true) {
                if (i <= 0) {
                    bArr = null;
                    break;
                }
                try {
                    C2459t1 c2459t1 = (C2459t1) interfaceC2381d1;
                    c2459t1.m11424b(context);
                    bArr = c2459t1.m11423a(context, AbstractC2383d3.m11396a(linkedHashMap.toString()));
                    break;
                } catch (C2455s1 unused) {
                    throw new C2372b2("sign: API is less than JellyBean-4-18");
                } catch (Exception e) {
                    if (!(e instanceof UnrecoverableKeyException) && !(e instanceof InvalidKeyException)) {
                        Log.e("SignerInstance", "sign: Received an Exception: " + e.getMessage(), e);
                        throw e;
                    }
                    Log.e("SignerInstance", "sign: Received a retriable exception: " + e.getMessage(), e);
                    Log.e("SignerInstance", "sign: Attempting retry #" + i);
                    i += -1;
                    ((C2459t1) interfaceC2381d1).m11422a(context);
                }
            }
            if (i == 0) {
                throw new C2372b2("sign: Reached maximum retries");
            }
            this.f23048g.m11435a("Calling native begin: ");
            byte[] m11384a = this.f23044c.m11384a(this.f23042a, linkedHashMap, bArr, Build.VERSION.SDK_INT);
            this.f23048g.m11435a("Calling native end: ");
            if (m11384a == null) {
                throw new IllegalArgumentException("sign: Returned a null signature. Exiting...");
            }
            this.f23048g.m11435a("Signing all the parameters end: ");
            try {
                this.f23047f.put("authorization", m11425a(linkedHashMap, m11384a));
            } catch (Exception e2) {
                Log.e("SignerInstance", "sign: Signature generation failed. Exiting...", e2);
                throw e2;
            }
        }
        this.f23047f.putAll(this.f23045d);
        C2389f c2389f2 = new C2389f(new String[]{"network_payload", C3597R5.f29696r});
        while (c2389f2.hasNext()) {
            String str2 = (String) c2389f2.next();
            String str3 = (String) this.f23046e.get(str2);
            if (str3 != null) {
                this.f23047f.put(str2, str3);
            }
        }
        this.f23048g.m11435a("Signature execution end: ");
    }

    /* renamed from: a */
    public static String m11425a(LinkedHashMap linkedHashMap, byte[] bArr) {
        String encodeToString = Base64.encodeToString(bArr, 2);
        Object obj = linkedHashMap.get("adj_signing_id");
        if (obj != null) {
            String str = (String) obj;
            Object obj2 = linkedHashMap.get("headers_id");
            if (obj2 != null) {
                String str2 = (String) obj2;
                Object obj3 = linkedHashMap.get("algorithm");
                if (obj3 != null) {
                    String str3 = (String) obj3;
                    Object obj4 = linkedHashMap.get("native_version");
                    if (obj4 != null) {
                        String str4 = (String) obj4;
                        Object obj5 = linkedHashMap.get("adj_verification");
                        if (obj5 != null) {
                            Locale locale = Locale.US;
                            return String.format(locale, "Signature %s,%s,%s,%s,%s,%s", Arrays.copyOf(new Object[]{String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{InAppPurchaseMetaData.KEY_SIGNATURE, encodeToString}, 2)), String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{"adj_signing_id", str}, 2)), String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{"algorithm", str3}, 2)), String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{"headers_id", str2}, 2)), String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{"native_version", str4}, 2)), String.format(locale, "%s=\"%s\"", Arrays.copyOf(new Object[]{"adj_verification", (String) obj5}, 2))}, 6));
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    throw new IllegalArgumentException("Required value was null.");
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
