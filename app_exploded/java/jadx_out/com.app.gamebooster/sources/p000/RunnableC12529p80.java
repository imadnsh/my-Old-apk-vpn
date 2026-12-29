package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.StrictMode;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import androidx.work.Worker;
import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.PackageHandler;
import com.adjust.sdk.PurchaseVerificationHandler;
import com.adjust.sdk.ResponseData;
import com.adjust.sdk.scheduler.SingleThreadCachedScheduler;
import com.facebook.react.bridge.Promise;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.common.util.concurrent.ListenableFuture;
import com.shopify.reactnative.skia.PlatformContext;
import com.speedchecker.android.sdk.Models.Passive.PCellInfo;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.INetworkTypeCallback;
import com.speedchecker.android.sdk.Public.Model.YouTubeTestResult;
import com.speedchecker.android.sdk.Public.YouTubeTestListener;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: p80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC12529p80 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54598a;

    /* renamed from: b */
    public Object f54599b;

    /* renamed from: c */
    public final Object f54600c;

    public /* synthetic */ RunnableC12529p80(int i, Object obj, Object obj2) {
        this.f54598a = i;
        this.f54600c = obj;
        this.f54599b = obj2;
    }

    /* renamed from: a */
    private final void m33141a() {
        List list;
        boolean z;
        List list2;
        List list3;
        Runnable runnable;
        List list4;
        ((SingleThreadCachedScheduler) this.f54600c).tryExecuteRunnable((Runnable) this.f54599b);
        while (true) {
            list = ((SingleThreadCachedScheduler) this.f54600c).queue;
            synchronized (list) {
                try {
                    SingleThreadCachedScheduler singleThreadCachedScheduler = (SingleThreadCachedScheduler) this.f54600c;
                    z = singleThreadCachedScheduler.isTeardown;
                    if (z) {
                        return;
                    }
                    list2 = singleThreadCachedScheduler.queue;
                    boolean isEmpty = list2.isEmpty();
                    SingleThreadCachedScheduler singleThreadCachedScheduler2 = (SingleThreadCachedScheduler) this.f54600c;
                    if (isEmpty) {
                        singleThreadCachedScheduler2.isThreadProcessing = false;
                        return;
                    }
                    list3 = singleThreadCachedScheduler2.queue;
                    runnable = (Runnable) list3.get(0);
                    list4 = ((SingleThreadCachedScheduler) this.f54600c).queue;
                    list4.remove(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((SingleThreadCachedScheduler) this.f54600c).tryExecuteRunnable(runnable);
        }
    }

    /* renamed from: b */
    private final void m33142b() {
        C12655pv2 c12655pv2;
        C12971rs1 c12971rs1 = ((F42) this.f54600c).f3957a.f19694f;
        String str = (String) this.f54599b;
        synchronized (c12971rs1.f56509k) {
            try {
                Av2 m33983c = c12971rs1.m33983c(str);
                c12655pv2 = m33983c != null ? m33983c.f675d : null;
            } finally {
            }
        }
        if (c12655pv2 == null || !c12655pv2.m33447b()) {
            return;
        }
        synchronized (((F42) this.f54600c).f3959c) {
            ((F42) this.f54600c).f3962f.put(Xo2.m8272a(c12655pv2), c12655pv2);
            F42 f42 = (F42) this.f54600c;
            ((F42) this.f54600c).f3963g.put(Xo2.m8272a(c12655pv2), Ju2.m3930a(f42.f3964h, c12655pv2, ((C10859ev2) f42.f3958b).f44477b, f42));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0024, B:10:0x0038, B:12:0x005e, B:15:0x0078, B:17:0x007f, B:18:0x0081, B:20:0x0085, B:21:0x0087, B:27:0x0092, B:32:0x00ad, B:35:0x00c0, B:37:0x00ca, B:39:0x00d0, B:41:0x00de, B:42:0x018d, B:44:0x0199, B:47:0x01a6, B:49:0x01b6, B:51:0x01bc, B:53:0x01ca, B:55:0x01dd, B:57:0x01e3, B:59:0x01ee, B:62:0x01fa, B:63:0x0200, B:65:0x0206, B:67:0x0211, B:70:0x021d, B:71:0x0223, B:73:0x0229, B:75:0x0234, B:81:0x0240, B:84:0x01d4, B:89:0x00ef, B:91:0x00f9, B:93:0x00ff, B:95:0x010b, B:96:0x011a, B:98:0x0128, B:100:0x012e, B:102:0x0148, B:103:0x0138, B:105:0x013e, B:107:0x0156, B:109:0x0160, B:111:0x0166, B:113:0x0180, B:114:0x0170, B:116:0x0176, B:123:0x004a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0 A[Catch: Exception -> 0x0019, TRY_ENTER, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0024, B:10:0x0038, B:12:0x005e, B:15:0x0078, B:17:0x007f, B:18:0x0081, B:20:0x0085, B:21:0x0087, B:27:0x0092, B:32:0x00ad, B:35:0x00c0, B:37:0x00ca, B:39:0x00d0, B:41:0x00de, B:42:0x018d, B:44:0x0199, B:47:0x01a6, B:49:0x01b6, B:51:0x01bc, B:53:0x01ca, B:55:0x01dd, B:57:0x01e3, B:59:0x01ee, B:62:0x01fa, B:63:0x0200, B:65:0x0206, B:67:0x0211, B:70:0x021d, B:71:0x0223, B:73:0x0229, B:75:0x0234, B:81:0x0240, B:84:0x01d4, B:89:0x00ef, B:91:0x00f9, B:93:0x00ff, B:95:0x010b, B:96:0x011a, B:98:0x0128, B:100:0x012e, B:102:0x0148, B:103:0x0138, B:105:0x013e, B:107:0x0156, B:109:0x0160, B:111:0x0166, B:113:0x0180, B:114:0x0170, B:116:0x0176, B:123:0x004a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0199 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0024, B:10:0x0038, B:12:0x005e, B:15:0x0078, B:17:0x007f, B:18:0x0081, B:20:0x0085, B:21:0x0087, B:27:0x0092, B:32:0x00ad, B:35:0x00c0, B:37:0x00ca, B:39:0x00d0, B:41:0x00de, B:42:0x018d, B:44:0x0199, B:47:0x01a6, B:49:0x01b6, B:51:0x01bc, B:53:0x01ca, B:55:0x01dd, B:57:0x01e3, B:59:0x01ee, B:62:0x01fa, B:63:0x0200, B:65:0x0206, B:67:0x0211, B:70:0x021d, B:71:0x0223, B:73:0x0229, B:75:0x0234, B:81:0x0240, B:84:0x01d4, B:89:0x00ef, B:91:0x00f9, B:93:0x00ff, B:95:0x010b, B:96:0x011a, B:98:0x0128, B:100:0x012e, B:102:0x0148, B:103:0x0138, B:105:0x013e, B:107:0x0156, B:109:0x0160, B:111:0x0166, B:113:0x0180, B:114:0x0170, B:116:0x0176, B:123:0x004a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bc A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0024, B:10:0x0038, B:12:0x005e, B:15:0x0078, B:17:0x007f, B:18:0x0081, B:20:0x0085, B:21:0x0087, B:27:0x0092, B:32:0x00ad, B:35:0x00c0, B:37:0x00ca, B:39:0x00d0, B:41:0x00de, B:42:0x018d, B:44:0x0199, B:47:0x01a6, B:49:0x01b6, B:51:0x01bc, B:53:0x01ca, B:55:0x01dd, B:57:0x01e3, B:59:0x01ee, B:62:0x01fa, B:63:0x0200, B:65:0x0206, B:67:0x0211, B:70:0x021d, B:71:0x0223, B:73:0x0229, B:75:0x0234, B:81:0x0240, B:84:0x01d4, B:89:0x00ef, B:91:0x00f9, B:93:0x00ff, B:95:0x010b, B:96:0x011a, B:98:0x0128, B:100:0x012e, B:102:0x0148, B:103:0x0138, B:105:0x013e, B:107:0x0156, B:109:0x0160, B:111:0x0166, B:113:0x0180, B:114:0x0170, B:116:0x0176, B:123:0x004a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a2  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m33143c() {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC12529p80.m33143c():void");
    }

    /* renamed from: d */
    private final void m33144d() {
        try {
            if (((Rw2) this.f54600c).f13537c == -1) {
                ((Rw2) this.f54600c).f13537c = System.currentTimeMillis();
            }
            for (PState pState : (PState[]) this.f54599b) {
                if (!((Rw2) this.f54600c).f13539e.containsKey(Integer.valueOf(pState.subscriptionId)) || ((Rw2) this.f54600c).f13539e.get(Integer.valueOf(pState.subscriptionId)) == null) {
                    ((Rw2) this.f54600c).f13539e.put(Integer.valueOf(pState.subscriptionId), new C11191gx2());
                }
                C11191gx2 c11191gx2 = (C11191gx2) ((Rw2) this.f54600c).f13539e.get(Integer.valueOf(pState.subscriptionId));
                int i = pState.lServiceState;
                c11191gx2.getClass();
                if (i != Integer.MAX_VALUE) {
                    if (c11191gx2.f45952f != i && i == 1) {
                        c11191gx2.f45947a++;
                    }
                    if (i == 0) {
                        c11191gx2.f45949c++;
                    } else if (i == 1) {
                        c11191gx2.f45948b++;
                    } else if (i == 2) {
                        c11191gx2.f45950d++;
                    } else if (i == 3) {
                        c11191gx2.f45951e++;
                    }
                    c11191gx2.f45952f = i;
                }
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0016, B:7:0x001f, B:9:0x0033, B:12:0x005d, B:14:0x0078, B:15:0x007a, B:17:0x007e, B:18:0x0080, B:45:0x00e5, B:49:0x00f0, B:53:0x00fb, B:57:0x0106, B:58:0x010b, B:62:0x0115, B:63:0x011a, B:67:0x0124, B:68:0x0129, B:72:0x0133, B:73:0x0138, B:77:0x0142, B:95:0x0191, B:99:0x019c, B:103:0x01a7, B:107:0x01b2, B:112:0x01bf, B:116:0x01ca, B:120:0x01d5, B:124:0x01e0, B:125:0x01e5, B:129:0x01f7, B:130:0x01fc, B:134:0x020e, B:141:0x0184, B:144:0x0175, B:147:0x0166, B:150:0x0157, B:153:0x00d9, B:156:0x00ca, B:159:0x00bb, B:162:0x00ac, B:165:0x0049), top: B:4:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0016, B:7:0x001f, B:9:0x0033, B:12:0x005d, B:14:0x0078, B:15:0x007a, B:17:0x007e, B:18:0x0080, B:45:0x00e5, B:49:0x00f0, B:53:0x00fb, B:57:0x0106, B:58:0x010b, B:62:0x0115, B:63:0x011a, B:67:0x0124, B:68:0x0129, B:72:0x0133, B:73:0x0138, B:77:0x0142, B:95:0x0191, B:99:0x019c, B:103:0x01a7, B:107:0x01b2, B:112:0x01bf, B:116:0x01ca, B:120:0x01d5, B:124:0x01e0, B:125:0x01e5, B:129:0x01f7, B:130:0x01fc, B:134:0x020e, B:141:0x0184, B:144:0x0175, B:147:0x0166, B:150:0x0157, B:153:0x00d9, B:156:0x00ca, B:159:0x00bb, B:162:0x00ac, B:165:0x0049), top: B:4:0x0016 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m33145e() {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC12529p80.m33145e():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f54599b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        p000.ExecutorC14199zQ1.f61825f.m36307a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f54599b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r10.f54599b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m33146f() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f54600c     // Catch: java.lang.Throwable -> L58
            zQ1 r2 = (p000.ExecutorC14199zQ1) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f61827b     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f54600c     // Catch: java.lang.Throwable -> L20
            zQ1 r0 = (p000.ExecutorC14199zQ1) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f61828c     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L46
        L20:
            r0 = move-exception
            goto L81
        L22:
            long r6 = r0.f61829d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f61829d = r6     // Catch: java.lang.Throwable -> L20
            r0.f61828c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f54600c     // Catch: java.lang.Throwable -> L20
            zQ1 r4 = (p000.ExecutorC14199zQ1) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f61827b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f54599b = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f54600c     // Catch: java.lang.Throwable -> L20
            zQ1 r0 = (p000.ExecutorC14199zQ1) r0     // Catch: java.lang.Throwable -> L20
            r0.f61828c = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f54599b     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
        L55:
            r10.f54599b = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L83
        L5a:
            r0 = move-exception
            goto L7e
        L5c:
            r3 = move-exception
            zM0 r4 = p000.ExecutorC14199zQ1.f61825f     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Logger r4 = r4.m36307a()     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.f54599b     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7e:
            r10.f54599b = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L81:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L83:
            if (r1 == 0) goto L8c
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC12529p80.m33146f():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.f54598a) {
            case 0:
                C13758wj0 m35497a = C13758wj0.m35497a();
                m35497a.getClass();
                AbstractC10992fl2.m29623a();
                m35497a.f59907d.set(true);
                ((ViewTreeObserverOnDrawListenerC12692q80) this.f54600c).f55326b.f55975b = true;
                ((ViewTreeObserverOnDrawListenerC12692q80) this.f54600c).f55325a.getViewTreeObserver().removeOnDrawListener((ViewTreeObserverOnDrawListenerC12692q80) this.f54599b);
                ((ViewTreeObserverOnDrawListenerC12692q80) this.f54600c).f55326b.f55974a.clear();
                return;
            case 1:
                ThreadFactoryC14077yh0 threadFactoryC14077yh0 = (ThreadFactoryC14077yh0) this.f54600c;
                if (threadFactoryC14077yh0.f61336d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f54599b).run();
                    return;
                } catch (Throwable th) {
                    threadFactoryC14077yh0.f61335c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        AbstractC6925S.m30752i("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
            case 2:
                break;
            case 3:
                RunnableC0649Ji runnableC0649Ji = (RunnableC0649Ji) this.f54600c;
                Object obj = this.f54599b;
                if (runnableC0649Ji.f7356c.get()) {
                    runnableC0649Ji.f7359f.dispatchOnCancelled(runnableC0649Ji, obj);
                } else {
                    runnableC0649Ji.f7359f.dispatchOnLoadComplete(runnableC0649Ji, obj);
                }
                runnableC0649Ji.f7355b = 3;
                return;
            case 4:
                ((PackageHandler) this.f54600c).addI((ActivityPackage) this.f54599b);
                return;
            case 5:
                ((PackageHandler) this.f54600c).sendNextI(((ResponseData) this.f54599b).continueIn);
                return;
            case 6:
                ((PlatformContext) this.f54600c).f41247a.handleException(new Exception((String) this.f54599b));
                return;
            case 7:
                ((PurchaseVerificationHandler) this.f54600c).sendPurchaseVerificationPackageI((ActivityPackage) this.f54599b);
                return;
            case 8:
                ((C9897Xb0) this.f54599b).accept(this.f54600c);
                return;
            case 9:
                ((C7770nu) this.f54600c).m32855C((U20) this.f54599b);
                return;
            case 10:
                try {
                    m33146f();
                    return;
                } catch (Error e) {
                    synchronized (((ExecutorC14199zQ1) this.f54600c).f61827b) {
                        ((ExecutorC14199zQ1) this.f54600c).f61828c = 1;
                        throw e;
                    }
                }
            case 11:
                try {
                    ((Runnable) this.f54600c).run();
                    synchronized (((DQ1) this.f54599b).f2667e) {
                        ((DQ1) this.f54599b).m1509a();
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (((DQ1) this.f54599b).f2667e) {
                        ((DQ1) this.f54599b).m1509a();
                        throw th2;
                    }
                }
            case 12:
                m33141a();
                return;
            case 13:
                Dn2 dn2 = ((SwipeDismissBehavior) this.f54600c).f26963a;
                if (dn2 == null || !dn2.m1629g()) {
                    return;
                }
                ((View) this.f54599b).postOnAnimation(this);
                return;
            case 14:
                m33142b();
                return;
            case 15:
                C14213zX1 c14213zX1 = (C14213zX1) this.f54599b;
                C13177t62 c13177t62 = (C13177t62) c14213zX1.f61867a;
                try {
                    if (c13177t62.m34579g(((Callable) this.f54600c).call())) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused) {
                    if (!c13177t62.m34578f()) {
                        throw new IllegalStateException("Cannot cancel a completed task.");
                    }
                    return;
                } catch (Exception e2) {
                    c14213zX1.m36328b(e2);
                    return;
                }
            case 16:
                C12755qa2 c12755qa2 = ((C12592pa2) this.f54600c).f54922c;
                Pair pair = (Pair) this.f54599b;
                AbstractC7491jm abstractC7491jm = (AbstractC7491jm) pair.first;
                InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) pair.second;
                ((C0249Dm) interfaceC13623vs1).f2889c.mo3607a(interfaceC13623vs1, "ThrottlingProducer", null);
                c12755qa2.f55673a.mo1850b(new C12592pa2(c12755qa2, abstractC7491jm), interfaceC13623vs1);
                return;
            case 17:
                C13390uS1 c13390uS1 = ((Ch2) this.f54600c).f2158d;
                C10909fC1 c10909fC1 = (C10909fC1) this.f54599b;
                c13390uS1.getClass();
                c13390uS1.f58454c.m3989p();
                int i2 = c10909fC1.f44793a;
                c13390uS1.f58452a.put(i2, c10909fC1);
                c13390uS1.f58453b.put(i2, true);
                return;
            case 18:
                View view = (View) this.f54599b;
                Uo2 uo2 = (Uo2) this.f54600c;
                Promise promise = uo2.f15738i;
                int i3 = uo2.f15732c;
                String str = uo2.f15737h;
                try {
                    So2 so2 = new So2(Uo2.f15727n);
                    so2.m6789g(Math.min(view.getHeight() * view.getWidth() * 4, 32));
                    Uo2.f15727n = so2.m6788e();
                    if ("tmpfile".equals(str) && -1 == i3) {
                        Uo2.m7412c(uo2, view);
                        return;
                    }
                    if (!"tmpfile".equals(str) || -1 == i3) {
                        if (!"base64".equals(str) && !"zip-base64".equals(str)) {
                            if ("data-uri".equals(str)) {
                                Uo2.m7411b(uo2, view);
                                return;
                            }
                            return;
                        }
                        Uo2.m7410a(uo2, view);
                        return;
                    }
                    File file = uo2.f15736g;
                    FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                    try {
                        uo2.m7421g(view, m31041k);
                        m31041k.close();
                        promise.resolve(Uri.fromFile(file).toString());
                        return;
                    } catch (Throwable th3) {
                        m31041k.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    byte[] bArr = Uo2.f15727n;
                    AbstractC6925S.m30752i("Uo2", "Failed to capture view snapshot", th4);
                    promise.reject("E_UNABLE_TO_SNAPSHOT", "Failed to capture view snapshot: " + (th4.getMessage() != null ? th4.getMessage() : th4.toString()), th4);
                    return;
                }
            case 19:
                if (((Qu2) this.f54600c).f12772a.f19765a instanceof C0199D0) {
                    return;
                }
                try {
                    C13574vc0 c13574vc0 = (C13574vc0) ((C12246nS1) this.f54599b).get();
                    if (c13574vc0 == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((Qu2) this.f54600c).f12774c.f55189c + ") but did not provide ForegroundInfo");
                    }
                    C13996y80.m35989h().m35991e(Qu2.f12771g, "Updating notification for " + ((Qu2) this.f54600c).f12774c.f55189c);
                    Qu2 qu2 = (Qu2) this.f54600c;
                    C12246nS1 c12246nS1 = qu2.f12772a;
                    Su2 su2 = qu2.f12776e;
                    Context context = qu2.f12773b;
                    UUID id = qu2.f12775d.getId();
                    su2.getClass();
                    C12246nS1 c12246nS12 = new C12246nS1();
                    su2.f14226a.m35079a(new Ru2(su2, c12246nS12, id, c13574vc0, context));
                    c12246nS1.m32704j(c12246nS12);
                    return;
                } catch (Throwable th5) {
                    ((Qu2) this.f54600c).f12772a.m32703i(th5);
                    return;
                }
            case 20:
                C12246nS1 c12246nS13 = (C12246nS1) this.f54599b;
                try {
                    c12246nS13.m32702h(((Worker) this.f54600c).getForegroundInfo());
                    return;
                } catch (Throwable th6) {
                    c12246nS13.m32703i(th6);
                    return;
                }
            case 21:
                if (((Av2) this.f54600c).f688q.f19765a instanceof C0199D0) {
                    return;
                }
                try {
                    ((ListenableFuture) this.f54599b).get();
                    C13996y80.m35989h().m35991e(Av2.f671s, "Starting work for " + ((Av2) this.f54600c).f675d.f55189c);
                    Av2 av2 = (Av2) this.f54600c;
                    av2.f688q.m32704j(av2.f676e.startWork());
                    return;
                } catch (Throwable th7) {
                    ((Av2) this.f54600c).f688q.m32703i(th7);
                    return;
                }
            case 22:
                String str2 = (String) this.f54599b;
                Av2 av22 = (Av2) this.f54600c;
                try {
                    try {
                        AP0 ap0 = (AP0) av22.f688q.get();
                        if (ap0 == null) {
                            C13996y80.m35989h().m35992f(Av2.f671s, av22.f675d.f55189c + " returned a null result. Treating it as a failure.");
                        } else {
                            C13996y80.m35989h().m35991e(Av2.f671s, av22.f675d.f55189c + " returned a " + ap0 + ".");
                            av22.f678g = ap0;
                        }
                    } finally {
                        av22.m376c();
                    }
                } catch (InterruptedException e3) {
                    e = e3;
                    C13996y80.m35989h().m35993g(Av2.f671s, str2 + " failed because it threw an exception/error", e);
                } catch (CancellationException e4) {
                    C13996y80 m35989h = C13996y80.m35989h();
                    String str3 = Av2.f671s;
                    String str4 = str2 + " was cancelled";
                    if (m35989h.f60941b <= 4) {
                        Log.i(str3, str4, e4);
                    }
                } catch (ExecutionException e5) {
                    e = e5;
                    C13996y80.m35989h().m35993g(Av2.f671s, str2 + " failed because it threw an exception/error", e);
                }
                av22.m376c();
                return;
            case 23:
                m33143c();
                return;
            case 24:
                try {
                    Looper.prepare();
                    C10381bz2 m10882t = C10381bz2.m10882t();
                    Context context2 = (Context) this.f54599b;
                    m10882t.getClass();
                    TelephonyManager m10876A = C10381bz2.m10876A(context2);
                    m10876A.listen(new C13147sw2(this, m10876A, i), 1);
                    Looper.loop();
                    return;
                } catch (Exception e6) {
                    EDebug.m27040l(e6);
                    return;
                }
            case 25:
                YouTubeTestListener youTubeTestListener = (YouTubeTestListener) this.f54600c;
                Context context3 = (Context) this.f54599b;
                try {
                    String m6526c = Rx2.m6526c(context3, "PAGELOADWPTCEF|url=http://probeapilogger.speedcheckerapi.com/YoutubeVideoTestAndroid.html?v=kTJczUoc26U|script=H4sIAAAAAAAEAIWUy07DMBBF1yDxD2bT2KpUsa+ygDRSeUhAW4FYusmktTBO5NipKui/k4cb3OCku3jmzj1jZ2ycaBEplgpM0PfV5UVBJZKQa66Qj7yfPJIsU4s64H+kWuk1eNNSxxKEsdpnkCa4YDGk9zOCrv2yRosYEiYg9ggajVCbJWXVhbEeV94m4XtojMx31znjdA/yncVq2+NuK/4RrGRNsdZu0hzYZqsGUUbSw2qyFqwJuGhrGn2+asqZ2g8AbZWTaQlarBUryc6dDu6xJlXTUBee1E02oAItJQi1Yl9AUOVynCGv7vCkxehPa51KxwWTaS9spiWtvM+SYiPsYI71Q4zbgjJO1xzMoT1BATw/S6TOsg7f7d10c2h/jmkpV2n2Vl0FF7tN4oTyHEjfUDW39cxMGVFnpE6zzezsmIjT3WT5EoazYB4Gj+Hi+e4hDFaTJZiXATcOdUcSlJbCvCFl4EDKvRYpi/FNlf8FN5eA4nAEAAA=|getDomains=1|afterFrameLoadTimeout=15000");
                    EDebug.m27038l("BaseProbe:youTubeTestResult: result str -> " + m6526c);
                    if (m6526c.contains("ERROR")) {
                        youTubeTestListener.onError("Error during the test");
                        return;
                    }
                    YouTubeTestResult youTubeTestResult = new YouTubeTestResult(m6526c);
                    ArrayList arrayList = new ArrayList();
                    for (PState pState : PState.getPStatePerSIMList(context3)) {
                        pState.generateNewState(context3);
                        arrayList.add(pState.getSCellInfo());
                    }
                    youTubeTestResult.setCellInfoList(arrayList);
                    EDebug.m27038l("BaseProbe:youTubeTestResult: " + youTubeTestResult);
                    youTubeTestListener.onResult(youTubeTestResult);
                    return;
                } catch (Exception e7) {
                    EDebug.m27040l(e7);
                    youTubeTestListener.onError("FATAL ERROR: " + e7.getMessage());
                    return;
                }
            case 26:
                Context context4 = (Context) this.f54599b;
                C10381bz2.m10882t().getClass();
                ((INetworkTypeCallback) this.f54600c).onComplete(Sw2.m6820E(context4, (TelephonyManager) context4.getSystemService("phone")));
                return;
            case 27:
                m33144d();
                return;
            case 28:
                m33145e();
                return;
            default:
                Context context5 = (Context) this.f54599b;
                while (!Thread.interrupted()) {
                    try {
                        C10381bz2.m10882t().getClass();
                        Rw2.m6505d(PCellInfo.getCellListSupportBGAndroid10(context5, C10381bz2.m10876A(context5)), (SparseIntArray) this.f54600c);
                        Thread.sleep(1000L);
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f54599b).run();
            } catch (Throwable th8) {
                AbstractC1609YI.m8535q(C12505p00.f54523a, th8);
            }
            Runnable m31483k0 = ((C11585jO0) this.f54600c).m31483k0();
            if (m31483k0 == null) {
                return;
            }
            try {
                this.f54599b = m31483k0;
                i++;
                if (i >= 16) {
                    C11585jO0 c11585jO0 = (C11585jO0) this.f54600c;
                    if (AbstractC12602pe0.m33347V(c11585jO0.f49977c, c11585jO0)) {
                        C11585jO0 c11585jO02 = (C11585jO0) this.f54600c;
                        AbstractC12602pe0.m33346U(c11585jO02.f49977c, c11585jO02, this);
                        return;
                    }
                }
            } catch (Throwable th9) {
                C11585jO0 c11585jO03 = (C11585jO0) this.f54600c;
                synchronized (c11585jO03.f49980f) {
                    C11585jO0.f49975g.decrementAndGet(c11585jO03);
                    throw th9;
                }
            }
        }
    }

    public String toString() {
        switch (this.f54598a) {
            case 10:
                Runnable runnable = (Runnable) this.f54599b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((ExecutorC14199zQ1) this.f54600c).f61828c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC12529p80(Object obj, boolean z, Object obj2, int i) {
        this.f54598a = i;
        this.f54599b = obj;
        this.f54600c = obj2;
    }

    public RunnableC12529p80(ExecutorC14199zQ1 executorC14199zQ1) {
        this.f54598a = 10;
        this.f54600c = executorC14199zQ1;
    }

    public RunnableC12529p80(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.f54598a = 13;
        this.f54600c = swipeDismissBehavior;
        this.f54599b = view;
    }
}
