package com.ironsource;

import android.os.Looper;
import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.h2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5026h2 {

    /* renamed from: a */
    public static final a f35154a = new a(null);

    /* renamed from: com.ironsource.h2$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m21866a() {
            if (AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper())) {
                Log.e("AssertThread", "ALERT UI THREAD: " + Thread.currentThread().getStackTrace()[4].getMethodName());
            }
        }

        private a() {
        }
    }

    /* renamed from: a */
    public static final void m21865a() {
        f35154a.m21866a();
    }
}
