.class public final Lnj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lzq1;


# instance fields
.field public final a:Lp7;

.field public final b:Lwd1;

.field public c:J


# direct methods
.method public constructor <init>(Lp7;Lwd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnj0;->a:Lp7;

    iput-object p2, p0, Lnj0;->b:Lwd1;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lnj0;->c:J

    return-void
.end method


# virtual methods
.method public final l(LCx0;JLbJ0;J)J
    .locals 6

    iget-object p2, p0, Lnj0;->b:Lwd1;

    invoke-interface {p2}, Lwd1;->a()J

    move-result-wide p2

    const-wide v0, 0x7fffffff7fffffffL

    and-long/2addr v0, p2

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide p2, p0, Lnj0;->c:J

    :goto_0
    iput-wide p2, p0, Lnj0;->c:J

    iget-object v0, p0, Lnj0;->a:Lp7;

    const-wide/16 v3, 0x0

    move-object v5, p4

    move-wide v1, p5

    invoke-interface/range {v0 .. v5}, Lp7;->a(JJLbJ0;)J

    move-result-wide p4

    invoke-virtual {p1}, LCx0;->a()J

    move-result-wide v0

    invoke-static {p2, p3}, LFB1;->A0(J)J

    move-result-wide p1

    invoke-static {v0, v1, p1, p2}, Lyx0;->c(JJ)J

    move-result-wide p1

    invoke-static {p1, p2, p4, p5}, Lyx0;->c(JJ)J

    move-result-wide p1

    return-wide p1
.end method
