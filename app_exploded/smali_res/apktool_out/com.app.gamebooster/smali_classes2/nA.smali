.class public final LnA;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LL9;

.field public h:I


# direct methods
.method public constructor <init>(LL9;LyF;)V
    .locals 0

    iput-object p1, p0, LnA;->g:LL9;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LnA;->f:Ljava/lang/Object;

    iget p1, p0, LnA;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LnA;->h:I

    iget-object p1, p0, LnA;->g:LL9;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LL9;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
