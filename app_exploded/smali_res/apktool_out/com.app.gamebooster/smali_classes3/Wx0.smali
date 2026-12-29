.class public final LWx0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN11;


# instance fields
.field public final a:LSG;

.field public final b:Lmb;

.field public final c:Ljava/lang/Object;

.field public d:I

.field public e:J

.field public f:Lnu;


# direct methods
.method public constructor <init>(LOb2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWx0;->a:LSG;

    new-instance p1, Lmb;

    new-instance v0, Lma;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, v0}, Lmb;-><init>(Lte0;)V

    iput-object p1, p0, LWx0;->b:Lmb;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWx0;->c:Ljava/lang/Object;

    const/4 p1, 0x5

    iput p1, p0, LWx0;->d:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LWx0;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LWx0;->f:Lnu;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lnu;->j(Ljava/lang/Throwable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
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

.method public final i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LWx0;->b:Lmb;

    invoke-virtual {v0, p1, p2}, Lmb;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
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
