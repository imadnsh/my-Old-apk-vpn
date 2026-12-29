.class public final LrV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lzq1;


# instance fields
.field public final a:LK71;

.field public b:LGx0;

.field public c:LbJ0;

.field public d:LGx0;

.field public e:Lyx0;


# direct methods
.method public constructor <init>(LK71;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrV0;->a:LK71;

    return-void
.end method


# virtual methods
.method public final l(LCx0;JLbJ0;J)J
    .locals 7

    iget-object v0, p0, LrV0;->e:Lyx0;

    if-eqz v0, :cond_2

    iget-object v1, p0, LrV0;->b:LGx0;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    iget-wide v3, v1, LGx0;->a:J

    invoke-static {v3, v4, p2, p3}, LGx0;->a(JJ)Z

    move-result v1

    :goto_0
    if-eqz v1, :cond_2

    iget-object v1, p0, LrV0;->c:LbJ0;

    if-ne v1, p4, :cond_2

    iget-object v1, p0, LrV0;->d:LGx0;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iget-wide v1, v1, LGx0;->a:J

    invoke-static {v1, v2, p5, p6}, LGx0;->a(JJ)Z

    move-result v2

    :goto_1
    if-eqz v2, :cond_2

    iget-wide p1, v0, Lyx0;->a:J

    return-wide p1

    :cond_2
    iget-object v0, p0, LrV0;->a:LK71;

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    move-wide v5, p5

    invoke-virtual/range {v0 .. v6}, LK71;->l(LCx0;JLbJ0;J)J

    move-result-wide p1

    new-instance p3, LGx0;

    invoke-direct {p3, v2, v3}, LGx0;-><init>(J)V

    iput-object p3, p0, LrV0;->b:LGx0;

    iput-object v4, p0, LrV0;->c:LbJ0;

    new-instance p3, LGx0;

    invoke-direct {p3, v5, v6}, LGx0;-><init>(J)V

    iput-object p3, p0, LrV0;->d:LGx0;

    new-instance p3, Lyx0;

    invoke-direct {p3, p1, p2}, Lyx0;-><init>(J)V

    iput-object p3, p0, LrV0;->e:Lyx0;

    return-wide p1
.end method
