.class public final LwF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# instance fields
.field public final a:LXD0;

.field public final b:Ljava/util/List;

.field public final c:LmF;


# direct methods
.method public constructor <init>(LXD0;[LyF0;)V
    .locals 3

    const-string v0, "serializableClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwF;->a:LXD0;

    invoke-static {p2}, Lli;->a0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LwF;->b:Ljava/util/List;

    sget-object p2, LFQ1;->f:LFQ1;

    const/4 v0, 0x0

    new-array v0, v0, [LAQ1;

    new-instance v1, LEb;

    invoke-direct {v1, p0}, LEb;-><init>(LwF;)V

    const-string v2, "kotlinx.serialization.ContextualSerializer"

    invoke-static {v2, p2, v0, v1}, LGz0;->D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object p2

    new-instance v0, LmF;

    invoke-direct {v0, p2, p1}, LmF;-><init>(LCQ1;LXD0;)V

    iput-object v0, p0, LwF;->c:LmF;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LGM;->a()Lyj1;

    move-result-object p1

    iget-object v0, p0, LwF;->b:Ljava/util/List;

    iget-object v1, p0, LwF;->a:LXD0;

    invoke-virtual {p1, v1, v0}, Lyj1;->j(LXD0;Ljava/util/List;)V

    invoke-static {v1}, LUv2;->j0(LXD0;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LwF;->c:LmF;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LI00;->a()Lyj1;

    move-result-object p1

    iget-object p2, p0, LwF;->b:Ljava/util/List;

    iget-object v0, p0, LwF;->a:LXD0;

    invoke-virtual {p1, v0, p2}, Lyj1;->j(LXD0;Ljava/util/List;)V

    invoke-static {v0}, LUv2;->j0(LXD0;)V

    const/4 p1, 0x0

    throw p1
.end method
