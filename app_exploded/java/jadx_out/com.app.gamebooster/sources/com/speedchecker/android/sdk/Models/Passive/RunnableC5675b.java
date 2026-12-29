package com.speedchecker.android.sdk.Models.Passive;

/* renamed from: com.speedchecker.android.sdk.Models.Passive.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC5675b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ PState f41262a;

    public RunnableC5675b(PState pState) {
        this.f41262a = pState;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[EDGE_INSN: B:15:0x003b->B:16:0x003b BREAK  A[LOOP:0: B:2:0x0002->B:25:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:2:0x0002->B:25:?, LOOP_END, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            com.speedchecker.android.sdk.Models.Passive.PState r0 = r11.f41262a
        L2:
            r1 = 0
            r2 = 0
            boolean r3 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            if (r3 != 0) goto L3b
            r3 = 1000(0x3e8, double:4.94E-321)
            p000.Sw2.m6848m(r3)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            long r5 = com.speedchecker.android.sdk.Models.Passive.PState.access$500(r0)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            long r3 = r3 - r5
            r5 = 30000(0x7530, float:4.2039E-41)
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = r2
        L22:
            if (r3 != 0) goto L36
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            long r9 = com.speedchecker.android.sdk.Models.Passive.PState.access$400(r0)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            long r7 = r7 - r9
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 < 0) goto L39
            goto L36
        L32:
            r3 = move-exception
            goto L82
        L34:
            r3 = move-exception
            goto L5d
        L36:
            r0.resetSignals()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
        L39:
            if (r3 == 0) goto L2
        L3b:
            android.telephony.TelephonyManager r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            if (r3 == 0) goto L81
            android.telephony.PhoneStateListener r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            if (r3 == 0) goto L81
            android.telephony.TelephonyManager r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            android.telephony.PhoneStateListener r4 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            r3.listen(r4, r2)
            com.speedchecker.android.sdk.Models.Passive.PState.access$702(r0, r1)
            android.os.Looper[] r0 = r0.listenersLooperForPState
            r0 = r0[r2]
            r0.quit()
            return
        L5d:
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r3)     // Catch: java.lang.Throwable -> L32
            android.telephony.TelephonyManager r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            if (r3 == 0) goto L81
            android.telephony.PhoneStateListener r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            if (r3 == 0) goto L81
            android.telephony.TelephonyManager r3 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            android.telephony.PhoneStateListener r4 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            r3.listen(r4, r2)
            com.speedchecker.android.sdk.Models.Passive.PState.access$702(r0, r1)
            android.os.Looper[] r0 = r0.listenersLooperForPState
            r0 = r0[r2]
            r0.quit()
        L81:
            return
        L82:
            android.telephony.TelephonyManager r4 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            if (r4 == 0) goto La3
            android.telephony.PhoneStateListener r4 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            if (r4 == 0) goto La3
            android.telephony.TelephonyManager r4 = com.speedchecker.android.sdk.Models.Passive.PState.access$600(r0)
            android.telephony.PhoneStateListener r5 = com.speedchecker.android.sdk.Models.Passive.PState.access$700(r0)
            r4.listen(r5, r2)
            com.speedchecker.android.sdk.Models.Passive.PState.access$702(r0, r1)
            android.os.Looper[] r0 = r0.listenersLooperForPState
            r0 = r0[r2]
            r0.quit()
        La3:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.speedchecker.android.sdk.Models.Passive.RunnableC5675b.run():void");
    }
}
