.class public final LyP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWG1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyP;->a:Landroid/content/Context;

    new-instance v0, Lio;

    invoke-direct {v0, p1}, Lio;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LyP;->b:Lio;

    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Handler;Len2;LVj;Lo92;Lk01;)[LTG1;
    .locals 11

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, LeY0;

    iget-object v2, p0, LyP;->a:Landroid/content/Context;

    iget-object v5, p0, LyP;->b:Lio;

    invoke-direct {v1, v2, v5, p1, p2}, LeY0;-><init>(Landroid/content/Context;LIX0;Landroid/os/Handler;Len2;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, LeN;

    invoke-direct {p2, v2}, LeN;-><init>(Landroid/content/Context;)V

    iget-boolean v1, p2, LeN;->d:Z

    const/4 v3, 0x1

    xor-int/2addr v1, v3

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput-boolean v3, p2, LeN;->d:Z

    iget-object v1, p2, LeN;->c:LHS;

    const/4 v9, 0x0

    if-nez v1, :cond_0

    new-instance v1, LHS;

    new-array v3, v9, [Landroidx/media3/common/audio/AudioProcessor;

    new-instance v4, LaU1;

    invoke-direct {v4}, LaU1;-><init>()V

    new-instance v6, Landroidx/media3/common/audio/SonicAudioProcessor;

    invoke-direct {v6}, Landroidx/media3/common/audio/SonicAudioProcessor;-><init>()V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    array-length v7, v3

    add-int/lit8 v7, v7, 0x2

    new-array v7, v7, [Landroidx/media3/common/audio/AudioProcessor;

    iput-object v7, v1, LHS;->a:Ljava/lang/Object;

    const/4 v8, 0x0

    array-length v10, v3

    invoke-static {v3, v8, v7, v8, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v4, v1, LHS;->b:Ljava/lang/Object;

    iput-object v6, v1, LHS;->c:Ljava/lang/Object;

    array-length v8, v3

    aput-object v4, v7, v8

    array-length v3, v3

    add-int/lit8 v3, v3, 0x1

    aput-object v6, v7, v3

    iput-object v1, p2, LeN;->c:LHS;

    :cond_0
    iget-object v1, p2, LeN;->f:LZM;

    if-nez v1, :cond_1

    new-instance v1, LZM;

    invoke-direct {v1, v2}, LZM;-><init>(Landroid/content/Context;)V

    iput-object v1, p2, LeN;->f:LZM;

    :cond_1
    new-instance v8, LmN;

    invoke-direct {v8, p2}, LmN;-><init>(LeN;)V

    new-instance v3, LLX0;

    iget-object v4, p0, LyP;->a:Landroid/content/Context;

    move-object v6, p1

    move-object v7, p3

    invoke-direct/range {v3 .. v8}, LLX0;-><init>(Landroid/content/Context;LIX0;Landroid/os/Handler;LVj;LmN;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p2

    new-instance v1, Lx92;

    invoke-direct {v1, p4, p2}, Lx92;-><init>(Lo92;Landroid/os/Looper;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p1

    new-instance p2, Ll01;

    move-object/from16 v1, p5

    invoke-direct {p2, v1, p1}, Ll01;-><init>(Lk01;Landroid/os/Looper;)V

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, LVt;

    invoke-direct {p1}, LVt;-><init>()V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, LFr0;

    sget-object p2, Lbr0;->f9:LQ71;

    invoke-direct {p1, p2}, LFr0;-><init>(Lbr0;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-array p1, v9, [LTG1;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LTG1;

    return-object p1
.end method
