package p000;

import android.content.ContentValues;
import android.content.Context;
import com.facebook.react.modules.dialog.DialogModule;
import com.ironsource.C5126m4;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: rb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12920rb1 implements InterfaceC9490Pn0 {

    /* renamed from: f */
    public static final C8035a f56224f = new C8035a(null);

    /* renamed from: g */
    public static final String[] f56225g = {C5126m4.i.f35925G0, "message", "notification_id", "android_notification_id", "full_data", "created_time"};

    /* renamed from: a */
    public final InterfaceC9864Wl0 f56226a;

    /* renamed from: b */
    public final InterfaceC9328Mn0 f56227b;

    /* renamed from: c */
    public final InterfaceC11808km0 f56228c;

    /* renamed from: d */
    public final InterfaceC11817kp0 f56229d;

    /* renamed from: e */
    public final InterfaceC10026Zl0 f56230e;

    /* renamed from: rb1$a */
    public static final class C8035a {
        public /* synthetic */ C8035a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8035a() {
        }
    }

    public C12920rb1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9328Mn0 interfaceC9328Mn0, InterfaceC11808km0 interfaceC11808km0, InterfaceC11817kp0 interfaceC11817kp0, InterfaceC10026Zl0 interfaceC10026Zl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC9328Mn0, "_queryHelper");
        AbstractC10379bz0.m10865q(interfaceC11808km0, "_databaseProvider");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(interfaceC10026Zl0, "_badgeCountUpdater");
        this.f56226a = interfaceC9864Wl0;
        this.f56227b = interfaceC9328Mn0;
        this.f56228c = interfaceC11808km0;
        this.f56229d = interfaceC11817kp0;
        this.f56230e = interfaceC10026Zl0;
    }

    /* renamed from: a */
    public static final boolean m33840a(C12920rb1 c12920rb1, int i, boolean z) {
        c12920rb1.getClass();
        String str = "android_notification_id = " + i + " AND opened = 0 AND dismissed = 0";
        ContentValues contentValues = new ContentValues();
        contentValues.put(DialogModule.ACTION_DISMISSED, (Integer) 1);
        boolean z2 = ((C0760LK) c12920rb1.f56228c).m4331a().m1923C("notification", contentValues, str, null) > 0;
        ((C0854Ml) c12920rb1.f56230e).m4776b();
        if (z) {
            C13243ta1 c13243ta1 = C13243ta1.f57823a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c12920rb1.f56226a).f38468e;
            AbstractC10379bz0.m10862n(context);
            c13243ta1.getClass();
            C13243ta1.m34658e(context).cancel(i);
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33841b(java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C13898xb1
            if (r0 == 0) goto L13
            r0 = r8
            xb1 r0 = (p000.C13898xb1) r0
            int r1 = r0.f60465i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60465i = r1
            goto L18
        L13:
            xb1 r0 = new xb1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f60463g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f60465i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r7 = r0.f60462f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5a
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            if (r7 == 0) goto L61
            java.lang.String r8 = ""
            boolean r8 = r8.equals(r7)
            if (r8 == 0) goto L3f
            goto L61
        L3f:
            TE1 r8 = new TE1
            r8.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            zb1 r4 = new zb1
            r5 = 0
            r4.<init>(r7, r6, r8, r5)
            r0.f60462f = r8
            r0.f60465i = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r7 != r1) goto L59
            return r1
        L59:
            r7 = r8
        L5a:
            boolean r7 = r7.f14597a
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L61:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33841b(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33842c(java.lang.String r11, boolean r12, p000.AbstractC0017AF r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof p000.C8656Ab1
            if (r0 == 0) goto L13
            r0 = r13
            Ab1 r0 = (p000.C8656Ab1) r0
            int r1 = r0.f341i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f341i = r1
            goto L18
        L13:
            Ab1 r0 = new Ab1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f339g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f341i
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            YE1 r11 = r0.f338f
            p000.AbstractC13426uh0.m34954S(r13)
            goto L9d
        L2a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L32:
            p000.AbstractC13426uh0.m34954S(r13)
            YE1 r8 = new YE1
            r8.<init>()
            java.lang.String r13 = "os_group_undefined"
            boolean r13 = p000.AbstractC10379bz0.m10859k(r11, r13)
            YE1 r6 = new YE1
            r6.<init>()
            if (r13 == 0) goto L4a
            java.lang.String r2 = "group_id IS NULL"
            goto L4c
        L4a:
            java.lang.String r2 = "group_id = ?"
        L4c:
            r6.f18428a = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Object r4 = r6.f18428a
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = " AND dismissed = 0 AND opened = 0 AND "
            java.lang.String r2 = p000.AbstractC0804Lz.m4595l(r4, r5, r2)
            r6.f18428a = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Object r4 = r6.f18428a
            java.lang.String r4 = (java.lang.String) r4
            r2.append(r4)
            if (r12 == 0) goto L70
            java.lang.String r12 = "is_summary = 1"
            goto L72
        L70:
            java.lang.String r12 = "is_summary = 0"
        L72:
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            r6.f18428a = r12
            if (r13 == 0) goto L80
            r11 = 0
            r7 = r11
            goto L86
        L80:
            java.lang.String[] r12 = new java.lang.String[r3]
            r13 = 0
            r12[r13] = r11
            r7 = r12
        L86:
            AP r11 = p000.AbstractC0624JU.f7176a
            IO r11 = p000.ExecutorC0554IO.f6345b
            Cb1 r4 = new Cb1
            r9 = 0
            r5 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f338f = r8
            r0.f341i = r3
            java.lang.Object r11 = p000.AbstractC13263th0.m34711c0(r11, r4, r0)
            if (r11 != r1) goto L9c
            return r1
        L9c:
            r11 = r8
        L9d:
            java.lang.Object r11 = r11.f18428a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33842c(java.lang.String, boolean, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33843d(java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C8818Db1
            if (r0 == 0) goto L13
            r0 = r8
            Db1 r0 = (p000.C8818Db1) r0
            int r1 = r0.f2781i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2781i = r1
            goto L18
        L13:
            Db1 r0 = new Db1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f2779g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f2781i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            YE1 r7 = r0.f2778f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4f
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            YE1 r8 = new YE1
            r8.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            Fb1 r4 = new Fb1
            r5 = 0
            r4.<init>(r6, r7, r8, r5)
            r0.f2778f = r8
            r0.f2781i = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = r8
        L4f:
            java.lang.Object r7 = r7.f18428a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33843d(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33844e(int r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C8980Gb1
            if (r0 == 0) goto L13
            r0 = r8
            Gb1 r0 = (p000.C8980Gb1) r0
            int r1 = r0.f5126i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5126i = r1
            goto L18
        L13:
            Gb1 r0 = new Gb1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f5124g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f5126i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            YE1 r7 = r0.f5123f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4f
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            YE1 r8 = new YE1
            r8.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            Ib1 r4 = new Ib1
            r5 = 0
            r4.<init>(r6, r7, r8, r5)
            r0.f5123f = r8
            r0.f5126i = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = r8
        L4f:
            java.lang.Object r7 = r7.f18428a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33844e(int, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33845f(java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C9142Jb1
            if (r0 == 0) goto L13
            r0 = r8
            Jb1 r0 = (p000.C9142Jb1) r0
            int r1 = r0.f7261i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7261i = r1
            goto L18
        L13:
            Jb1 r0 = new Jb1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f7259g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f7261i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.ArrayList r7 = r0.f7258f
            p000.AbstractC13426uh0.m34954S(r8)
            return r7
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            Lb1 r4 = new Lb1
            r5 = 0
            r4.<init>(r7, r6, r8, r5)
            r0.f7258f = r8
            r0.f7261i = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33845f(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33846g(java.util.ArrayList r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C9304Mb1
            if (r0 == 0) goto L13
            r0 = r8
            Mb1 r0 = (p000.C9304Mb1) r0
            int r1 = r0.f9424i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9424i = r1
            goto L18
        L13:
            Mb1 r0 = new Mb1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f9422g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f9424i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.ArrayList r7 = r0.f9421f
            p000.AbstractC13426uh0.m34954S(r8)
            return r7
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            Ob1 r4 = new Ob1
            r5 = 0
            r4.<init>(r6, r7, r8, r5)
            r0.f9421f = r8
            r0.f9424i = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33846g(java.util.ArrayList, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33847h(int r11, boolean r12, p000.AbstractC0017AF r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof p000.C9520Qb1
            if (r0 == 0) goto L13
            r0 = r13
            Qb1 r0 = (p000.C9520Qb1) r0
            int r1 = r0.f12549i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12549i = r1
            goto L18
        L13:
            Qb1 r0 = new Qb1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f12547g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f12549i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r11 = r0.f12546f
            p000.AbstractC13426uh0.m34954S(r13)
            goto L52
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            p000.AbstractC13426uh0.m34954S(r13)
            TE1 r5 = new TE1
            r5.<init>()
            AP r13 = p000.AbstractC0624JU.f7176a
            IO r13 = p000.ExecutorC0554IO.f6345b
            Rb1 r4 = new Rb1
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f12546f = r5
            r0.f12549i = r3
            java.lang.Object r11 = p000.AbstractC13263th0.m34711c0(r13, r4, r0)
            if (r11 != r1) goto L51
            return r1
        L51:
            r11 = r5
        L52:
            boolean r11 = r11.f14597a
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12920rb1.m33847h(int, boolean, AF):java.lang.Object");
    }
}
