.class public final LU90;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LKc;

.field public h:I


# direct methods
.method public constructor <init>(LKc;LyF;)V
    .locals 0

    iput-object p1, p0, LU90;->g:LKc;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LU90;->f:Ljava/lang/Object;

    iget p1, p0, LU90;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LU90;->h:I

    iget-object p1, p0, LU90;->g:LKc;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LKc;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
