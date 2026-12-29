.class public final LCe2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# instance fields
.field public final a:LRg2;

.field public final b:Z

.field public final c:Ljava/lang/Class;

.field public final d:LsC0;

.field public final e:LMB0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LRg2;ZLjava/lang/Class;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    instance-of v0, p1, LsC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LsC0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iput-object v0, p0, LCe2;->d:LsC0;

    instance-of v2, p1, LMB0;

    if-eqz v2, :cond_1

    move-object v1, p1

    check-cast v1, LMB0;

    :cond_1
    iput-object v1, p0, LCe2;->e:LMB0;

    if-nez v0, :cond_3

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p1, 0x1

    :goto_2
    invoke-static {p1}, La61;->u(Z)V

    iput-object p2, p0, LCe2;->a:LRg2;

    iput-boolean p3, p0, LCe2;->b:Z

    iput-object p4, p0, LCe2;->c:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final create(LTi0;LRg2;)Lpf2;
    .locals 8

    iget-object v0, p0, LCe2;->a:LRg2;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p2}, LRg2;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-boolean v1, p0, LCe2;->b:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    iget-object v0, p0, LCe2;->c:Ljava/lang/Class;

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_3

    new-instance v1, LDe2;

    iget-object v3, p0, LCe2;->e:LMB0;

    const/4 v7, 0x1

    iget-object v2, p0, LCe2;->d:LsC0;

    move-object v6, p0

    move-object v4, p1

    move-object v5, p2

    invoke-direct/range {v1 .. v7}, LDe2;-><init>(LsC0;LMB0;LTi0;LRg2;Lqf2;Z)V

    return-object v1

    :cond_3
    const/4 p1, 0x0

    return-object p1
.end method
