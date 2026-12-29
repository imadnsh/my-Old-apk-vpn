.class public final LFq2;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LNq2;

.field public h:I


# direct methods
.method public constructor <init>(LNq2;LAF;)V
    .locals 0

    iput-object p1, p0, LFq2;->g:LNq2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LFq2;->f:Ljava/lang/Object;

    iget p1, p0, LFq2;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LFq2;->h:I

    iget-object p1, p0, LFq2;->g:LNq2;

    invoke-virtual {p1, p0}, LNq2;->e(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
