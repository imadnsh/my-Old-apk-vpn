package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import io.sentry.EnumC6868V2;
import io.sentry.android.replay.C7115y;
import io.sentry.protocol.C7307w;
import kotlin.jvm.functions.Function1;
import p000.C6406d3;

/* renamed from: io.sentry.android.replay.capture.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC7060k {
    /* renamed from: a */
    void mo30923a(C7115y c7115y);

    /* renamed from: b */
    void mo30924b(C6406d3 c6406d3);

    /* renamed from: c */
    void mo30925c(Function1 function1, boolean z);

    /* renamed from: d */
    void mo30915d(MotionEvent motionEvent);

    /* renamed from: e */
    InterfaceC7060k mo30926e();

    /* renamed from: f */
    void mo30916f(int i, C7307w c7307w, EnumC6868V2 enumC6868V2);

    void pause();

    void stop();
}
