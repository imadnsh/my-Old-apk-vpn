package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import p000.C13908xe2;
import p000.C7933q2;
import p000.C8532ys;
import p000.InterfaceC13582ve2;

@Keep
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC13582ve2 lambda$getComponents$0(ComponentContainer componentContainer) {
        C13908xe2.m35816b((Context) componentContainer.get(Context.class));
        return C13908xe2.m35815a().m35817c(C8532ys.f61456f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC13582ve2 lambda$getComponents$1(ComponentContainer componentContainer) {
        C13908xe2.m35816b((Context) componentContainer.get(Context.class));
        return C13908xe2.m35815a().m35817c(C8532ys.f61456f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC13582ve2 lambda$getComponents$2(ComponentContainer componentContainer) {
        C13908xe2.m35816b((Context) componentContainer.get(Context.class));
        return C13908xe2.m35815a().m35817c(C8532ys.f61455e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.builder(InterfaceC13582ve2.class).name(LIBRARY_NAME).add(Dependency.required((Class<?>) Context.class)).factory(new C7933q2(7)).build(), Component.builder(Qualified.qualified(LegacyTransportBackend.class, InterfaceC13582ve2.class)).add(Dependency.required((Class<?>) Context.class)).factory(new C7933q2(8)).build(), Component.builder(Qualified.qualified(TransportBackend.class, InterfaceC13582ve2.class)).add(Dependency.required((Class<?>) Context.class)).factory(new C7933q2(9)).build(), LibraryVersionComponent.create(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
