package p000;

import android.media.MediaCodec;
import android.os.SystemClock;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Pair;
import okhttp3.MediaType;
import org.json.JSONObject;

/* renamed from: Qc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9523Qc1 implements InterfaceC8845Do1, C50, GT1, IX0, InterfaceC0128By, InterfaceC8091sH {

    /* renamed from: a */
    public final /* synthetic */ int f12557a;

    public /* synthetic */ C9523Qc1(int i) {
        this.f12557a = i;
    }

    /* renamed from: c */
    public static final JSONObject m6068c(C12425oZ1 c12425oZ1) {
        MediaType mediaType = NE1.f9991b;
        return new JSONObject(AbstractC10949fW0.m29437j0(new Pair("file", c12425oZ1.f54055a), new Pair("methodName", c12425oZ1.f54057c), new Pair("lineNumber", Integer.valueOf(c12425oZ1.f54058d)), new Pair("column", Integer.valueOf(c12425oZ1.f54059e))));
    }

    /* renamed from: e */
    public static MediaCodec m6069e(HX0 hx0) {
        Assertions.checkNotNull(hx0.f5836a);
        String str = hx0.f5836a.f10236a;
        TraceUtil.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        TraceUtil.endSection();
        return createByCodecName;
    }

    @Override // p000.GT1
    /* renamed from: a */
    public InterfaceC13999y90 mo2630a(C12513p22 c12513p22) {
        return new C6556fK(ET1.f3413a, 1);
    }

    @Override // p000.InterfaceC0128By
    /* renamed from: b */
    public long mo943b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p000.IX0
    /* renamed from: d */
    public JX0 mo3600d(HX0 hx0) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = m6069e(hx0);
            TraceUtil.beginSection("configureCodec");
            mediaCodec.configure(hx0.f5837b, hx0.f5839d, hx0.f5840e, 0);
            TraceUtil.endSection();
            TraceUtil.beginSection("startCodec");
            mediaCodec.start();
            TraceUtil.endSection();
            return new C13823x42(mediaCodec);
        } catch (IOException | RuntimeException e) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        C9695Th1 c9695Th1 = new C9695Th1();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(EnumC10196as1.f21551a, new C1508Wk(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(EnumC10196as1.f21553c, new C1508Wk(1000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC11582jM1.f49963b)));
        if (unmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(EnumC10196as1.f21552b, new C1508Wk(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() < EnumC10196as1.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C1441Vk(c9695Th1, hashMap);
    }

    public String toString() {
        switch (this.f12557a) {
            case 6:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }
}
