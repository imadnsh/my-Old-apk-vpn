package p000;

import android.content.Context;

/* renamed from: q6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7937q6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55307a;

    /* renamed from: b */
    public final /* synthetic */ Context f55308b;

    public /* synthetic */ RunnableC7937q6(Context context, int i) {
        this.f55307a = i;
        this.f55308b = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r2 != null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            int r0 = r11.f55307a
            switch(r0) {
                case 0: goto Lbb;
                case 1: goto L36;
                case 2: goto L1a;
                case 3: goto Lb;
                default: goto L5;
            }
        L5:
            android.content.Context r0 = r11.f55308b
            com.applovin.impl.AbstractC2604i1.m12545c(r0)
            return
        Lb:
            Eh r0 = new Eh
            r1 = 2
            r0.<init>(r1)
            a91 r1 = p000.AbstractC0677K8.f7684m
            r2 = 0
            android.content.Context r3 = r11.f55308b
            p000.AbstractC0677K8.m4011F0(r3, r0, r1, r2)
            return
        L1a:
            java.util.concurrent.ThreadPoolExecutor r4 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r10 = new java.util.concurrent.LinkedBlockingQueue
            r10.<init>()
            r5 = 0
            r6 = 1
            r7 = 0
            r4.<init>(r5, r6, r7, r9, r10)
            q6 r0 = new q6
            r1 = 3
            android.content.Context r2 = r11.f55308b
            r0.<init>(r2, r1)
            r4.execute(r0)
            return
        L36:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 33
            if (r0 < r2) goto Lb8
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.String r4 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            android.content.Context r5 = r11.f55308b
            r3.<init>(r5, r4)
            android.content.pm.PackageManager r4 = r5.getPackageManager()
            int r4 = r4.getComponentEnabledSetting(r3)
            if (r4 == r1) goto Lb8
            java.lang.String r4 = "locale"
            if (r0 < r2) goto L8f
            gi r0 = p000.AbstractC1966bf.f21914g
            r0.getClass()
            Wh r2 = new Wh
            r2.<init>(r0)
        L5e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            bf r0 = (p000.AbstractC1966bf) r0
            if (r0 == 0) goto L5e
            of r0 = (p000.LayoutInflaterFactory2C7823of) r0
            android.content.Context r0 = r0.f54164k
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r0.getSystemService(r4)
            goto L7e
        L7d:
            r0 = 0
        L7e:
            if (r0 == 0) goto L94
            android.os.LocaleList r0 = p000.AbstractC1769af.m9306a(r0)
            LQ0 r2 = new LQ0
            MQ0 r6 = new MQ0
            r6.<init>(r0)
            r2.<init>(r6)
            goto L96
        L8f:
            LQ0 r2 = p000.AbstractC1966bf.f21910c
            if (r2 == 0) goto L94
            goto L96
        L94:
            LQ0 r2 = p000.LQ0.f8683b
        L96:
            MQ0 r0 = r2.f8684a
            android.os.LocaleList r0 = r0.f9321a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb1
            java.lang.String r0 = p000.AbstractC13263th0.m34697R(r5)
            java.lang.Object r2 = r5.getSystemService(r4)
            if (r2 == 0) goto Lb1
            android.os.LocaleList r0 = p000.AbstractC1699Ze.m9024a(r0)
            p000.AbstractC1769af.m9307b(r2, r0)
        Lb1:
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            r0.setComponentEnabledSetting(r3, r1, r1)
        Lb8:
            p000.AbstractC1966bf.f21913f = r1
            return
        Lbb:
            android.content.Context r0 = r11.f55308b
            com.adjust.sdk.AdjustInstance.m11329c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC7937q6.run():void");
    }
}
