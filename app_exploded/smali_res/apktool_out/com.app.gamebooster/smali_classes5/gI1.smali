.class public abstract LgI1;
.super Lkm;
.source "SourceFile"


# direct methods
.method public constructor <init>(LyF;)V
    .locals 1

    invoke-direct {p0, p1}, Lkm;-><init>(LyF;)V

    if-eqz p1, :cond_1

    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object p1

    sget-object v0, Lp00;->a:Lp00;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Coroutines with restricted suspension must have EmptyCoroutineContext"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public getContext()LHG;
    .locals 1

    sget-object v0, Lp00;->a:Lp00;

    return-object v0
.end method
