package p000;

import android.net.wifi.SupplicantState;

/* renamed from: uw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC13473uw2 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f58728a;

    static {
        int[] iArr = new int[SupplicantState.values().length];
        f58728a = iArr;
        try {
            iArr[SupplicantState.AUTHENTICATING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f58728a[SupplicantState.ASSOCIATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f58728a[SupplicantState.ASSOCIATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f58728a[SupplicantState.FOUR_WAY_HANDSHAKE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f58728a[SupplicantState.GROUP_HANDSHAKE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f58728a[SupplicantState.COMPLETED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f58728a[SupplicantState.DISCONNECTED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f58728a[SupplicantState.INTERFACE_DISABLED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f58728a[SupplicantState.INACTIVE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f58728a[SupplicantState.SCANNING.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f58728a[SupplicantState.DORMANT.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f58728a[SupplicantState.UNINITIALIZED.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f58728a[SupplicantState.INVALID.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
    }
}
