.class public final Lcom/unity3d/ads/core/extensions/TimestampExtensionsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "millis",
        "Lcom/google/protobuf/j;",
        "fromMillis",
        "(J)Lcom/google/protobuf/j;",
        "duration",
        "(J)J",
        "unity-ads_defaultRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final duration(J)J
    .locals 2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    sub-long/2addr v0, p0

    return-wide v0
.end method

.method public static final fromMillis(J)Lcom/google/protobuf/j;
    .locals 5

    invoke-static {}, Lcom/google/protobuf/j;->i()LSb2;

    move-result-object v0

    const/16 v1, 0x3e8

    int-to-long v1, v1

    div-long v3, p0, v1

    invoke-virtual {v0, v3, v4}, LSb2;->c(J)V

    rem-long/2addr p0, v1

    const v1, 0xf4240

    int-to-long v1, v1

    mul-long/2addr p0, v1

    long-to-int p0, p0

    invoke-virtual {v0, p0}, LSb2;->b(I)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p0

    const-string p1, "build(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lcom/google/protobuf/j;

    return-object p0
.end method
