.class public abstract Lz;
.super LE;
.source "SourceFile"


# instance fields
.field public final d:Lx;


# direct methods
.method public constructor <init>(ILy;)V
    .locals 1

    invoke-direct {p0, p1, p2}, LE;-><init>(ILA;)V

    iget-object p1, p2, Ly;->c:Lx;

    if-nez p1, :cond_0

    new-instance p1, Lx;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lx;-><init>(I)V

    iput-object p1, p2, Ly;->c:Lx;

    :cond_0
    iget-object p1, p2, Ly;->c:Lx;

    iput-object p1, p0, Lz;->d:Lx;

    return-void
.end method
