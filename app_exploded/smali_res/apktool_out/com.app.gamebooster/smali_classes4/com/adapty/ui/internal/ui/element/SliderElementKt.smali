.class public final Lcom/adapty/ui/internal/ui/element/SliderElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\"\u0017\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\"\u0017\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0002\"\u0017\u0010\u0004\u001a\u00020\u00008\u0002X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0002\"\u0017\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0008"
    }
    d2 = {
        "LGV;",
        "TrackHeight",
        "F",
        "ThumbSize",
        "ThumbElevation",
        "Lzz;",
        "InactiveTrackColor",
        "J",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final InactiveTrackColor:J

.field private static final ThumbElevation:F

.field private static final ThumbSize:F

.field private static final TrackHeight:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x4

    int-to-float v0, v0

    sput v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->TrackHeight:F

    const/16 v1, 0x1c

    int-to-float v1, v1

    sput v1, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->ThumbSize:F

    sput v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->ThumbElevation:F

    const-wide v0, 0xffe5e5eaL

    invoke-static {v0, v1}, LyB2;->f(J)J

    move-result-wide v0

    sput-wide v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->InactiveTrackColor:J

    return-void
.end method

.method public static final synthetic access$getInactiveTrackColor$p()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->InactiveTrackColor:J

    return-wide v0
.end method

.method public static final synthetic access$getThumbElevation$p()F
    .locals 1

    sget v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->ThumbElevation:F

    return v0
.end method

.method public static final synthetic access$getThumbSize$p()F
    .locals 1

    sget v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->ThumbSize:F

    return v0
.end method

.method public static final synthetic access$getTrackHeight$p()F
    .locals 1

    sget v0, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->TrackHeight:F

    return v0
.end method
