.class public final LFk;
.super Lle2;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lle2;-><init>()V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lle2;->S(I)V

    new-instance v1, LI50;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, LI50;-><init>(I)V

    invoke-virtual {p0, v1}, Lle2;->O(Lce2;)V

    new-instance v1, Lmv;

    invoke-direct {v1}, Lce2;-><init>()V

    invoke-virtual {p0, v1}, Lle2;->O(Lce2;)V

    new-instance v1, LI50;

    invoke-direct {v1, v0}, LI50;-><init>(I)V

    invoke-virtual {p0, v1}, Lle2;->O(Lce2;)V

    return-void
.end method
