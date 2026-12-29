package p000;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V60 implements InterfaceC8493yJ {

    /* renamed from: a */
    public final String f16035a;

    /* renamed from: b */
    public final AssetManager f16036b;

    /* renamed from: c */
    public Object f16037c;

    /* renamed from: d */
    public final /* synthetic */ int f16038d;

    public V60(AssetManager assetManager, String str, int i) {
        this.f16038d = i;
        this.f16036b = assetManager;
        this.f16035a = str;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        switch (this.f16038d) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        Object obj = this.f16037c;
        if (obj == null) {
            return;
        }
        try {
            switch (this.f16038d) {
                case 0:
                    ((AssetFileDescriptor) obj).close();
                    break;
                default:
                    ((InputStream) obj).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        Object openFd;
        try {
            AssetManager assetManager = this.f16036b;
            String str = this.f16035a;
            switch (this.f16038d) {
                case 0:
                    openFd = assetManager.openFd(str);
                    break;
                default:
                    openFd = assetManager.open(str);
                    break;
            }
            this.f16037c = openFd;
            interfaceC8429xJ.mo4095f(openFd);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            interfaceC8429xJ.mo4094c(e);
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return 1;
    }
}
