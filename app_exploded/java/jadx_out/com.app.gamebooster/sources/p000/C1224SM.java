package p000;

import androidx.media3.common.util.ListenerSet;
import java.lang.reflect.Constructor;

/* renamed from: SM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1224SM implements ListenerSet.Event {

    /* renamed from: a */
    public final /* synthetic */ int f13844a;

    public /* synthetic */ C1224SM(int i) {
        this.f13844a = i;
    }

    /* renamed from: a */
    public Constructor m6680a() {
        switch (this.f13844a) {
            case 27:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC12354o50.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC12354o50.class).getConstructor(null);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        InterfaceC0943O7 interfaceC0943O7 = (InterfaceC0943O7) obj;
        switch (this.f13844a) {
            case 0:
                interfaceC0943O7.getClass();
                break;
            case 1:
                interfaceC0943O7.getClass();
                break;
            case 2:
                interfaceC0943O7.getClass();
                break;
            case 3:
                interfaceC0943O7.getClass();
                break;
            case 4:
                interfaceC0943O7.getClass();
                break;
            case 5:
                interfaceC0943O7.getClass();
                break;
            case 6:
                interfaceC0943O7.getClass();
                break;
            case 7:
                interfaceC0943O7.getClass();
                break;
            case 8:
                interfaceC0943O7.getClass();
                break;
            case 9:
                interfaceC0943O7.getClass();
                break;
            case 10:
                interfaceC0943O7.getClass();
                break;
            case 11:
                interfaceC0943O7.getClass();
                break;
            case 12:
                interfaceC0943O7.getClass();
                break;
            case 13:
                interfaceC0943O7.getClass();
                break;
            case 14:
                interfaceC0943O7.getClass();
                break;
            case 15:
                interfaceC0943O7.getClass();
                break;
            case 16:
                interfaceC0943O7.getClass();
                break;
            case 17:
                interfaceC0943O7.getClass();
                break;
            case 18:
                interfaceC0943O7.getClass();
                break;
            case 19:
                interfaceC0943O7.getClass();
                break;
            case 20:
                interfaceC0943O7.getClass();
                break;
            case 21:
                interfaceC0943O7.getClass();
                break;
            case 22:
                interfaceC0943O7.getClass();
                break;
            case 23:
                interfaceC0943O7.getClass();
                break;
            case 24:
                interfaceC0943O7.getClass();
                break;
            case 25:
                interfaceC0943O7.getClass();
                break;
            default:
                interfaceC0943O7.getClass();
                break;
        }
    }
}
