.class public interface abstract Lmm2;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b(Lpd;Lpd;Lpd;)J
.end method

.method public l(Lpd;Lpd;Lpd;)Lpd;
    .locals 6

    invoke-interface {p0, p1, p2, p3}, Lmm2;->b(Lpd;Lpd;Lpd;)J

    move-result-wide v1

    move-object v0, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-interface/range {v0 .. v5}, Lmm2;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public abstract q(JLpd;Lpd;Lpd;)Lpd;
.end method

.method public abstract t(JLpd;Lpd;Lpd;)Lpd;
.end method
