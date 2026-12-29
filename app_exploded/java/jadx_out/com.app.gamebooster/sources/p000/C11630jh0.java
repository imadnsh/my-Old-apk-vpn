package p000;

import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import java.util.LinkedHashMap;

/* renamed from: jh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11630jh0 implements RemoteViewsService.RemoteViewsFactory {

    /* renamed from: a */
    public final GlanceRemoteViewsService f50232a;

    /* renamed from: b */
    public final int f50233b;

    /* renamed from: c */
    public final int f50234c;

    /* renamed from: d */
    public final String f50235d;

    public C11630jh0(GlanceRemoteViewsService glanceRemoteViewsService, int i, int i2, String str) {
        this.f50232a = glanceRemoteViewsService;
        this.f50233b = i;
        this.f50234c = i2;
        this.f50235d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r10 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31732a(p000.C11630jh0 r8, p000.C0784Lg r9, p000.AbstractC0017AF r10) {
        /*
            boolean r0 = r10 instanceof p000.C11304hh0
            if (r0 == 0) goto L13
            r0 = r10
            hh0 r0 = (p000.C11304hh0) r0
            int r1 = r0.f46504i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46504i = r1
            goto L18
        L13:
            hh0 r0 = new hh0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f46502g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f46504i
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3e
            r8 = 2
            if (r2 == r8) goto L38
            if (r2 != r4) goto L30
            p000.AbstractC13426uh0.m34954S(r10)
            return r3
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p000.AbstractC13426uh0.m34954S(r10)
            ZA0 r10 = (p000.ZA0) r10
            goto L98
        L3e:
            jh0 r8 = r0.f46501f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L8c
        L44:
            p000.AbstractC13426uh0.m34954S(r10)
            androidx.glance.appwidget.GlanceRemoteViewsService r10 = r8.f50232a
            android.appwidget.AppWidgetManager r10 = android.appwidget.AppWidgetManager.getInstance(r10)
            int r2 = r8.f50233b
            android.appwidget.AppWidgetProviderInfo r10 = r10.getAppWidgetInfo(r2)
            if (r10 == 0) goto L77
            android.content.ComponentName r10 = r10.provider
            if (r10 == 0) goto L77
            java.lang.String r10 = r10.getClassName()
            if (r10 == 0) goto L77
            java.lang.Class r10 = java.lang.Class.forName(r10)
            java.lang.reflect.Constructor r10 = r10.getDeclaredConstructor(r6)
            java.lang.Object r10 = r10.newInstance(r6)
            java.lang.String r2 = "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver"
            p000.AbstractC10379bz0.m10863o(r10, r2)
            ch0 r10 = (p000.AbstractC10488ch0) r10
            Lg0 r10 = r10.mo11123b()
            goto L78
        L77:
            r10 = r6
        L78:
            if (r10 == 0) goto L90
            wR1 r2 = p000.AbstractC13877xR1.f60376a
            ih0 r7 = new ih0
            r7.<init>(r8, r9, r10, r6)
            r0.f46501f = r8
            r0.f46504i = r5
            java.lang.Object r10 = r2.m35395a(r7, r0)
            if (r10 != r1) goto L8c
            goto La4
        L8c:
            ZA0 r10 = (p000.ZA0) r10
            if (r10 != 0) goto L98
        L90:
            a91 r9 = androidx.glance.appwidget.UnmanagedSessionReceiver.f21093a
            int r8 = r8.f50233b
            p000.C10084a91.m9224m(r8)
            r10 = r6
        L98:
            if (r10 == 0) goto La5
            r0.f46501f = r6
            r0.f46504i = r4
            java.lang.Object r8 = r10.mo8850C(r0)
            if (r8 != r1) goto La5
        La4:
            return r1
        La5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11630jh0.m31732a(jh0, Lg, AF):java.lang.Object");
    }

    /* renamed from: b */
    public final AG1 m31733b() {
        AG1 ag1;
        C0941O5 c0941o5 = GlanceRemoteViewsService.f21092a;
        int i = this.f50233b;
        int i2 = this.f50234c;
        String str = this.f50235d;
        C0941O5 c0941o52 = GlanceRemoteViewsService.f21092a;
        synchronized (c0941o52) {
            ag1 = (AG1) ((LinkedHashMap) c0941o52.f10640b).get(C0941O5.m5146p(i, i2, str));
            if (ag1 == null) {
                ag1 = AG1.f131d;
            }
        }
        return ag1;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        return m31733b().f132a.length;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        try {
            return m31733b().f132a[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return -1L;
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
        return null;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getViewAt(int i) {
        try {
            return m31733b().f133b[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return new RemoteViews(this.f50232a.getPackageName(), 2131558894);
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return m31733b().f134c;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        m31733b().getClass();
        return false;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        AbstractC13263th0.m34699T(C12505p00.f54523a, new C11141gh0(this, null));
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
        C0941O5 c0941o5 = GlanceRemoteViewsService.f21092a;
        int i = this.f50233b;
        int i2 = this.f50234c;
        String str = this.f50235d;
        C0941O5 c0941o52 = GlanceRemoteViewsService.f21092a;
        synchronized (c0941o52) {
            ((LinkedHashMap) c0941o52.f10640b).remove(C0941O5.m5146p(i, i2, str));
        }
    }
}
