.class public final LZ90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:LP32;

.field public final synthetic b:LA90;


# direct methods
.method public constructor <init>(LHe0;LA90;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LP32;

    iput-object p1, p0, LZ90;->a:LP32;

    iput-object p2, p0, LZ90;->b:LA90;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, LY90;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LY90;

    iget v1, v0, LY90;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LY90;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LY90;

    invoke-direct {v0, p0, p2}, LY90;-><init>(LZ90;LyF;)V

    :goto_0
    iget-object p2, v0, LY90;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LY90;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LY90;->f:LZ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LY90;->f:LZ90;

    iput v3, v0, LY90;->h:I

    iget-object p2, p0, LZ90;->a:LP32;

    iget-object v2, p0, LZ90;->b:LA90;

    invoke-interface {p2, v2, p1, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    new-instance p2, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {p2, p1}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    throw p2
.end method
