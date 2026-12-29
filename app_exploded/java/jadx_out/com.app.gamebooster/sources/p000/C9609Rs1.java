package p000;

import okio.BufferedSource;
import okio.ForwardingSource;

/* renamed from: Rs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9609Rs1 extends ForwardingSource {

    /* renamed from: b */
    public final /* synthetic */ C9663Ss1 f13419b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9609Rs1(BufferedSource bufferedSource, C9663Ss1 c9663Ss1) {
        super(bufferedSource);
        this.f13419b = c9663Ss1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if ((r8 + 100000000) < r6) goto L13;
     */
    @Override // okio.ForwardingSource, okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long read(okio.Buffer r13, long r14) {
        /*
            r12 = this;
            java.lang.String r0 = "sink"
            p000.AbstractC10379bz0.m10865q(r13, r0)
            long r13 = super.read(r13, r14)
            r0 = -1
            int r15 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            Ss1 r0 = r12.f13419b
            if (r15 == 0) goto L16
            long r1 = r0.f14183g
            long r1 = r1 + r13
            r0.f14183g = r1
        L16:
            z81 r1 = r0.f14181e
            long r2 = r0.f14183g
            okhttp3.ResponseBody r0 = r0.f14180d
            long r4 = r0.getContentLength()
            if (r15 != 0) goto L24
            r15 = 1
            goto L25
        L24:
            r15 = 0
        L25:
            r1.getClass()
            long r6 = java.lang.System.nanoTime()
            if (r15 != 0) goto L3e
            u81 r15 = com.facebook.react.modules.network.NetworkingModule.Companion
            long r8 = r1.f61647a
            r15.getClass()
            r15 = 100000000(0x5f5e100, float:2.3122341E-35)
            long r10 = (long) r15
            long r8 = r8 + r10
            int r15 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r15 >= 0) goto L6f
        L3e:
            java.lang.String r15 = r1.f61648b
            java.lang.String r0 = "text"
            boolean r15 = r15.equals(r0)
            if (r15 == 0) goto L49
            goto L6f
        L49:
            com.facebook.react.bridge.ReactApplicationContext r15 = r1.f61649c
            int r0 = r1.f61650d
            if (r15 == 0) goto L6d
            com.facebook.react.bridge.WritableArray r8 = com.facebook.react.bridge.Arguments.createArray()
            java.lang.String r9 = "createArray(...)"
            p000.AbstractC10379bz0.m10864p(r8, r9)
            com.facebook.react.bridge.ReadableArrayBuilder r9 = new com.facebook.react.bridge.ReadableArrayBuilder
            r9.<init>(r8)
            r9.add(r0)
            int r0 = (int) r2
            r9.add(r0)
            int r0 = (int) r4
            r9.add(r0)
            java.lang.String r0 = "didReceiveNetworkDataProgress"
            r15.emitDeviceEvent(r0, r8)
        L6d:
            r1.f61647a = r6
        L6f:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9609Rs1.read(okio.Buffer, long):long");
    }
}
