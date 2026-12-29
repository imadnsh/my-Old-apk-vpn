package p000;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: uv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13469uv1 extends AbstractC12817qv1 {

    /* renamed from: e */
    public final InterfaceC9864Wl0 f58720e;

    /* renamed from: f */
    public final String f58721f;

    /* renamed from: g */
    public final String f58722g;

    /* renamed from: h */
    public final String f58723h;

    /* renamed from: i */
    public FirebaseApp f58724i;

    /* renamed from: uv1$a */
    public static final class C8268a {
        public /* synthetic */ C8268a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8268a() {
        }
    }

    static {
        new C8268a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13469uv1(C7875pD c7875pD, InterfaceC9864Wl0 interfaceC9864Wl0, C10491ci0 c10491ci0, InterfaceC12297nm0 interfaceC12297nm0) {
        super(interfaceC12297nm0, c7875pD, c10491ci0);
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c10491ci0, "upgradePrompt");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "deviceService");
        this.f58720e = interfaceC9864Wl0;
        C13172t50 fcmParams = ((C7791oD) c7875pD.m32482a()).getFcmParams();
        String projectId = fcmParams.getProjectId();
        this.f58721f = projectId == null ? "onesignal-shared-public" : projectId;
        String appId = fcmParams.getAppId();
        this.f58722g = appId == null ? "1:754795614042:android:c682b8144a8dd52bc1ad63" : appId;
        byte[] decode = Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0);
        AbstractC10379bz0.m10864p(decode, "decode(...)");
        String str = new String(decode, AbstractC6595fw.f45310a);
        String apiKey = fcmParams.getApiKey();
        this.f58723h = apiKey != null ? apiKey : str;
    }

    @Override // p000.AbstractC12817qv1
    /* renamed from: d */
    public final String mo33727d(String str) {
        if (this.f58724i == null) {
            FirebaseOptions build = new FirebaseOptions.Builder().setGcmSenderId(str).setApplicationId(this.f58722g).setApiKey(this.f58723h).setProjectId(this.f58721f).build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f58720e).f38468e;
            AbstractC10379bz0.m10862n(context);
            this.f58724i = FirebaseApp.initializeApp(context, build, "ONESIGNAL_SDK_FCM_APP_NAME");
        }
        FirebaseApp firebaseApp = this.f58724i;
        AbstractC10379bz0.m10862n(firebaseApp);
        Task<String> token = ((FirebaseMessaging) firebaseApp.get(FirebaseMessaging.class)).getToken();
        AbstractC10379bz0.m10864p(token, "getToken(...)");
        try {
            Object await = Tasks.await(token);
            AbstractC10379bz0.m10864p(await, "await(...)");
            return (String) await;
        } catch (ExecutionException e) {
            Exception exception = token.getException();
            if (exception == null) {
                throw e;
            }
            throw exception;
        }
    }
}
