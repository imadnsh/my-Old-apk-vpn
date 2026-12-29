package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;

/* renamed from: iv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11509iv0 {

    /* renamed from: a */
    public EnumC12653pv0 f49634a;

    /* renamed from: b */
    public final EnumC11672jv0 f49635b;

    /* renamed from: c */
    public JSONArray f49636c;

    /* renamed from: iv0$a */
    public static final class C7436a {
        public /* synthetic */ C7436a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7436a() {
        }
    }

    static {
        new C7436a(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r4 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C11509iv0(java.lang.String r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "jsonString"
            p000.AbstractC10379bz0.m10865q(r8, r0)
            r7.<init>()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r8)
            java.lang.String r8 = "influence_channel"
            java.lang.String r8 = r0.getString(r8)
            java.lang.String r1 = "influence_type"
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r2 = "influence_ids"
            java.lang.String r0 = r0.getString(r2)
            jv0$a r2 = p000.EnumC11672jv0.Companion
            r2.getClass()
            r2 = 0
            if (r8 == 0) goto L43
            jv0[] r3 = p000.EnumC11672jv0.values()
            int r4 = r3.length
            int r4 = r4 + (-1)
            if (r4 < 0) goto L40
        L30:
            int r5 = r4 + (-1)
            r4 = r3[r4]
            boolean r6 = r4.m31818a(r8)
            if (r6 == 0) goto L3b
            goto L41
        L3b:
            if (r5 >= 0) goto L3e
            goto L40
        L3e:
            r4 = r5
            goto L30
        L40:
            r4 = r2
        L41:
            if (r4 != 0) goto L45
        L43:
            jv0 r4 = p000.EnumC11672jv0.NOTIFICATION
        L45:
            r7.f49635b = r4
            pv0$a r8 = p000.EnumC12653pv0.Companion
            r8.getClass()
            pv0 r8 = p000.EnumC12653pv0.C7925a.m33445a(r1)
            r7.f49634a = r8
            p000.AbstractC10379bz0.m10862n(r0)
            int r8 = r0.length()
            if (r8 != 0) goto L5c
            goto L61
        L5c:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>(r0)
        L61:
            r7.f49636c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11509iv0.<init>(java.lang.String):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11509iv0.class.equals(obj.getClass())) {
            C11509iv0 c11509iv0 = (C11509iv0) obj;
            if (this.f49635b == c11509iv0.f49635b && this.f49634a == c11509iv0.f49634a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f49634a.hashCode() + (this.f49635b.hashCode() * 31);
    }

    public final String toString() {
        return "SessionInfluence{influenceChannel=" + this.f49635b + ", influenceType=" + this.f49634a + ", ids=" + this.f49636c + '}';
    }

    public C11509iv0(EnumC11672jv0 enumC11672jv0, EnumC12653pv0 enumC12653pv0, JSONArray jSONArray) {
        AbstractC10379bz0.m10865q(enumC11672jv0, "influenceChannel");
        AbstractC10379bz0.m10865q(enumC12653pv0, "influenceType");
        this.f49635b = enumC11672jv0;
        this.f49634a = enumC12653pv0;
        this.f49636c = jSONArray;
    }
}
