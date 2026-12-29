.class public final Ldl1;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lel1;

.field public h:I


# direct methods
.method public constructor <init>(Lel1;LAF;)V
    .locals 0

    iput-object p1, p0, Ldl1;->g:Lel1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Ldl1;->f:Ljava/lang/Object;

    iget p1, p0, Ldl1;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ldl1;->h:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Ldl1;->g:Lel1;

    invoke-virtual {v1, p1, v0, p0}, Lel1;->performFling(LFN1;FLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
