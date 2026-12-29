.class public final Lsk2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFG;


# instance fields
.field public final a:Lsk2;

.field public final b:LAK;


# direct methods
.method public constructor <init>(Lsk2;LAK;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsk2;->a:Lsk2;

    iput-object p2, p0, Lsk2;->b:LAK;

    return-void
.end method


# virtual methods
.method public final a(LAK;)V
    .locals 1

    iget-object v0, p0, Lsk2;->b:LAK;

    if-eq v0, p1, :cond_1

    iget-object v0, p0, Lsk2;->a:Lsk2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lsk2;->a(LAK;)V

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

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

.method public final getKey()LGG;
    .locals 1

    sget-object v0, LY81;->k:LY81;

    return-object v0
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
