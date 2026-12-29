.class public final Lg60;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lrm0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "http"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg60;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lf60;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lf60;

    iget v1, v0, Lf60;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lf60;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lf60;

    invoke-direct {v0, p0, p2}, Lf60;-><init>(Lg60;LyF;)V

    :goto_0
    iget-object p2, v0, Lf60;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lf60;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, Lf60;->h:I

    iget-object p2, p0, Lg60;->a:Lym0;

    check-cast p2, Ltl0;

    const/4 v2, 0x0

    invoke-virtual {p2, p1, v2, v0}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, LBl0;

    new-instance p1, Lh60;

    iget v0, p2, LBl0;->a:I

    iget-object p2, p2, LBl0;->b:Ljava/lang/String;

    invoke-direct {p1, v0, p2}, Lh60;-><init>(ILjava/lang/String;)V

    return-object p1
.end method
