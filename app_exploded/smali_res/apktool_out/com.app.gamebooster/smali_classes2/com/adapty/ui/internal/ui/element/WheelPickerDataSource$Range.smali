.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;
.super Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Range"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0010\u00a2\u0006\u0002\u0008\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0008R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u0008\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "min",
        "",
        "max",
        "step",
        "(DDD)V",
        "getMax",
        "()D",
        "getMin",
        "getStep",
        "generateItems",
        "",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
        "generateItems$adapty_ui_release",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final max:D

.field private final min:D

.field private final step:D


# direct methods
.method public constructor <init>(DDD)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->min:D

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->max:D

    iput-wide p5, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->step:D

    return-void
.end method


# virtual methods
.method public generateItems$adapty_ui_release()Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->step:D

    double-to-long v3, v1

    long-to-double v3, v3

    cmpg-double v1, v1, v3

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->min:D

    :goto_1
    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->max:D

    iget-wide v6, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->step:D

    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    div-double/2addr v6, v8

    add-double/2addr v6, v4

    cmpg-double v4, v2, v6

    if-gtz v4, :cond_3

    if-eqz v1, :cond_1

    double-to-long v4, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    :goto_2
    move-object v6, v4

    goto :goto_3

    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    goto :goto_2

    :goto_3
    if-eqz v1, :cond_2

    double-to-long v4, v2

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    :goto_4
    move-object v7, v4

    goto :goto_5

    :cond_2
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v4

    goto :goto_4

    :goto_5
    new-instance v5, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    const/4 v9, 0x4

    const/4 v10, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;-><init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->step:D

    add-double/2addr v2, v4

    goto :goto_1

    :cond_3
    return-object v0
.end method

.method public final getMax()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->max:D

    return-wide v0
.end method

.method public final getMin()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->min:D

    return-wide v0
.end method

.method public final getStep()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;->step:D

    return-wide v0
.end method
