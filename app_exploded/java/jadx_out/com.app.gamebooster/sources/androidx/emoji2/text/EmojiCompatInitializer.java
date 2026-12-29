package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p000.C0495HS;
import p000.C0972OZ;
import p000.C1038PZ;
import p000.C9789Vb0;
import p000.Ez2;
import p000.HN0;
import p000.InterfaceC12327nw0;
import p000.XN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class EmojiCompatInitializer implements InterfaceC12327nw0 {
    @Override // p000.InterfaceC12327nw0
    public final Object create(Context context) {
        Object obj;
        Ez2 ez2 = new Ez2();
        ez2.f3891a = context.getApplicationContext();
        C9789Vb0 c9789Vb0 = new C9789Vb0(ez2);
        c9789Vb0.f57987a = 1;
        if (C0972OZ.f10955k == null) {
            synchronized (C0972OZ.f10954j) {
                try {
                    if (C0972OZ.f10955k == null) {
                        C0972OZ.f10955k = new C0972OZ(c9789Vb0);
                    }
                } finally {
                }
            }
        }
        C0495HS m3153F = C0495HS.m3153F(context);
        m3153F.getClass();
        synchronized (C0495HS.f5787e) {
            try {
                obj = ((HashMap) m3153F.f5793a).get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = m3153F.m3191x(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        HN0 lifecycle = ((XN0) obj).getLifecycle();
        lifecycle.mo3078a(new C1038PZ(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // p000.InterfaceC12327nw0
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
