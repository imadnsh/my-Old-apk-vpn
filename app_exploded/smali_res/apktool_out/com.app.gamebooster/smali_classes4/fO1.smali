.class public final LfO1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LXE1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LlO1;

.field public i:I


# direct methods
.method public constructor <init>(LlO1;LAF;)V
    .locals 0

    iput-object p1, p0, LfO1;->h:LlO1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LfO1;->g:Ljava/lang/Object;

    iget p1, p0, LfO1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LfO1;->i:I

    iget-object p1, p0, LfO1;->h:LlO1;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1, p0}, LlO1;->a(JLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
