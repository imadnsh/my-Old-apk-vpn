.class public final Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSizeKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aK\u0010\u000c\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0016\u0008\u0002\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0000\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\r"
    }
    d2 = {
        "LV62;",
        "LM92;",
        "minFontSize",
        "maxFontSize",
        "stepSize",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/ui/OverflowResult;",
        "LTi2;",
        "onOverflowAtMin",
        "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
        "ScaleDownToFit-hd-i97E",
        "(LV62;JJJLkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
        "ScaleDownToFit",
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


# direct methods
.method public static final ScaleDownToFit-hd-i97E(LV62;JJJLkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV62;",
            "JJJ",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;"
        }
    .end annotation

    const-string v0, "$this$ScaleDownToFit"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    const/4 v9, 0x0

    move-wide v2, p1

    move-wide v4, p3

    move-wide v6, p5

    move-object/from16 v8, p7

    invoke-direct/range {v1 .. v9}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;-><init>(JJJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method

.method public static synthetic ScaleDownToFit-hd-i97E$default(LV62;JJJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
    .locals 10

    and-int/lit8 v0, p8, 0x4

    if-eqz v0, :cond_0

    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    invoke-static {v0, v1}, LyB2;->D(D)J

    move-result-wide v0

    move-wide v7, v0

    goto :goto_0

    :cond_0
    move-wide v7, p5

    :goto_0
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move-object v9, v0

    :goto_1
    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    goto :goto_2

    :cond_1
    move-object/from16 v9, p7

    goto :goto_1

    :goto_2
    invoke-static/range {v2 .. v9}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSizeKt;->ScaleDownToFit-hd-i97E(LV62;JJJLkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object p0

    return-object p0
.end method
