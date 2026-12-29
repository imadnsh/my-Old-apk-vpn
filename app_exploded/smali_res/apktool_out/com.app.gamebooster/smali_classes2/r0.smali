.class public abstract Lr0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFG;


# instance fields
.field private final key:LGG;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LGG;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LGG;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr0;->key:LGG;

    return-void
.end method


# virtual methods
.method public fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lkotlin/jvm/functions/Function2;",
            ")TR;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LsC2;->y(LFG;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public get(LGG;)LFG;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "LFG;",
            ">(",
            "LGG;",
            ")TE;"
        }
    .end annotation

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public getKey()LGG;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LGG;"
        }
    .end annotation

    iget-object v0, p0, Lr0;->key:LGG;

    return-object v0
.end method

.method public minusKey(LGG;)LHG;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LGG;",
            ")",
            "LHG;"
        }
    .end annotation

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public plus(LHG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1
.end method
