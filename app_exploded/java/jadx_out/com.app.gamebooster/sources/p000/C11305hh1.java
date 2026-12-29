package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: hh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11305hh1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C12448oh1 f46505i;

    /* renamed from: j */
    public final /* synthetic */ List f46506j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11305hh1(C12448oh1 c12448oh1, List<C9531Qg1> list) {
        super(1);
        this.f46505i = c12448oh1;
        this.f46506j = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a9 A[Catch: JSONException -> 0x00b0, TryCatch #0 {JSONException -> 0x00b0, blocks: (B:11:0x0066, B:16:0x00a2, B:18:0x00a9, B:20:0x00b2, B:25:0x0087, B:27:0x0095), top: B:10:0x0066 }] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            KK r2 = (p000.C0689KK) r2
            java.lang.String r0 = "cursor"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            android.database.Cursor r3 = r2.f7861a
            boolean r0 = r3.moveToFirst()
            if (r0 == 0) goto Lc8
        L13:
            java.lang.String r0 = "notification_influence_type"
            java.lang.String r0 = r2.m4107c(r0)
            pv0$a r4 = p000.EnumC12653pv0.Companion
            r4.getClass()
            pv0 r0 = p000.EnumC12653pv0.C7925a.m33445a(r0)
            java.lang.String r4 = "iam_influence_type"
            java.lang.String r4 = r2.m4107c(r4)
            pv0 r6 = p000.EnumC12653pv0.C7925a.m33445a(r4)
            java.lang.String r4 = "notification_ids"
            java.lang.String r4 = r2.m4106b(r4)
            java.lang.String r5 = "[]"
            if (r4 != 0) goto L37
            r4 = r5
        L37:
            java.lang.String r7 = "iam_ids"
            java.lang.String r7 = r2.m4106b(r7)
            if (r7 != 0) goto L41
            r9 = r5
            goto L42
        L41:
            r9 = r7
        L42:
            java.lang.String r5 = "name"
            java.lang.String r11 = r2.m4107c(r5)
            java.lang.String r5 = "weight"
            int r5 = r3.getColumnIndex(r5)
            float r13 = r3.getFloat(r5)
            java.lang.String r5 = "timestamp"
            int r5 = r3.getColumnIndex(r5)
            long r16 = r3.getLong(r5)
            java.lang.String r5 = "session_time"
            int r5 = r3.getColumnIndex(r5)
            long r14 = r3.getLong(r5)
            qh1 r7 = new qh1     // Catch: org.json.JSONException -> Lb0
            r5 = 3
            r12 = 0
            r7.<init>(r12, r12, r5, r12)     // Catch: org.json.JSONException -> Lb0
            qh1 r8 = new qh1     // Catch: org.json.JSONException -> Lb0
            r8.<init>(r12, r12, r5, r12)     // Catch: org.json.JSONException -> Lb0
            oh1 r5 = r1.f46505i     // Catch: org.json.JSONException -> Lb0
            r5.getClass()     // Catch: org.json.JSONException -> Lb0
            int[] r5 = p000.AbstractC10653dh1.f43527a     // Catch: org.json.JSONException -> Lb0
            int r0 = r0.ordinal()     // Catch: org.json.JSONException -> Lb0
            r0 = r5[r0]     // Catch: org.json.JSONException -> Lb0
            r5 = 1
            if (r0 == r5) goto L95
            r5 = 2
            if (r0 == r5) goto L87
            r10 = r12
            goto La2
        L87:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lb0
            r0.<init>(r4)     // Catch: org.json.JSONException -> Lb0
            r8.f55712a = r0     // Catch: org.json.JSONException -> Lb0
            ph1 r0 = new ph1     // Catch: org.json.JSONException -> Lb0
            r0.<init>(r12, r8)     // Catch: org.json.JSONException -> Lb0
        L93:
            r10 = r0
            goto La2
        L95:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lb0
            r0.<init>(r4)     // Catch: org.json.JSONException -> Lb0
            r7.f55712a = r0     // Catch: org.json.JSONException -> Lb0
            ph1 r0 = new ph1     // Catch: org.json.JSONException -> Lb0
            r0.<init>(r7, r12)     // Catch: org.json.JSONException -> Lb0
            goto L93
        La2:
            oh1 r5 = r1.f46505i     // Catch: org.json.JSONException -> Lb0
            p000.C12448oh1.m33058a(r5, r6, r7, r8, r9, r10)     // Catch: org.json.JSONException -> Lb0
            if (r10 != 0) goto Lae
            ph1 r10 = new ph1     // Catch: org.json.JSONException -> Lb0
            r10.<init>(r12, r12)     // Catch: org.json.JSONException -> Lb0
        Lae:
            r12 = r10
            goto Lb2
        Lb0:
            r0 = move-exception
            goto Lbd
        Lb2:
            Qg1 r10 = new Qg1     // Catch: org.json.JSONException -> Lb0
            r10.<init>(r11, r12, r13, r14, r16)     // Catch: org.json.JSONException -> Lb0
            java.util.List r0 = r1.f46506j     // Catch: org.json.JSONException -> Lb0
            r0.add(r10)     // Catch: org.json.JSONException -> Lb0
            goto Lc2
        Lbd:
            java.lang.String r4 = "Generating JSONArray from notifications ids outcome:JSON Failed."
            p000.PS0.m5635b(r4, r0)
        Lc2:
            boolean r0 = r3.moveToNext()
            if (r0 != 0) goto L13
        Lc8:
            Ti2 r0 = p000.Ti2.f14964a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11305hh1.invoke(java.lang.Object):java.lang.Object");
    }
}
