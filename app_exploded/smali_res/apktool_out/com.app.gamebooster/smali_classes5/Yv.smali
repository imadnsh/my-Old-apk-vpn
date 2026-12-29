.class public abstract LYv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQq1;


# virtual methods
.method public abstract a(C)Z
.end method

.method public final apply(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/lang/Character;

    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    move-result p1

    invoke-virtual {p0, p1}, LYv;->a(C)Z

    move-result p1

    return p1
.end method
