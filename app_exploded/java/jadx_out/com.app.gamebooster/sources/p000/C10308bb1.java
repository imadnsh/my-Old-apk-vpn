package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: bb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10308bb1 implements InterfaceC9166Jn0 {

    /* renamed from: a */
    public final InterfaceC8950Fn0 f21874a;

    public C10308bb1(InterfaceC8950Fn0 interfaceC8950Fn0) {
        AbstractC10379bz0.m10865q(interfaceC8950Fn0, "_lifecycleService");
        this.f21874a = interfaceC8950Fn0;
    }

    /* renamed from: a */
    public final Object m10673a(Activity activity, Intent intent, C9733Ua1 c9733Ua1) {
        JSONObject m5079a;
        Object m10674b;
        if (intent != null) {
            C10468ca1.f22613a.getClass();
            if (C10468ca1.m11064b(intent.getExtras())) {
                Bundle extras = intent.getExtras();
                C9406Nz0 c9406Nz0 = C9406Nz0.f10562a;
                AbstractC10379bz0.m10862n(extras);
                c9406Nz0.getClass();
                m5079a = C9406Nz0.m5079a(extras);
                try {
                    C13243ta1.f57823a.getClass();
                    String str = (String) new JSONObject(m5079a.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM)).remove("actionId");
                    if (str != null) {
                        m5079a.put("actionId", str);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                m5079a = null;
            }
            if (m5079a != null && (m10674b = m10674b(activity, m5079a, c9733Ua1)) == EnumC1281TG.f14601a) {
                return m10674b;
            }
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10674b(android.app.Activity r7, org.json.JSONObject r8, p000.AbstractC0017AF r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.C10145ab1
            if (r0 == 0) goto L13
            r0 = r9
            ab1 r0 = (p000.C10145ab1) r0
            int r1 = r0.f20158k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20158k = r1
            goto L18
        L13:
            ab1 r0 = new ab1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f20156i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f20158k
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r9)
            return r3
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            org.json.JSONObject r8 = r0.f20155h
            android.app.Activity r7 = r0.f20154g
            bb1 r2 = r0.f20153f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L55
        L3e:
            p000.AbstractC13426uh0.m34954S(r9)
            r0.f20153f = r6
            r0.f20154g = r7
            r0.f20155h = r8
            r0.f20158k = r5
            Fn0 r9 = r6.f21874a
            va1 r9 = (p000.C13569va1) r9
            java.lang.Object r9 = r9.m35148b(r7, r8, r0)
            if (r9 != r1) goto L54
            goto L84
        L54:
            r2 = r6
        L55:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L5e
            goto L85
        L5e:
            Fn0 r9 = r2.f21874a
            Nz0 r2 = p000.C9406Nz0.f10562a
            r2.getClass()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            org.json.JSONArray r8 = r2.put(r8)
            java.lang.String r2 = "put(...)"
            p000.AbstractC10379bz0.m10864p(r8, r2)
            r2 = 0
            r0.f20153f = r2
            r0.f20154g = r2
            r0.f20155h = r2
            r0.f20158k = r4
            va1 r9 = (p000.C13569va1) r9
            java.lang.Object r7 = r9.m35150d(r7, r8, r0)
            if (r7 != r1) goto L85
        L84:
            return r1
        L85:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10308bb1.m10674b(android.app.Activity, org.json.JSONObject, AF):java.lang.Object");
    }
}
