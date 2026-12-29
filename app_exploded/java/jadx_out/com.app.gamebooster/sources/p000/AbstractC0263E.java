package p000;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: E */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC0263E extends AbstractC12462ol2 {

    /* renamed from: b */
    public final InterfaceC0130C f3089b;

    /* renamed from: c */
    public final ReentrantLock f3090c;

    public AbstractC0263E(int i, AbstractC0000A abstractC0000A) {
        super(i);
        this.f3090c = new ReentrantLock();
        if (((InterfaceC0130C) abstractC0000A.f1b) == null) {
            abstractC0000A.f1b = new C0198D(new C8169tP());
        }
        this.f3089b = (InterfaceC0130C) abstractC0000A.f1b;
    }
}
