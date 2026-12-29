.class public final Loa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSG;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LO82;

.field public final c:LSG;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Landroid/view/View;LO82;LSG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Loa;->a:Landroid/view/View;

    iput-object p2, p0, Loa;->b:LO82;

    iput-object p3, p0, Loa;->c:LSG;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Loa;->d:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final a(LfN0;LAF;)V
    .locals 5

    instance-of v0, p2, Lla;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lla;

    iget v1, v0, Lla;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lla;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lla;

    invoke-direct {v0, p0, p2}, Lla;-><init>(Loa;LAF;)V

    :goto_0
    iget-object p2, v0, Lla;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lla;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Le3;

    const/4 v2, 0x3

    invoke-direct {p2, v2, p1, p0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lna;

    const/4 v2, 0x0

    invoke-direct {p1, p0, v2}, Lna;-><init>(Loa;LyF;)V

    iput v3, v0, Lla;->h:I

    new-instance v3, LBR1;

    iget-object v4, p0, Loa;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v3, p2, v4, p1, v2}, LBR1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {v3, v0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-void

    :cond_3
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, Loa;->c:LSG;

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    return-object v0
.end method
