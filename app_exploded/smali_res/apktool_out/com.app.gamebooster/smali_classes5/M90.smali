.class public final LM90;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LWU;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LWU;

.field public i:I


# direct methods
.method public constructor <init>(LWU;LyF;)V
    .locals 0

    iput-object p1, p0, LM90;->h:LWU;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LM90;->g:Ljava/lang/Object;

    iget p1, p0, LM90;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LM90;->i:I

    iget-object p1, p0, LM90;->h:LWU;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LWU;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
