package p000;

import com.applovin.shadow.okhttp3.internal.Util;
import java.util.concurrent.ThreadFactory;

/* renamed from: bl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ThreadFactoryC10339bl2 implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f22026a;

    /* renamed from: b */
    public final /* synthetic */ String f22027b;

    /* renamed from: c */
    public final /* synthetic */ boolean f22028c;

    public /* synthetic */ ThreadFactoryC10339bl2(int i, String str, boolean z) {
        this.f22026a = i;
        this.f22027b = str;
        this.f22028c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadFactory$lambda$1;
        Thread m37017threadFactory$lambda1;
        switch (this.f22026a) {
            case 0:
                threadFactory$lambda$1 = Util.threadFactory$lambda$1(this.f22027b, this.f22028c, runnable);
                return threadFactory$lambda$1;
            default:
                m37017threadFactory$lambda1 = okhttp3.internal.Util.m37017threadFactory$lambda1(this.f22027b, this.f22028c, runnable);
                return m37017threadFactory$lambda1;
        }
    }
}
