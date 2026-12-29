.class public final LSN1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:J

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LOp;

.field public i:I


# direct methods
.method public constructor <init>(LOp;LAF;)V
    .locals 0

    iput-object p1, p0, LSN1;->h:LOp;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LSN1;->g:Ljava/lang/Object;

    iget p1, p0, LSN1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LSN1;->i:I

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    iget-object v0, p0, LSN1;->h:LOp;

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LOp;->P(JJLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
