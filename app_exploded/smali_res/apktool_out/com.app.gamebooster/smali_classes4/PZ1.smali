.class public final LPZ1;
.super LKc0;
.source "SourceFile"


# instance fields
.field public final synthetic b:LVO1;

.field public final synthetic c:LQZ1;


# direct methods
.method public constructor <init>(LQZ1;LVO1;LVO1;)V
    .locals 0

    iput-object p1, p0, LPZ1;->c:LQZ1;

    iput-object p3, p0, LPZ1;->b:LVO1;

    invoke-direct {p0, p2}, LKc0;-><init>(LVO1;)V

    return-void
.end method


# virtual methods
.method public final d(J)LUO1;
    .locals 8

    iget-object v0, p0, LPZ1;->b:LVO1;

    invoke-interface {v0, p1, p2}, LVO1;->d(J)LUO1;

    move-result-object p1

    new-instance p2, LUO1;

    new-instance v0, LXO1;

    iget-object v1, p1, LUO1;->a:LXO1;

    iget-wide v2, v1, LXO1;->a:J

    iget-wide v4, v1, LXO1;->b:J

    iget-object v1, p0, LPZ1;->c:LQZ1;

    iget-wide v6, v1, LQZ1;->a:J

    add-long/2addr v4, v6

    invoke-direct {v0, v2, v3, v4, v5}, LXO1;-><init>(JJ)V

    new-instance v1, LXO1;

    iget-object p1, p1, LUO1;->b:LXO1;

    iget-wide v2, p1, LXO1;->a:J

    iget-wide v4, p1, LXO1;->b:J

    add-long/2addr v4, v6

    invoke-direct {v1, v2, v3, v4, v5}, LXO1;-><init>(JJ)V

    invoke-direct {p2, v0, v1}, LUO1;-><init>(LXO1;LXO1;)V

    return-object p2
.end method
