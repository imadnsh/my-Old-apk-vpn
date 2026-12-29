package p000;

/* renamed from: ik1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11477ik1 extends Thread {
    /* JADX WARN: Incorrect condition in loop: B:3:0x0005 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            r0 = 0
        L1:
            int r1 = com.speedchecker.android.sdk.Public.PacketLossTest.access$200()
            if (r0 >= r1) goto L5e
            boolean r1 = r6.isInterrupted()
            if (r1 == 0) goto Le
            goto L5e
        Le:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SCv1|"
            r1.<init>(r2)
            java.lang.String r2 = com.speedchecker.android.sdk.Public.PacketLossTest.access$300()
            r1.append(r2)
            java.lang.String r2 = "|"
            r1.append(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "%03d"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            byte[] r1 = r1.getBytes()
            java.net.DatagramPacket r2 = new java.net.DatagramPacket
            int r3 = r1.length
            java.net.InetAddress r4 = com.speedchecker.android.sdk.Public.PacketLossTest.access$400()
            java.lang.Integer r5 = com.speedchecker.android.sdk.Public.PacketLossTest.access$500()
            int r5 = r5.intValue()
            r2.<init>(r1, r3, r4, r5)
            java.net.DatagramSocket r1 = com.speedchecker.android.sdk.Public.PacketLossTest.access$600()     // Catch: java.lang.Exception -> L5b
            r1.send(r2)     // Catch: java.lang.Exception -> L5b
            com.speedchecker.android.sdk.Public.PacketLossTest.access$708()     // Catch: java.lang.Exception -> L5b
            r1 = 50
            p000.Sw2.m6848m(r1)     // Catch: java.lang.Exception -> L5b
        L5b:
            int r0 = r0 + 1
            goto L1
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11477ik1.run():void");
    }
}
