.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $itemHeightPx:F

.field final synthetic $listState:LxM0;


# direct methods
.method public constructor <init>(FLxM0;)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$itemHeightPx:F

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$listState:LxM0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Integer;
    .locals 3

    .line 2
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$itemHeightPx:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$listState:LxM0;

    .line 3
    iget-object v0, v0, LxM0;->e:LzK0;

    .line 4
    iget-object v0, v0, LzK0;->b:LLl1;

    .line 5
    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$listState:LxM0;

    .line 7
    iget-object v0, v0, LxM0;->e:LzK0;

    .line 8
    iget-object v0, v0, LzK0;->b:LLl1;

    .line 9
    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    int-to-float v0, v0

    .line 10
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$listState:LxM0;

    .line 11
    iget-object v1, v1, LxM0;->e:LzK0;

    .line 12
    iget-object v1, v1, LzK0;->c:LLl1;

    .line 13
    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    int-to-float v1, v1

    .line 14
    iget v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->$itemHeightPx:F

    div-float/2addr v1, v2

    add-float/2addr v1, v0

    .line 15
    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v0

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;->invoke()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method
