package p000;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Vg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1437Vg {

    /* renamed from: a */
    public final String f16414a;

    /* renamed from: b */
    public final AtomicBoolean f16415b;

    /* renamed from: c */
    public final C7496jr f16416c;

    /* renamed from: d */
    public final AbstractC9260Lg0 f16417d;

    /* renamed from: e */
    public final C0784Lg f16418e;

    /* renamed from: f */
    public final InterfaceC7661mD f16419f;

    /* renamed from: g */
    public final InterfaceC13885xV1 f16420g;

    /* renamed from: h */
    public final boolean f16421h;

    /* renamed from: i */
    public final C9433Ol1 f16422i;

    /* renamed from: j */
    public final C9433Ol1 f16423j;

    /* renamed from: k */
    public Object f16424k;

    /* renamed from: l */
    public final C10089aB0 f16425l;

    /* renamed from: m */
    public final C11037g02 f16426m;

    public C1437Vg(AbstractC9260Lg0 abstractC9260Lg0, C0784Lg c0784Lg, Bundle bundle, int i) {
        bundle = (i & 4) != 0 ? null : bundle;
        C12447oh0 c12447oh0 = C12447oh0.f54207a;
        InterfaceC13885xV1 mo4463b = abstractC9260Lg0.mo4463b();
        this.f16414a = AbstractC13426uh0.m34973p(c0784Lg.f8804a);
        this.f16415b = new AtomicBoolean(true);
        this.f16416c = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
        this.f16417d = abstractC9260Lg0;
        this.f16418e = c0784Lg;
        this.f16419f = c12447oh0;
        this.f16420g = mo4463b;
        this.f16421h = true;
        int i2 = c0784Lg.f8804a;
        if (Integer.MIN_VALUE <= i2 && i2 < -1) {
            throw new IllegalArgumentException("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
        }
        Y81 y81 = Y81.f18282g;
        this.f16422i = new C9433Ol1(null, y81);
        this.f16423j = new C9433Ol1(bundle, y81);
        this.f16424k = C13157t00.f57499a;
        this.f16425l = AbstractC13426uh0.m34962c();
        this.f16426m = AbstractC8978Ga2.m2690d(null);
    }

    /* renamed from: a */
    public final void m7720a(Context context, Throwable th) {
        AbstractC6925S.m30752i("GlanceAppWidget", "Error in Glance App Widget", th);
        if (!this.f16421h) {
            throw th;
        }
        int i = this.f16418e.f8804a;
        this.f16417d.getClass();
        AppWidgetManager.getInstance(context).updateAppWidget(i, new RemoteViews(context.getPackageName(), 2131558809));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|(1:(1:(4:19|20|21|22)(1:(2:13|14)(3:16|17|18)))(1:23))(2:52|(2:54|55)(3:56|(1:58)|36))|24|25|26|27|28|(4:30|(1:32)|33|34)(3:37|38|39)))|59|6|(0)(0)|24|25|26|27|28|(0)(0)|(3:(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ea, code lost:
    
        if (r15.m8187b(r5) == r6) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0130, code lost:
    
        r5.f12580f = null;
        r5.f12581g = null;
        r5.f12582h = null;
        r5.f12585k = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013c, code lost:
    
        if (r15.m8187b(r5) != r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
    
        r7.m7720a(r12, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
    
        r5.f12580f = null;
        r5.f12581g = null;
        r5.f12582h = null;
        r5.f12585k = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0119, code lost:
    
        if (r15.m8187b(r5) != r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011d, code lost:
    
        r5.f12580f = r0;
        r5.f12581g = null;
        r5.f12582h = null;
        r5.f12585k = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0129, code lost:
    
        if (r15.m8187b(r5) != r6) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7 A[Catch: all -> 0x00d7, CancellationException -> 0x0130, TryCatch #3 {CancellationException -> 0x0130, all -> 0x00d7, blocks: (B:26:0x009a, B:28:0x009f, B:30:0x00a7, B:32:0x00d1, B:33:0x00d9, B:38:0x00f2, B:39:0x0109), top: B:25:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7721b(android.content.Context r19, p000.AbstractC0565IZ r20, p000.AbstractC0017AF r21) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1437Vg.m7721b(android.content.Context, IZ, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7722c(android.content.Context r8, java.lang.Object r9, p000.AbstractC0017AF r10) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1437Vg.m7722c(android.content.Context, java.lang.Object, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|(1:(1:(5:11|12|13|14|(2:16|17)(5:19|20|(1:22)|24|25))(2:27|28))(6:29|30|20|(0)|24|25))(4:31|32|14|(0)(0))))|34|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if (r5.m7722c(r2, r10, r0) == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[Catch: ClosedReceiveChannelException -> 0x008f, TRY_LEAVE, TryCatch #0 {ClosedReceiveChannelException -> 0x008f, blocks: (B:12:0x002e, B:14:0x0058, B:20:0x006f, B:22:0x0077, B:30:0x0046, B:32:0x004d), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008c -> B:13:0x0031). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7723d(android.content.Context r8, p000.C1991c3 r9, p000.AbstractC0017AF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.C11429iR1
            if (r0 == 0) goto L13
            r0 = r10
            iR1 r0 = (p000.C11429iR1) r0
            int r1 = r0.f47111l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47111l = r1
            goto L18
        L13:
            iR1 r0 = new iR1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f47109j
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f47111l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            er r8 = r0.f47108i
            kotlin.jvm.functions.Function1 r9 = r0.f47107h
            android.content.Context r2 = r0.f47106g
            Vg r5 = r0.f47105f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
        L31:
            r10 = r2
            r2 = r8
            r8 = r10
            r10 = r5
            goto L58
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            er r8 = r0.f47108i
            kotlin.jvm.functions.Function1 r9 = r0.f47107h
            android.content.Context r2 = r0.f47106g
            Vg r5 = r0.f47105f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            goto L6f
        L4a:
            p000.AbstractC13426uh0.m34954S(r10)
            jr r10 = r7.f16416c     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r10.getClass()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            er r2 = new er     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r2.<init>(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r10 = r7
        L58:
            r0.f47105f = r10     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47106g = r8     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47107h = r9     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47108i = r2     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47111l = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            java.lang.Object r5 = r2.m29205a(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            if (r5 != r1) goto L69
            goto L8e
        L69:
            r6 = r2
            r2 = r8
            r8 = r6
            r6 = r5
            r5 = r10
            r10 = r6
        L6f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            boolean r10 = r10.booleanValue()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            if (r10 == 0) goto L8f
            java.lang.Object r10 = r8.m29206c()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r9.invoke(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47105f = r5     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47106g = r2     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47107h = r9     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47108i = r8     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            r0.f47111l = r3     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            java.lang.Object r10 = r5.m7722c(r2, r10, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L8f
            if (r10 != r1) goto L31
        L8e:
            return r1
        L8f:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1437Vg.m7723d(android.content.Context, c3, AF):java.lang.Object");
    }

    /* renamed from: e */
    public final Object m7724e(Object obj, AbstractC0017AF abstractC0017AF) {
        Object mo30058b = this.f16416c.mo30058b(abstractC0017AF, obj);
        return mo30058b == EnumC1281TG.f14601a ? mo30058b : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7725f(p000.AbstractC0017AF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.C1371Ug
            if (r0 == 0) goto L13
            r0 = r6
            Ug r0 = (p000.C1371Ug) r0
            int r1 = r0.f15634i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15634i = r1
            goto L18
        L13:
            Ug r0 = new Ug
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f15632g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f15634i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Pg r0 = r0.f15631f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r6)
            Pg r6 = new Pg
            aB0 r2 = new aB0
            aB0 r4 = r5.f16425l
            r2.<init>(r4)
            r6.<init>(r2)
            r0.f15631f = r6
            r0.f15634i = r3
            java.lang.Object r0 = r5.m7724e(r6, r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = r6
        L4c:
            aB0 r6 = r0.f11743a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1437Vg.m7725f(AF):java.lang.Object");
    }
}
