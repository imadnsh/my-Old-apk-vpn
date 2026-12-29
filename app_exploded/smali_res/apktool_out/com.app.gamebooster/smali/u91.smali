.class public abstract Lu91;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llg2;


# virtual methods
.method public final a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 0

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1, p2, p3}, Lu91;->d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/NullArgumentException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/NullArgumentException;-><init>()V

    throw p1
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public abstract d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
.end method
