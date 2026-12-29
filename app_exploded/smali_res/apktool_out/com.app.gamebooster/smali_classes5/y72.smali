.class public final Ly72;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lwd;

.field public final b:LF92;

.field public final c:I

.field public final d:I

.field public final e:Z

.field public final f:I

.field public final g:LcR;

.field public final h:LHb0;

.field public final i:Ljava/util/List;

.field public j:LsN;

.field public k:LbJ0;


# direct methods
.method public constructor <init>(Lwd;LF92;ZLcR;LHb0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly72;->a:Lwd;

    iput-object p2, p0, Ly72;->b:LF92;

    const p1, 0x7fffffff

    iput p1, p0, Ly72;->c:I

    const/4 p1, 0x1

    iput p1, p0, Ly72;->d:I

    iput-boolean p3, p0, Ly72;->e:Z

    iput p1, p0, Ly72;->f:I

    iput-object p4, p0, Ly72;->g:LcR;

    iput-object p5, p0, Ly72;->h:LHb0;

    sget-object p1, Ls00;->a:Ls00;

    iput-object p1, p0, Ly72;->i:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(LbJ0;)V
    .locals 7

    iget-object v0, p0, Ly72;->j:LsN;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ly72;->k:LbJ0;

    if-ne p1, v1, :cond_0

    invoke-virtual {v0}, LsN;->a()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iput-object p1, p0, Ly72;->k:LbJ0;

    iget-object v0, p0, Ly72;->b:LF92;

    invoke-static {v0, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object v3

    new-instance v1, LsN;

    iget-object v2, p0, Ly72;->a:Lwd;

    iget-object v4, p0, Ly72;->i:Ljava/util/List;

    iget-object v5, p0, Ly72;->g:LcR;

    iget-object v6, p0, Ly72;->h:LHb0;

    invoke-direct/range {v1 .. v6}, LsN;-><init>(Lwd;LF92;Ljava/util/List;LcR;LHb0;)V

    move-object v0, v1

    :cond_1
    iput-object v0, p0, Ly72;->j:LsN;

    return-void
.end method
