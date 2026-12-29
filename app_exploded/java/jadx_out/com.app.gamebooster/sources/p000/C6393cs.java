package p000;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: cs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6393cs implements InterfaceC8493yJ {

    /* renamed from: a */
    public final /* synthetic */ int f42854a;

    /* renamed from: b */
    public final Object f42855b;

    public /* synthetic */ C6393cs(Object obj, int i) {
        this.f42854a = i;
        this.f42855b = obj;
    }

    /* renamed from: c */
    private final void m28611c() {
    }

    /* renamed from: f */
    private final void m28612f() {
    }

    /* renamed from: g */
    private final void m28613g() {
    }

    /* renamed from: h */
    private final void m28614h() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        switch (this.f42854a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f42855b.getClass();
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        int i = this.f42854a;
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        int i = this.f42854a;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        switch (this.f42854a) {
            case 0:
                try {
                    interfaceC8429xJ.mo4095f(AbstractC6656gs.m29850a((File) this.f42855b));
                    break;
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    interfaceC8429xJ.mo4094c(e);
                    return;
                }
            default:
                interfaceC8429xJ.mo4095f(this.f42855b);
                break;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        switch (this.f42854a) {
        }
        return 1;
    }
}
