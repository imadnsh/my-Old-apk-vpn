package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.io.IOException;

/* renamed from: io.sentry.rrweb.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC7343d implements InterfaceC6831M0 {
    Mutation,
    MouseMove,
    MouseInteraction,
    Scroll,
    ViewportResize,
    Input,
    TouchMove,
    MediaInteraction,
    StyleSheetRule,
    CanvasMutation,
    Font,
    Log,
    Drag,
    StyleDeclaration,
    Selection,
    AdoptedStyleSheet,
    CustomElement;

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.mo30631b(ordinal());
    }
}
