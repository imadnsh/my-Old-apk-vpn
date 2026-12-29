.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;
.super Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RangeWithFormat"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0007H\u0010\u00a2\u0006\u0002\u0008\u0012R\u0017\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\r\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "min",
        "",
        "max",
        "step",
        "formatItemsDesc",
        "",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;",
        "(DDDLjava/util/List;)V",
        "getFormatItemsDesc",
        "()Ljava/util/List;",
        "getMax",
        "()D",
        "getMin",
        "getStep",
        "generateItems",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
        "generateItems$adapty_ui_release",
        "FormatItem",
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
.field private final formatItemsDesc:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;",
            ">;"
        }
    .end annotation
.end field

.field private final max:D

.field private final min:D

.field private final step:D


# direct methods
.method public constructor <init>(DDDLjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DDD",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;",
            ">;)V"
        }
    .end annotation

    const-string v0, "formatItemsDesc"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->min:D

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->max:D

    iput-wide p5, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->step:D

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->formatItemsDesc:Ljava/util/List;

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

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->step:D

    double-to-long v3, v1

    long-to-double v3, v3

    cmpg-double v1, v1, v3

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->min:D

    :goto_1
    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->max:D

    iget-wide v6, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->step:D

    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    div-double/2addr v6, v8

    add-double/2addr v6, v4

    cmpg-double v4, v2, v6

    if-gtz v4, :cond_7

    if-eqz v1, :cond_1

    double-to-long v4, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    goto :goto_2

    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    :goto_2
    if-eqz v1, :cond_2

    double-to-long v5, v2

    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    goto :goto_3

    :cond_2
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v5

    :goto_3
    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->formatItemsDesc:Ljava/util/List;

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;->getFrom()D

    move-result-wide v9

    cmpl-double v9, v2, v9

    if-ltz v9, :cond_3

    goto :goto_4

    :cond_4
    move-object v7, v8

    :goto_4
    check-cast v7, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;

    if-nez v7, :cond_5

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->formatItemsDesc:Ljava/util/List;

    invoke-static {v6}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;

    :cond_5
    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v8

    :cond_6
    new-instance v6, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    invoke-direct {v6, v4, v5, v8}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;-><init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->step:D

    add-double/2addr v2, v4

    goto :goto_1

    :cond_7
    return-object v0
.end method

.method public final getFormatItemsDesc()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->formatItemsDesc:Ljava/util/List;

    return-object v0
.end method

.method public final getMax()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->max:D

    return-wide v0
.end method

.method public final getMin()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->min:D

    return-wide v0
.end method

.method public final getStep()D
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;->step:D

    return-wide v0
.end method
