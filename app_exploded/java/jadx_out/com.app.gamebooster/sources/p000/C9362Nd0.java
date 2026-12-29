package p000;

import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: Nd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9362Nd0 implements InterfaceC12354o50 {

    /* renamed from: I */
    public static final byte[] f10311I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: J */
    public static final Format f10312J = new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_EMSG).build();

    /* renamed from: A */
    public int f10313A;

    /* renamed from: B */
    public int f10314B;

    /* renamed from: C */
    public int f10315C;

    /* renamed from: D */
    public boolean f10316D;

    /* renamed from: E */
    public InterfaceC12846r50 f10317E;

    /* renamed from: F */
    public Yc2[] f10318F;

    /* renamed from: G */
    public Yc2[] f10319G;

    /* renamed from: H */
    public boolean f10320H;

    /* renamed from: a */
    public final C1162RP f10321a;

    /* renamed from: b */
    public final int f10322b;

    /* renamed from: c */
    public final List f10323c;

    /* renamed from: d */
    public final SparseArray f10324d;

    /* renamed from: e */
    public final ParsableByteArray f10325e;

    /* renamed from: f */
    public final ParsableByteArray f10326f;

    /* renamed from: g */
    public final ParsableByteArray f10327g;

    /* renamed from: h */
    public final byte[] f10328h;

    /* renamed from: i */
    public final ParsableByteArray f10329i;

    /* renamed from: j */
    public final TimestampAdjuster f10330j;

    /* renamed from: k */
    public final C9568Qz0 f10331k;

    /* renamed from: l */
    public final ParsableByteArray f10332l;

    /* renamed from: m */
    public final ArrayDeque f10333m;

    /* renamed from: n */
    public final ArrayDeque f10334n;

    /* renamed from: o */
    public C11081gG1 f10335o;

    /* renamed from: p */
    public int f10336p;

    /* renamed from: q */
    public int f10337q;

    /* renamed from: r */
    public long f10338r;

    /* renamed from: s */
    public int f10339s;

    /* renamed from: t */
    public ParsableByteArray f10340t;

    /* renamed from: u */
    public long f10341u;

    /* renamed from: v */
    public int f10342v;

    /* renamed from: w */
    public long f10343w;

    /* renamed from: x */
    public long f10344x;

    /* renamed from: y */
    public long f10345y;

    /* renamed from: z */
    public C9308Md0 f10346z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9362Nd0(int i, C1162RP c1162rp) {
        this(c1162rp, i, null, C11081gG1.f45491e);
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
    }

    /* renamed from: d */
    public static DrmInitData m5015d(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            C1439Vi c1439Vi = (C1439Vi) list.get(i);
            if (c1439Vi.f17139b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = c1439Vi.f16449c.getData();
                C0473H9 m34340R = AbstractC13100sh0.m34340R(data);
                UUID uuid = m34340R == null ? null : (UUID) m34340R.f5504c;
                if (uuid == null) {
                    Log.m10132w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, data));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: f */
    public static void m5016f(ParsableByteArray parsableByteArray, int i, Sc2 sc2) {
        parsableByteArray.setPosition(i + 8);
        int readInt = parsableByteArray.readInt();
        if ((readInt & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (readInt & 2) != 0;
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (readUnsignedIntToInt == 0) {
            Arrays.fill(sc2.f14017l, 0, sc2.f14010e, false);
            return;
        }
        int i2 = sc2.f14010e;
        ParsableByteArray parsableByteArray2 = sc2.f14019n;
        if (readUnsignedIntToInt != i2) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(readUnsignedIntToInt, "Senc sample count ", " is different from fragment sample count");
            m4814u.append(sc2.f14010e);
            throw ParserException.createForMalformedContainer(m4814u.toString(), null);
        }
        Arrays.fill(sc2.f14017l, 0, readUnsignedIntToInt, z);
        parsableByteArray2.reset(parsableByteArray.bytesLeft());
        sc2.f14016k = true;
        sc2.f14020o = true;
        parsableByteArray.readBytes(parsableByteArray2.getData(), 0, parsableByteArray2.limit());
        parsableByteArray2.setPosition(0);
        sc2.f14020o = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x00c2, code lost:
    
        r3 = r2.f9449b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x00c8, code lost:
    
        if (r32.f10336p != 3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x00cc, code lost:
    
        if (r2.f9459l != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x00ce, code lost:
    
        r4 = r2.f9451d.f20191d[r2.f9453f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x00dd, code lost:
    
        r32.f10313A = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x00e3, code lost:
    
        if (r2.f9453f >= r2.f9456i) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x00e5, code lost:
    
        r0.mo5279i(r4);
        r0 = r2.m4757a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x00ec, code lost:
    
        if (r0 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x00ef, code lost:
    
        r4 = r3.f14019n;
        r0 = r0.f13248d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x00f3, code lost:
    
        if (r0 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x00f5, code lost:
    
        r4.skipBytes(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x00f8, code lost:
    
        r0 = r2.f9453f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x00fc, code lost:
    
        if (r3.f14016k == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0102, code lost:
    
        if (r3.f14017l[r0] == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0104, code lost:
    
        r4.skipBytes(r4.readUnsignedShort() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0110, code lost:
    
        if (r2.m4758b() != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0112, code lost:
    
        r32.f10346z = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0114, code lost:
    
        r32.f10336p = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0117, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x011f, code lost:
    
        if (r2.f9451d.f20188a.f11705g != 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0121, code lost:
    
        r32.f10313A = r4 - 8;
        r0.mo5279i(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0138, code lost:
    
        if (androidx.media3.common.MimeTypes.AUDIO_AC4.equals(r2.f9451d.f20188a.f11704f.sampleMimeType) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x013a, code lost:
    
        r32.f10314B = r2.m4759c(r32.f10313A, 7);
        r4 = r32.f10313A;
        r7 = r32.f10329i;
        p000.AbstractC8406x2.m35633a(r4, r7);
        r2.f9448a.mo3879b(r7, 7, 0);
        r32.f10314B += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x015d, code lost:
    
        r32.f10313A += r32.f10314B;
        r32.f10336p = 4;
        r32.f10315C = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0155, code lost:
    
        r32.f10314B = r2.m4759c(r32.f10313A, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x00d7, code lost:
    
        r4 = r3.f14013h[r2.f9453f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0169, code lost:
    
        r4 = r2.f9451d;
        r6 = r4.f20188a;
        r7 = r2.f9448a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0171, code lost:
    
        if (r2.f9459l != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0173, code lost:
    
        r13 = r4.f20193f[r2.f9453f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0180, code lost:
    
        if (r15 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0182, code lost:
    
        r13 = r15.adjustSampleTimestamp(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0186, code lost:
    
        r4 = r6.f11708j;
        r9 = r6.f11704f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x018a, code lost:
    
        if (r4 == 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x018c, code lost:
    
        r4 = r32.f10326f;
        r11 = r4.getData();
        r11[0] = 0;
        r11[1] = 0;
        r11[r34] = 0;
        r6 = r6.f11708j;
        r8 = r6 + 1;
        r6 = 4 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x01a6, code lost:
    
        if (r32.f10314B >= r32.f10313A) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x01a8, code lost:
    
        r5 = r32.f10315C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x01ac, code lost:
    
        if (r5 != 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x01ae, code lost:
    
        r0.readFully(r11, r6, r8);
        r4.setPosition(0);
        r5 = r4.readInt();
        r34 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x01bc, code lost:
    
        if (r5 < 1) goto L444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x01be, code lost:
    
        r32.f10315C = r5 - 1;
        r5 = r32.f10325e;
        r5.setPosition(0);
        r19 = r8;
        r7.mo3879b(r5, 4, 0);
        r7.mo3879b(r4, 1, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x01d5, code lost:
    
        if (r32.f10319G.length <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x01d7, code lost:
    
        r5 = r9.sampleMimeType;
        r6 = r11[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x01e1, code lost:
    
        if ("video/avc".equals(r5) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x01e3, code lost:
    
        r22 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x01e8, code lost:
    
        if ((r6 & 31) == 6) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x01fe, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0204, code lost:
    
        r32.f10316D = r5;
        r32.f10314B += 5;
        r32.f10313A += r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0212, code lost:
    
        r6 = r34;
        r8 = r19;
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x01f2, code lost:
    
        if ("video/hevc".equals(r5) == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x01fc, code lost:
    
        if (((r6 & 126) >> 1) != 39) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0203, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x01eb, code lost:
    
        r22 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0200, code lost:
    
        r22 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0221, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0222, code lost:
    
        r22 = r4;
        r34 = r6;
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x022b, code lost:
    
        if (r32.f10316D == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x022d, code lost:
    
        r6 = r32.f10327g;
        r6.reset(r5);
        r0.readFully(r6.getData(), 0, r32.f10315C);
        r7.mo3879b(r6, r32.f10315C, 0);
        r4 = r32.f10315C;
        r5 = p000.C10987fk0.m29594u0(r6.limit(), r6.getData());
        r6.setPosition("video/hevc".equals(r9.sampleMimeType) ? 1 : 0);
        r6.setLimit(r5);
        p000.AbstractC12602pe0.m33365h(r13, r6, r32.f10319G);
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0267, code lost:
    
        r32.f10314B += r4;
        r32.f10315C -= r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0261, code lost:
    
        r4 = r7.mo3881d(r0, r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0286, code lost:
    
        if (r2.f9459l != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0288, code lost:
    
        r11 = r2.f9451d.f20194g[r2.f9453f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x02a0, code lost:
    
        if (r2.m4757a() == null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x02a2, code lost:
    
        r11 = r11 | 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x02a5, code lost:
    
        r25 = r11;
        r0 = r2.m4757a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x02ab, code lost:
    
        if (r0 == null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x02ad, code lost:
    
        r28 = r0.f13247c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x02b4, code lost:
    
        r23 = r13;
        r7.mo3878a(r23, r25, r32.f10313A, 0, r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x02c5, code lost:
    
        if (r12.isEmpty() != false) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x02c7, code lost:
    
        r0 = (p000.C9254Ld0) r12.removeFirst();
        r32.f10342v -= r0.f8792c;
        r3 = r0.f8790a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x02d8, code lost:
    
        if (r0.f8791b == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x02da, code lost:
    
        r3 = r3 + r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x02dc, code lost:
    
        if (r15 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x02de, code lost:
    
        r3 = r15.adjustSampleTimestamp(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x02e2, code lost:
    
        r6 = r3;
        r3 = r32.f10318F;
        r4 = r3.length;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x02e7, code lost:
    
        if (r13 >= r4) goto L450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x02e9, code lost:
    
        r3[r13].mo3878a(r6, 1, r0.f8792c, r32.f10342v, null);
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x02fb, code lost:
    
        if (r2.m4758b() != false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x02fd, code lost:
    
        r32.f10346z = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0300, code lost:
    
        r32.f10336p = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0305, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x02b2, code lost:
    
        r28 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0297, code lost:
    
        if (r3.f14015j[r2.f9453f] == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0299, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x029b, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0272, code lost:
    
        r4 = r32.f10314B;
        r5 = r32.f10313A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0276, code lost:
    
        if (r4 >= r5) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0278, code lost:
    
        r32.f10314B += r7.mo3881d(r0, r5 - r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x017a, code lost:
    
        r13 = r3.f14014i[r2.f9453f];
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r33, p000.E80 r34) {
        /*
            Method dump skipped, instructions count: 2001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9362Nd0.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C11081gG1 c11081gG1;
        InterfaceC12421oX1 m3499x0 = IK1.m3499x0(interfaceC12520p50, true, false);
        if (m3499x0 != null) {
            c11081gG1 = AbstractC12315ns0.m32846u(m3499x0);
        } else {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            c11081gG1 = C11081gG1.f45491e;
        }
        this.f10335o = c11081gG1;
        return m3499x0 == null;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        SparseArray sparseArray = this.f10324d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((C9308Md0) sparseArray.valueAt(i)).m4760d();
        }
        this.f10334n.clear();
        this.f10342v = 0;
        this.f10343w = j2;
        this.f10333m.clear();
        this.f10336p = 0;
        this.f10339s = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:389:0x075b, code lost:
    
        r50.f10336p = 0;
        r50.f10339s = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0760, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0670  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5017g(long r51) {
        /*
            Method dump skipped, instructions count: 1889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9362Nd0.m5017g(long):void");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: i */
    public final List mo5018i() {
        return this.f10335o;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        int i;
        int i2 = this.f10322b;
        if ((i2 & 32) == 0) {
            interfaceC12846r50 = new Z22(interfaceC12846r50, this.f10321a);
        }
        this.f10317E = interfaceC12846r50;
        int i3 = 0;
        this.f10336p = 0;
        this.f10339s = 0;
        Yc2[] yc2Arr = new Yc2[2];
        this.f10318F = yc2Arr;
        int i4 = 100;
        if ((i2 & 4) != 0) {
            yc2Arr[0] = interfaceC12846r50.mo4490n(100, 5);
            i = 1;
            i4 = 101;
        } else {
            i = 0;
        }
        Yc2[] yc2Arr2 = (Yc2[]) Util.nullSafeArrayCopy(this.f10318F, i);
        this.f10318F = yc2Arr2;
        for (Yc2 yc2 : yc2Arr2) {
            yc2.mo3880c(f10312J);
        }
        List list = this.f10323c;
        this.f10319G = new Yc2[list.size()];
        while (i3 < this.f10319G.length) {
            Yc2 mo4490n = this.f10317E.mo4490n(i4, 3);
            mo4490n.mo3880c((Format) list.get(i3));
            this.f10319G[i3] = mo4490n;
            i3++;
            i4++;
        }
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }

    public C9362Nd0(C1162RP c1162rp, int i, TimestampAdjuster timestampAdjuster, List list) {
        this.f10321a = c1162rp;
        this.f10322b = i;
        this.f10330j = timestampAdjuster;
        this.f10323c = Collections.unmodifiableList(list);
        this.f10331k = new C9568Qz0(13);
        this.f10332l = new ParsableByteArray(16);
        this.f10325e = new ParsableByteArray(C10987fk0.f45165h);
        this.f10326f = new ParsableByteArray(5);
        this.f10327g = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.f10328h = bArr;
        this.f10329i = new ParsableByteArray(bArr);
        this.f10333m = new ArrayDeque();
        this.f10334n = new ArrayDeque();
        this.f10324d = new SparseArray();
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        this.f10335o = C11081gG1.f45491e;
        this.f10344x = C1848C.TIME_UNSET;
        this.f10343w = C1848C.TIME_UNSET;
        this.f10345y = C1848C.TIME_UNSET;
        this.f10317E = InterfaceC12846r50.f55934W8;
        this.f10318F = new Yc2[0];
        this.f10319G = new Yc2[0];
    }
}
