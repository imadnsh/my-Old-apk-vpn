.class public final LT90;
.super LAF;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:LO90;

.field public i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LO90;LyF;)V
    .locals 0

    iput-object p1, p0, LT90;->h:LO90;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT90;->f:Ljava/lang/Object;

    iget p1, p0, LT90;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT90;->g:I

    iget-object p1, p0, LT90;->h:LO90;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LO90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
