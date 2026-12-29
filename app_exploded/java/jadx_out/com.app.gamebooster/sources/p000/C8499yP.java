package p000;

import android.content.Context;
import android.os.Handler;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;

/* renamed from: yP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8499yP implements WG1 {

    /* renamed from: a */
    public final Context f61095a;

    /* renamed from: b */
    public final C6781io f61096b;

    public C8499yP(Context context) {
        this.f61095a = context;
        this.f61096b = new C6781io(context);
    }

    /* renamed from: a */
    public final TG1[] m36081a(Handler handler, InterfaceC10835en2 interfaceC10835en2, InterfaceC1440Vj interfaceC1440Vj, InterfaceC12368o92 interfaceC12368o92, InterfaceC11688k01 interfaceC11688k01) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f61095a;
        C6781io c6781io = this.f61096b;
        arrayList.add(new C10790eY0(context, c6781io, handler, interfaceC10835en2));
        C6491eN c6491eN = new C6491eN(context);
        Assertions.checkState(!c6491eN.f44042d);
        c6491eN.f44042d = true;
        if (c6491eN.f44041c == null) {
            AudioProcessor[] audioProcessorArr = new AudioProcessor[0];
            C10130aU1 c10130aU1 = new C10130aU1();
            SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor();
            C0495HS c0495hs = new C0495HS();
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            c0495hs.f5793a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            c0495hs.f5794b = c10130aU1;
            c0495hs.f5795c = sonicAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length] = c10130aU1;
            audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
            c6491eN.f44041c = c0495hs;
        }
        if (c6491eN.f44044f == null) {
            c6491eN.f44044f = new C1680ZM(context);
        }
        arrayList.add(new LX0(this.f61095a, c6781io, handler, interfaceC1440Vj, new C7671mN(c6491eN)));
        arrayList.add(new C13838x92(interfaceC12368o92, handler.getLooper()));
        arrayList.add(new C11851l01(interfaceC11688k01, handler.getLooper()));
        arrayList.add(new C1453Vt());
        arrayList.add(new C8958Fr0(InterfaceC10355br0.f22056f9));
        return (TG1[]) arrayList.toArray(new TG1[0]);
    }
}
