.class public final LX11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW11;


# instance fields
.field public final a:LKl1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LKl1;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1}, LKl1;-><init>(F)V

    iput-object v0, p0, LX11;->a:LKl1;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(LGG;)LFG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public final h()F
    .locals 1

    iget-object v0, p0, LX11;->a:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    return v0
.end method

.method public final minusKey(LGG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public final plus(LHG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1
.end method
