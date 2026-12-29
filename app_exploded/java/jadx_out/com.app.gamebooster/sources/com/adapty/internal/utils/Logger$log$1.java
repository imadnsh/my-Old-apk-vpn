package com.adapty.internal.utils;

import com.adapty.utils.AdaptyLogLevel;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "run", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Logger$log$1 implements Runnable {
    final /* synthetic */ String $message;
    final /* synthetic */ AdaptyLogLevel $messageLogLevel;

    public Logger$log$1(AdaptyLogLevel adaptyLogLevel, String str) {
        this.$messageLogLevel = adaptyLogLevel;
        this.$message = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Logger.logHandler.onLogMessageReceived(this.$messageLogLevel, this.$message);
    }
}
