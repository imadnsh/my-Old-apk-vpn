.class public final LOo0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/util/List;

.field public g:Landroid/net/Network;

.field public h:Ljava/util/Iterator;

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LPo0;

.field public q:I


# direct methods
.method public constructor <init>(LPo0;LAF;)V
    .locals 0

    iput-object p1, p0, LOo0;->p:LPo0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LOo0;->o:Ljava/lang/Object;

    iget p1, p0, LOo0;->q:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LOo0;->q:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, LOo0;->p:LPo0;

    invoke-virtual {v1, p1, p1, v0, p0}, LPo0;->d(Ljava/util/List;Landroid/net/Network;ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
