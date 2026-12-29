.class public final LCv0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LIv0;

.field public i:I


# direct methods
.method public constructor <init>(LIv0;LAF;)V
    .locals 0

    iput-object p1, p0, LCv0;->h:LIv0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LCv0;->g:Ljava/lang/Object;

    iget p1, p0, LCv0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LCv0;->i:I

    iget-object p1, p0, LCv0;->h:LIv0;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LIv0;->b(LIv0;ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
