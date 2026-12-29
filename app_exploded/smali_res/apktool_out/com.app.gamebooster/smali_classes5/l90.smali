.class public interface abstract Ll90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lid;


# virtual methods
.method public a(Lmf2;)Lmm2;
    .locals 0

    new-instance p1, LRQ1;

    invoke-direct {p1, p0}, LRQ1;-><init>(Ll90;)V

    return-object p1
.end method

.method public b(FFF)F
    .locals 6

    invoke-interface {p0, p1, p2, p3}, Ll90;->e(FFF)J

    move-result-wide v1

    move-object v0, p0

    move v3, p1

    move v4, p2

    move v5, p3

    invoke-interface/range {v0 .. v5}, Ll90;->d(JFFF)F

    move-result p1

    return p1
.end method

.method public abstract c(JFFF)F
.end method

.method public abstract d(JFFF)F
.end method

.method public abstract e(FFF)J
.end method
