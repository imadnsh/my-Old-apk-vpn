package com.google.android.gms.internal.measurement;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzyg extends Exception {
    public zzyg(Throwable th, zzyv zzyvVar, StackTraceElement[] stackTraceElementArr) {
        super(zzyvVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
