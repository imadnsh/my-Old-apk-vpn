.class public final Lra;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lxq1;

.field public final synthetic j:Lte0;

.field public final synthetic k:LAq1;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:LbJ0;


# direct methods
.method public constructor <init>(Lxq1;Lte0;LAq1;Ljava/lang/String;LbJ0;)V
    .locals 0

    iput-object p1, p0, Lra;->i:Lxq1;

    iput-object p2, p0, Lra;->j:Lte0;

    iput-object p3, p0, Lra;->k:LAq1;

    iput-object p4, p0, Lra;->l:Ljava/lang/String;

    iput-object p5, p0, Lra;->m:LbJ0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lra;->l:Ljava/lang/String;

    iget-object v1, p0, Lra;->m:LbJ0;

    iget-object v2, p0, Lra;->i:Lxq1;

    iget-object v3, p0, Lra;->j:Lte0;

    iget-object v4, p0, Lra;->k:LAq1;

    invoke-virtual {v2, v3, v4, v0, v1}, Lxq1;->f(Lte0;LAq1;Ljava/lang/String;LbJ0;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
