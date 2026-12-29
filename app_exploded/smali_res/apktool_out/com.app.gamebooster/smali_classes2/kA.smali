.class public final LkA;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LlA;

.field public h:I


# direct methods
.method public constructor <init>(LlA;LyF;)V
    .locals 0

    iput-object p1, p0, LkA;->g:LlA;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LkA;->f:Ljava/lang/Object;

    iget p1, p0, LkA;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LkA;->h:I

    iget-object p1, p0, LkA;->g:LlA;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LlA;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
