package androidx.compose.p003ui.draw;

import p000.AbstractC0262Dz;
import p000.AbstractC11317hl1;
import p000.C14046yV0;
import p000.InterfaceC11202h11;
import p000.InterfaceC2003cF;
import p000.InterfaceC7869p7;

/* renamed from: androidx.compose.ui.draw.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1789a {
    /* renamed from: a */
    public static InterfaceC11202h11 m9451a(InterfaceC11202h11 interfaceC11202h11, AbstractC11317hl1 abstractC11317hl1, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, float f, AbstractC0262Dz abstractC0262Dz, int i) {
        if ((i & 4) != 0) {
            interfaceC7869p7 = C14046yV0.f61195f;
        }
        InterfaceC7869p7 interfaceC7869p72 = interfaceC7869p7;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return interfaceC11202h11.then(new PainterElement(abstractC11317hl1, interfaceC7869p72, interfaceC2003cF, f, abstractC0262Dz));
    }
}
