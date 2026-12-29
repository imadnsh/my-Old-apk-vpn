.class public final Lqa0;
.super LAF;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:LiA;

.field public i:LiA;

.field public j:LA90;

.field public k:LYE1;


# direct methods
.method public constructor <init>(LiA;LyF;)V
    .locals 0

    iput-object p1, p0, Lqa0;->h:LiA;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lqa0;->f:Ljava/lang/Object;

    iget p1, p0, Lqa0;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lqa0;->g:I

    iget-object p1, p0, Lqa0;->h:LiA;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LiA;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
