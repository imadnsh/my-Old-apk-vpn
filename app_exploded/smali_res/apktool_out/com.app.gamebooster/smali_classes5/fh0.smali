.class public interface abstract Lfh0;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Z
.end method

.method public abstract any(Lkotlin/jvm/functions/Function1;)Z
.end method

.method public b(Lfh0;)Lfh0;
    .locals 1

    sget-object v0, Ldh0;->a:Ldh0;

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LxA;

    invoke-direct {v0, p0, p1}, LxA;-><init>(Lfh0;Lfh0;)V

    return-object v0
.end method

.method public abstract foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
.end method
