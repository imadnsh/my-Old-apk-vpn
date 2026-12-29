package p000;

import android.graphics.Path;
import com.app.gamebooster.turbomodule.speedtest.NativeSpeedTestModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.protobuf.InvalidProtocolBufferException;
import com.speedchecker.android.sdk.Public.SpeedTestListener;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Locale;

/* renamed from: xh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13916xh1 implements AN1, SpeedTestListener, InterfaceC13170t41, InterfaceC10914fE1 {
    /* renamed from: a */
    public static boolean m35821a(EnumC9441Op1 enumC9441Op1) {
        AbstractC10379bz0.m10865q(enumC9441Op1, "pointerEvents");
        return enumC9441Op1 == EnumC9441Op1.f11162e || enumC9441Op1 == EnumC9441Op1.f11161d;
    }

    /* renamed from: b */
    public static boolean m35822b(EnumC9441Op1 enumC9441Op1) {
        AbstractC10379bz0.m10865q(enumC9441Op1, "pointerEvents");
        return enumC9441Op1 == EnumC9441Op1.f11162e || enumC9441Op1 == EnumC9441Op1.f11160c;
    }

    /* renamed from: d */
    public static String m35823d(ByteBuffer byteBuffer, int i, int i2) {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = byteBuffer.get(i);
            if (b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b;
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte b2 = byteBuffer.get(i);
            if (b2 >= 0) {
                int i7 = i5 + 1;
                cArr[i5] = (char) b2;
                int i8 = i6;
                while (i8 < i3) {
                    byte b3 = byteBuffer.get(i8);
                    if (b3 < 0) {
                        break;
                    }
                    i8++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
                i5 = i7;
                i = i8;
            } else if (b2 < -32) {
                if (i6 >= i3) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                i += 2;
                AbstractC12937rh0.m33913g(b2, byteBuffer.get(i6), cArr, i5);
                i5++;
            } else if (b2 < -16) {
                if (i6 >= i3 - 1) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                int i9 = i + 2;
                i += 3;
                AbstractC12937rh0.m33914h(b2, byteBuffer.get(i6), byteBuffer.get(i9), cArr, i5);
                i5++;
            } else {
                if (i6 >= i3 - 2) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                byte b4 = byteBuffer.get(i6);
                int i10 = i + 3;
                byte b5 = byteBuffer.get(i + 2);
                i += 4;
                AbstractC12937rh0.m33912f(b2, b4, b5, byteBuffer.get(i10), cArr, i5);
                i5 += 2;
            }
        }
        return new String(cArr, 0, i5);
    }

    /* renamed from: e */
    public static Path m35824e(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* renamed from: g */
    public static EnumC9441Op1 m35825g(String str) {
        if (str == null) {
            return EnumC9441Op1.f11162e;
        }
        Locale locale = Locale.US;
        AbstractC10379bz0.m10864p(locale, "US");
        String upperCase = str.toUpperCase(locale);
        AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
        return EnumC9441Op1.valueOf(E12.m1732s0(upperCase, "-", "_"));
    }

    /* renamed from: c */
    public String m35826c(int i, byte[] bArr, int i2) {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = bArr[i];
            if (b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b;
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                int i7 = i5 + 1;
                cArr[i5] = (char) b2;
                int i8 = i6;
                while (i8 < i3) {
                    byte b3 = bArr[i8];
                    if (b3 < 0) {
                        break;
                    }
                    i8++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
                i5 = i7;
                i = i8;
            } else if (b2 < -32) {
                if (i6 >= i3) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                i += 2;
                AbstractC12937rh0.m33913g(b2, bArr[i6], cArr, i5);
                i5++;
            } else if (b2 < -16) {
                if (i6 >= i3 - 1) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                int i9 = i + 2;
                i += 3;
                AbstractC12937rh0.m33914h(b2, bArr[i6], bArr[i9], cArr, i5);
                i5++;
            } else {
                if (i6 >= i3 - 2) {
                    throw InvalidProtocolBufferException.m16643b();
                }
                byte b4 = bArr[i6];
                int i10 = i + 3;
                byte b5 = bArr[i + 2];
                i += 4;
                AbstractC12937rh0.m33912f(b2, b4, b5, bArr[i10], cArr, i5);
                i5 += 2;
            }
        }
        return new String(cArr, 0, i5);
    }

    /* renamed from: f */
    public boolean m35827f(int i, byte[] bArr, int i2) {
        int i3;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i < i2) {
            while (i < i2) {
                int i4 = i + 1;
                byte b = bArr[i];
                if (b < 0) {
                    if (b >= -32) {
                        if (b >= -16) {
                            if (i4 < i2 - 2) {
                                int i5 = i + 2;
                                byte b2 = bArr[i4];
                                if (b2 <= -65) {
                                    if ((((b2 + 112) + (b << 28)) >> 30) == 0) {
                                        int i6 = i + 3;
                                        if (bArr[i5] <= -65) {
                                            i += 4;
                                            if (bArr[i6] > -65) {
                                            }
                                        }
                                    }
                                }
                                i3 = -1;
                                break;
                            }
                            i3 = Zk2.m9045a(i4, bArr, i2);
                            break;
                        }
                        if (i4 < i2 - 1) {
                            int i7 = i + 2;
                            byte b3 = bArr[i4];
                            if (b3 <= -65 && ((b != -32 || b3 >= -96) && (b != -19 || b3 < -96))) {
                                i += 3;
                                if (bArr[i7] > -65) {
                                }
                            }
                            i3 = -1;
                            break;
                        }
                        i3 = Zk2.m9045a(i4, bArr, i2);
                        break;
                    }
                    if (i4 < i2) {
                        if (b >= -62) {
                            i += 2;
                            if (bArr[i4] > -65) {
                            }
                        }
                        i3 = -1;
                        break;
                    }
                    i3 = b;
                    break;
                }
                i = i4;
            }
        }
        i3 = 0;
        return i3 == 0;
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        return "topNativeFocusChange";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        return "onNativeFocusChange";
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        for (AbstractC13237tX1 abstractC13237tX1 : abstractC13237tX1Arr) {
            if (abstractC13237tX1 instanceof Hj2) {
                Hj2 hj2 = (Hj2) abstractC13237tX1;
                AbstractC6925S.m30751h("SoLoader", "Waiting on SoSource ".concat(abstractC13237tX1.mo4174b()));
                hj2.getClass();
                File file = hj2.f22535a;
                try {
                    AbstractC14148z42.m36275d(file, new File(file, "dso_lock")).close();
                } catch (Exception e) {
                    AbstractC6925S.m30752i("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + hj2.getClass().getName() + " (" + file + "): ", e);
                }
            }
        }
        return true;
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onDownloadTestFinished(double d) {
        F61 f61 = NativeSpeedTestModule.Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("speedMbs", d);
        nativeSpeedTestModule.emitOnSpeedTestDownloadFinished(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onDownloadTestProgress(int i, double d, double d2) {
        F61 f61 = NativeSpeedTestModule.Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        createMap.putDouble("speedMbs", d);
        createMap.putDouble("transferredMb", d2);
        nativeSpeedTestModule.emitOnSpeedTestDownloadProgress(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onDownloadTestStarted() {
        NativeSpeedTestModule.Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestDownloadStarted();
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onFetchServerFailed(Integer num) {
        NativeSpeedTestModule.Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestFetchServerFailed();
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onFindingBestServerStarted() {
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onPingFinished(int i, int i2) {
        NativeSpeedTestModule.Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("ping", i);
        nativeSpeedTestModule.emitOnSpeedTestPingFinished(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onPingStarted() {
        NativeSpeedTestModule.Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestPingStarted();
    }

    @Override // p000.AN1
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // p000.AN1
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onTestFatalError(String str) {
        F61 f61 = NativeSpeedTestModule.Companion;
        if (str == null) {
            str = "";
        }
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("errorMessage", str);
        nativeSpeedTestModule.emitOnSpeedTestError(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onTestFinished(SpeedTestResult speedTestResult) {
        AbstractC10379bz0.m10865q(speedTestResult, "speedTestResult");
        NativeSpeedTestModule.Companion.getClass();
        F61.m2087a(speedTestResult);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onTestInterrupted(String str) {
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onTestStarted() {
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onTestWarning(String str) {
        F61 f61 = NativeSpeedTestModule.Companion;
        if (str == null) {
            str = "";
        }
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("warningMessage", str);
        nativeSpeedTestModule.emitOnSpeedTestWarning(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onUploadTestFinished(double d) {
        F61 f61 = NativeSpeedTestModule.Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("speedMbs", d);
        nativeSpeedTestModule.emitOnSpeedTestUploadFinished(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onUploadTestProgress(int i, double d, double d2) {
        F61 f61 = NativeSpeedTestModule.Companion;
        f61.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        f61.getClass();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        createMap.putDouble("speedMbs", d);
        createMap.putDouble("transferredMb", d2);
        nativeSpeedTestModule.emitOnSpeedTestUploadProgress(createMap);
    }

    @Override // com.speedchecker.android.sdk.Public.SpeedTestListener
    public void onUploadTestStarted() {
        NativeSpeedTestModule.Companion.getClass();
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        nativeSpeedTestModule.emitOnSpeedTestUploadStarted();
    }
}
