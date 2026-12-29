.class public final LDe2;
.super LIQ1;
.source "SourceFile"


# instance fields
.field public final a:LsC0;

.field public final b:LMB0;

.field public final c:LTi0;

.field public final d:LRg2;

.field public final e:Lqf2;

.field public final f:LGU1;

.field public final g:Z

.field public volatile h:Lpf2;


# direct methods
.method public constructor <init>(LsC0;LMB0;LTi0;LRg2;Lqf2;Z)V
    .locals 1

    invoke-direct {p0}, LIQ1;-><init>()V

    new-instance v0, LGU1;

    invoke-direct {v0, p0}, LGU1;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LDe2;->f:LGU1;

    iput-object p1, p0, LDe2;->a:LsC0;

    iput-object p2, p0, LDe2;->b:LMB0;

    iput-object p3, p0, LDe2;->c:LTi0;

    iput-object p4, p0, LDe2;->d:LRg2;

    iput-object p5, p0, LDe2;->e:Lqf2;

    iput-boolean p6, p0, LDe2;->g:Z

    return-void
.end method


# virtual methods
.method public final a()Lpf2;
    .locals 3

    iget-object v0, p0, LDe2;->a:LsC0;

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    iget-object v0, p0, LDe2;->h:Lpf2;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, LDe2;->c:LTi0;

    iget-object v1, p0, LDe2;->e:Lqf2;

    iget-object v2, p0, LDe2;->d:LRg2;

    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    iput-object v0, p0, LDe2;->h:Lpf2;

    return-object v0
.end method

.method public final read(LpC0;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LDe2;->b:LMB0;

    if-nez v0, :cond_1

    iget-object v0, p0, LDe2;->h:Lpf2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LDe2;->c:LTi0;

    iget-object v1, p0, LDe2;->e:Lqf2;

    iget-object v2, p0, LDe2;->d:LRg2;

    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    iput-object v0, p0, LDe2;->h:Lpf2;

    :goto_0
    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-static {p1}, LGa2;->b0(LpC0;)LPB0;

    move-result-object p1

    iget-boolean v1, p0, LDe2;->g:Z

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, p1, LcC0;

    if-eqz v1, :cond_2

    const/4 p1, 0x0

    return-object p1

    :cond_2
    iget-object v1, p0, LDe2;->d:LRg2;

    invoke-virtual {v1}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v1

    iget-object v2, p0, LDe2;->f:LGU1;

    invoke-interface {v0, p1, v1, v2}, LMB0;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LDe2;->a:LsC0;

    if-nez v0, :cond_1

    iget-object v0, p0, LDe2;->h:Lpf2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LDe2;->c:LTi0;

    iget-object v1, p0, LDe2;->e:Lqf2;

    iget-object v2, p0, LDe2;->d:LRg2;

    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    iput-object v0, p0, LDe2;->h:Lpf2;

    :goto_0
    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    :cond_1
    iget-boolean v1, p0, LDe2;->g:Z

    if-eqz v1, :cond_2

    if-nez p2, :cond_2

    invoke-virtual {p1}, LHC0;->i()LHC0;

    return-void

    :cond_2
    iget-object v1, p0, LDe2;->d:LRg2;

    invoke-virtual {v1}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v1

    iget-object v2, p0, LDe2;->f:LGU1;

    invoke-interface {v0, p2, v1, v2}, LsC0;->serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p2

    sget-object v0, LXf2;->z:LKf2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, LKf2;->b(LHC0;LPB0;)V

    return-void
.end method
