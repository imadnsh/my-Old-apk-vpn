.class public final LMB;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:LCx0;

.field public h:I

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LOB;

.field public l:I


# direct methods
.method public constructor <init>(LOB;LAF;)V
    .locals 0

    iput-object p1, p0, LMB;->k:LOB;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LMB;->j:Ljava/lang/Object;

    iget p1, p0, LMB;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LMB;->l:I

    iget-object p1, p0, LMB;->k:LOB;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, LOB;->a(LOB;Landroid/view/ScrollCaptureSession;LCx0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
