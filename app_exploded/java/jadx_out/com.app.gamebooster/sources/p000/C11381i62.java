package p000;

import android.view.MenuItem;
import android.view.Window;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import kotlin.jvm.functions.Function1;

/* renamed from: i62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11381i62 implements InterfaceC0111Bh, InterfaceC12259nZ0, InterfaceC13600vk2, InterfaceC13913xg1 {

    /* renamed from: a */
    public final Object f46919a;

    public /* synthetic */ C11381i62(Object obj) {
        this.f46919a = obj;
    }

    @Override // p000.InterfaceC13913xg1
    /* renamed from: a */
    public void mo1578a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f46919a)) {
            ((ByteBuffer) this.f46919a).position(0);
            messageDigest.update(((ByteBuffer) this.f46919a).putInt(num.intValue()).array());
        }
    }

    @Override // p000.InterfaceC13600vk2
    /* renamed from: b */
    public FileChannel mo30191b() {
        File file = (File) this.f46919a;
        return AbstractC7152a.m31037g(new FileInputStream(file), file).getChannel();
    }

    @Override // p000.InterfaceC0111Bh
    /* renamed from: c */
    public Object mo714c(FN1 fn1, Float f, Float f2, Function1 function1, FW1 fw1) {
        float floatValue = f.floatValue();
        float floatValue2 = f2.floatValue();
        Object m4142b = KW1.m4142b(fn1, Math.signum(floatValue2) * Math.abs(floatValue), floatValue, LV1.m4371a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, floatValue2, 28), (MY1) this.f46919a, function1, fw1);
        return m4142b == EnumC1281TG.f14601a ? m4142b : (C6576fd) m4142b;
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
        C13087sc2 c13087sc2 = (C13087sc2) this.f46919a;
        Window.Callback callback = c13087sc2.f57101x;
        if (c13087sc2.f57100w.f59204a.m9413o()) {
            callback.onPanelClosed(108, menuC12588pZ0);
        } else if (callback.onPreparePanel(0, null, menuC12588pZ0)) {
            callback.onMenuOpened(108, menuC12588pZ0);
        }
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        return false;
    }

    public C11381i62() {
        this.f46919a = ByteBuffer.allocate(4);
    }
}
