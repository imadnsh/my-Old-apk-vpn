.class public final LBc2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LCc2;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LCc2;

.field public i:I


# direct methods
.method public constructor <init>(LCc2;LyF;)V
    .locals 0

    iput-object p1, p0, LBc2;->h:LCc2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LBc2;->g:Ljava/lang/Object;

    iget p1, p0, LBc2;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LBc2;->i:I

    iget-object p1, p0, LBc2;->h:LCc2;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LCc2;->d(LCc2;Lpg0;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
