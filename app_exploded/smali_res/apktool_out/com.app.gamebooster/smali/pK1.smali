.class public final LpK1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LTs;

.field public g:Lkotlinx/coroutines/sync/Mutex;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LTs;

.field public j:I


# direct methods
.method public constructor <init>(LTs;LAF;)V
    .locals 0

    iput-object p1, p0, LpK1;->i:LTs;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LpK1;->h:Ljava/lang/Object;

    iget p1, p0, LpK1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LpK1;->j:I

    iget-object p1, p0, LpK1;->i:LTs;

    invoke-virtual {p1, p0}, LTs;->h0(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
