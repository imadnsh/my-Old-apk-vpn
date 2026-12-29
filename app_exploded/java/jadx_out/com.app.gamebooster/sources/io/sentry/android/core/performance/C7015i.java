package io.sentry.android.core.performance;

import android.view.Window;
import io.sentry.android.core.RunnableC7004o0;
import io.sentry.android.core.internal.gestures.AbstractWindowCallbackC6969j;

/* renamed from: io.sentry.android.core.performance.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7015i extends AbstractWindowCallbackC6969j {

    /* renamed from: b */
    public final RunnableC7004o0 f48198b;

    public C7015i(Window.Callback callback, RunnableC7004o0 runnableC7004o0) {
        super(callback);
        this.f48198b = runnableC7004o0;
    }

    @Override // io.sentry.android.core.internal.gestures.AbstractWindowCallbackC6969j, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        this.f48198b.run();
    }
}
