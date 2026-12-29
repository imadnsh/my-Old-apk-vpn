package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.safedk.android.utils.Logger;

/* renamed from: ue1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13418ue1 {

    /* renamed from: a */
    public static final C13418ue1 f58571a = new C13418ue1();

    /* renamed from: ue1$a */
    public static final class C8250a extends AbstractServiceConnectionC1087QI {

        /* renamed from: b */
        public final String f58572b;

        /* renamed from: c */
        public final boolean f58573c;

        /* renamed from: d */
        public final Context f58574d;

        public C8250a(String str, boolean z, Context context) {
            AbstractC10379bz0.m10865q(str, "url");
            AbstractC10379bz0.m10865q(context, "context");
            this.f58572b = str;
            this.f58573c = z;
            this.f58574d = context;
        }

        public static void safedk_Context_startActivity_0c4df6808b5c0cfc92f23c850e40a674(Context p0, Intent p1, Bundle p2) {
            Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1, p2);
        }

        @Override // p000.AbstractServiceConnectionC1087QI
        public final void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI) {
            AbstractC10379bz0.m10865q(componentName, "componentName");
            abstractC0411GI.m2547d();
            C1155RI m2546c = abstractC0411GI.m2546c(null);
            if (m2546c == null) {
                return;
            }
            Uri parse = Uri.parse(this.f58572b);
            m2546c.m6323a(parse, null);
            if (this.f58573c) {
                CustomTabsIntent m5191a = new C0954OI(m2546c).m5191a();
                m5191a.intent.setData(parse);
                m5191a.intent.addFlags(268435456);
                safedk_Context_startActivity_0c4df6808b5c0cfc92f23c850e40a674(this.f58574d, m5191a.intent, m5191a.startAnimationBundle);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            AbstractC10379bz0.m10865q(componentName, "name");
        }
    }

    private C13418ue1() {
    }
}
