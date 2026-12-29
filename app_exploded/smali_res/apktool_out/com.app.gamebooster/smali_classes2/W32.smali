.class public final LW32;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LX32;

.field public h:I


# direct methods
.method public constructor <init>(LX32;Lkm;)V
    .locals 0

    iput-object p1, p0, LW32;->g:LX32;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iput-object p1, p0, LW32;->f:Ljava/lang/Object;

    iget p1, p0, LW32;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LW32;->h:I

    const-wide/16 v0, 0x0

    const/4 p1, 0x0

    iget-object v2, p0, LW32;->g:LX32;

    invoke-virtual {v2, v0, v1, p1, p0}, LX32;->v(JLkotlin/jvm/functions/Function2;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
