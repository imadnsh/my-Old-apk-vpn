.class public final LU32;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LzZ1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LX32;

.field public i:I


# direct methods
.method public constructor <init>(LX32;LAF;)V
    .locals 0

    iput-object p1, p0, LU32;->h:LX32;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iput-object p1, p0, LU32;->g:Ljava/lang/Object;

    iget p1, p0, LU32;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LU32;->i:I

    const-wide/16 v0, 0x0

    const/4 p1, 0x0

    iget-object v2, p0, LU32;->h:LX32;

    invoke-virtual {v2, v0, v1, p1, p0}, LX32;->t(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
