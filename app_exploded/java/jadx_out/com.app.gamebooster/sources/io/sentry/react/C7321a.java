package io.sentry.react;

import io.sentry.InterfaceC6851R1;
import io.sentry.android.core.SentryAndroidOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: io.sentry.react.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7321a implements InterfaceC6851R1 {

    /* renamed from: a */
    public final List f49213a;

    public C7321a(InterfaceC6851R1... interfaceC6851R1Arr) {
        ArrayList arrayList = new ArrayList(interfaceC6851R1Arr.length);
        for (InterfaceC6851R1 interfaceC6851R1 : interfaceC6851R1Arr) {
            Objects.requireNonNull(interfaceC6851R1);
            arrayList.add(interfaceC6851R1);
        }
        this.f49213a = Collections.unmodifiableList(arrayList);
    }

    @Override // io.sentry.InterfaceC6851R1
    /* renamed from: a */
    public final void mo30593a(SentryAndroidOptions sentryAndroidOptions) {
        for (InterfaceC6851R1 interfaceC6851R1 : this.f49213a) {
            if (interfaceC6851R1 != null) {
                interfaceC6851R1.mo30593a(sentryAndroidOptions);
            }
        }
    }
}
