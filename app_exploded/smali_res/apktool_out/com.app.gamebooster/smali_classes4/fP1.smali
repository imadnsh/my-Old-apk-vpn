.class public final LfP1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LHe0;

.field public final c:LHe0;

.field public final d:Ljava/lang/Object;

.field public final e:LP32;

.field public final f:LHe0;

.field public g:Ljava/lang/Object;

.field public h:I

.field public final synthetic i:LhP1;


# direct methods
.method public constructor <init>(LhP1;Ljava/lang/Object;LHe0;LHe0;LpV;LP32;LHe0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LfP1;->i:LhP1;

    iput-object p2, p0, LfP1;->a:Ljava/lang/Object;

    iput-object p3, p0, LfP1;->b:LHe0;

    iput-object p4, p0, LfP1;->c:LHe0;

    iput-object p5, p0, LfP1;->d:Ljava/lang/Object;

    iput-object p6, p0, LfP1;->e:LP32;

    iput-object p7, p0, LfP1;->f:LHe0;

    const/4 p1, -0x1

    iput p1, p0, LfP1;->h:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LfP1;->g:Ljava/lang/Object;

    instance-of v1, v0, LcP1;

    if-eqz v1, :cond_0

    check-cast v0, LcP1;

    iget v1, p0, LfP1;->h:I

    iget-object v2, p0, LfP1;->i:LhP1;

    iget-object v2, v2, LhP1;->a:LHG;

    invoke-virtual {v0, v1, v2}, LcP1;->h(ILHG;)V

    return-void

    :cond_0
    instance-of v1, v0, LRU;

    if-eqz v1, :cond_1

    check-cast v0, LRU;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-interface {v0}, LRU;->dispose()V

    :cond_2
    return-void
.end method
