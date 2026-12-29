.class public final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjP1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->rangeSelectableDates(Ljava/lang/Long;Ljava/lang/Long;)LjP1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1",
        "LjP1;",
        "",
        "utcTimeMillis",
        "",
        "isSelectableDate",
        "(J)Z",
        "",
        "year",
        "isSelectableYear",
        "(I)Z",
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
.field final synthetic $maxMs:Ljava/lang/Long;

.field final synthetic $minMs:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$minMs:Ljava/lang/Long;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$maxMs:Ljava/lang/Long;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public isSelectableDate(J)Z
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$minMs:Ljava/lang/Long;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$startOfDayUtc(J)J

    move-result-wide v2

    cmp-long v0, p1, v2

    if-gez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$maxMs:Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$startOfDayUtc(J)J

    move-result-wide v2

    cmp-long p1, p1, v2

    if-lez p1, :cond_1

    return v1

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public isSelectableYear(I)Z
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$minMs:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$yearOf(J)I

    move-result v0

    goto :goto_0

    :cond_0
    const/high16 v0, -0x80000000

    :goto_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$rangeSelectableDates$1;->$maxMs:Ljava/lang/Long;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$yearOf(J)I

    move-result v1

    goto :goto_1

    :cond_1
    const v1, 0x7fffffff

    :goto_1
    const/4 v2, 0x0

    if-gt v0, p1, :cond_2

    if-gt p1, v1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v2
.end method
