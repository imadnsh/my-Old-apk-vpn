.class public final Lpa0;
.super LAF;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:LQ90;

.field public i:Ljava/lang/Object;

.field public j:LA90;


# direct methods
.method public constructor <init>(LQ90;LyF;)V
    .locals 0

    iput-object p1, p0, Lpa0;->h:LQ90;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lpa0;->f:Ljava/lang/Object;

    iget p1, p0, Lpa0;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lpa0;->g:I

    iget-object p1, p0, Lpa0;->h:LQ90;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LQ90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
