.class public Lgg2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Lyx;

.field public final d:LyI0;

.field public final e:LzI0;

.field public f:I

.field public g:Ljava/util/ArrayDeque;

.field public h:LyW1;


# direct methods
.method public constructor <init>(ZZLyx;LyI0;LzI0;)V
    .locals 1

    const-string v0, "typeSystemContext"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypePreparator"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lgg2;->a:Z

    iput-boolean p2, p0, Lgg2;->b:Z

    iput-object p3, p0, Lgg2;->c:Lyx;

    iput-object p4, p0, Lgg2;->d:LyI0;

    iput-object p5, p0, Lgg2;->e:LzI0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lgg2;->g:Ljava/util/ArrayDeque;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    iget-object v0, p0, Lgg2;->h:LyW1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, LyW1;->clear()V

    return-void
.end method

.method public b(LxI0;LxI0;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lgg2;->g:Ljava/util/ArrayDeque;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayDeque;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    iput-object v0, p0, Lgg2;->g:Ljava/util/ArrayDeque;

    :cond_0
    iget-object v0, p0, Lgg2;->h:LyW1;

    if-nez v0, :cond_1

    sget v0, LyW1;->c:I

    invoke-static {}, LZI;->n()LyW1;

    move-result-object v0

    iput-object v0, p0, Lgg2;->h:LyW1;

    :cond_1
    return-void
.end method

.method public final d(LxI0;)Llk2;
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lgg2;->d:LyI0;

    invoke-virtual {v0, p1}, LyI0;->a(LxI0;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final e(LxI0;)LtI0;
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lgg2;->e:LzI0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, LtI0;

    return-object p1
.end method
