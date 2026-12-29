package p000;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import com.ironsource.C3597R5;
import com.speedchecker.android.sdk.Public.EDebug;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.android.replay.video.C7104b;
import java.io.DataOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* renamed from: ig */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6773ig {

    /* renamed from: a */
    public Object f47235a;

    /* renamed from: b */
    public Object f47236b;

    /* renamed from: c */
    public Object f47237c;

    /* renamed from: d */
    public Object f47238d;

    /* renamed from: e */
    public Object f47239e;

    /* renamed from: f */
    public Object f47240f;

    /* renamed from: g */
    public Object f47241g;

    /* renamed from: h */
    public Object f47242h;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0218 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #3 {Exception -> 0x0023, blocks: (B:3:0x0006, B:5:0x001a, B:7:0x002d, B:8:0x0034, B:17:0x00b8, B:21:0x0144, B:23:0x0147, B:27:0x01ef, B:28:0x0153, B:31:0x018b, B:33:0x019f, B:34:0x01a5, B:36:0x01c3, B:37:0x01e9, B:43:0x01f7, B:45:0x0204, B:47:0x020a, B:48:0x0212, B:50:0x0218, B:84:0x02bf, B:87:0x02c3, B:94:0x00b2, B:97:0x0027, B:10:0x0081, B:12:0x008f, B:14:0x0097, B:16:0x009d, B:53:0x0220, B:55:0x0230, B:57:0x023a, B:59:0x0244, B:61:0x024e, B:66:0x0259, B:68:0x028c, B:73:0x029b, B:75:0x02bb), top: B:2:0x0006, inners: #0, #1, #2 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m30352a(p000.C6773ig r20, p000.Kx2 r21) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6773ig.m30352a(ig, Kx2):void");
    }

    /* renamed from: d */
    public static boolean m30353d(Context context, String str) {
        HttpURLConnection httpURLConnection;
        EDebug.m27038l("AkamaiTest::SendBackupToLogA - START");
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                String str2 = AbstractC10684dr2.m28923a(context).f60835p;
                String m35551c = AbstractC13802wx2.m35551c(context);
                if (m35551c != null) {
                    str2 = m35551c;
                }
                EDebug.m27038l("AkamaiTest:SendBackupToLogA: URL -> " + str2 + "/loga");
                httpURLConnection = (HttpURLConnection) new URL(str2.concat("/loga")).openConnection();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", C3597R5.f29669M);
            httpURLConnection.setChunkedStreamingMode(0);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            String replace = str.replace("\\\\u", "\\u");
            EDebug.m27038l("AkamaiTest::SendBackupToLogA: Prepared data -> " + replace);
            dataOutputStream.writeBytes(replace);
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            EDebug.m27038l("AkamaiTest::SendBackupToLogA:responseCode -> " + responseCode);
            boolean z = responseCode == 200;
            httpURLConnection.disconnect();
            return z;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            EDebug.m27040l(e);
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(57:0|1|(30:2|3|(1:5)|6|7|8|9|10|(4:226|227|(2:232|228)|235)|12|13|14|15|16|17|18|19|21|22|23|24|25|26|(3:207|208|209)(1:28)|29|30|31|32|33|34)|(51:36|(3:197|198|199)(1:38)|39|40|41|(2:194|195)|43|44|(1:46)(1:190)|(1:50)|(1:54)|(1:58)|(1:62)|(1:66)|(1:70)|(1:74)|(1:78)|(1:82)|(1:86)|87|88|(1:90)|(3:94|(2:97|95)|98)|(1:102)|103|(1:105)|142|143|(1:145)(1:185)|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|(1:162)|163|(1:165)|166|167|115|(1:(1:134)(6:125|126|127|128|129|130))(2:118|119))|203|(0)(0)|39|40|41|(0)|43|44|(0)(0)|(2:48|50)|(2:52|54)|(2:56|58)|(2:60|62)|(2:64|66)|(2:68|70)|(2:72|74)|(2:76|78)|(2:80|82)|(2:84|86)|87|88|(0)|(4:92|94|(1:95)|98)|(2:100|102)|103|(0)|142|143|(0)(0)|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|(0)|163|(0)|166|167|115|(0)|(1:135)(1:136)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0446, code lost:
    
        r13.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x03ba, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03bb, code lost:
    
        r13 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03d6, code lost:
    
        r6 = ":";
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03d9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03da, code lost:
    
        r5 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03dd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03de, code lost:
    
        r5 = r30;
        r6 = ":";
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03e5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03e6, code lost:
    
        r5 = r30;
        r6 = ":";
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03f4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03f5, code lost:
    
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03f1, code lost:
    
        r4 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03f8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03f9, code lost:
    
        r2 = r28;
        r4 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03f0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b5 A[Catch: all -> 0x0114, Exception -> 0x01b2, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01b2, blocks: (B:195:0x01a8, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:105:0x02b5), top: B:194:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x044e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x046d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b2 A[Catch: all -> 0x0114, Exception -> 0x03ba, TryCatch #22 {all -> 0x0114, blocks: (B:25:0x00e8, B:208:0x00f2, B:31:0x0131, B:34:0x0137, B:36:0x013b, B:198:0x0143, B:41:0x019a, B:195:0x01a8, B:44:0x01b6, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:88:0x026d, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:103:0x02af, B:105:0x02b5, B:143:0x02be, B:146:0x02cf, B:149:0x02d6, B:151:0x0376, B:154:0x0395, B:157:0x039a, B:160:0x039f, B:162:0x03b2, B:163:0x03bf, B:165:0x03c5, B:166:0x03cc, B:185:0x02c7), top: B:24:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c5 A[Catch: all -> 0x0114, Exception -> 0x03ba, TryCatch #22 {all -> 0x0114, blocks: (B:25:0x00e8, B:208:0x00f2, B:31:0x0131, B:34:0x0137, B:36:0x013b, B:198:0x0143, B:41:0x019a, B:195:0x01a8, B:44:0x01b6, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:88:0x026d, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:103:0x02af, B:105:0x02b5, B:143:0x02be, B:146:0x02cf, B:149:0x02d6, B:151:0x0376, B:154:0x0395, B:157:0x039a, B:160:0x039f, B:162:0x03b2, B:163:0x03bf, B:165:0x03c5, B:166:0x03cc, B:185:0x02c7), top: B:24:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c7 A[Catch: all -> 0x0114, Exception -> 0x03f0, TRY_ENTER, TryCatch #0 {Exception -> 0x03f0, blocks: (B:41:0x019a, B:143:0x02be, B:146:0x02cf, B:185:0x02c7), top: B:40:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01bc A[Catch: all -> 0x0114, Exception -> 0x01b2, TRY_ENTER, TryCatch #5 {Exception -> 0x01b2, blocks: (B:195:0x01a8, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:105:0x02b5), top: B:194:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0273 A[Catch: all -> 0x0114, Exception -> 0x01b2, TRY_ENTER, TryCatch #5 {Exception -> 0x01b2, blocks: (B:195:0x01a8, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:105:0x02b5), top: B:194:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028e A[Catch: all -> 0x0114, Exception -> 0x01b2, LOOP:0: B:95:0x0288->B:97:0x028e, LOOP_END, TryCatch #5 {Exception -> 0x01b2, blocks: (B:195:0x01a8, B:46:0x01bc, B:48:0x01eb, B:50:0x01f1, B:52:0x01f8, B:54:0x01fe, B:56:0x0205, B:58:0x020b, B:60:0x0212, B:62:0x0218, B:64:0x021f, B:66:0x0225, B:68:0x022c, B:70:0x0232, B:72:0x0239, B:74:0x023f, B:76:0x0246, B:78:0x024c, B:80:0x0253, B:82:0x0259, B:84:0x0260, B:86:0x0266, B:90:0x0273, B:92:0x027a, B:94:0x0280, B:95:0x0288, B:97:0x028e, B:100:0x02a4, B:102:0x02aa, B:105:0x02b5), top: B:194:0x01a8 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m30354b(android.content.Context r28, p000.C12827qy2 r29, int r30) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6773ig.m30354b(android.content.Context, qy2, int):void");
    }

    /* renamed from: c */
    public void m30355c(boolean z) {
        InterfaceC13313tx2 interfaceC13313tx2 = (InterfaceC13313tx2) this.f47241g;
        if (interfaceC13313tx2 != null) {
            interfaceC13313tx2.mo5075a();
        }
        Thread thread = (Thread) this.f47240f;
        if (thread != null) {
            thread.interrupt();
        }
        Hx2 hx2 = (Hx2) this.f47236b;
        if (hx2 != null) {
            hx2.mo1237a(z);
        }
    }

    /* renamed from: e */
    public void m30356e(boolean z) {
        ByteBuffer byteBuffer;
        C7104b c7104b = (C7104b) this.f47241g;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) this.f47240f;
        MediaCodec mediaCodec = (MediaCodec) this.f47238d;
        C6864U2 c6864u2 = (C6864U2) this.f47235a;
        if (c6864u2.getSessionReplay().f47609o) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: drainCodec(" + z + ')', new Object[0]);
        }
        if (z) {
            if (c6864u2.getSessionReplay().f47609o) {
                c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        int i = 0;
        do {
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 100000L);
            if (dequeueOutputBuffer != -1) {
                if (dequeueOutputBuffer == -3) {
                    outputBuffers = mediaCodec.getOutputBuffers();
                } else if (dequeueOutputBuffer == -2) {
                    if (c7104b.f48540c) {
                        throw new RuntimeException("format changed twice");
                    }
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    AbstractC10379bz0.m10864p(outputFormat, "getOutputFormat(...)");
                    if (c6864u2.getSessionReplay().f47609o) {
                        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                    }
                    MediaMuxer mediaMuxer = c7104b.f48539b;
                    c7104b.f48541d = mediaMuxer.addTrack(outputFormat);
                    mediaMuxer.start();
                    c7104b.f48540c = true;
                } else if (dequeueOutputBuffer < 0) {
                    if (c6864u2.getSessionReplay().f47609o) {
                        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC9327Mm1.m4805l(dequeueOutputBuffer, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "), new Object[0]);
                    }
                    i++;
                } else {
                    if (outputBuffers == null || (byteBuffer = outputBuffers[dequeueOutputBuffer]) == null) {
                        throw new RuntimeException(GD0.m2526h(dequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                    }
                    if ((bufferInfo.flags & 2) != 0) {
                        if (c6864u2.getSessionReplay().f47609o) {
                            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                        }
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0) {
                        if (!c7104b.f48540c) {
                            throw new RuntimeException("muxer hasn't started");
                        }
                        long j = c7104b.f48538a;
                        int i2 = c7104b.f48542e;
                        c7104b.f48542e = i2 + 1;
                        long j2 = j * i2;
                        c7104b.f48543f = j2;
                        bufferInfo.presentationTimeUs = j2;
                        c7104b.f48539b.writeSampleData(c7104b.f48541d, byteBuffer, bufferInfo);
                        if (c6864u2.getSessionReplay().f47609o) {
                            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC0804Lz.m4590g(bufferInfo.size, " bytes to muxer", new StringBuilder("[Encoder]: sent ")), new Object[0]);
                        }
                    }
                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        if (c6864u2.getSessionReplay().f47609o) {
                            if (z) {
                                c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                                return;
                            } else {
                                c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                                return;
                            }
                        }
                        return;
                    }
                }
                i = 0;
            } else {
                if (!z) {
                    return;
                }
                i++;
                if (c6864u2.getSessionReplay().f47609o) {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            }
        } while (i < 10);
        c6864u2.getLogger().mo30505i(EnumC7361t2.WARNING, GD0.m2526h(i, "[Encoder]: encoder made no progress for ", " iterations, dropping the remaining frames"), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m30357f(android.graphics.Bitmap r5) {
        /*
            r4 = this;
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "MANUFACTURER"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.String r1 = "xiaomi"
            r2 = 1
            boolean r1 = p000.AbstractC13814x12.m35631y0(r0, r1, r2)
            r3 = 0
            if (r1 != 0) goto L41
            java.lang.String r1 = "motorola"
            boolean r0 = p000.AbstractC13814x12.m35631y0(r0, r1, r2)
            if (r0 != 0) goto L41
            io.sentry.android.replay.util.g r0 = io.sentry.android.replay.util.EnumC7099g.SOC_MANUFACTURER
            java.lang.String r1 = io.sentry.android.replay.util.C7101i.m30948a(r0)
            java.lang.String r2 = "spreadtrum"
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 != 0) goto L41
            java.lang.String r0 = io.sentry.android.replay.util.C7101i.m30948a(r0)
            java.lang.String r1 = "unisoc"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L34
            goto L41
        L34:
            java.lang.Object r0 = r4.f47242h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L3f
            android.graphics.Canvas r0 = r0.lockHardwareCanvas()
            goto L4b
        L3f:
            r0 = r3
            goto L4b
        L41:
            java.lang.Object r0 = r4.f47242h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L3f
            android.graphics.Canvas r0 = r0.lockCanvas(r3)
        L4b:
            if (r0 == 0) goto L51
            r1 = 0
            r0.drawBitmap(r5, r1, r1, r3)
        L51:
            java.lang.Object r5 = r4.f47242h
            android.view.Surface r5 = (android.view.Surface) r5
            if (r5 == 0) goto L5a
            r5.unlockCanvasAndPost(r0)
        L5a:
            r5 = 0
            r4.m30356e(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6773ig.m30357f(android.graphics.Bitmap):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: g */
    public InterfaceC0580Io m30358g() {
        char c;
        C12147mq1 c12147mq1 = (C12147mq1) this.f47235a;
        Z81 z81 = c12147mq1.f52762b;
        Y81 y81 = c12147mq1.f52764d;
        if (((InterfaceC0580Io) this.f47237c) == null) {
            String str = c12147mq1.f52769i;
            switch (str.hashCode()) {
                case -1868884870:
                    if (str.equals("legacy_default_params")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1106578487:
                    if (str.equals("legacy")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -404562712:
                    if (str.equals("experimental")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -402149703:
                    if (str.equals("dummy_with_tracking")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 95945896:
                    if (str.equals("dummy")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                this.f47237c = new C1425VX();
            } else if (c == 1) {
                this.f47237c = new K71(13);
            } else if (c == 2) {
                this.f47237c = new C1774aj(c12147mq1.f52770j, Z81.m8821y());
            } else if (c != 3) {
                this.f47237c = new C1514Wq(y81, c12147mq1.f52761a, z81);
            } else {
                this.f47237c = new C1514Wq(y81, AbstractC8232uN.m34877a(), z81);
            }
        }
        return (InterfaceC0580Io) this.f47237c;
    }

    /* renamed from: h */
    public C9076Hw0 m30359h(int i) {
        AbstractC11281hZ0 abstractC11281hZ0;
        if (((C9076Hw0) this.f47240f) == null) {
            C12147mq1 c12147mq1 = (C12147mq1) this.f47235a;
            Z81 z81 = c12147mq1.f52766f;
            C12310nq1 c12310nq1 = c12147mq1.f52765e;
            Y81 y81 = c12147mq1.f52764d;
            if (i == 0) {
                if (((AbstractC11281hZ0) this.f47239e) == null) {
                    try {
                        this.f47239e = (AbstractC11281hZ0) NativeMemoryChunkPool.class.getConstructor(InterfaceC11933lZ0.class, C12310nq1.class, InterfaceC12476oq1.class).newInstance(y81, c12310nq1, z81);
                    } catch (ClassNotFoundException e) {
                        AbstractC13498v50.m35063i("PoolFactory", "", e);
                        this.f47239e = null;
                    } catch (IllegalAccessException e2) {
                        AbstractC13498v50.m35063i("PoolFactory", "", e2);
                        this.f47239e = null;
                    } catch (InstantiationException e3) {
                        AbstractC13498v50.m35063i("PoolFactory", "", e3);
                        this.f47239e = null;
                    } catch (NoSuchMethodException e4) {
                        AbstractC13498v50.m35063i("PoolFactory", "", e4);
                        this.f47239e = null;
                    } catch (InvocationTargetException e5) {
                        AbstractC13498v50.m35063i("PoolFactory", "", e5);
                        this.f47239e = null;
                    }
                }
                abstractC11281hZ0 = (AbstractC11281hZ0) this.f47239e;
            } else if (i == 1) {
                if (((AbstractC11281hZ0) this.f47238d) == null) {
                    try {
                        this.f47238d = (AbstractC11281hZ0) BufferMemoryChunkPool.class.getConstructor(InterfaceC11933lZ0.class, C12310nq1.class, InterfaceC12476oq1.class).newInstance(y81, c12310nq1, z81);
                    } catch (ClassNotFoundException unused) {
                        this.f47238d = null;
                    } catch (IllegalAccessException unused2) {
                        this.f47238d = null;
                    } catch (InstantiationException unused3) {
                        this.f47238d = null;
                    } catch (NoSuchMethodException unused4) {
                        this.f47238d = null;
                    } catch (InvocationTargetException unused5) {
                        this.f47238d = null;
                    }
                }
                abstractC11281hZ0 = (AbstractC11281hZ0) this.f47238d;
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Invalid MemoryChunkType");
                }
                if (((AbstractC11281hZ0) this.f47236b) == null) {
                    try {
                        this.f47236b = (AbstractC11281hZ0) AshmemMemoryChunkPool.class.getConstructor(InterfaceC11933lZ0.class, C12310nq1.class, InterfaceC12476oq1.class).newInstance(y81, c12310nq1, z81);
                    } catch (ClassNotFoundException unused6) {
                        this.f47236b = null;
                    } catch (IllegalAccessException unused7) {
                        this.f47236b = null;
                    } catch (InstantiationException unused8) {
                        this.f47236b = null;
                    } catch (NoSuchMethodException unused9) {
                        this.f47236b = null;
                    } catch (InvocationTargetException unused10) {
                        this.f47236b = null;
                    }
                }
                abstractC11281hZ0 = (AbstractC11281hZ0) this.f47236b;
            }
            AbstractC8978Ga2.m2708n(abstractC11281hZ0, "failed to get pool for chunk type: " + i);
            this.f47240f = new C9076Hw0(abstractC11281hZ0, m30360i());
        }
        return (C9076Hw0) this.f47240f;
    }

    /* renamed from: i */
    public C6454dm m30360i() {
        if (((C6454dm) this.f47241g) == null) {
            if (((C9960Yf0) this.f47242h) == null) {
                C12147mq1 c12147mq1 = (C12147mq1) this.f47235a;
                this.f47242h = new C9960Yf0(c12147mq1.f52764d, c12147mq1.f52767g, c12147mq1.f52768h);
            }
            this.f47241g = new C6454dm((C9960Yf0) this.f47242h);
        }
        return (C6454dm) this.f47241g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v14, types: [io.sentry.t2] */
    /* JADX WARN: Type inference failed for: r3v16, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r3v3, types: [io.sentry.t2] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r6v2, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r6v5, types: [io.sentry.ILogger] */
    /* renamed from: j */
    public void m30361j() {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        String str;
        MediaCodec mediaCodec3;
        MediaCodec mediaCodec4;
        String str2;
        C7104b c7104b = (C7104b) this.f47241g;
        String str3 = "Failed to release Surface";
        String str4 = "Failed to release MediaCodec";
        MediaCodec mediaCodec5 = (MediaCodec) this.f47238d;
        C6864U2 c6864u2 = (C6864U2) this.f47235a;
        try {
            try {
                m30356e(true);
                mediaCodec5.stop();
                try {
                    mediaCodec5.release();
                    mediaCodec3 = mediaCodec5;
                } catch (RuntimeException e) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to release MediaCodec", e);
                    mediaCodec3 = e;
                }
                try {
                    ?? r3 = (Surface) this.f47242h;
                    str2 = r3;
                    mediaCodec4 = mediaCodec3;
                    if (r3 != 0) {
                        r3.release();
                        str2 = r3;
                        mediaCodec4 = mediaCodec3;
                    }
                } catch (RuntimeException e2) {
                    ?? logger = c6864u2.getLogger();
                    logger.mo30504f(EnumC7361t2.DEBUG, "Failed to release Surface", e2);
                    str2 = e2;
                    mediaCodec4 = logger;
                }
                try {
                    c7104b.m30949a();
                    c7104b = c7104b;
                    str3 = str3;
                    str4 = str2;
                    mediaCodec5 = mediaCodec4;
                } catch (RuntimeException e3) {
                    ?? logger2 = c6864u2.getLogger();
                    ?? r32 = EnumC7361t2.DEBUG;
                    logger2.mo30504f(r32, "Failed to release MediaMuxer", e3);
                    c7104b = e3;
                    str3 = logger2;
                    str4 = r32;
                    mediaCodec5 = mediaCodec4;
                }
            } catch (Throwable th) {
                try {
                    mediaCodec5.release();
                } catch (RuntimeException e4) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, str4, e4);
                }
                try {
                    Surface surface = (Surface) this.f47242h;
                    if (surface != null) {
                        surface.release();
                    }
                } catch (RuntimeException e5) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, str3, e5);
                }
                try {
                    c7104b.m30949a();
                    throw th;
                } catch (RuntimeException e6) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to release MediaMuxer", e6);
                    throw th;
                }
            }
        } catch (RuntimeException e7) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to properly release video encoder", e7);
            try {
                mediaCodec5.release();
                mediaCodec = mediaCodec5;
            } catch (RuntimeException e8) {
                c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to release MediaCodec", e8);
                mediaCodec = e8;
            }
            try {
                ?? r33 = (Surface) this.f47242h;
                str = r33;
                mediaCodec2 = mediaCodec;
                if (r33 != 0) {
                    r33.release();
                    str = r33;
                    mediaCodec2 = mediaCodec;
                }
            } catch (RuntimeException e9) {
                ?? logger3 = c6864u2.getLogger();
                logger3.mo30504f(EnumC7361t2.DEBUG, "Failed to release Surface", e9);
                str = e9;
                mediaCodec2 = logger3;
            }
            try {
                c7104b.m30949a();
                c7104b = c7104b;
                str3 = str3;
                str4 = str;
                mediaCodec5 = mediaCodec2;
            } catch (RuntimeException e10) {
                ?? logger4 = c6864u2.getLogger();
                ?? r34 = EnumC7361t2.DEBUG;
                logger4.mo30504f(r34, "Failed to release MediaMuxer", e10);
                c7104b = e10;
                str3 = logger4;
                str4 = r34;
                mediaCodec5 = mediaCodec2;
            }
        }
    }

    /* renamed from: k */
    public void m30362k(AppCompatActivity appCompatActivity) {
        LinkedHashMap linkedHashMap;
        C13497v42 c13497v42 = (C13497v42) new C0495HS(appCompatActivity).f5795c;
        ArrayList<String> stringArrayList = ((Bundle) c13497v42.getValue()).getStringArrayList("launchedKeys");
        if (stringArrayList != null) {
            this.f47241g = stringArrayList;
        }
        Bundle bundle = ((Bundle) c13497v42.getValue()).getBundle("keyToParamsForFallbackCallback");
        LinkedHashMap linkedHashMap2 = null;
        if (bundle != null) {
            Set<String> keySet = bundle.keySet();
            AbstractC10379bz0.m10864p(keySet, "keySet(...)");
            Set<String> set = keySet;
            int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(set, 10));
            if (m29786e0 < 16) {
                m29786e0 = 16;
            }
            linkedHashMap = new LinkedHashMap(m29786e0);
            for (Object obj : set) {
                String str = (String) obj;
                Serializable serializable = Build.VERSION.SDK_INT >= 33 ? bundle.getSerializable(str, Serializable.class) : bundle.getSerializable(str);
                if (serializable == null) {
                    throw new IllegalStateException(AbstractC8323vk.m35203n("For a key '", str, "' there should be a serializable class available"));
                }
                linkedHashMap.put(obj, serializable);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            ((HashMap) this.f47240f).putAll(linkedHashMap);
        }
        Bundle bundle2 = ((Bundle) c13497v42.getValue()).getBundle("pendingResult");
        if (bundle2 != null) {
            ((Bundle) this.f47242h).putAll(bundle2);
        }
        Bundle bundle3 = (Bundle) c13497v42.getValue();
        Serializable serializable2 = Build.VERSION.SDK_INT >= 33 ? bundle3.getSerializable("random", Serializable.class) : bundle3.getSerializable("random");
        if (serializable2 != null) {
            this.f47235a = (Random) serializable2;
        }
        Bundle bundle4 = ((Bundle) c13497v42.getValue()).getBundle("keyToRequestCode");
        if (bundle4 != null) {
            Set<String> keySet2 = bundle4.keySet();
            AbstractC10379bz0.m10862n(keySet2);
            Set<String> set2 = keySet2;
            int m29786e02 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(set2, 10));
            linkedHashMap2 = new LinkedHashMap(m29786e02 >= 16 ? m29786e02 : 16);
            for (Object obj2 : set2) {
                linkedHashMap2.put(obj2, Integer.valueOf(bundle4.getInt((String) obj2)));
            }
        }
        if (linkedHashMap2 != null) {
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str2 = (String) entry.getKey();
                int intValue = ((Number) entry.getValue()).intValue();
                ((HashMap) this.f47237c).put(str2, Integer.valueOf(intValue));
                ((HashMap) this.f47236b).put(Integer.valueOf(intValue), str2);
            }
        }
    }
}
