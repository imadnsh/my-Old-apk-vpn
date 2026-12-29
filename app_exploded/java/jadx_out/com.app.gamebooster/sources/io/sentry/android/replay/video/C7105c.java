package io.sentry.android.replay.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.video.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7105c extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public static final C7105c f48544i = new C7105c(0);

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        boolean z = false;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        AbstractC10379bz0.m10864p(codecInfos, "getCodecInfos(...)");
        int length = codecInfos.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String name = codecInfos[i].getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            if (AbstractC13814x12.m35631y0(name, "c2.exynos", false)) {
                z = true;
                break;
            }
            i++;
        }
        return Boolean.valueOf(z);
    }
}
