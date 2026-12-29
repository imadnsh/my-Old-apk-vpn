.class public final Lh22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmT1;


# instance fields
.field public final a:LmT1;

.field public final b:LP32;


# direct methods
.method public constructor <init>(LmT1;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh22;->a:LmT1;

    check-cast p2, LP32;

    iput-object p2, p0, Lh22;->b:LP32;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lg22;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lg22;

    iget v1, v0, Lg22;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lg22;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lg22;

    invoke-direct {v0, p0, p2}, Lg22;-><init>(Lh22;LyF;)V

    :goto_0
    iget-object p2, v0, Lg22;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lg22;->h:I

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

    new-instance p2, Lf22;

    iget-object v2, p0, Lh22;->b:LP32;

    invoke-direct {p2, p1, v2}, Lf22;-><init>(LA90;Lkotlin/jvm/functions/Function2;)V

    iput v3, v0, Lg22;->h:I

    iget-object p1, p0, Lh22;->a:LmT1;

    invoke-interface {p1, p2, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method
