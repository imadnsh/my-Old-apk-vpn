package p000;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ys0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9986Ys0 implements InterfaceC8948Fm0 {

    /* renamed from: a */
    public final String f18865a;

    /* renamed from: b */
    public final Object f18866b;

    /* renamed from: c */
    public final Object f18867c;

    /* renamed from: d */
    public final Set f18868d;

    /* renamed from: e */
    public final C12647pt0 f18869e;

    /* renamed from: f */
    public double f18870f;

    /* renamed from: g */
    public boolean f18871g;

    /* renamed from: h */
    public boolean f18872h;

    /* renamed from: i */
    public boolean f18873i;

    /* renamed from: j */
    public final Date f18874j;

    /* renamed from: k */
    public final boolean f18875k;

    /* renamed from: l */
    public final boolean f18876l;

    /* renamed from: Ys0$a */
    public static final class C1648a {
        public /* synthetic */ C1648a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1648a() {
        }
    }

    static {
        new C1648a(null);
    }

    public C9986Ys0(String str, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(str, "messageId");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f18865a = str;
        this.f18866b = C13157t00.f57499a;
        this.f18867c = C12994s00.f56619a;
        this.f18868d = new LinkedHashSet();
        this.f18869e = new C12647pt0(interfaceC11817kp0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C9986Ys0.class.equals(obj.getClass())) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f18865a, ((C9986Ys0) obj).f18865a);
    }

    public final int hashCode() {
        return this.f18865a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessage{messageId='");
        sb.append(this.f18865a);
        sb.append("', variants=");
        sb.append(this.f18866b);
        sb.append(", triggers=");
        sb.append(this.f18867c);
        sb.append(", clickedClickIds=");
        sb.append(this.f18868d);
        sb.append(", redisplayStats=");
        sb.append(this.f18869e);
        sb.append(", displayDuration=");
        sb.append(this.f18870f);
        sb.append(", displayedInSession=");
        sb.append(this.f18871g);
        sb.append(", triggerChanged=");
        sb.append(this.f18872h);
        sb.append(", actionTaken=");
        sb.append(this.f18873i);
        sb.append(", isPreview=");
        sb.append(this.f18875k);
        sb.append(", endTime=");
        sb.append(this.f18874j);
        sb.append(", hasLiquid=");
        return GD0.m2532n(sb, this.f18876l, '}');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9986Ys0(boolean z, InterfaceC11817kp0 interfaceC11817kp0) {
        this("", interfaceC11817kp0);
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f18875k = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9986Ys0(String str, Set<String> set, boolean z, C12647pt0 c12647pt0, InterfaceC11817kp0 interfaceC11817kp0) {
        this(str, interfaceC11817kp0);
        AbstractC10379bz0.m10865q(str, "messageId");
        AbstractC10379bz0.m10865q(set, "clickIds");
        AbstractC10379bz0.m10865q(c12647pt0, "redisplayStats");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f18868d = AbstractC8207tz.m34828x1(set);
        this.f18871g = z;
        this.f18869e = c12647pt0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C9986Ys0(org.json.JSONObject r13, p000.InterfaceC11817kp0 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "json"
            p000.AbstractC10379bz0.m10865q(r13, r0)
            java.lang.String r0 = "time"
            p000.AbstractC10379bz0.m10865q(r14, r0)
            java.lang.String r0 = "id"
            java.lang.String r0 = r13.getString(r0)
            java.lang.String r1 = "getString(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            r12.<init>(r0, r14)
            java.lang.String r0 = "variants"
            org.json.JSONObject r0 = r13.getJSONObject(r0)
            java.lang.String r2 = "getJSONObject(...)"
            p000.AbstractC10379bz0.m10864p(r0, r2)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Iterator r4 = r0.keys()
        L2c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L66
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            org.json.JSONObject r6 = r0.getJSONObject(r5)
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.Iterator r8 = r6.keys()
        L45:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L5f
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            p000.AbstractC10379bz0.m10862n(r9)
            java.lang.String r10 = r6.getString(r9)
            p000.AbstractC10379bz0.m10864p(r10, r1)
            r7.put(r9, r10)
            goto L45
        L5f:
            p000.AbstractC10379bz0.m10862n(r5)
            r3.put(r5, r7)
            goto L2c
        L66:
            r12.f18866b = r3
            java.lang.String r0 = "triggers"
            org.json.JSONArray r0 = r13.getJSONArray(r0)
            java.lang.String r1 = "getJSONArray(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r3 = r0.length()
            r4 = 0
            r5 = r4
        L7e:
            if (r5 >= r3) goto La8
            org.json.JSONArray r6 = r0.getJSONArray(r5)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r8 = r6.length()
            r9 = r4
        L8e:
            if (r9 >= r8) goto La2
            Le2 r10 = new Le2
            org.json.JSONObject r11 = r6.getJSONObject(r9)
            p000.AbstractC10379bz0.m10864p(r11, r2)
            r10.<init>(r11)
            r7.add(r10)
            int r9 = r9 + 1
            goto L8e
        La2:
            r1.add(r7)
            int r5 = r5 + 1
            goto L7e
        La8:
            r12.f18867c = r1
            r0 = 0
            java.lang.String r1 = "end_time"
            java.lang.String r1 = r13.getString(r1)     // Catch: org.json.JSONException -> Lde
            p000.AbstractC10379bz0.m10862n(r1)     // Catch: org.json.JSONException -> Lde
            java.lang.String r3 = "null"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto Lbd
            goto Lde
        Lbd:
            SL r3 = p000.C1223SL.f13820a     // Catch: java.text.ParseException -> Lda
            r3.getClass()     // Catch: java.text.ParseException -> Lda
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat     // Catch: java.text.ParseException -> Lda
            java.lang.String r4 = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
            java.util.Locale r5 = java.util.Locale.US     // Catch: java.text.ParseException -> Lda
            r3.<init>(r4, r5)     // Catch: java.text.ParseException -> Lda
            java.lang.String r4 = "UTC"
            java.util.TimeZone r4 = java.util.TimeZone.getTimeZone(r4)     // Catch: java.text.ParseException -> Lda
            r3.setTimeZone(r4)     // Catch: java.text.ParseException -> Lda
            java.util.Date r0 = r3.parse(r1)     // Catch: java.text.ParseException -> Lda
            goto Lde
        Lda:
            r1 = move-exception
            r1.printStackTrace()
        Lde:
            r12.f18874j = r0
            java.lang.String r0 = "has_liquid"
            boolean r1 = r13.has(r0)
            if (r1 == 0) goto Lee
            boolean r0 = r13.getBoolean(r0)
            r12.f18876l = r0
        Lee:
            java.lang.String r0 = "redisplay"
            boolean r1 = r13.has(r0)
            if (r1 == 0) goto L104
            pt0 r1 = new pt0
            org.json.JSONObject r13 = r13.getJSONObject(r0)
            p000.AbstractC10379bz0.m10864p(r13, r2)
            r1.<init>(r13, r14)
            r12.f18869e = r1
        L104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9986Ys0.<init>(org.json.JSONObject, kp0):void");
    }
}
