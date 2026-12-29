package com.ironsource;

import android.os.SystemClock;

/* renamed from: com.ironsource.E4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC3363E4 {

    /* renamed from: com.ironsource.E4$a */
    public static final class a implements InterfaceC3363E4 {
        @Override // com.ironsource.InterfaceC3363E4
        /* renamed from: a */
        public long mo18200a() {
            return System.currentTimeMillis();
        }
    }

    /* renamed from: com.ironsource.E4$b */
    public static final class b implements InterfaceC3363E4 {
        @Override // com.ironsource.InterfaceC3363E4
        /* renamed from: a */
        public long mo18200a() {
            return SystemClock.elapsedRealtime();
        }
    }

    /* renamed from: a */
    long mo18200a();
}
