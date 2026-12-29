package p000;

import android.hardware.biometrics.BiometricPrompt;

/* renamed from: ao */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1911ao {
    /* renamed from: a */
    public static void m10462a(BiometricPrompt.Builder builder, boolean z) {
        builder.setConfirmationRequired(z);
    }

    /* renamed from: b */
    public static void m10463b(BiometricPrompt.Builder builder, boolean z) {
        builder.setDeviceCredentialAllowed(z);
    }
}
