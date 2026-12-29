package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: uT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13392uT1 implements InterfaceC0087BJ {

    /* renamed from: a */
    public final C13718wT1 f58458a;

    /* renamed from: b */
    public final C13555vT1 f58459b;

    /* renamed from: c */
    public final Context f58460c;

    /* renamed from: d */
    public final String f58461d;

    /* renamed from: e */
    public final C13497v42 f58462e;

    /* renamed from: f */
    public final Set f58463f;

    public C13392uT1(Context context, String str, Set set, C13718wT1 c13718wT1, C13555vT1 c13555vT1) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "sharedPreferencesName");
        AbstractC10379bz0.m10865q(set, "keysToMigrate");
        C10109aK0 c10109aK0 = new C10109aK0(context, str, 2);
        this.f58458a = c13718wT1;
        this.f58459b = c13555vT1;
        this.f58460c = context;
        this.f58461d = str;
        this.f58462e = AbstractC13019s81.m34078U(c10109aK0);
        this.f58463f = set == AbstractC14043yT1.f61167a ? null : AbstractC8207tz.m34828x1(set);
    }

    @Override // p000.InterfaceC0087BJ
    public final Object cleanUp(InterfaceC8489yF interfaceC8489yF) {
        Context context;
        String str;
        C13497v42 c13497v42 = this.f58462e;
        SharedPreferences.Editor edit = ((SharedPreferences) c13497v42.getValue()).edit();
        Set set = this.f58463f;
        if (set == null) {
            edit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                edit.remove((String) it.next());
            }
        }
        if (!edit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (((SharedPreferences) c13497v42.getValue()).getAll().isEmpty() && (context = this.f58460c) != null && (str = this.f58461d) != null) {
            AbstractC13066sT1.m34239a(context, str);
        }
        if (set != null) {
            set.clear();
        }
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC0087BJ
    public final Object migrate(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return this.f58459b.invoke(new C14205zT1((SharedPreferences) this.f58462e.getValue(), this.f58463f), obj, interfaceC8489yF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.isEmpty() == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p000.InterfaceC0087BJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldMigrate(java.lang.Object r5, p000.InterfaceC8489yF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p000.C13229tT1
            if (r0 == 0) goto L13
            r0 = r6
            tT1 r0 = (p000.C13229tT1) r0
            int r1 = r0.f57751i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57751i = r1
            goto L1a
        L13:
            tT1 r0 = new tT1
            AF r6 = (p000.AbstractC0017AF) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f57749g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57751i
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            uT1 r5 = r0.f57748f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L44
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.f57748f = r4
            r0.f57751i = r3
            wT1 r6 = r4.f58458a
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            r5 = r4
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L4f
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L4f:
            java.util.Set r6 = r5.f58463f
            v42 r5 = r5.f58462e
            r0 = 0
            if (r6 != 0) goto L6e
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            p000.AbstractC10379bz0.m10864p(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6c
            goto L9a
        L6c:
            r3 = r0
            goto L9a
        L6e:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L84
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L84
            goto L6c
        L84:
            java.util.Iterator r6 = r6.iterator()
        L88:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L88
        L9a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13392uT1.shouldMigrate(java.lang.Object, yF):java.lang.Object");
    }
}
