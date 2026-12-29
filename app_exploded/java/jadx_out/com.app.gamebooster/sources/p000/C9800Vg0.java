package p000;

import android.appwidget.AppWidgetManager;
import android.content.Context;

/* renamed from: Vg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9800Vg0 {

    /* renamed from: f */
    public static InterfaceC1284TJ f16429f;

    /* renamed from: a */
    public final Context f16431a;

    /* renamed from: b */
    public final AppWidgetManager f16432b;

    /* renamed from: c */
    public final C13497v42 f16433c = AbstractC13019s81.m34078U(new C7684ma(this, 11));

    /* renamed from: d */
    public static final C9422Og0 f16427d = new C9422Og0();

    /* renamed from: e */
    public static final C9929Xq1 f16428e = AbstractC10369bv2.m10769H("GlanceAppWidgetManager", null, null, null, 14);

    /* renamed from: g */
    public static final C10037Zq1 f16430g = AbstractC11188gw2.m29891a0("list::Providers");

    public C9800Vg0(Context context) {
        this.f16431a = context;
        this.f16432b = AppWidgetManager.getInstance(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m7726a(java.lang.Class r8, p000.AbstractC0017AF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.C9638Sg0
            if (r0 == 0) goto L13
            r0 = r9
            Sg0 r0 = (p000.C9638Sg0) r0
            int r1 = r0.f14061j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14061j = r1
            goto L18
        L13:
            Sg0 r0 = new Sg0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f14059h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f14061j
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Class r8 = r0.f14058g
            Vg0 r0 = r0.f14057f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L44
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p000.AbstractC13426uh0.m34954S(r9)
            r0.f14057f = r7
            r0.f14058g = r8
            r0.f14061j = r3
            java.lang.Object r9 = r7.m7727b(r0)
            if (r9 != r1) goto L43
            return r1
        L43:
            r0 = r7
        L44:
            Pg0 r9 = (p000.C9476Pg0) r9
            java.lang.String r8 = r8.getCanonicalName()
            if (r8 == 0) goto L92
            java.util.Map r9 = r9.f11745b
            java.lang.Object r8 = r9.get(r8)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L59
            s00 r8 = p000.C12994s00.f56619a
            return r8
        L59:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L64:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L91
            java.lang.Object r1 = r8.next()
            android.content.ComponentName r1 = (android.content.ComponentName) r1
            android.appwidget.AppWidgetManager r2 = r0.f16432b
            int[] r1 = r2.getAppWidgetIds(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.length
            r2.<init>(r3)
            int r3 = r1.length
            r4 = 0
        L7e:
            if (r4 >= r3) goto L8d
            r5 = r1[r4]
            Lg r6 = new Lg
            r6.<init>(r5)
            r2.add(r6)
            int r4 = r4 + 1
            goto L7e
        L8d:
            p000.AbstractC8539yz.m36252x0(r2, r9)
            goto L64
        L91:
            return r9
        L92:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "no canonical provider name"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9800Vg0.m7726a(java.lang.Class, AF):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7727b(p000.AbstractC0017AF r12) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9800Vg0.m7727b(AF):java.lang.Object");
    }

    /* renamed from: c */
    public final Object m7728c(AbstractC10488ch0 abstractC10488ch0, AbstractC9260Lg0 abstractC9260Lg0, C10325bh0 c10325bh0) {
        f16427d.getClass();
        String canonicalName = abstractC10488ch0.getClass().getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("no receiver name");
        }
        String canonicalName2 = abstractC9260Lg0.getClass().getCanonicalName();
        if (canonicalName2 == null) {
            throw new IllegalArgumentException("no provider name");
        }
        Object mo142a = ((InterfaceC1284TJ) this.f16433c.getValue()).mo142a(new C9746Ug0(canonicalName, canonicalName2, null), c10325bh0);
        return mo142a == EnumC1281TG.f14601a ? mo142a : Ti2.f14964a;
    }
}
