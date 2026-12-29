package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4465 {

    /* renamed from: טּ */
    public static Field f32930;

    /* renamed from: סּ */
    public static Field f32931;

    /* renamed from: ףּ */
    public static Field f32932;

    /* renamed from: ﭖ */
    public static Field f32933;

    /* renamed from: ﭴ */
    public static Object f32934;

    /* renamed from: ﭸ */
    public static Class f32935;

    /* renamed from: ﾒ */
    public static final String f32947 = StringFog.decrypt("W0OgfJHmPC5uRKh9\n", "Gi3EDv6PWHs=\n");

    /* renamed from: ﾇ */
    public static final String f32946 = StringFog.decrypt("GtvBrygv3dM7/dyYISjbyg==\n", "d5Sv7ERGvrg=\n");

    /* renamed from: ｋ */
    public static final String f32945 = StringFog.decrypt("JLUI8+zUQesFkxXT5s9H8Q==\n", "Sfpmp4OhIoM=\n");

    /* renamed from: ﻛ */
    public static final String f32944 = StringFog.decrypt("1wPzwBiv\n", "ulWapW/ccU4=\n");

    /* renamed from: ﻐ */
    public static final String f32943 = StringFog.decrypt("lOO+7hYcX/eL5rn7DQ==\n", "+a/XnWJ5MZI=\n");

    /* renamed from: ﻏ */
    public static final String f32942 = StringFog.decrypt("XOQ9SylwkmpV4iw=\n", "O4FJAkcD5gs=\n");

    /* renamed from: ﺙ */
    public static final String f32941 = StringFog.decrypt("rCow+IGeMy2nOw==\n", "y09EvOT4Ulg=\n");

    /* renamed from: ﱡ */
    public static final String f32940 = StringFog.decrypt("HrjmtsAnGVkahPyawCQE\n", "c/eI/65BdhU=\n");

    /* renamed from: ﱟ */
    public static final String f32939 = StringFog.decrypt("RgugAyBQwyhOMKcvIXHaN18hoCU9\n", "K0TOQE89s0Q=\n");

    /* renamed from: ﮐ */
    public static final String f32938 = StringFog.decrypt("XkOvJHRnDp5BaaU4b3EKml1psw==\n", "MwzBdAYCfv8=\n");

    /* renamed from: ﮌ */
    public static final String f32937 = StringFog.decrypt("0Zpj2lAM7m/TuH3lUB3gYNWmeexbDPc=\n", "vNUNiTVphSw=\n");

    /* renamed from: ﮉ */
    public static final String f32936 = StringFog.decrypt("or64TdKV19Ouirhb\n", "z/PdKbv0h78=\n");

    /* renamed from: ｋ */
    public static View.OnTouchListener m20815(View view) {
        try {
            Object m20817 = m20817(view);
            if (m20817 == null) {
                return null;
            }
            Class<?> cls = m20817.getClass();
            synchronized (AbstractC3929.class) {
                try {
                    if (f32930 == null) {
                        f32930 = m20818(cls, f32945);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnTouchListener) f32930.get(m20817);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ﾇ */
    public static View.OnClickListener m20816(View view) {
        try {
            Object m20817 = m20817(view);
            if (m20817 == null) {
                return null;
            }
            Class<?> cls = m20817.getClass();
            synchronized (AbstractC3929.class) {
                try {
                    if (f32931 == null) {
                        f32931 = m20818(cls, f32946);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnClickListener) f32931.get(m20817);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ﾒ */
    public static ArrayList m20819() {
        try {
            if (f32935 == null || f32934 == null) {
                Class<?> cls = Class.forName(StringFog.decrypt("FdHfXmy3f+cC1t5bLYlypxDQzGFisHquEc38QGy8eqU=\n", "dL+7LAPeG8k=\n"));
                f32935 = cls;
                f32934 = cls.getMethod(f32942, null).invoke(null, null);
            }
            Class cls2 = f32935;
            Object obj = f32934;
            if (f32933 == null) {
                Field declaredField = cls2.getDeclaredField(f32944);
                f32933 = declaredField;
                declaredField.setAccessible(true);
            }
            Object obj2 = f32933.get(obj);
            return obj2 instanceof List ? new ArrayList((List) obj2) : obj2 instanceof View[] ? new ArrayList(Arrays.asList((View[]) obj2)) : new ArrayList();
        } catch (Throwable th) {
            AbstractC4050.m20619(f32947, StringFog.decrypt("EmrO0qpr5ZYjbNXTv2vVmjl808qVKuySMH3Ona4i54QkIpw=\n", "Vxi8vdhLgvM=\n") + th.getLocalizedMessage());
            return new ArrayList();
        }
    }

    /* renamed from: ﾒ */
    public static void m20820(MediaPlayer mediaPlayer, InterfaceC3913 interfaceC3913) {
        try {
            Field m20818 = m20818(MediaPlayer.class, f32940);
            MediaPlayer.OnInfoListener onInfoListener = (MediaPlayer.OnInfoListener) m20818.get(mediaPlayer);
            if (onInfoListener instanceof C3911) {
                return;
            }
            m20818.set(mediaPlayer, new C3911(onInfoListener, interfaceC3913));
        } catch (Exception e) {
            AbstractC4831.m21035(f32947, StringFog.decrypt("wOnC+rY0NviF6dXlqHU88+r1/fCgfT7fy/3f2a1nK/PL/sI=\n", "pZuwlcQUX5Y=\n"), (Throwable) e, false);
        }
    }

    /* renamed from: ﾒ */
    public static void m20821(MediaPlayer mediaPlayer, InterfaceC3924 interfaceC3924) {
        try {
            Field m20818 = m20818(MediaPlayer.class, f32939);
            MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) m20818.get(mediaPlayer);
            if (onCompletionListener instanceof C3922) {
                return;
            }
            m20818.set(mediaPlayer, new C3922(onCompletionListener, interfaceC3924));
        } catch (Exception e) {
            AbstractC4831.m21035(f32947, StringFog.decrypt("vkAkZWE6OeH7QDN6f3sz6pRcG293czHMtF8mZnZuOeC1fj95Z38+6qk=\n", "2zJWChMaUI8=\n"), (Throwable) e, false);
        }
    }

    /* renamed from: ﾒ */
    public static void m20823(MediaPlayer mediaPlayer, InterfaceC4838 interfaceC4838) {
        try {
            Field m20818 = m20818(MediaPlayer.class, f32938);
            MediaPlayer.OnPreparedListener onPreparedListener = (MediaPlayer.OnPreparedListener) m20818.get(mediaPlayer);
            if (onPreparedListener instanceof C4815) {
                return;
            }
            m20818.set(mediaPlayer, new C4815(onPreparedListener, interfaceC4838));
        } catch (Exception e) {
            AbstractC4831.m21035(f32947, StringFog.decrypt("BolhMappf5xDiXYutCh1lyyVXju8IHeiEZ5jP6oscr4KiGc7tixk\n", "Y/sTXthJFvI=\n"), (Throwable) e, false);
        }
    }

    /* renamed from: ﾒ */
    public static void m20822(MediaPlayer mediaPlayer, InterfaceC4795 interfaceC4795) {
        try {
            Field m20818 = m20818(MediaPlayer.class, f32937);
            MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) m20818.get(mediaPlayer);
            if (onSeekCompleteListener instanceof C4789) {
                return;
            }
            m20818.set(mediaPlayer, new C4789(onSeekCompleteListener, interfaceC4795));
        } catch (Exception e) {
            AbstractC4831.m21035(f32947, StringFog.decrypt("0AkniLQS0AqVCTCXqlPaAfoVBoKjWfoL2As5grJX9Q3GDzCJo0A=\n", "tXtV58YyuWQ=\n"), (Throwable) e, false);
        }
    }

    /* renamed from: ﾒ */
    public static Object m20817(View view) {
        try {
            synchronized (AbstractC3929.class) {
                try {
                    if (f32932 == null) {
                        f32932 = m20818(View.class, f32943);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f32932.get(view);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ﾒ */
    public static Field m20818(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            AbstractC4831.m21035(f32947, StringFog.decrypt("NC0flEjvoSpxOAiPfqqrKDAtCJ98pq0oNQ==\n", "UV9t+zrPyEQ=\n"), (Throwable) e, false);
            return null;
        }
    }
}
