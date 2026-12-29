.class public final LFV;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHG;


# instance fields
.field public final synthetic a:LHG;

.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(LHG;Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFV;->a:LHG;

    iput-object p2, p0, LFV;->b:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LFV;->a:LHG;

    invoke-interface {v0, p1, p2}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(LGG;)LFG;
    .locals 1

    iget-object v0, p0, LFV;->a:LHG;

    invoke-interface {v0, p1}, LHG;->get(LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public final minusKey(LGG;)LHG;
    .locals 1

    iget-object v0, p0, LFV;->a:LHG;

    invoke-interface {v0, p1}, LHG;->minusKey(LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public final plus(LHG;)LHG;
    .locals 1

    iget-object v0, p0, LFV;->a:LHG;

    invoke-interface {v0, p1}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    return-object p1
.end method
