.class public final LZb1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/String;

.field public h:Landroid/app/NotificationManager;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ldc1;

.field public k:I


# direct methods
.method public constructor <init>(Ldc1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldc1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LZb1;->j:Ldc1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LZb1;->i:Ljava/lang/Object;

    iget p1, p0, LZb1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LZb1;->k:I

    iget-object p1, p0, LZb1;->j:Ldc1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Ldc1;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
