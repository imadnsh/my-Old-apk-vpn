package p000;

import android.text.TextUtils;
import com.facebook.react.bridge.ReadableMap;
import com.ironsource.C5126m4;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.EmptyParameterException;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MG0 {
    /* renamed from: a */
    public static final String m4705a(MG0 mg0, ReadableMap readableMap) {
        mg0.getClass();
        String string = (readableMap == null || !readableMap.hasKey("accessControl")) ? null : readableMap.getString("accessControl");
        return string == null ? "None" : string;
    }

    /* renamed from: b */
    public static final C7632lo m4706b(MG0 mg0, ReadableMap readableMap, boolean z, boolean z2) {
        String string;
        String string2;
        String string3;
        String string4;
        mg0.getClass();
        Integer num = null;
        ReadableMap map = (readableMap == null || !readableMap.hasKey("authenticationPrompt")) ? null : readableMap.getMap("authenticationPrompt");
        C7558ko c7558ko = new C7558ko();
        if (map != null && (string4 = map.getString(C5126m4.i.f35925G0)) != null) {
            c7558ko.f51145c = string4;
        }
        if (map != null && (string3 = map.getString("subtitle")) != null) {
            c7558ko.f51146d = string3;
        }
        if (map != null && (string2 = map.getString("description")) != null) {
            c7558ko.f51147e = string2;
        }
        if (z && z2) {
            num = 32783;
        } else if (z) {
            num = 32768;
        }
        if (num != null) {
            c7558ko.f51143a = num.intValue();
        }
        if (!z && map != null && (string = map.getString("cancel")) != null) {
            c7558ko.f51148f = string;
        }
        c7558ko.f51144b = false;
        return c7558ko.m32046b();
    }

    /* renamed from: c */
    public static final TO1 m4707c(MG0 mg0, ReadableMap readableMap) {
        mg0.getClass();
        String string = (readableMap == null || !readableMap.hasKey("securityLevel")) ? null : readableMap.getString("securityLevel");
        if (string == null) {
            string = "ANY";
        }
        return TO1.valueOf(string);
    }

    /* renamed from: d */
    public static final String m4708d(MG0 mg0, ReadableMap readableMap) {
        mg0.getClass();
        String string = (readableMap == null || !readableMap.hasKey("service")) ? null : readableMap.getString("service");
        return string == null ? "" : string;
    }

    /* renamed from: e */
    public static boolean m4709e(String str) {
        return AbstractC8207tz.m34790L0(AbstractC7626li.m32280R0(new String[]{"BiometryAny", "BiometryCurrentSet", "BiometryAnyOrDevicePasscode", "BiometryCurrentSetOrDevicePasscode"}), str);
    }

    /* renamed from: f */
    public static boolean m4710f(String str) {
        return AbstractC8207tz.m34790L0(AbstractC7626li.m32280R0(new String[]{"DevicePasscode", "BiometryAnyOrDevicePasscode", "BiometryCurrentSetOrDevicePasscode"}), str);
    }

    /* renamed from: g */
    public static void m4711g(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new EmptyParameterException("you passed empty or null username/password");
        }
    }

    /* renamed from: h */
    public static void m4712h(InterfaceC0388Fw interfaceC0388Fw, TO1 to1) {
        AbstractC10379bz0.m10865q(interfaceC0388Fw, C5126m4.a.f35770k);
        AbstractC10379bz0.m10865q(to1, "level");
        interfaceC0388Fw.mo2461b();
        if (TO1.f14685c.m6996a(to1)) {
            return;
        }
        String name = to1.name();
        interfaceC0388Fw.mo2461b();
        throw new CryptoFailedException(String.format("Cipher Storage is too weak. Required security level is: %s, but only %s is provided", Arrays.copyOf(new Object[]{name, "SECURE_HARDWARE"}, 2)));
    }
}
