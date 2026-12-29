.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->cancelReserveHeight(Lh11;I)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "invoke-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $reservePx:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1;->$reservePx:I

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final invoke-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 1

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->b:I

    iget p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1;->$reservePx:I

    sub-int/2addr p3, p4

    if-gez p3, :cond_0

    const/4 p3, 0x0

    :cond_0
    iget p4, p2, Leo1;->a:I

    new-instance v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$cancelReserveHeight$1$1;-><init>(Leo1;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p4, p3, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
