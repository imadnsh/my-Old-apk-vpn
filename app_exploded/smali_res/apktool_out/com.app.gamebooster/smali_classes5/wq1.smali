.class public final Lwq1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LXE1;

.field public final synthetic j:Lxq1;

.field public final synthetic k:LCx0;

.field public final synthetic l:J

.field public final synthetic m:J


# direct methods
.method public constructor <init>(LXE1;Lxq1;LCx0;JJ)V
    .locals 0

    iput-object p1, p0, Lwq1;->i:LXE1;

    iput-object p2, p0, Lwq1;->j:Lxq1;

    iput-object p3, p0, Lwq1;->k:LCx0;

    iput-wide p4, p0, Lwq1;->l:J

    iput-wide p6, p0, Lwq1;->m:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lwq1;->j:Lxq1;

    invoke-virtual {v0}, Lxq1;->getPositionProvider()Lzq1;

    move-result-object v1

    invoke-virtual {v0}, Lxq1;->getParentLayoutDirection()LbJ0;

    move-result-object v5

    iget-wide v6, p0, Lwq1;->m:J

    iget-object v2, p0, Lwq1;->k:LCx0;

    iget-wide v3, p0, Lwq1;->l:J

    invoke-interface/range {v1 .. v7}, Lzq1;->l(LCx0;JLbJ0;J)J

    move-result-wide v0

    iget-object v2, p0, Lwq1;->i:LXE1;

    iput-wide v0, v2, LXE1;->a:J

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
