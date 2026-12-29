.class public interface abstract Lh11;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract all(Lkotlin/jvm/functions/Function1;)Z
.end method

.method public abstract foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
.end method

.method public then(Lh11;)Lh11;
    .locals 1

    sget-object v0, Le11;->a:Le11;

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LyA;

    invoke-direct {v0, p0, p1}, LyA;-><init>(Lh11;Lh11;)V

    return-object v0
.end method
