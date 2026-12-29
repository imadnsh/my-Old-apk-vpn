.class public final LL20;
.super Lpf2;
.source "SourceFile"


# instance fields
.field public volatile a:Lpf2;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LTi0;

.field public final synthetic e:LRg2;

.field public final synthetic f:LM20;


# direct methods
.method public constructor <init>(LM20;ZZLTi0;LRg2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL20;->f:LM20;

    iput-boolean p2, p0, LL20;->b:Z

    iput-boolean p3, p0, LL20;->c:Z

    iput-object p4, p0, LL20;->d:LTi0;

    iput-object p5, p0, LL20;->e:LRg2;

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, LL20;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LpC0;->skipValue()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, LL20;->a:Lpf2;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LL20;->d:LTi0;

    iget-object v1, p0, LL20;->f:LM20;

    iget-object v2, p0, LL20;->e:LRg2;

    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    iput-object v0, p0, LL20;->a:Lpf2;

    :goto_0
    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 3

    iget-boolean v0, p0, LL20;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LHC0;->i()LHC0;

    return-void

    :cond_0
    iget-object v0, p0, LL20;->a:Lpf2;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LL20;->d:LTi0;

    iget-object v1, p0, LL20;->f:LM20;

    iget-object v2, p0, LL20;->e:LRg2;

    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    iput-object v0, p0, LL20;->a:Lpf2;

    :goto_0
    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method
