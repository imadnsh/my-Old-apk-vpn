.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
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
.field final synthetic $measuredContentHeightPxState:Lr31;


# direct methods
.method public constructor <init>(Lr31;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;->$measuredContentHeightPxState:Lr31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    invoke-virtual {p0, v0, v1}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;->invoke-ozmzZPI(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke-ozmzZPI(J)V
    .locals 2

    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    long-to-int p1, p1

    if-gtz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;->$measuredContentHeightPxState:Lr31;

    check-cast p2, LLl1;

    invoke-virtual {p2}, LLl1;->h()I

    move-result p2

    if-eq p2, p1, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;->$measuredContentHeightPxState:Lr31;

    check-cast p2, LLl1;

    invoke-virtual {p2, p1}, LLl1;->i(I)V

    :cond_1
    :goto_0
    return-void
.end method
